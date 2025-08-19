package com.bytedance.android.xr.chatroom;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class ChatRoomRole {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChatRoomRole[] $VALUES;
    public static final ChatRoomRole GUEST;
    public static final ChatRoomRole OWNER;
    public static final ChatRoomRole UNKNOWN;
    public final int VALUE;

    public static EnumEntries<ChatRoomRole> getEntries() {
        return $ENTRIES;
    }

    public final int getVALUE() {
        return this.VALUE;
    }

    public final boolean isValidRole() {
        if (this != UNKNOWN) {
            return true;
        }
        return false;
    }

    public static ChatRoomRole[] values() {
        return (ChatRoomRole[]) $VALUES.clone();
    }

    static {
        ChatRoomRole chatRoomRole = new ChatRoomRole("OWNER", 0, 1);
        OWNER = chatRoomRole;
        ChatRoomRole chatRoomRole2 = new ChatRoomRole("GUEST", 1, 0);
        GUEST = chatRoomRole2;
        ChatRoomRole chatRoomRole3 = new ChatRoomRole("UNKNOWN", 2, -1);
        UNKNOWN = chatRoomRole3;
        ChatRoomRole[] chatRoomRoleArr = {chatRoomRole, chatRoomRole2, chatRoomRole3};
        $VALUES = chatRoomRoleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(chatRoomRoleArr);
    }

    public static ChatRoomRole valueOf(String str) {
        return (ChatRoomRole) Enum.valueOf(ChatRoomRole.class, str);
    }

    public ChatRoomRole(String str, int i, int i2) {
        this.VALUE = i2;
    }
}
