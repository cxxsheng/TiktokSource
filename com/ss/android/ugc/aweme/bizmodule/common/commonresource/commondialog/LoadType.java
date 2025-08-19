package com.ss.android.ugc.aweme.bizmodule.common.commonresource.commondialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class LoadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadType[] $VALUES;
    public static final LoadType FE;
    public static final LoadType NATIVE;
    public final int value;

    public static EnumEntries<LoadType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LoadType[] values() {
        return (LoadType[]) $VALUES.clone();
    }

    static {
        LoadType loadType = new LoadType("NATIVE", 0, 1);
        NATIVE = loadType;
        LoadType loadType2 = new LoadType("FE", 1, 2);
        FE = loadType2;
        LoadType[] loadTypeArr = {loadType, loadType2};
        $VALUES = loadTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadTypeArr);
    }

    public static LoadType valueOf(String str) {
        return (LoadType) Enum.valueOf(LoadType.class, str);
    }

    public LoadType(String str, int i, int i2) {
        this.value = i2;
    }
}
