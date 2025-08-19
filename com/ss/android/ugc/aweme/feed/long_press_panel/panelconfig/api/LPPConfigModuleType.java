package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class LPPConfigModuleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LPPConfigModuleType[] $VALUES;
    public static final LPPConfigModuleType DEBUG;
    public static final LPPConfigModuleType NAV_BAR;
    public static final LPPConfigModuleType NAV_BAR_MINI;
    public static final LPPConfigModuleType NORMAL;
    public static final LPPConfigModuleType TIP;
    public final String value;

    public static EnumEntries<LPPConfigModuleType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static LPPConfigModuleType[] values() {
        return (LPPConfigModuleType[]) $VALUES.clone();
    }

    static {
        LPPConfigModuleType lPPConfigModuleType = new LPPConfigModuleType("TIP", 0, "tip");
        TIP = lPPConfigModuleType;
        LPPConfigModuleType lPPConfigModuleType2 = new LPPConfigModuleType("NORMAL", 1, LiveAudienceAvatarConfig.DEFAULT);
        NORMAL = lPPConfigModuleType2;
        LPPConfigModuleType lPPConfigModuleType3 = new LPPConfigModuleType("NAV_BAR", 2, "navigation_bar");
        NAV_BAR = lPPConfigModuleType3;
        LPPConfigModuleType lPPConfigModuleType4 = new LPPConfigModuleType("NAV_BAR_MINI", 3, "navigation_bar_mini");
        NAV_BAR_MINI = lPPConfigModuleType4;
        LPPConfigModuleType lPPConfigModuleType5 = new LPPConfigModuleType("DEBUG", 4, "debug");
        DEBUG = lPPConfigModuleType5;
        LPPConfigModuleType[] lPPConfigModuleTypeArr = {lPPConfigModuleType, lPPConfigModuleType2, lPPConfigModuleType3, lPPConfigModuleType4, lPPConfigModuleType5};
        $VALUES = lPPConfigModuleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lPPConfigModuleTypeArr);
    }

    public static LPPConfigModuleType valueOf(String str) {
        return (LPPConfigModuleType) Enum.valueOf(LPPConfigModuleType.class, str);
    }

    public LPPConfigModuleType(String str, int i, String str2) {
        this.value = str2;
    }
}
