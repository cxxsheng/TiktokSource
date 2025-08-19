package com.ss.android.ugc.aweme.services.composer.feature.camera.features;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class Ratio {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Ratio[] $VALUES;
    public static final Ratio RATIO_1_TO_1 = new Ratio("RATIO_1_TO_1", 0, 0);
    public static final Ratio RATIO_3_TO_4 = new Ratio("RATIO_3_TO_4", 1, 1);
    public static final Ratio RATIO_9_TO_16 = new Ratio("RATIO_9_TO_16", 2, 2);
    public final int key;

    public static final /* synthetic */ Ratio[] $values() {
        return new Ratio[]{RATIO_1_TO_1, RATIO_3_TO_4, RATIO_9_TO_16};
    }

    public static EnumEntries<Ratio> getEntries() {
        return $ENTRIES;
    }

    public final int getKey() {
        return this.key;
    }

    public static Ratio[] values() {
        return (Ratio[]) $VALUES.clone();
    }

    static {
        Ratio[] ratioArr$values = $values();
        $VALUES = ratioArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(ratioArr$values);
    }

    public static Ratio valueOf(String str) {
        return (Ratio) Enum.valueOf(Ratio.class, str);
    }

    public Ratio(String str, int i, int i2) {
        this.key = i2;
    }
}
