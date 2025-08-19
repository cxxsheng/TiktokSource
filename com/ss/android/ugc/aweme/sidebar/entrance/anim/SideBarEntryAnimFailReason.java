package com.ss.android.ugc.aweme.sidebar.entrance.anim;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class SideBarEntryAnimFailReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SideBarEntryAnimFailReason[] $VALUES;
    public static final SideBarEntryAnimFailReason ENTRANCE_IS_HIDE;
    public static final SideBarEntryAnimFailReason NOT_ALLOW_BUSINESS_SHOW;
    public static final SideBarEntryAnimFailReason NOT_IN_MAIN;
    public static final SideBarEntryAnimFailReason NO_BUSINESS_ID_IN_SIDEBAR;
    public static final SideBarEntryAnimFailReason NO_SIDE_BAR;
    public static final SideBarEntryAnimFailReason OTHER_ANIM_SHOWING;
    public static final SideBarEntryAnimFailReason OTHER_POP_VIEW_SHOWING;
    public static final SideBarEntryAnimFailReason PARAMS_ERROR;
    public static final SideBarEntryAnimFailReason UNKNOWN;
    public final int code;

    public static EnumEntries<SideBarEntryAnimFailReason> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static SideBarEntryAnimFailReason[] values() {
        return (SideBarEntryAnimFailReason[]) $VALUES.clone();
    }

    static {
        SideBarEntryAnimFailReason sideBarEntryAnimFailReason = new SideBarEntryAnimFailReason("UNKNOWN", 0, -1);
        UNKNOWN = sideBarEntryAnimFailReason;
        SideBarEntryAnimFailReason sideBarEntryAnimFailReason2 = new SideBarEntryAnimFailReason("NO_SIDE_BAR", 1, 1);
        NO_SIDE_BAR = sideBarEntryAnimFailReason2;
        SideBarEntryAnimFailReason sideBarEntryAnimFailReason3 = new SideBarEntryAnimFailReason("NO_BUSINESS_ID_IN_SIDEBAR", 2, 2);
        NO_BUSINESS_ID_IN_SIDEBAR = sideBarEntryAnimFailReason3;
        SideBarEntryAnimFailReason sideBarEntryAnimFailReason4 = new SideBarEntryAnimFailReason("NOT_ALLOW_BUSINESS_SHOW", 3, 3);
        NOT_ALLOW_BUSINESS_SHOW = sideBarEntryAnimFailReason4;
        SideBarEntryAnimFailReason sideBarEntryAnimFailReason5 = new SideBarEntryAnimFailReason("PARAMS_ERROR", 4, 4);
        PARAMS_ERROR = sideBarEntryAnimFailReason5;
        SideBarEntryAnimFailReason sideBarEntryAnimFailReason6 = new SideBarEntryAnimFailReason("NOT_IN_MAIN", 5, 5);
        NOT_IN_MAIN = sideBarEntryAnimFailReason6;
        SideBarEntryAnimFailReason sideBarEntryAnimFailReason7 = new SideBarEntryAnimFailReason("ENTRANCE_IS_HIDE", 6, 6);
        ENTRANCE_IS_HIDE = sideBarEntryAnimFailReason7;
        SideBarEntryAnimFailReason sideBarEntryAnimFailReason8 = new SideBarEntryAnimFailReason("OTHER_POP_VIEW_SHOWING", 7, 7);
        OTHER_POP_VIEW_SHOWING = sideBarEntryAnimFailReason8;
        SideBarEntryAnimFailReason sideBarEntryAnimFailReason9 = new SideBarEntryAnimFailReason("OTHER_ANIM_SHOWING", 8, 8);
        OTHER_ANIM_SHOWING = sideBarEntryAnimFailReason9;
        SideBarEntryAnimFailReason[] sideBarEntryAnimFailReasonArr = {sideBarEntryAnimFailReason, sideBarEntryAnimFailReason2, sideBarEntryAnimFailReason3, sideBarEntryAnimFailReason4, sideBarEntryAnimFailReason5, sideBarEntryAnimFailReason6, sideBarEntryAnimFailReason7, sideBarEntryAnimFailReason8, sideBarEntryAnimFailReason9};
        $VALUES = sideBarEntryAnimFailReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sideBarEntryAnimFailReasonArr);
    }

    public static SideBarEntryAnimFailReason valueOf(String str) {
        return (SideBarEntryAnimFailReason) Enum.valueOf(SideBarEntryAnimFailReason.class, str);
    }

    public SideBarEntryAnimFailReason(String str, int i, int i2) {
        this.code = i2;
    }
}
