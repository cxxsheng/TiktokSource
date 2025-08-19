package com.ss.android.ugc.aweme.search.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class CloseReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CloseReason[] $VALUES;
    public static final CloseReason CLICK_TO_CLOSE;
    public static final CloseReason ELSE;
    public static final CloseReason ENTER_SEARCH;
    public static final CloseReason SEARCH;
    public static final CloseReason TIMEOUT_DISAPPEARS;
    public static final CloseReason VIDEO_CHANGED;
    public final String desc;

    public static EnumEntries<CloseReason> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static CloseReason[] values() {
        return (CloseReason[]) $VALUES.clone();
    }

    static {
        CloseReason closeReason = new CloseReason("CLICK_TO_CLOSE", 0, "click_to_close");
        CLICK_TO_CLOSE = closeReason;
        CloseReason closeReason2 = new CloseReason("TIMEOUT_DISAPPEARS", 1, "timeout_disappears");
        TIMEOUT_DISAPPEARS = closeReason2;
        CloseReason closeReason3 = new CloseReason("ENTER_SEARCH", 2, "enter_search");
        ENTER_SEARCH = closeReason3;
        CloseReason closeReason4 = new CloseReason("SEARCH", 3, "search");
        SEARCH = closeReason4;
        CloseReason closeReason5 = new CloseReason("ELSE", 4, "else");
        ELSE = closeReason5;
        CloseReason closeReason6 = new CloseReason("VIDEO_CHANGED", 5, "video_changed");
        VIDEO_CHANGED = closeReason6;
        CloseReason[] closeReasonArr = {closeReason, closeReason2, closeReason3, closeReason4, closeReason5, closeReason6};
        $VALUES = closeReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(closeReasonArr);
    }

    public static CloseReason valueOf(String str) {
        return (CloseReason) Enum.valueOf(CloseReason.class, str);
    }

    public CloseReason(String str, int i, String str2) {
        this.desc = str2;
    }
}
