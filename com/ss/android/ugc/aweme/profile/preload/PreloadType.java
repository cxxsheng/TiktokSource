package com.ss.android.ugc.aweme.profile.preload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class PreloadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreloadType[] $VALUES;
    public static final PreloadType COLLECT;
    public static final PreloadType FAV;
    public static final PreloadType POST;
    public static final PreloadType USER;

    public static EnumEntries<PreloadType> getEntries() {
        return $ENTRIES;
    }

    public static PreloadType[] values() {
        return (PreloadType[]) $VALUES.clone();
    }

    static {
        PreloadType preloadType = new PreloadType("USER", 0);
        USER = preloadType;
        PreloadType preloadType2 = new PreloadType("POST", 1);
        POST = preloadType2;
        PreloadType preloadType3 = new PreloadType("FAV", 2);
        FAV = preloadType3;
        PreloadType preloadType4 = new PreloadType("COLLECT", 3);
        COLLECT = preloadType4;
        PreloadType[] preloadTypeArr = {preloadType, preloadType2, preloadType3, preloadType4};
        $VALUES = preloadTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preloadTypeArr);
    }

    public static PreloadType valueOf(String str) {
        return (PreloadType) Enum.valueOf(PreloadType.class, str);
    }

    public PreloadType(String str, int i) {
    }
}
