package com.bytedance.android.shopping.api.video;

import X.C594440NDb;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class SelectBitrateResolutionStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SelectBitrateResolutionStrategy[] $VALUES;
    public static final C594440NDb Companion;
    public static final SelectBitrateResolutionStrategy DEFAULT;
    public static final SelectBitrateResolutionStrategy HIGHEST;
    public static final SelectBitrateResolutionStrategy LESS_RESOLUTION;
    public static final SelectBitrateResolutionStrategy LOWEST;
    public static final SelectBitrateResolutionStrategy MORE_RESOLUTION;
    public static final SelectBitrateResolutionStrategy VIEW_SIZE_ADAPTION;
    public static final Map<Integer, SelectBitrateResolutionStrategy> map;
    public int resolution;
    public final int viewHeight;
    public final int viewWidth;

    public SelectBitrateResolutionStrategy() {
        throw null;
    }

    public static EnumEntries<SelectBitrateResolutionStrategy> getEntries() {
        return $ENTRIES;
    }

    public final int getResolution() {
        return this.resolution;
    }

    public final int getViewHeight() {
        return this.viewHeight;
    }

    public final int getViewWidth() {
        return this.viewWidth;
    }

    public static SelectBitrateResolutionStrategy[] values() {
        return (SelectBitrateResolutionStrategy[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0NDb] */
    static {
        SelectBitrateResolutionStrategy selectBitrateResolutionStrategy = new SelectBitrateResolutionStrategy("DEFAULT", 0, 0, 0, 0, 7, null);
        DEFAULT = selectBitrateResolutionStrategy;
        SelectBitrateResolutionStrategy selectBitrateResolutionStrategy2 = new SelectBitrateResolutionStrategy("VIEW_SIZE_ADAPTION", 1, 0, 0, 0, 7, null);
        VIEW_SIZE_ADAPTION = selectBitrateResolutionStrategy2;
        SelectBitrateResolutionStrategy selectBitrateResolutionStrategy3 = new SelectBitrateResolutionStrategy("LOWEST", 2, 0, 0, 0, 7, null);
        LOWEST = selectBitrateResolutionStrategy3;
        SelectBitrateResolutionStrategy selectBitrateResolutionStrategy4 = new SelectBitrateResolutionStrategy("HIGHEST", 3, 0, 0, 0, 7, null);
        HIGHEST = selectBitrateResolutionStrategy4;
        SelectBitrateResolutionStrategy selectBitrateResolutionStrategy5 = new SelectBitrateResolutionStrategy("LESS_RESOLUTION", 4, 0, 0, 0, 7, null);
        LESS_RESOLUTION = selectBitrateResolutionStrategy5;
        SelectBitrateResolutionStrategy selectBitrateResolutionStrategy6 = new SelectBitrateResolutionStrategy("MORE_RESOLUTION", 5, 0, 0, 0, 7, null);
        MORE_RESOLUTION = selectBitrateResolutionStrategy6;
        SelectBitrateResolutionStrategy[] selectBitrateResolutionStrategyArr = {selectBitrateResolutionStrategy, selectBitrateResolutionStrategy2, selectBitrateResolutionStrategy3, selectBitrateResolutionStrategy4, selectBitrateResolutionStrategy5, selectBitrateResolutionStrategy6};
        $VALUES = selectBitrateResolutionStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(selectBitrateResolutionStrategyArr);
        Companion = new Object() { // from class: X.0NDb
        };
        SelectBitrateResolutionStrategy[] selectBitrateResolutionStrategyArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(selectBitrateResolutionStrategyArrValues.length), 16));
        for (SelectBitrateResolutionStrategy selectBitrateResolutionStrategy7 : selectBitrateResolutionStrategyArrValues) {
            linkedHashMap.put(Integer.valueOf(selectBitrateResolutionStrategy7.ordinal()), selectBitrateResolutionStrategy7);
        }
        map = linkedHashMap;
    }

    public final void setResolution(int i) {
        this.resolution = i;
    }

    public static SelectBitrateResolutionStrategy valueOf(String str) {
        return (SelectBitrateResolutionStrategy) Enum.valueOf(SelectBitrateResolutionStrategy.class, str);
    }

    public SelectBitrateResolutionStrategy(String str, int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        i2 = (i5 & 1) != 0 ? 0 : i2;
        i3 = (i5 & 2) != 0 ? 0 : i3;
        i4 = (i5 & 4) != 0 ? 0 : i4;
        this.resolution = i2;
        this.viewHeight = i3;
        this.viewWidth = i4;
    }
}
