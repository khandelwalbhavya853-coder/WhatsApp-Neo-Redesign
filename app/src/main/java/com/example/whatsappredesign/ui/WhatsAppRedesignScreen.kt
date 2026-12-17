package com.example.whatsappredesign.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.rounded.Archive
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.ChatBubble
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Done
import androidx.compose.material.icons.rounded.DoneAll
import androidx.compose.material.icons.rounded.DonutLarge
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Image
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.PhotoCamera
import androidx.compose.material.icons.rounded.PushPin
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.whatsappredesign.model.BottomTab
import com.example.whatsappredesign.model.ChatFilter
import com.example.whatsappredesign.model.ChatItem
import com.example.whatsappredesign.model.MessageStatus
import com.example.whatsappredesign.model.PeekMessage
import com.example.whatsappredesign.model.PinnedContact
import com.example.whatsappredesign.model.PreviewType
import com.example.whatsappredesign.model.SampleChatData
import com.example.whatsappredesign.ui.theme.LocalNeoPalette
import com.example.whatsappredesign.ui.theme.WhatsAppRedesignTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WhatsAppRedesignScreen(
    isDarkTheme: Boolean = true,
    onToggleTheme: () -> Unit = {}
) {
    val palette = LocalNeoPalette.current
    val chatList = remember { mutableStateListOf(*SampleChatData.chats.toTypedArray()) }
    var selectedFilter by remember { mutableStateOf(ChatFilter.ALL) }
    var selectedTab by remember { mutableStateOf(BottomTab.CHATS) }
    var isSearchOpen by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    var activePeekChatId by remember { mutableStateOf<String?>(null) }

    val totalUnread = chatList.count { it.unreadCount > 0 }

    val visibleChats = remember(chatList.toList(), selectedFilter, searchQuery) {
        chatList.filter { chat ->
            val matchesFilter = when (selectedFilter) {
                ChatFilter.ALL -> true
                ChatFilter.UNREAD -> chat.unreadCount > 0
                ChatFilter.GROUPS -> chat.isGroup
                ChatFilter.TECH -> chat.isTechOc
            }
            val matchesQuery = searchQuery.isBlank() ||
                chat.name.contains(searchQuery, ignoreCase = true) ||
                chat.lastMessage.contains(searchQuery, ignoreCase = true)
            matchesFilter && matchesQuery
        }
    }

    val activePeekChat = chatList.find { it.id == activePeekChatId }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        palette.bgTop,
                        palette.bgBottom,
                        palette.bgBottom
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            NeoTopHeader(
                unreadChatsCount = totalUnread,
                isSearchOpen = isSearchOpen,
                isDarkTheme = isDarkTheme,
                onToggleSearch = {
                    isSearchOpen = !isSearchOpen
                    if (!isSearchOpen) searchQuery = ""
                },
                onToggleTheme = onToggleTheme
            )

            AnimatedVisibility(
                visible = isSearchOpen,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                SearchPillBar(
                    query = searchQuery,
                    onQueryChange = { searchQuery = it },
                    onClear = { searchQuery = "" }
                )
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 116.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item(key = "pinned_strip") {
                    PinnedFavoritesSection(
                        contacts = SampleChatData.pinnedContacts,
                        onSelectContact = { contact ->
                            val match = chatList.find { it.name.contains(contact.name, ignoreCase = true) }
                            if (match != null) activePeekChatId = match.id
                        }
                    )
                }

                item(key = "filter_chips") {
                    FilterChipsRow(
                        selectedFilter = selectedFilter,
                        unreadChatsCount = totalUnread,
                        onSelectFilter = { selectedFilter = it }
                    )
                }

                item(key = "archived_banner") {
                    ArchivedBanner(archivedCount = 4)
                }

                items(visibleChats, key = { it.id }) { chat ->
                    ChatCardRow(
                        chat = chat,
                        onClick = {
                            val idx = chatList.indexOfFirst { it.id == chat.id }
                            if (idx != -1 && chatList[idx].unreadCount > 0) {
                                chatList[idx] = chatList[idx].copy(unreadCount = 0)
                            }
                            activePeekChatId = chat.id
                        }
                    )
                }

                item(key = "e2ee_footer") {
                    EncryptionFooter()
                }
            }
        }

        // Floating Capsule Navigation + Detached New Chat FAB
        FloatingBottomDock(
            selectedTab = selectedTab,
            totalUnread = totalUnread,
            onSelectTab = { selectedTab = it },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 14.dp)
        )

        // Interactive Quick-Peek Sheet when tapping any chat or pinned favorite
        if (activePeekChat != null) {
            val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
            ModalBottomSheet(
                onDismissRequest = { activePeekChatId = null },
                sheetState = sheetState,
                containerColor = palette.surfaceElevated,
                contentColor = palette.textPrimary
            ) {
                QuickPeekChatSheet(
                    chat = activePeekChat,
                    onSendQuickReply = { reply ->
                        val idx = chatList.indexOfFirst { it.id == activePeekChat.id }
                        if (idx != -1) {
                            val updated = chatList[idx]
                            chatList[idx] = updated.copy(
                                lastMessage = reply,
                                time = "Now",
                                unreadCount = 0,
                                status = MessageStatus.SENT,
                                previewType = PreviewType.TEXT,
                                recentMessages = updated.recentMessages + PeekMessage(
                                    isFromMe = true,
                                    text = reply,
                                    time = "Now"
                                )
                            )
                        }
                    }
                )
            }
        }
    }
}

