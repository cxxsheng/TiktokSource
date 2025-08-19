package com.ss.android.ugc.aweme.openplatform.entity;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes47.dex */
public final class RiskLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RiskLevel[] $VALUES;
    public static final RiskLevel HIGH;
    public static final RiskLevel LOW;
    public static final RiskLevel MEDIUM;
    public static final RiskLevel NONE;
    public final String level;

    public static EnumEntries<RiskLevel> getEntries() {
        return $ENTRIES;
    }

    public final String getLevel() {
        return this.level;
    }

    public static RiskLevel[] values() {
        return (RiskLevel[]) $VALUES.clone();
    }

    static {
        RiskLevel riskLevel = new RiskLevel("NONE", 0, "0");
        NONE = riskLevel;
        RiskLevel riskLevel2 = new RiskLevel("LOW", 1, ProfileManager.VERSION);
        LOW = riskLevel2;
        RiskLevel riskLevel3 = new RiskLevel("MEDIUM", 2, "1.5");
        MEDIUM = riskLevel3;
        RiskLevel riskLevel4 = new RiskLevel("HIGH", 3, "2");
        HIGH = riskLevel4;
        RiskLevel[] riskLevelArr = {riskLevel, riskLevel2, riskLevel3, riskLevel4};
        $VALUES = riskLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(riskLevelArr);
    }

    public static RiskLevel valueOf(String str) {
        return (RiskLevel) Enum.valueOf(RiskLevel.class, str);
    }

    public RiskLevel(String str, int i, String str2) {
        this.level = str2;
    }
}
