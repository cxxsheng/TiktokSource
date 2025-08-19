package com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PwdState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PwdState[] $VALUES;
    public static final PwdState FAILED;
    public static final PwdState LOADING;
    public static final PwdState SUCCESS;

    public static EnumEntries<PwdState> getEntries() {
        return $ENTRIES;
    }

    public static PwdState[] values() {
        return (PwdState[]) $VALUES.clone();
    }

    static {
        PwdState pwdState = new PwdState("LOADING", 0);
        LOADING = pwdState;
        PwdState pwdState2 = new PwdState("SUCCESS", 1);
        SUCCESS = pwdState2;
        PwdState pwdState3 = new PwdState("FAILED", 2);
        FAILED = pwdState3;
        PwdState[] pwdStateArr = {pwdState, pwdState2, pwdState3};
        $VALUES = pwdStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pwdStateArr);
    }

    public static PwdState valueOf(String str) {
        return (PwdState) Enum.valueOf(PwdState.class, str);
    }

    public PwdState(String str, int i) {
    }
}
