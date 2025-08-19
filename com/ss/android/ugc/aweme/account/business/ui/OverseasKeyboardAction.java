package com.ss.android.ugc.aweme.account.business.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class OverseasKeyboardAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OverseasKeyboardAction[] $VALUES;
    public static final OverseasKeyboardAction HIDE;
    public static final OverseasKeyboardAction NONE;
    public static final OverseasKeyboardAction SHOW;

    public static EnumEntries<OverseasKeyboardAction> getEntries() {
        return $ENTRIES;
    }

    public static OverseasKeyboardAction[] values() {
        return (OverseasKeyboardAction[]) $VALUES.clone();
    }

    static {
        OverseasKeyboardAction overseasKeyboardAction = new OverseasKeyboardAction("NONE", 0);
        NONE = overseasKeyboardAction;
        OverseasKeyboardAction overseasKeyboardAction2 = new OverseasKeyboardAction("SHOW", 1);
        SHOW = overseasKeyboardAction2;
        OverseasKeyboardAction overseasKeyboardAction3 = new OverseasKeyboardAction("HIDE", 2);
        HIDE = overseasKeyboardAction3;
        OverseasKeyboardAction[] overseasKeyboardActionArr = {overseasKeyboardAction, overseasKeyboardAction2, overseasKeyboardAction3};
        $VALUES = overseasKeyboardActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(overseasKeyboardActionArr);
    }

    public static OverseasKeyboardAction valueOf(String str) {
        return (OverseasKeyboardAction) Enum.valueOf(OverseasKeyboardAction.class, str);
    }

    public OverseasKeyboardAction(String str, int i) {
    }
}
