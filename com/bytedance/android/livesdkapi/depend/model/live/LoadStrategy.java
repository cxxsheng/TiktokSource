package com.bytedance.android.livesdkapi.depend.model.live;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class LoadStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadStrategy[] $VALUES;
    public static final LoadStrategy LoadStrategyUnknown;
    public static final LoadStrategy Request;
    public static final LoadStrategy RequestWithRoomData;
    public static final LoadStrategy RoomData;
    public final int value;

    public static EnumEntries<LoadStrategy> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LoadStrategy[] values() {
        return (LoadStrategy[]) $VALUES.clone();
    }

    static {
        LoadStrategy loadStrategy = new LoadStrategy("LoadStrategyUnknown", 0, 0);
        LoadStrategyUnknown = loadStrategy;
        LoadStrategy loadStrategy2 = new LoadStrategy("Request", 1, 1);
        Request = loadStrategy2;
        LoadStrategy loadStrategy3 = new LoadStrategy("RoomData", 2, 2);
        RoomData = loadStrategy3;
        LoadStrategy loadStrategy4 = new LoadStrategy("RequestWithRoomData", 3, 3);
        RequestWithRoomData = loadStrategy4;
        LoadStrategy[] loadStrategyArr = {loadStrategy, loadStrategy2, loadStrategy3, loadStrategy4};
        $VALUES = loadStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadStrategyArr);
    }

    public static LoadStrategy valueOf(String str) {
        return (LoadStrategy) Enum.valueOf(LoadStrategy.class, str);
    }

    public LoadStrategy(String str, int i, int i2) {
        this.value = i2;
    }
}
