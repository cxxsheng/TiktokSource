package com.bytedance.android.shopping.buynow.components;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class SkeletonMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SkeletonMode[] $VALUES;
    public static final SkeletonMode CONTINUE_PAY;
    public static final SkeletonMode NORMAL;
    public static final SkeletonMode ONLY_PAY;
    public static final SkeletonMode ULTIMATE;

    public static EnumEntries<SkeletonMode> getEntries() {
        return $ENTRIES;
    }

    public static SkeletonMode[] values() {
        return (SkeletonMode[]) $VALUES.clone();
    }

    static {
        SkeletonMode skeletonMode = new SkeletonMode("NORMAL", 0);
        NORMAL = skeletonMode;
        SkeletonMode skeletonMode2 = new SkeletonMode("ULTIMATE", 1);
        ULTIMATE = skeletonMode2;
        SkeletonMode skeletonMode3 = new SkeletonMode("ONLY_PAY", 2);
        ONLY_PAY = skeletonMode3;
        SkeletonMode skeletonMode4 = new SkeletonMode("CONTINUE_PAY", 3);
        CONTINUE_PAY = skeletonMode4;
        SkeletonMode[] skeletonModeArr = {skeletonMode, skeletonMode2, skeletonMode3, skeletonMode4};
        $VALUES = skeletonModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(skeletonModeArr);
    }

    public static SkeletonMode valueOf(String str) {
        return (SkeletonMode) Enum.valueOf(SkeletonMode.class, str);
    }

    public SkeletonMode(String str, int i) {
    }
}
