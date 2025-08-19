package com.ss.android.ugc.aweme.poi.dcard;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class DCardLayerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DCardLayerType[] $VALUES;
    public static final DCardLayerType INVALID_LAYER;
    public static final DCardLayerType LYNX_LAYER;
    public final int type;

    public static EnumEntries<DCardLayerType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static DCardLayerType[] values() {
        return (DCardLayerType[]) $VALUES.clone();
    }

    static {
        DCardLayerType dCardLayerType = new DCardLayerType("INVALID_LAYER", 0, 0);
        INVALID_LAYER = dCardLayerType;
        DCardLayerType dCardLayerType2 = new DCardLayerType("LYNX_LAYER", 1, 1);
        LYNX_LAYER = dCardLayerType2;
        DCardLayerType[] dCardLayerTypeArr = {dCardLayerType, dCardLayerType2};
        $VALUES = dCardLayerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dCardLayerTypeArr);
    }

    public static DCardLayerType valueOf(String str) {
        return (DCardLayerType) Enum.valueOf(DCardLayerType.class, str);
    }

    public DCardLayerType(String str, int i, int i2) {
        this.type = i2;
    }
}
