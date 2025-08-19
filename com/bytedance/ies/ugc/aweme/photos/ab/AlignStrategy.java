package com.bytedance.ies.ugc.aweme.photos.ab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AlignStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlignStrategy[] $VALUES;
    public static final AlignStrategy CONTAINER_CENTER;
    public static final AlignStrategy DEFAULT;
    public static final AlignStrategy STATUS_BAR_BOTTOM;
    public static final AlignStrategy TAB_BOTTOM;
    public final int type;

    public static EnumEntries<AlignStrategy> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static AlignStrategy[] values() {
        return (AlignStrategy[]) $VALUES.clone();
    }

    static {
        AlignStrategy alignStrategy = new AlignStrategy("DEFAULT", 0, 0);
        DEFAULT = alignStrategy;
        AlignStrategy alignStrategy2 = new AlignStrategy("TAB_BOTTOM", 1, 1);
        TAB_BOTTOM = alignStrategy2;
        AlignStrategy alignStrategy3 = new AlignStrategy("STATUS_BAR_BOTTOM", 2, 2);
        STATUS_BAR_BOTTOM = alignStrategy3;
        AlignStrategy alignStrategy4 = new AlignStrategy("CONTAINER_CENTER", 3, 3);
        CONTAINER_CENTER = alignStrategy4;
        AlignStrategy[] alignStrategyArr = {alignStrategy, alignStrategy2, alignStrategy3, alignStrategy4};
        $VALUES = alignStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(alignStrategyArr);
    }

    public static AlignStrategy valueOf(String str) {
        return (AlignStrategy) Enum.valueOf(AlignStrategy.class, str);
    }

    public AlignStrategy(String str, int i, int i2) {
        this.type = i2;
    }
}
