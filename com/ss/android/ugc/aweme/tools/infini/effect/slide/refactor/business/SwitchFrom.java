package com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SwitchFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SwitchFrom[] $VALUES;
    public static final SwitchFrom CHOSEN;
    public static final SwitchFrom LIVE_PHOTO_CHANGE_TYPE;
    public static final SwitchFrom NONE;
    public static final SwitchFrom RESTORE_OR_FOLLOW;

    public static EnumEntries<SwitchFrom> getEntries() {
        return $ENTRIES;
    }

    public static SwitchFrom[] values() {
        return (SwitchFrom[]) $VALUES.clone();
    }

    static {
        SwitchFrom switchFrom = new SwitchFrom("NONE", 0);
        NONE = switchFrom;
        SwitchFrom switchFrom2 = new SwitchFrom("LIVE_PHOTO_CHANGE_TYPE", 1);
        LIVE_PHOTO_CHANGE_TYPE = switchFrom2;
        SwitchFrom switchFrom3 = new SwitchFrom("CHOSEN", 2);
        CHOSEN = switchFrom3;
        SwitchFrom switchFrom4 = new SwitchFrom("RESTORE_OR_FOLLOW", 3);
        RESTORE_OR_FOLLOW = switchFrom4;
        SwitchFrom[] switchFromArr = {switchFrom, switchFrom2, switchFrom3, switchFrom4};
        $VALUES = switchFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(switchFromArr);
    }

    public static SwitchFrom valueOf(String str) {
        return (SwitchFrom) Enum.valueOf(SwitchFrom.class, str);
    }

    public SwitchFrom(String str, int i) {
    }
}
