package com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class PreloadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreloadType[] $VALUES;
    public static final PreloadType COVER_AND_VIDEO;
    public static final PreloadType NONE;
    public static final PreloadType ONLY_COVER;

    public static EnumEntries<PreloadType> getEntries() {
        return $ENTRIES;
    }

    public static PreloadType[] values() {
        return (PreloadType[]) $VALUES.clone();
    }

    static {
        PreloadType preloadType = new PreloadType("COVER_AND_VIDEO", 0);
        COVER_AND_VIDEO = preloadType;
        PreloadType preloadType2 = new PreloadType("ONLY_COVER", 1);
        ONLY_COVER = preloadType2;
        PreloadType preloadType3 = new PreloadType("NONE", 2);
        NONE = preloadType3;
        PreloadType[] preloadTypeArr = {preloadType, preloadType2, preloadType3};
        $VALUES = preloadTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preloadTypeArr);
    }

    public static PreloadType valueOf(String str) {
        return (PreloadType) Enum.valueOf(PreloadType.class, str);
    }

    public PreloadType(String str, int i) {
    }
}
