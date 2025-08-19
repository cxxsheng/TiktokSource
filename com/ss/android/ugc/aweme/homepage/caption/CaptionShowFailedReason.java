package com.ss.android.ugc.aweme.homepage.caption;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class CaptionShowFailedReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CaptionShowFailedReason[] $VALUES;
    public static final CaptionShowFailedReason COMPONENT_ID_UNREGISTERED;
    public static final CaptionShowFailedReason ENTRANCE_IS_HIDE;
    public static final CaptionShowFailedReason ENTRANCE_IS_SHOWING_OTHER;
    public static final CaptionShowFailedReason HIT_STRATEGY_CONTROL;
    public static final CaptionShowFailedReason NOT_IN_MAIN_FRAGMENT;
    public static final CaptionShowFailedReason NOT_IN_TAB;
    public static final CaptionShowFailedReason NO_BUSINESS_ID_IN_SIDEBAR;
    public static final CaptionShowFailedReason NO_SIDE_BAR;
    public static final CaptionShowFailedReason OTHER_CAPTION_SHOWING;
    public static final CaptionShowFailedReason OTHER_POP_VIEW_SHOWING;
    public static final CaptionShowFailedReason PARAMS_ERROR;
    public static final CaptionShowFailedReason SEARCH_CAPTION_SHOWING;
    public static final CaptionShowFailedReason UNKNOWN;
    public final int code;

    public static EnumEntries<CaptionShowFailedReason> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static CaptionShowFailedReason[] values() {
        return (CaptionShowFailedReason[]) $VALUES.clone();
    }

    static {
        CaptionShowFailedReason captionShowFailedReason = new CaptionShowFailedReason("UNKNOWN", 0, -1);
        UNKNOWN = captionShowFailedReason;
        CaptionShowFailedReason captionShowFailedReason2 = new CaptionShowFailedReason("COMPONENT_ID_UNREGISTERED", 1, 1);
        COMPONENT_ID_UNREGISTERED = captionShowFailedReason2;
        CaptionShowFailedReason captionShowFailedReason3 = new CaptionShowFailedReason("ENTRANCE_IS_HIDE", 2, 2);
        ENTRANCE_IS_HIDE = captionShowFailedReason3;
        CaptionShowFailedReason captionShowFailedReason4 = new CaptionShowFailedReason("SEARCH_CAPTION_SHOWING", 3, 3);
        SEARCH_CAPTION_SHOWING = captionShowFailedReason4;
        CaptionShowFailedReason captionShowFailedReason5 = new CaptionShowFailedReason("OTHER_POP_VIEW_SHOWING", 4, 4);
        OTHER_POP_VIEW_SHOWING = captionShowFailedReason5;
        CaptionShowFailedReason captionShowFailedReason6 = new CaptionShowFailedReason("OTHER_CAPTION_SHOWING", 5, 5);
        OTHER_CAPTION_SHOWING = captionShowFailedReason6;
        CaptionShowFailedReason captionShowFailedReason7 = new CaptionShowFailedReason("HIT_STRATEGY_CONTROL", 6, 6);
        HIT_STRATEGY_CONTROL = captionShowFailedReason7;
        CaptionShowFailedReason captionShowFailedReason8 = new CaptionShowFailedReason("NOT_IN_TAB", 7, 7);
        NOT_IN_TAB = captionShowFailedReason8;
        CaptionShowFailedReason captionShowFailedReason9 = new CaptionShowFailedReason("NOT_IN_MAIN_FRAGMENT", 8, 8);
        NOT_IN_MAIN_FRAGMENT = captionShowFailedReason9;
        CaptionShowFailedReason captionShowFailedReason10 = new CaptionShowFailedReason("PARAMS_ERROR", 9, 9);
        PARAMS_ERROR = captionShowFailedReason10;
        CaptionShowFailedReason captionShowFailedReason11 = new CaptionShowFailedReason("NO_SIDE_BAR", 10, 20);
        NO_SIDE_BAR = captionShowFailedReason11;
        CaptionShowFailedReason captionShowFailedReason12 = new CaptionShowFailedReason("NO_BUSINESS_ID_IN_SIDEBAR", 11, 21);
        NO_BUSINESS_ID_IN_SIDEBAR = captionShowFailedReason12;
        CaptionShowFailedReason captionShowFailedReason13 = new CaptionShowFailedReason("ENTRANCE_IS_SHOWING_OTHER", 12, 22);
        ENTRANCE_IS_SHOWING_OTHER = captionShowFailedReason13;
        CaptionShowFailedReason[] captionShowFailedReasonArr = {captionShowFailedReason, captionShowFailedReason2, captionShowFailedReason3, captionShowFailedReason4, captionShowFailedReason5, captionShowFailedReason6, captionShowFailedReason7, captionShowFailedReason8, captionShowFailedReason9, captionShowFailedReason10, captionShowFailedReason11, captionShowFailedReason12, captionShowFailedReason13};
        $VALUES = captionShowFailedReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(captionShowFailedReasonArr);
    }

    public static CaptionShowFailedReason valueOf(String str) {
        return (CaptionShowFailedReason) Enum.valueOf(CaptionShowFailedReason.class, str);
    }

    public CaptionShowFailedReason(String str, int i, int i2) {
        this.code = i2;
    }
}
