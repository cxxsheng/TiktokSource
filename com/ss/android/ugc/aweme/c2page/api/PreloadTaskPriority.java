package com.ss.android.ugc.aweme.c2page.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class PreloadTaskPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreloadTaskPriority[] $VALUES;
    public static final PreloadTaskPriority HANGOUT_WIDGET_LAUNCH_PRELOAD;
    public static final PreloadTaskPriority NITA;
    public static final PreloadTaskPriority PREFETCH_WHEN_CLICK;
    public static final PreloadTaskPriority PREFETCH_WHEN_LAUNCH_IDLE;
    public static final PreloadTaskPriority PRELOAD_API_SAVE_DISK;
    public static final PreloadTaskPriority PRELOAD_COVER;
    public static final PreloadTaskPriority PRE_CREATE_FRAGMENT;
    public static final PreloadTaskPriority PRE_CREATE_WHEN_LAUNCH_IDLE;
    public final int value;

    public static EnumEntries<PreloadTaskPriority> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PreloadTaskPriority[] values() {
        return (PreloadTaskPriority[]) $VALUES.clone();
    }

    static {
        PreloadTaskPriority preloadTaskPriority = new PreloadTaskPriority("PREFETCH_WHEN_CLICK", 0, 1);
        PREFETCH_WHEN_CLICK = preloadTaskPriority;
        PreloadTaskPriority preloadTaskPriority2 = new PreloadTaskPriority("PRELOAD_COVER", 1, 2);
        PRELOAD_COVER = preloadTaskPriority2;
        PreloadTaskPriority preloadTaskPriority3 = new PreloadTaskPriority("NITA", 2, 3);
        NITA = preloadTaskPriority3;
        PreloadTaskPriority preloadTaskPriority4 = new PreloadTaskPriority("PRE_CREATE_FRAGMENT", 3, 999999);
        PRE_CREATE_FRAGMENT = preloadTaskPriority4;
        PreloadTaskPriority preloadTaskPriority5 = new PreloadTaskPriority("PREFETCH_WHEN_LAUNCH_IDLE", 4, 31);
        PREFETCH_WHEN_LAUNCH_IDLE = preloadTaskPriority5;
        PreloadTaskPriority preloadTaskPriority6 = new PreloadTaskPriority("PRELOAD_API_SAVE_DISK", 5, 32);
        PRELOAD_API_SAVE_DISK = preloadTaskPriority6;
        PreloadTaskPriority preloadTaskPriority7 = new PreloadTaskPriority("PRE_CREATE_WHEN_LAUNCH_IDLE", 6, 33);
        PRE_CREATE_WHEN_LAUNCH_IDLE = preloadTaskPriority7;
        PreloadTaskPriority preloadTaskPriority8 = new PreloadTaskPriority("HANGOUT_WIDGET_LAUNCH_PRELOAD", 7, 51);
        HANGOUT_WIDGET_LAUNCH_PRELOAD = preloadTaskPriority8;
        PreloadTaskPriority[] preloadTaskPriorityArr = {preloadTaskPriority, preloadTaskPriority2, preloadTaskPriority3, preloadTaskPriority4, preloadTaskPriority5, preloadTaskPriority6, preloadTaskPriority7, preloadTaskPriority8};
        $VALUES = preloadTaskPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preloadTaskPriorityArr);
    }

    public static PreloadTaskPriority valueOf(String str) {
        return (PreloadTaskPriority) Enum.valueOf(PreloadTaskPriority.class, str);
    }

    public PreloadTaskPriority(String str, int i, int i2) {
        this.value = i2;
    }
}
