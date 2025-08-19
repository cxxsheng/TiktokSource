package com.bytedance.gamecp.cloudgame_impl.providerv2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class MapPollingErrorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MapPollingErrorType[] $VALUES;
    public static final MapPollingErrorType API_ERROR;
    public static final MapPollingErrorType POLLING_LIMIT;
    public final int errorCode;

    public static EnumEntries<MapPollingErrorType> getEntries() {
        return $ENTRIES;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public static MapPollingErrorType[] values() {
        return (MapPollingErrorType[]) $VALUES.clone();
    }

    static {
        MapPollingErrorType mapPollingErrorType = new MapPollingErrorType("POLLING_LIMIT", 0, 1);
        POLLING_LIMIT = mapPollingErrorType;
        MapPollingErrorType mapPollingErrorType2 = new MapPollingErrorType("API_ERROR", 1, 2);
        API_ERROR = mapPollingErrorType2;
        MapPollingErrorType[] mapPollingErrorTypeArr = {mapPollingErrorType, mapPollingErrorType2};
        $VALUES = mapPollingErrorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mapPollingErrorTypeArr);
    }

    public static MapPollingErrorType valueOf(String str) {
        return (MapPollingErrorType) Enum.valueOf(MapPollingErrorType.class, str);
    }

    public MapPollingErrorType(String str, int i, int i2) {
        this.errorCode = i2;
    }
}
