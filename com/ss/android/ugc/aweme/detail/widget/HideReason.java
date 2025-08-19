package com.ss.android.ugc.aweme.detail.widget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class HideReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HideReason[] $VALUES;
    public static final HideReason AUTO_DISMISS;
    public static final HideReason AWEME_BLOCKED;
    public static final HideReason FEED_COVER_LOAD;
    public static final HideReason FEED_COVER_SHOW;
    public static final HideReason FIRST_FRAME;
    public final String desc;

    public static EnumEntries<HideReason> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static HideReason[] values() {
        return (HideReason[]) $VALUES.clone();
    }

    static {
        HideReason hideReason = new HideReason("FIRST_FRAME", 0, "first_frame");
        FIRST_FRAME = hideReason;
        HideReason hideReason2 = new HideReason("AUTO_DISMISS", 1, "auto_dismiss");
        AUTO_DISMISS = hideReason2;
        HideReason hideReason3 = new HideReason("FEED_COVER_LOAD", 2, "feed_cover_load");
        FEED_COVER_LOAD = hideReason3;
        HideReason hideReason4 = new HideReason("FEED_COVER_SHOW", 3, "feed_cover_show");
        FEED_COVER_SHOW = hideReason4;
        HideReason hideReason5 = new HideReason("AWEME_BLOCKED", 4, "aweme_blocked");
        AWEME_BLOCKED = hideReason5;
        HideReason[] hideReasonArr = {hideReason, hideReason2, hideReason3, hideReason4, hideReason5};
        $VALUES = hideReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hideReasonArr);
    }

    public static HideReason valueOf(String str) {
        return (HideReason) Enum.valueOf(HideReason.class, str);
    }

    public HideReason(String str, int i, String str2) {
        this.desc = str2;
    }
}
