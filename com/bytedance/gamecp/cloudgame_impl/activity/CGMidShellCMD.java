package com.bytedance.gamecp.cloudgame_impl.activity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class CGMidShellCMD {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CGMidShellCMD[] $VALUES;
    public static final CGMidShellCMD CMD_ASK_END_QUEUE;
    public static final CGMidShellCMD CMD_TX_LOGIN;

    public static EnumEntries<CGMidShellCMD> getEntries() {
        return $ENTRIES;
    }

    public static CGMidShellCMD[] values() {
        return (CGMidShellCMD[]) $VALUES.clone();
    }

    static {
        CGMidShellCMD cGMidShellCMD = new CGMidShellCMD("CMD_TX_LOGIN", 0);
        CMD_TX_LOGIN = cGMidShellCMD;
        CGMidShellCMD cGMidShellCMD2 = new CGMidShellCMD("CMD_ASK_END_QUEUE", 1);
        CMD_ASK_END_QUEUE = cGMidShellCMD2;
        CGMidShellCMD[] cGMidShellCMDArr = {cGMidShellCMD, cGMidShellCMD2};
        $VALUES = cGMidShellCMDArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cGMidShellCMDArr);
    }

    public static CGMidShellCMD valueOf(String str) {
        return (CGMidShellCMD) Enum.valueOf(CGMidShellCMD.class, str);
    }

    public CGMidShellCMD(String str, int i) {
    }
}
