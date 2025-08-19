package com.bytedane.aweme.map.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class MapViewType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MapViewType[] $VALUES;
    public static final MapViewType MapView = new MapViewType("MapView", 0);
    public static final MapViewType TextureMapView = new MapViewType("TextureMapView", 1);

    public static final /* synthetic */ MapViewType[] $values() {
        return new MapViewType[]{MapView, TextureMapView};
    }

    public static EnumEntries<MapViewType> getEntries() {
        return $ENTRIES;
    }

    public static MapViewType[] values() {
        return (MapViewType[]) $VALUES.clone();
    }

    static {
        MapViewType[] mapViewTypeArr$values = $values();
        $VALUES = mapViewTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(mapViewTypeArr$values);
    }

    public static MapViewType valueOf(String str) {
        return (MapViewType) Enum.valueOf(MapViewType.class, str);
    }

    public MapViewType(String str, int i) {
    }
}
