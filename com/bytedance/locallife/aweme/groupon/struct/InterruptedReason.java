package com.bytedance.locallife.aweme.groupon.struct;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class InterruptedReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InterruptedReason[] $VALUES;
    public static final InterruptedReason DIAMOND_EMPTY;
    public static final InterruptedReason DIAMOND_LYNX_FAILED;
    public static final InterruptedReason DIAMOND_REQUEST_FAILED;
    public static final InterruptedReason DIAMOND_SDK_FAILED;
    public static final InterruptedReason FEED_COVER_TIMEOUT;
    public static final InterruptedReason FEED_EMPTY;
    public static final InterruptedReason FEED_NO_LOGIN;
    public static final InterruptedReason FEED_REQUEST_FAILED;
    public static final InterruptedReason JUMP_BACKGROUND;
    public static final InterruptedReason JUMP_INNER_PAGE;
    public static final InterruptedReason JUMP_NEXT;
    public static final InterruptedReason JUMP_OTHER_TAB;
    public static final InterruptedReason JUMP_SWITCH;
    public static final InterruptedReason PLAY_FAILED;
    public final String value;

    public static EnumEntries<InterruptedReason> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static InterruptedReason[] values() {
        return (InterruptedReason[]) $VALUES.clone();
    }

    static {
        InterruptedReason interruptedReason = new InterruptedReason("PLAY_FAILED", 0, "000");
        PLAY_FAILED = interruptedReason;
        InterruptedReason interruptedReason2 = new InterruptedReason("JUMP_OTHER_TAB", 1, "100");
        JUMP_OTHER_TAB = interruptedReason2;
        InterruptedReason interruptedReason3 = new InterruptedReason("JUMP_BACKGROUND", 2, "200");
        JUMP_BACKGROUND = interruptedReason3;
        InterruptedReason interruptedReason4 = new InterruptedReason("JUMP_NEXT", 3, "300");
        JUMP_NEXT = interruptedReason4;
        InterruptedReason interruptedReason5 = new InterruptedReason("JUMP_SWITCH", 4, "400");
        JUMP_SWITCH = interruptedReason5;
        InterruptedReason interruptedReason6 = new InterruptedReason("DIAMOND_EMPTY", 5, "011");
        DIAMOND_EMPTY = interruptedReason6;
        InterruptedReason interruptedReason7 = new InterruptedReason("DIAMOND_REQUEST_FAILED", 6, "010");
        DIAMOND_REQUEST_FAILED = interruptedReason7;
        InterruptedReason interruptedReason8 = new InterruptedReason("DIAMOND_SDK_FAILED", 7, "012");
        DIAMOND_SDK_FAILED = interruptedReason8;
        InterruptedReason interruptedReason9 = new InterruptedReason("DIAMOND_LYNX_FAILED", 8, "013");
        DIAMOND_LYNX_FAILED = interruptedReason9;
        InterruptedReason interruptedReason10 = new InterruptedReason("FEED_EMPTY", 9, "001");
        FEED_EMPTY = interruptedReason10;
        InterruptedReason interruptedReason11 = new InterruptedReason("FEED_REQUEST_FAILED", 10, "000");
        FEED_REQUEST_FAILED = interruptedReason11;
        InterruptedReason interruptedReason12 = new InterruptedReason("JUMP_INNER_PAGE", 11, "500");
        JUMP_INNER_PAGE = interruptedReason12;
        InterruptedReason interruptedReason13 = new InterruptedReason("FEED_NO_LOGIN", 12, "600");
        FEED_NO_LOGIN = interruptedReason13;
        InterruptedReason interruptedReason14 = new InterruptedReason("FEED_COVER_TIMEOUT", 13, "002");
        FEED_COVER_TIMEOUT = interruptedReason14;
        InterruptedReason[] interruptedReasonArr = {interruptedReason, interruptedReason2, interruptedReason3, interruptedReason4, interruptedReason5, interruptedReason6, interruptedReason7, interruptedReason8, interruptedReason9, interruptedReason10, interruptedReason11, interruptedReason12, interruptedReason13, interruptedReason14};
        $VALUES = interruptedReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interruptedReasonArr);
    }

    public static InterruptedReason valueOf(String str) {
        return (InterruptedReason) Enum.valueOf(InterruptedReason.class, str);
    }

    public InterruptedReason(String str, int i, String str2) {
        this.value = str2;
    }
}
