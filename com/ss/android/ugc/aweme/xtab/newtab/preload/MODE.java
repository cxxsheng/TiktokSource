package com.ss.android.ugc.aweme.xtab.newtab.preload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class MODE {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MODE[] $VALUES;
    public static final MODE BOOT;
    public static final MODE SCENE;

    public static EnumEntries<MODE> getEntries() {
        return $ENTRIES;
    }

    public static MODE[] values() {
        return (MODE[]) $VALUES.clone();
    }

    static {
        MODE mode = new MODE("BOOT", 0);
        BOOT = mode;
        MODE mode2 = new MODE("SCENE", 1);
        SCENE = mode2;
        MODE[] modeArr = {mode, mode2};
        $VALUES = modeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(modeArr);
    }

    public static MODE valueOf(String str) {
        return (MODE) Enum.valueOf(MODE.class, str);
    }

    public MODE(String str, int i) {
    }
}
