package com.ss.android.ugc.aweme.adaptation.singlecreation.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes46.dex */
public final class SCLaunchMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SCLaunchMode[] $VALUES;
    public static final SCLaunchMode SINGLE_TASK;
    public static final SCLaunchMode SINGLE_TOP;
    public static final SCLaunchMode STANDARD;

    public static EnumEntries<SCLaunchMode> getEntries() {
        return $ENTRIES;
    }

    public static SCLaunchMode[] values() {
        return (SCLaunchMode[]) $VALUES.clone();
    }

    static {
        SCLaunchMode sCLaunchMode = new SCLaunchMode("STANDARD", 0);
        STANDARD = sCLaunchMode;
        SCLaunchMode sCLaunchMode2 = new SCLaunchMode("SINGLE_TASK", 1);
        SINGLE_TASK = sCLaunchMode2;
        SCLaunchMode sCLaunchMode3 = new SCLaunchMode("SINGLE_TOP", 2);
        SINGLE_TOP = sCLaunchMode3;
        SCLaunchMode[] sCLaunchModeArr = {sCLaunchMode, sCLaunchMode2, sCLaunchMode3};
        $VALUES = sCLaunchModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sCLaunchModeArr);
    }

    public static SCLaunchMode valueOf(String str) {
        return (SCLaunchMode) Enum.valueOf(SCLaunchMode.class, str);
    }

    public SCLaunchMode(String str, int i) {
    }
}
