package com.ss.android.ugc.aweme.commerce.sdk.assistant.list.data;

import X.C1AAC;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class ChatReceiveFeedbackStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChatReceiveFeedbackStatus[] $VALUES;
    public static final C1AAC Companion;
    public static final ChatReceiveFeedbackStatus NEGATIVE;
    public static final ChatReceiveFeedbackStatus POSITIVE;
    public static final ChatReceiveFeedbackStatus UN_CLICK;
    public final int value;

    public static EnumEntries<ChatReceiveFeedbackStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ChatReceiveFeedbackStatus[] values() {
        return (ChatReceiveFeedbackStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1AAC] */
    static {
        ChatReceiveFeedbackStatus chatReceiveFeedbackStatus = new ChatReceiveFeedbackStatus("UN_CLICK", 0, 0);
        UN_CLICK = chatReceiveFeedbackStatus;
        ChatReceiveFeedbackStatus chatReceiveFeedbackStatus2 = new ChatReceiveFeedbackStatus("POSITIVE", 1, 1);
        POSITIVE = chatReceiveFeedbackStatus2;
        ChatReceiveFeedbackStatus chatReceiveFeedbackStatus3 = new ChatReceiveFeedbackStatus("NEGATIVE", 2, 2);
        NEGATIVE = chatReceiveFeedbackStatus3;
        ChatReceiveFeedbackStatus[] chatReceiveFeedbackStatusArr = {chatReceiveFeedbackStatus, chatReceiveFeedbackStatus2, chatReceiveFeedbackStatus3};
        $VALUES = chatReceiveFeedbackStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(chatReceiveFeedbackStatusArr);
        Companion = new Object() { // from class: X.1AAC
        };
    }

    public static ChatReceiveFeedbackStatus valueOf(String str) {
        return (ChatReceiveFeedbackStatus) Enum.valueOf(ChatReceiveFeedbackStatus.class, str);
    }

    public ChatReceiveFeedbackStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
