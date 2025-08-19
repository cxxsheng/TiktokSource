package com.ss.android.ugc.aweme.qrcode.aigc.vm;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class ManageBtnState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ManageBtnState[] $VALUES;
    public static final ManageBtnState HIDE;
    public static final ManageBtnState MANAGE;
    public static final ManageBtnState NORMAL;

    public static EnumEntries<ManageBtnState> getEntries() {
        return $ENTRIES;
    }

    public static ManageBtnState[] values() {
        return (ManageBtnState[]) $VALUES.clone();
    }

    static {
        ManageBtnState manageBtnState = new ManageBtnState("NORMAL", 0);
        NORMAL = manageBtnState;
        ManageBtnState manageBtnState2 = new ManageBtnState("MANAGE", 1);
        MANAGE = manageBtnState2;
        ManageBtnState manageBtnState3 = new ManageBtnState("HIDE", 2);
        HIDE = manageBtnState3;
        ManageBtnState[] manageBtnStateArr = {manageBtnState, manageBtnState2, manageBtnState3};
        $VALUES = manageBtnStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(manageBtnStateArr);
    }

    public static ManageBtnState valueOf(String str) {
        return (ManageBtnState) Enum.valueOf(ManageBtnState.class, str);
    }

    public ManageBtnState(String str, int i) {
    }
}
