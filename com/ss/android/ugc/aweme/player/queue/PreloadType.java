package com.ss.android.ugc.aweme.player.queue;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class PreloadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreloadType[] $VALUES;
    public static final PreloadType FRAGMENT_PRELOADED;
    public static final PreloadType FULL_PRELOADED;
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
        PreloadType preloadType = new PreloadType("FRAGMENT_PRELOADED", 0, 0);
        FRAGMENT_PRELOADED = preloadType;
        PreloadType preloadType2 = new PreloadType("FULL_PRELOADED", 1, 1);
        FULL_PRELOADED = preloadType2;
        PreloadType[] preloadTypeArr = {preloadType, preloadType2};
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
