package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class TabLandNotShowReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabLandNotShowReason[] $VALUES;
    public static final TabLandNotShowReason BeyondFrequency;
    public static final TabLandNotShowReason CanNotTrigger;
    public static final TabLandNotShowReason ECCardShowing;
    public static final TabLandNotShowReason InExitDuration;
    public static final TabLandNotShowReason IsNotMeetCondition;
    public static final TabLandNotShowReason NoSettings;
    public static final TabLandNotShowReason None;
    public static final TabLandNotShowReason NotFindDirection;
    public static final TabLandNotShowReason NotHitAb;
    public static final TabLandNotShowReason NotLogin;
    public static final TabLandNotShowReason NotSupport;
    public static final TabLandNotShowReason PersonalRecommendOff;
    public static final TabLandNotShowReason PinTopTabAlreadyShown;
    public static final TabLandNotShowReason VideoNotShow;
    public final String value;

    public static EnumEntries<TabLandNotShowReason> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static TabLandNotShowReason[] values() {
        return (TabLandNotShowReason[]) $VALUES.clone();
    }

    static {
        TabLandNotShowReason tabLandNotShowReason = new TabLandNotShowReason("None", 0, "none");
        None = tabLandNotShowReason;
        TabLandNotShowReason tabLandNotShowReason2 = new TabLandNotShowReason("NotHitAb", 1, "not hit ab");
        NotHitAb = tabLandNotShowReason2;
        TabLandNotShowReason tabLandNotShowReason3 = new TabLandNotShowReason("BeyondFrequency", 2, "frequency control");
        BeyondFrequency = tabLandNotShowReason3;
        TabLandNotShowReason tabLandNotShowReason4 = new TabLandNotShowReason("NotLogin", 3, "not login");
        NotLogin = tabLandNotShowReason4;
        TabLandNotShowReason tabLandNotShowReason5 = new TabLandNotShowReason("PersonalRecommendOff", 4, "personal_recommend_off");
        PersonalRecommendOff = tabLandNotShowReason5;
        TabLandNotShowReason tabLandNotShowReason6 = new TabLandNotShowReason("VideoNotShow", 5, "view is not appear");
        VideoNotShow = tabLandNotShowReason6;
        TabLandNotShowReason tabLandNotShowReason7 = new TabLandNotShowReason("ECCardShowing", 6, "mask view conflict");
        ECCardShowing = tabLandNotShowReason7;
        TabLandNotShowReason tabLandNotShowReason8 = new TabLandNotShowReason("NotSupport", 7, "unsupport tab id");
        NotSupport = tabLandNotShowReason8;
        TabLandNotShowReason tabLandNotShowReason9 = new TabLandNotShowReason("NoSettings", 8, "strategy can not be found");
        NoSettings = tabLandNotShowReason9;
        TabLandNotShowReason tabLandNotShowReason10 = new TabLandNotShowReason("NotFindDirection", 9, "tab can not landing");
        NotFindDirection = tabLandNotShowReason10;
        TabLandNotShowReason tabLandNotShowReason11 = new TabLandNotShowReason("CanNotTrigger", 10, "can not trigger");
        CanNotTrigger = tabLandNotShowReason11;
        TabLandNotShowReason tabLandNotShowReason12 = new TabLandNotShowReason("IsNotMeetCondition", 11, "trigger limit");
        IsNotMeetCondition = tabLandNotShowReason12;
        TabLandNotShowReason tabLandNotShowReason13 = new TabLandNotShowReason("PinTopTabAlreadyShown", 12, "pin top tab snack bar already shown");
        PinTopTabAlreadyShown = tabLandNotShowReason13;
        TabLandNotShowReason tabLandNotShowReason14 = new TabLandNotShowReason("InExitDuration", 13, "in exit duration");
        InExitDuration = tabLandNotShowReason14;
        TabLandNotShowReason[] tabLandNotShowReasonArr = {tabLandNotShowReason, tabLandNotShowReason2, tabLandNotShowReason3, tabLandNotShowReason4, tabLandNotShowReason5, tabLandNotShowReason6, tabLandNotShowReason7, tabLandNotShowReason8, tabLandNotShowReason9, tabLandNotShowReason10, tabLandNotShowReason11, tabLandNotShowReason12, tabLandNotShowReason13, tabLandNotShowReason14};
        $VALUES = tabLandNotShowReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabLandNotShowReasonArr);
    }

    public static TabLandNotShowReason valueOf(String str) {
        return (TabLandNotShowReason) Enum.valueOf(TabLandNotShowReason.class, str);
    }

    public TabLandNotShowReason(String str, int i, String str2) {
        this.value = str2;
    }
}
