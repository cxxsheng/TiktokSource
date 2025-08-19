package com.bytedance.creativex.mediaimport.view.internal;

import java.util.NoSuchElementException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class MultiSelectStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiSelectStrategy[] $VALUES;
    public static final MultiSelectStrategy ALL;
    public static final MultiSelectStrategy IMAGE;
    public static final MultiSelectStrategy NON;
    public static final MultiSelectStrategy VIDEO;
    public final int value;

    public static EnumEntries<MultiSelectStrategy> getEntries() {
        return $ENTRIES;
    }

    public static MultiSelectStrategy[] values() {
        return (MultiSelectStrategy[]) $VALUES.clone();
    }

    static {
        MultiSelectStrategy multiSelectStrategy = new MultiSelectStrategy("ALL", 0, 17);
        ALL = multiSelectStrategy;
        MultiSelectStrategy multiSelectStrategy2 = new MultiSelectStrategy("VIDEO", 1, 16);
        VIDEO = multiSelectStrategy2;
        MultiSelectStrategy multiSelectStrategy3 = new MultiSelectStrategy("IMAGE", 2, 1);
        IMAGE = multiSelectStrategy3;
        MultiSelectStrategy multiSelectStrategy4 = new MultiSelectStrategy("NON", 3, 0);
        NON = multiSelectStrategy4;
        MultiSelectStrategy[] multiSelectStrategyArr = {multiSelectStrategy, multiSelectStrategy2, multiSelectStrategy3, multiSelectStrategy4};
        $VALUES = multiSelectStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multiSelectStrategyArr);
    }

    public static MultiSelectStrategy valueOf(String str) {
        return (MultiSelectStrategy) Enum.valueOf(MultiSelectStrategy.class, str);
    }

    public final boolean contains(MultiSelectStrategy target) {
        Intrinsics.checkNotNullParameter(target, "target");
        MultiSelectStrategy multiSelectStrategy = NON;
        if (target == multiSelectStrategy || this == multiSelectStrategy) {
            return false;
        }
        if (this == target) {
            return true;
        }
        if (this != ALL) {
            return false;
        }
        if (target != VIDEO && target != IMAGE) {
            return false;
        }
        return true;
    }

    public final MultiSelectStrategy findChange(MultiSelectStrategy other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (this == other) {
            return NON;
        }
        int i = other.value ^ this.value;
        for (MultiSelectStrategy multiSelectStrategy : values()) {
            if (multiSelectStrategy.value == i) {
                return multiSelectStrategy;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public MultiSelectStrategy(String str, int i, int i2) {
        this.value = i2;
    }
}
