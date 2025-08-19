package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ChatRoomStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChatRoomStatus[] $VALUES;
    public static final ChatRoomStatus ROOM_CLOSED;
    public static final ChatRoomStatus ROOM_IS_VALID;
    public final int VALUE;

    public static EnumEntries<ChatRoomStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getVALUE() {
        return this.VALUE;
    }

    public static ChatRoomStatus[] values() {
        return (ChatRoomStatus[]) $VALUES.clone();
    }

    static {
        ChatRoomStatus chatRoomStatus = new ChatRoomStatus("ROOM_IS_VALID", 0, 0);
        ROOM_IS_VALID = chatRoomStatus;
        ChatRoomStatus chatRoomStatus2 = new ChatRoomStatus("ROOM_CLOSED", 1, -1);
        ROOM_CLOSED = chatRoomStatus2;
        ChatRoomStatus[] chatRoomStatusArr = {chatRoomStatus, chatRoomStatus2};
        $VALUES = chatRoomStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(chatRoomStatusArr);
    }

    public static ChatRoomStatus valueOf(String str) {
        return (ChatRoomStatus) Enum.valueOf(ChatRoomStatus.class, str);
    }

    public ChatRoomStatus(String str, int i, int i2) {
        this.VALUE = i2;
    }
}
