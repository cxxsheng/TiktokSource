package com.ss.android.ugc.aweme.im.feedguide.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class MobTriggerMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MobTriggerMode[] $VALUES;
    public static final MobTriggerMode DIGG;
    public static final MobTriggerMode ENTERPAGE;
    public static final MobTriggerMode NONE;
    public static final MobTriggerMode PERSIST;
    public static final MobTriggerMode PLAYCOMPLETE;
    public static final MobTriggerMode PLAYXS;
    public final String value;

    public static EnumEntries<MobTriggerMode> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static MobTriggerMode[] values() {
        return (MobTriggerMode[]) $VALUES.clone();
    }

    static {
        MobTriggerMode mobTriggerMode = new MobTriggerMode("NONE", 0, null);
        NONE = mobTriggerMode;
        MobTriggerMode mobTriggerMode2 = new MobTriggerMode("DIGG", 1, "like");
        DIGG = mobTriggerMode2;
        MobTriggerMode mobTriggerMode3 = new MobTriggerMode("PLAYCOMPLETE", 2, "play_finish");
        PLAYCOMPLETE = mobTriggerMode3;
        MobTriggerMode mobTriggerMode4 = new MobTriggerMode("PLAYXS", 3, "play_time");
        PLAYXS = mobTriggerMode4;
        MobTriggerMode mobTriggerMode5 = new MobTriggerMode("PERSIST", 4, "permanent");
        PERSIST = mobTriggerMode5;
        MobTriggerMode mobTriggerMode6 = new MobTriggerMode("ENTERPAGE", 5, "enter_page");
        ENTERPAGE = mobTriggerMode6;
        MobTriggerMode[] mobTriggerModeArr = {mobTriggerMode, mobTriggerMode2, mobTriggerMode3, mobTriggerMode4, mobTriggerMode5, mobTriggerMode6};
        $VALUES = mobTriggerModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mobTriggerModeArr);
    }

    public static MobTriggerMode valueOf(String str) {
        return (MobTriggerMode) Enum.valueOf(MobTriggerMode.class, str);
    }

    public MobTriggerMode(String str, int i, String str2) {
        this.value = str2;
    }
}
