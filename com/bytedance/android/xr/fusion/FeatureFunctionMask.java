package com.bytedance.android.xr.fusion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class FeatureFunctionMask {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeatureFunctionMask[] $VALUES;
    public static final FeatureFunctionMask FORBID;
    public static final FeatureFunctionMask HIDE;
    public static final FeatureFunctionMask NotUsed;
    public final long value;

    public static EnumEntries<FeatureFunctionMask> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static FeatureFunctionMask[] values() {
        return (FeatureFunctionMask[]) $VALUES.clone();
    }

    static {
        FeatureFunctionMask featureFunctionMask = new FeatureFunctionMask("NotUsed", 0, 0L);
        NotUsed = featureFunctionMask;
        FeatureFunctionMask featureFunctionMask2 = new FeatureFunctionMask("HIDE", 1, 1L);
        HIDE = featureFunctionMask2;
        FeatureFunctionMask featureFunctionMask3 = new FeatureFunctionMask("FORBID", 2, 2L);
        FORBID = featureFunctionMask3;
        FeatureFunctionMask[] featureFunctionMaskArr = {featureFunctionMask, featureFunctionMask2, featureFunctionMask3};
        $VALUES = featureFunctionMaskArr;
        $ENTRIES = EnumEntriesKt.enumEntries(featureFunctionMaskArr);
    }

    public static FeatureFunctionMask valueOf(String str) {
        return (FeatureFunctionMask) Enum.valueOf(FeatureFunctionMask.class, str);
    }

    public FeatureFunctionMask(String str, int i, long j) {
        this.value = j;
    }
}
