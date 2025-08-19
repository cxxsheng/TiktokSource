package com.ss.android.ugc.aweme.shadow.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class HpVideoTopShadowStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HpVideoTopShadowStrategy[] $VALUES;
    public static final HpVideoTopShadowStrategy DEFAULT;
    public static final HpVideoTopShadowStrategy STATUS_BAR_AND_BRIGHT_OPTIMIZE;
    public static final HpVideoTopShadowStrategy STATUS_BAR_OPTIMIZE;
    public final int value;

    public static EnumEntries<HpVideoTopShadowStrategy> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static HpVideoTopShadowStrategy[] values() {
        return (HpVideoTopShadowStrategy[]) $VALUES.clone();
    }

    static {
        HpVideoTopShadowStrategy hpVideoTopShadowStrategy = new HpVideoTopShadowStrategy("DEFAULT", 0, 0);
        DEFAULT = hpVideoTopShadowStrategy;
        HpVideoTopShadowStrategy hpVideoTopShadowStrategy2 = new HpVideoTopShadowStrategy("STATUS_BAR_OPTIMIZE", 1, 1);
        STATUS_BAR_OPTIMIZE = hpVideoTopShadowStrategy2;
        HpVideoTopShadowStrategy hpVideoTopShadowStrategy3 = new HpVideoTopShadowStrategy("STATUS_BAR_AND_BRIGHT_OPTIMIZE", 2, 2);
        STATUS_BAR_AND_BRIGHT_OPTIMIZE = hpVideoTopShadowStrategy3;
        HpVideoTopShadowStrategy[] hpVideoTopShadowStrategyArr = {hpVideoTopShadowStrategy, hpVideoTopShadowStrategy2, hpVideoTopShadowStrategy3};
        $VALUES = hpVideoTopShadowStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hpVideoTopShadowStrategyArr);
    }

    public static HpVideoTopShadowStrategy valueOf(String str) {
        return (HpVideoTopShadowStrategy) Enum.valueOf(HpVideoTopShadowStrategy.class, str);
    }

    public HpVideoTopShadowStrategy(String str, int i, int i2) {
        this.value = i2;
    }
}
