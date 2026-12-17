package com.example.whatsappredesign.model

import androidx.compose.ui.graphics.Color
import com.example.whatsappredesign.ui.theme.AvatarAmber
import com.example.whatsappredesign.ui.theme.AvatarCoral
import com.example.whatsappredesign.ui.theme.AvatarIndigo
import com.example.whatsappredesign.ui.theme.AvatarPurple
import com.example.whatsappredesign.ui.theme.AvatarRose
import com.example.whatsappredesign.ui.theme.AvatarTeal

enum class ChatFilter(val label: String) {
    ALL("All"),
    UNREAD("Unread"),
    GROUPS("Groups"),
    TECH("Tech OC")
}

enum class MessageStatus {
    NONE,
    SENT,
    DELIVERED,
    READ
}

enum class PreviewType {
    TEXT,
    VOICE,
    PHOTO,
    DOCUMENT,
    TYPING
}

enum class BottomTab(val label: String) {
    CHATS("Chats"),
    UPDATES("Updates"),
    GROUPS("Spaces"),
    CALLS("Calls")
}

data class PinnedContact(
    val id: String,
    val name: String,
    val initials: String,
    val avatarColor: Color,
    val isOnline: Boolean,
    val hasStory: Boolean,
    val statusBadge: String? = null
)

data class PeekMessage(
    val isFromMe: Boolean,
    val text: String,
    val time: String
)

data class ChatItem(
    val id: String,
    val name: String,
    val initials: String,
    val avatarColor: Color,
    val lastMessage: String,
    val time: String,
    val unreadCount: Int = 0,
    val isPinned: Boolean = false,
    val isMuted: Boolean = false,
    val isOnline: Boolean = false,
    val isGroup: Boolean = false,
    val isTechOc: Boolean = false,
    val status: MessageStatus = MessageStatus.NONE,
    val previewType: PreviewType = PreviewType.TEXT,
    val recentMessages: List<PeekMessage> = emptyList()
)

object SampleChatData {
    val pinnedContacts = listOf(
        PinnedContact("p1", "Tech OC", "OC", AvatarTeal, isOnline = true, hasStory = true, statusBadge = "🚀"),
        PinnedContact("p2", "Aarav", "AK", AvatarIndigo, isOnline = true, hasStory = true, statusBadge = "🎧"),
        PinnedContact("p3", "Riya", "RS", AvatarRose, isOnline = true, hasStory = false),
        PinnedContact("p4", "Mom", "M", AvatarCoral, isOnline = true, hasStory = true, statusBadge = "☕"),
        PinnedContact("p5", "UI Squad", "UI", AvatarPurple, isOnline = false, hasStory = true, statusBadge = "🎨"),
        PinnedContact("p6", "Kabir", "K", AvatarAmber, isOnline = false, hasStory = false)
    )

    val chats = listOf(
        ChatItem(
            id = "c1",
            name = "Tech Fiesta OC",
            initials = "TF",
            avatarColor = AvatarTeal,
            lastMessage = "Drop your Android Studio redesign screenshots!",
            time = "15:38",
            unreadCount = 4,
            isPinned = true,
            isGroup = true,
            isTechOc = true,
            recentMessages = listOf(
                PeekMessage(false, "End-sems are done, let's get the OC energy back!", "15:10"),
                PeekMessage(false, "Drop your Android Studio redesign screenshots!", "15:38")
            )
        ),
        ChatItem(
            id = "c2",
            name = "Aarav Kulkarni",
            initials = "AK",
            avatarColor = AvatarIndigo,
            lastMessage = "typing...",
            time = "15:34",
            unreadCount = 1,
            isPinned = true,
            isOnline = true,
            previewType = PreviewType.TYPING,
            recentMessages = listOf(
                PeekMessage(true, "Just added the floating capsule dock in Compose.", "15:31"),
                PeekMessage(false, "Wait send a preview, that sounds clean", "15:33")
            )
        ),
        ChatItem(
            id = "c3",
            name = "Mom",
            initials = "M",
            avatarColor = AvatarCoral,
            lastMessage = "0:24",
            time = "14:48",
            unreadCount = 2,
            isOnline = true,
            previewType = PreviewType.VOICE,
            recentMessages = listOf(
                PeekMessage(false, "Reached home? Don't forget lunch.", "14:45"),
                PeekMessage(false, "🎙️ Voice message (0:24)", "14:48")
            )
        ),
        ChatItem(
            id = "c4",
            name = "Design & UI Club",
            initials = "DU",
            avatarColor = AvatarPurple,
            lastMessage = "WhatsApp_Neo_Specs.pdf · 2.4 MB",
            time = "13:20",
            unreadCount = 0,
            isGroup = true,
            isTechOc = true,
            status = MessageStatus.READ,
            previewType = PreviewType.DOCUMENT,
            recentMessages = listOf(
                PeekMessage(false, "Uploaded the typography & spacing guidelines.", "13:18"),
                PeekMessage(true, "Awesome, matching it in Material 3 now!", "13:20")
            )
        ),
        ChatItem(
            id = "c5",
            name = "Riya Sharma",
            initials = "RS",
            avatarColor = AvatarRose,
            lastMessage = "Photo · Light mode toggle looks crisp!",
            time = "12:15",
            unreadCount = 0,
            isOnline = true,
            status = MessageStatus.READ,
            previewType = PreviewType.PHOTO,
            recentMessages = listOf(
                PeekMessage(true, "Testing both dark and daylight themes on the emulator.", "12:11"),
                PeekMessage(false, "Photo · Light mode toggle looks crisp!", "12:15")
            )
        ),
        ChatItem(
            id = "c6",
            name = "Semester Squad",
            initials = "SS",
            avatarColor = AvatarAmber,
            lastMessage = "Kabir: Library coffee at 6?",
            time = "Yesterday",
            unreadCount = 0,
            isMuted = true,
            isGroup = true,
            status = MessageStatus.DELIVERED,
            recentMessages = listOf(
                PeekMessage(false, "Kabir: Library coffee at 6?", "Yesterday")
            )
        ),
        ChatItem(
            id = "c7",
            name = "Event Logistics",
            initials = "EL",
            avatarColor = AvatarTeal,
            lastMessage = "Shared the updated stage schedule.",
            time = "Yesterday",
            unreadCount = 0,
            isTechOc = true,
            status = MessageStatus.SENT,
            recentMessages = listOf(
                PeekMessage(true, "Shared the updated stage schedule.", "Yesterday")
            )
        )
    )
}
