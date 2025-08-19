package com.ss.android.ugc.aweme.shadow.producer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ITopShadowProcessorPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ITopShadowProcessorPriority[] $VALUES;
    public static final ITopShadowProcessorPriority DEFAULT;
    public static final ITopShadowProcessorPriority STATUS_BAR_AND_BRIGHT_OPTIMIZE;
    public static final ITopShadowProcessorPriority STATUS_BAR_OPTIMIZE;
    public final int value;

    public static EnumEntries<ITopShadowProcessorPriority> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ITopShadowProcessorPriority[] values() {
        return (ITopShadowProcessorPriority[]) $VALUES.clone();
    }

    static {
        ITopShadowProcessorPriority iTopShadowProcessorPriority = new ITopShadowProcessorPriority("DEFAULT", 0, 0);
        DEFAULT = iTopShadowProcessorPriority;
        ITopShadowProcessorPriority iTopShadowProcessorPriority2 = new ITopShadowProcessorPriority("STATUS_BAR_OPTIMIZE", 1, 1);
        STATUS_BAR_OPTIMIZE = iTopShadowProcessorPriority2;
        ITopShadowProcessorPriority iTopShadowProcessorPriority3 = new ITopShadowProcessorPriority("STATUS_BAR_AND_BRIGHT_OPTIMIZE", 2, 2);
        STATUS_BAR_AND_BRIGHT_OPTIMIZE = iTopShadowProcessorPriority3;
        ITopShadowProcessorPriority[] iTopShadowProcessorPriorityArr = {iTopShadowProcessorPriority, iTopShadowProcessorPriority2, iTopShadowProcessorPriority3};
        $VALUES = iTopShadowProcessorPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iTopShadowProcessorPriorityArr);
    }

    public static ITopShadowProcessorPriority valueOf(String str) {
        return (ITopShadowProcessorPriority) Enum.valueOf(ITopShadowProcessorPriority.class, str);
    }

    public ITopShadowProcessorPriority(String str, int i, int i2) {
        this.value = i2;
    }
}