@Composable
private fun NeoTopHeader(
    unreadChatsCount: Int,
    isSearchOpen: Boolean,
    isDarkTheme: Boolean,
    onToggleSearch: () -> Unit,
    onToggleTheme: () -> Unit
) {
    val palette = LocalNeoPalette.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "Chats",
                    style = MaterialTheme.typography.headlineLarge,
                    color = palette.textPrimary
                )
                Spacer(modifier = Modifier.width(8.dp))
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(palette.accentBright)
                )
            }
            Text(
                text = if (unreadChatsCount > 0) "$unreadChatsCount unread conversations" else "All caught up",
                style = MaterialTheme.typography.labelMedium,
                color = palette.textSecondary
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            HeaderIconPill(
                icon = if (isDarkTheme) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                contentDescription = "Toggle Theme",
                onClick = onToggleTheme
            )
            HeaderIconPill(
                icon = Icons.Rounded.PhotoCamera,
                contentDescription = "Camera",
                onClick = {}
            )
            HeaderIconPill(
                icon = if (isSearchOpen) Icons.Rounded.Close else Icons.Rounded.Search,
                contentDescription = "Search",
                isActive = isSearchOpen,
                onClick = onToggleSearch
            )
        }
    }
}

@Composable
private fun HeaderIconPill(
    icon: ImageVector,
    contentDescription: String,
    isActive: Boolean = false,
    onClick: () -> Unit
) {
    val palette = LocalNeoPalette.current
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = if (isActive) palette.accentSoftBg else palette.surfaceElevated,
        border = BorderStroke(1.dp, if (isActive) palette.accent else palette.border),
        modifier = Modifier.size(40.dp)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = if (isActive) palette.accentBright else palette.textPrimary,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
private fun SearchPillBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onClear: () -> Unit
) {
    val palette = LocalNeoPalette.current
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .padding(bottom = 12.dp),
        shape = RoundedCornerShape(18.dp),
        color = palette.surfaceElevated,
        border = BorderStroke(1.dp, palette.border)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Rounded.Search,
                contentDescription = null,
                tint = palette.accent,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Box(modifier = Modifier.weight(1f)) {
                if (query.isEmpty()) {
                    Text(
                        text = "Search people, groups, or messages...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = palette.textMuted
                    )
                }
                BasicTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    singleLine = true,
                    textStyle = MaterialTheme.typography.bodyMedium.copy(color = palette.textPrimary),
                    cursorBrush = SolidColor(palette.accent),
                    modifier = Modifier.fillMaxWidth()
                )
            }
            if (query.isNotEmpty()) {
                IconButton(onClick = onClear, modifier = Modifier.size(24.dp)) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = "Clear",
                        tint = palette.textSecondary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun PinnedFavoritesSection(
    contacts: List<PinnedContact>,
    onSelectContact: (PinnedContact) -> Unit
) {
    val palette = LocalNeoPalette.current
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "QUICK ACCESS",
            style = MaterialTheme.typography.labelSmall,
            color = palette.textMuted,
            letterSpacing = 1.2.sp,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
        )
        LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(contacts, key = { it.id }) { contact ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { onSelectContact(contact) }
                        .padding(vertical = 2.dp)
                ) {
                    Box(contentAlignment = Alignment.BottomEnd) {
                        Box(
                            modifier = Modifier
                                .size(58.dp)
                                .then(
                                    if (contact.hasStory) {
                                        Modifier
                                            .border(
                                                width = 2.dp,
                                                brush = Brush.linearGradient(
                                                    listOf(palette.accentBright, palette.readTick)
                                                ),
                                                shape = CircleShape
                                            )
                                            .padding(4.dp)
                                    } else {
                                        Modifier
                                            .border(1.5.dp, palette.border, CircleShape)
                                            .padding(3.dp)
                                    }
                                )
                                .clip(CircleShape)
                                .background(contact.avatarColor),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = contact.initials,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                        }
                        if (contact.statusBadge != null) {
                            Surface(
                                shape = CircleShape,
                                color = palette.surfaceElevated,
                                border = BorderStroke(1.dp, palette.border),
                                modifier = Modifier.size(20.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = contact.statusBadge,
                                        fontSize = 10.sp
                                    )
                                }
                            }
                        } else if (contact.isOnline) {
                            Box(
                                modifier = Modifier
                                    .size(14.dp)
                                    .clip(CircleShape)
                                    .background(palette.bgBottom)
                                    .padding(2.dp)
                                    .clip(CircleShape)
                                    .background(palette.accentBright)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = contact.name,
                        style = MaterialTheme.typography.labelMedium,
                        color = palette.textSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun FilterChipsRow(
    selectedFilter: ChatFilter,
    unreadChatsCount: Int,
    onSelectFilter: (ChatFilter) -> Unit
) {
    val palette = LocalNeoPalette.current
    LazyRow(
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(ChatFilter.entries) { filter ->
            val selected = filter == selectedFilter
            val bgColor by animateColorAsState(
                targetValue = if (selected) palette.accent else palette.surfaceElevated,
                label = "chipBg"
            )
            val textColor by animateColorAsState(
                targetValue = if (selected) palette.onAccent else palette.textSecondary,
                label = "chipText"
            )
            val displayText = if (filter == ChatFilter.UNREAD && unreadChatsCount > 0) {
                "${filter.label} · $unreadChatsCount"
            } else {
                filter.label
            }

            Surface(
                onClick = { onSelectFilter(filter) },
                shape = RoundedCornerShape(50),
                color = bgColor,
                border = if (selected) null else BorderStroke(1.dp, palette.border)
            ) {
                Text(
                    text = displayText,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                    color = textColor,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }
        }
    }
}

@Composable
private fun ArchivedBanner(archivedCount: Int) {
    val palette = LocalNeoPalette.current
    Surface(
        onClick = {},
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        shape = RoundedCornerShape(16.dp),
        color = palette.surface,
        border = BorderStroke(1.dp, palette.border.copy(alpha = 0.7f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(palette.accentSoftBg),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Archive,
                        contentDescription = null,
                        tint = palette.accent,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Archived Chats",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    color = palette.textPrimary
                )
            }
            Text(
                text = "$archivedCount",
                style = MaterialTheme.typography.labelMedium,
                color = palette.accent
            )
        }
    }
}

@Composable
private fun ChatCardRow(
    chat: ChatItem,
    onClick: () -> Unit
) {
    val palette = LocalNeoPalette.current
    val hasUnread = chat.unreadCount > 0
    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        shape = RoundedCornerShape(22.dp),
        color = if (hasUnread) palette.surfaceElevated else palette.surface,
        border = BorderStroke(
            width = 1.dp,
            color = if (hasUnread) palette.accent.copy(alpha = 0.4f) else palette.border.copy(alpha = 0.65f)
        ),
        shadowElevation = if (palette.isDark) 0.dp else 2.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 13.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Squircle Avatar + Online Dot
            Box(contentAlignment = Alignment.BottomEnd) {
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(chat.avatarColor),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = chat.initials,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp
                    )
                }
                if (chat.isOnline) {
                    Box(
                        modifier = Modifier
                            .size(13.dp)
                            .clip(CircleShape)
                            .background(palette.surfaceElevated)
                            .padding(2.dp)
                            .clip(CircleShape)
                            .background(palette.accentBright)
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            // Name + Message Preview
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = chat.name,
                            style = MaterialTheme.typography.titleMedium,
                            color = palette.textPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        if (chat.isGroup) {
                            Spacer(modifier = Modifier.width(6.dp))
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = palette.border.copy(alpha = 0.55f)
                            ) {
                                Text(
                                    text = "GROUP",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = palette.textSecondary,
                                    modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = chat.time,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (hasUnread) palette.accentBright else palette.textMuted
                    )
                }

                Spacer(modifier = Modifier.height(5.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        if (!hasUnread) {
                            MessageReceiptIcon(status = chat.status)
                        }
                        PreviewMediaContent(type = chat.previewType, text = chat.lastMessage, hasUnread = hasUnread)
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        if (chat.isMuted) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.VolumeOff,
                                contentDescription = "Muted",
                                tint = palette.textMuted,
                                modifier = Modifier.size(15.dp)
                            )
                        }
                        if (chat.isPinned) {
                            Icon(
                                imageVector = Icons.Rounded.PushPin,
                                contentDescription = "Pinned",
                                tint = palette.textMuted,
                                modifier = Modifier.size(15.dp)
                            )
                        }
                        if (hasUnread) {
                            Box(
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(palette.accent)
                                    .padding(horizontal = 7.dp, vertical = 2.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${chat.unreadCount}",
                                    color = palette.onAccent,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PreviewMediaContent(
    type: PreviewType,
    text: String,
    hasUnread: Boolean
) {
    val palette = LocalNeoPalette.current
    when (type) {
        PreviewType.VOICE -> {
            Icon(
                imageVector = Icons.Rounded.Mic,
                contentDescription = "Voice",
                tint = palette.accent,
                modifier = Modifier
                    .padding(end = 5.dp)
                    .size(16.dp)
            )
            // Mini custom audio waveform bars
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(2.dp),
                modifier = Modifier.padding(end = 6.dp)
            ) {
                listOf(6.dp, 12.dp, 9.dp, 14.dp, 7.dp, 11.dp).forEach { barHeight ->
                    Box(
                        modifier = Modifier
                            .width(2.5.dp)
                            .height(barHeight)
                            .clip(RoundedCornerShape(2.dp))
                            .background(palette.accent)
                    )
                }
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                color = palette.textPrimary,
                maxLines = 1
            )
        }
        PreviewType.PHOTO -> {
            Icon(
                imageVector = Icons.Rounded.Image,
                contentDescription = "Photo",
                tint = palette.readTick,
                modifier = Modifier
                    .padding(end = 4.dp)
                    .size(16.dp)
            )
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = if (hasUnread) palette.textPrimary else palette.textSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        PreviewType.DOCUMENT -> {
            Icon(
                imageVector = Icons.Rounded.Description,
                contentDescription = "Document",
                tint = palette.accent,
                modifier = Modifier
                    .padding(end = 4.dp)
                    .size(16.dp)
            )
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = if (hasUnread) palette.textPrimary else palette.textSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        PreviewType.TYPING -> {
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = palette.accentBright,
                fontStyle = FontStyle.Italic,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        PreviewType.TEXT -> {
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = if (hasUnread) palette.textPrimary else palette.textSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun MessageReceiptIcon(status: MessageStatus) {
    val palette = LocalNeoPalette.current
    when (status) {
        MessageStatus.NONE -> Unit
        MessageStatus.SENT -> {
            Icon(
                imageVector = Icons.Rounded.Done,
                contentDescription = "Sent",
                tint = palette.textMuted,
                modifier = Modifier
                    .padding(end = 4.dp)
                    .size(16.dp)
            )
        }
        MessageStatus.DELIVERED -> {
            Icon(
                imageVector = Icons.Rounded.DoneAll,
                contentDescription = "Delivered",
                tint = palette.textMuted,
                modifier = Modifier
                    .padding(end = 4.dp)
                    .size(16.dp)
            )
        }
        MessageStatus.READ -> {
            Icon(
                imageVector = Icons.Rounded.DoneAll,
                contentDescription = "Read",
                tint = palette.readTick,
                modifier = Modifier
                    .padding(end = 4.dp)
                    .size(16.dp)
            )
        }
    }
}

@Composable
private fun QuickPeekChatSheet(
    chat: ChatItem,
    onSendQuickReply: (String) -> Unit
) {
    val palette = LocalNeoPalette.current
    val quickReplies = listOf("On it! 👍", "Looks clean 🔥", "Give me 5 mins")

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .padding(bottom = 28.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(chat.avatarColor),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = chat.initials,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = chat.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = palette.textPrimary
                )
                Text(
                    text = if (chat.isOnline) "Online now · Quick Peek" else "Quick Peek",
                    style = MaterialTheme.typography.labelMedium,
                    color = palette.accentBright
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            chat.recentMessages.forEach { msg ->
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = if (msg.isFromMe) Alignment.CenterEnd else Alignment.CenterStart
                ) {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = if (msg.isFromMe) palette.accentSoftBg else palette.surface,
                        border = BorderStroke(1.dp, palette.border)
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)) {
                            Text(
                                text = msg.text,
                                style = MaterialTheme.typography.bodyMedium,
                                color = palette.textPrimary
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = msg.time,
                                style = MaterialTheme.typography.labelSmall,
                                color = palette.textMuted
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))
        Text(
            text = "INSTANT REPLY",
            style = MaterialTheme.typography.labelSmall,
            color = palette.textMuted,
            letterSpacing = 1.sp
        )
        Spacer(modifier = Modifier.height(8.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(quickReplies) { reply ->
                Surface(
                    onClick = { onSendQuickReply(reply) },
                    shape = RoundedCornerShape(50),
                    color = palette.accentSoftBg,
                    border = BorderStroke(1.dp, palette.accent.copy(alpha = 0.5f))
                ) {
                    Text(
                        text = reply,
                        style = MaterialTheme.typography.labelMedium,
                        color = palette.accentBright,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun EncryptionFooter() {
    val palette = LocalNeoPalette.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Rounded.Lock,
            contentDescription = null,
            tint = palette.textMuted,
            modifier = Modifier.size(13.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = "End-to-end encrypted · WhatsApp Neo Redesign",
            style = MaterialTheme.typography.labelSmall,
            color = palette.textMuted
        )
    }
}

@Composable
private fun FloatingBottomDock(
    selectedTab: BottomTab,
    totalUnread: Int,
    onSelectTab: (BottomTab) -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalNeoPalette.current
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Surface(
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(30.dp),
            color = palette.surfaceElevated.copy(alpha = 0.96f),
            border = BorderStroke(1.dp, palette.border),
            shadowElevation = 12.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 7.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                BottomTab.entries.forEach { tab ->
                    val isSelected = tab == selectedTab
                    val icon = when (tab) {
                        BottomTab.CHATS -> Icons.Rounded.ChatBubble
                        BottomTab.UPDATES -> Icons.Rounded.DonutLarge
                        BottomTab.GROUPS -> Icons.Rounded.Groups
                        BottomTab.CALLS -> Icons.Rounded.Call
                    }

                    Surface(
                        onClick = { onSelectTab(tab) },
                        shape = RoundedCornerShape(22.dp),
                        color = if (isSelected) palette.accentSoftBg else Color.Transparent
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = tab.label,
                                tint = if (isSelected) palette.accentBright else palette.textSecondary,
                                modifier = Modifier.size(20.dp)
                            )
                            if (isSelected) {
                                Text(
                                    text = if (tab == BottomTab.CHATS && totalUnread > 0) "${tab.label} ($totalUnread)" else tab.label,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = palette.accentBright,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }

        Surface(
            onClick = {},
            shape = RoundedCornerShape(22.dp),
            color = palette.accent,
            shadowElevation = 12.dp,
            modifier = Modifier.size(56.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Rounded.Edit,
                    contentDescription = "New Chat",
                    tint = palette.onAccent,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}

@Preview(name = "Obsidian Dark", showBackground = true, showSystemUi = true)
@Composable
fun WhatsAppRedesignDarkPreview() {
    WhatsAppRedesignTheme(darkTheme = true) {
        WhatsAppRedesignScreen(isDarkTheme = true)
    }
}

@Preview(name = "Mint Daylight", showBackground = true, showSystemUi = true)
@Composable
fun WhatsAppRedesignLightPreview() {
    WhatsAppRedesignTheme(darkTheme = false) {
        WhatsAppRedesignScreen(isDarkTheme = false)
    }
}
