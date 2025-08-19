package com.ss.android.ugc.aweme.enterprise.rifle;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes26.dex */
public final class EnterpriseRifleStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EnterpriseRifleStage[] $VALUES;
    public static final EnterpriseRifleStage Empty;
    public static final EnterpriseRifleStage PreRender;
    public static final EnterpriseRifleStage Show;

    public static EnumEntries<EnterpriseRifleStage> getEntries() {
        return $ENTRIES;
    }

    public static EnterpriseRifleStage[] values() {
        return (EnterpriseRifleStage[]) $VALUES.clone();
    }

    static {
        EnterpriseRifleStage enterpriseRifleStage = new EnterpriseRifleStage("Empty", 0);
        Empty = enterpriseRifleStage;
        EnterpriseRifleStage enterpriseRifleStage2 = new EnterpriseRifleStage("PreRender", 1);
        PreRender = enterpriseRifleStage2;
        EnterpriseRifleStage enterpriseRifleStage3 = new EnterpriseRifleStage("Show", 2);
        Show = enterpriseRifleStage3;
        EnterpriseRifleStage[] enterpriseRifleStageArr = {enterpriseRifleStage, enterpriseRifleStage2, enterpriseRifleStage3};
        $VALUES = enterpriseRifleStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(enterpriseRifleStageArr);
    }

    public static EnterpriseRifleStage valueOf(String str) {
        return (EnterpriseRifleStage) Enum.valueOf(EnterpriseRifleStage.class, str);
    }

    public EnterpriseRifleStage(String str, int i) {
    }
}
