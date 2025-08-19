package com.bytedance.kmp.basic_ability;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class KmpLaunchStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KmpLaunchStage[] $VALUES;
    public static final KmpLaunchStage BOOT_FINISH;
    public static final KmpLaunchStage IMMEDIATE;

    public static EnumEntries<KmpLaunchStage> getEntries() {
        return $ENTRIES;
    }

    public static KmpLaunchStage[] values() {
        return (KmpLaunchStage[]) $VALUES.clone();
    }

    static {
        KmpLaunchStage kmpLaunchStage = new KmpLaunchStage("IMMEDIATE", 0);
        IMMEDIATE = kmpLaunchStage;
        KmpLaunchStage kmpLaunchStage2 = new KmpLaunchStage("BOOT_FINISH", 1);
        BOOT_FINISH = kmpLaunchStage2;
        KmpLaunchStage[] kmpLaunchStageArr = {kmpLaunchStage, kmpLaunchStage2};
        $VALUES = kmpLaunchStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(kmpLaunchStageArr);
    }

    public static KmpLaunchStage valueOf(String str) {
        return (KmpLaunchStage) Enum.valueOf(KmpLaunchStage.class, str);
    }

    public KmpLaunchStage(String str, int i) {
    }
}
