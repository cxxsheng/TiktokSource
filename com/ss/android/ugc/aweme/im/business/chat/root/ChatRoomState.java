package com.ss.android.ugc.aweme.im.business.chat.root;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class ChatRoomState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChatRoomState[] $VALUES;
    public static final ChatRoomState MULTI_CHOOSE;
    public static final ChatRoomState NORMAL;
    public static final ChatRoomState REPORT;

    public static EnumEntries<ChatRoomState> getEntries() {
        return $ENTRIES;
    }

    public static ChatRoomState[] values() {
        return (ChatRoomState[]) $VALUES.clone();
    }

    static {
        ChatRoomState chatRoomState = new ChatRoomState("NORMAL", 0);
        NORMAL = chatRoomState;
        ChatRoomState chatRoomState2 = new ChatRoomState("MULTI_CHOOSE", 1);
        MULTI_CHOOSE = chatRoomState2;
        ChatRoomState chatRoomState3 = new ChatRoomState("REPORT", 2);
        REPORT = chatRoomState3;
        ChatRoomState[] chatRoomStateArr = {chatRoomState, chatRoomState2, chatRoomState3};
        $VALUES = chatRoomStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(chatRoomStateArr);
    }

    public static ChatRoomState valueOf(String str) {
        return (ChatRoomState) Enum.valueOf(ChatRoomState.class, str);
    }

    public ChatRoomState(String str, int i) {
    }
}
