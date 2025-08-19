package com.ss.android.ugc.aweme.ml.video.channel.mob.preload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PreloadTriggerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreloadTriggerType[] $VALUES;
    public static final PreloadTriggerType Fling;
    public static final PreloadTriggerType Idle;
    public static final PreloadTriggerType InnerDragg;
    public static final PreloadTriggerType InnerIdle;
    public static final PreloadTriggerType Resume;

    public static EnumEntries<PreloadTriggerType> getEntries() {
        return $ENTRIES;
    }

    public static PreloadTriggerType[] values() {
        return (PreloadTriggerType[]) $VALUES.clone();
    }

    static {
        PreloadTriggerType preloadTriggerType = new PreloadTriggerType("InnerIdle", 0);
        InnerIdle = preloadTriggerType;
        PreloadTriggerType preloadTriggerType2 = new PreloadTriggerType("InnerDragg", 1);
        InnerDragg = preloadTriggerType2;
        PreloadTriggerType preloadTriggerType3 = new PreloadTriggerType("Fling", 2);
        Fling = preloadTriggerType3;
        PreloadTriggerType preloadTriggerType4 = new PreloadTriggerType("Idle", 3);
        Idle = preloadTriggerType4;
        PreloadTriggerType preloadTriggerType5 = new PreloadTriggerType("Resume", 4);
        Resume = preloadTriggerType5;
        PreloadTriggerType[] preloadTriggerTypeArr = {preloadTriggerType, preloadTriggerType2, preloadTriggerType3, preloadTriggerType4, preloadTriggerType5};
        $VALUES = preloadTriggerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preloadTriggerTypeArr);
    }

    public static PreloadTriggerType valueOf(String str) {
        return (PreloadTriggerType) Enum.valueOf(PreloadTriggerType.class, str);
    }

    public PreloadTriggerType(String str, int i) {
    }
}
