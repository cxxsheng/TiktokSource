package com.ss.android.ugc.aweme.experiment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PreloadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreloadType[] $VALUES;
    public static final PreloadType DEFAULT;
    public static final PreloadType DIRECT_LOAD_BITMAP;
    public static final PreloadType PRELOAD_BITMAP;
    public static final PreloadType PRELOAD_DISK;
    public final int value;

    public static EnumEntries<PreloadType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PreloadType[] values() {
        return (PreloadType[]) $VALUES.clone();
    }

    static {
        PreloadType preloadType = new PreloadType("DEFAULT", 0, 0);
        DEFAULT = preloadType;
        PreloadType preloadType2 = new PreloadType("PRELOAD_DISK", 1, 1);
        PRELOAD_DISK = preloadType2;
        PreloadType preloadType3 = new PreloadType("PRELOAD_BITMAP", 2, 2);
        PRELOAD_BITMAP = preloadType3;
        PreloadType preloadType4 = new PreloadType("DIRECT_LOAD_BITMAP", 3, 3);
        DIRECT_LOAD_BITMAP = preloadType4;
        PreloadType[] preloadTypeArr = {preloadType, preloadType2, preloadType3, preloadType4};
        $VALUES = preloadTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preloadTypeArr);
    }

    public static PreloadType valueOf(String str) {
        return (PreloadType) Enum.valueOf(PreloadType.class, str);
    }

    public PreloadType(String str, int i, int i2) {
        this.value = i2;
    }
}
