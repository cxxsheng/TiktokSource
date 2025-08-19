package com.ss.android.ugc.aweme.c2_base.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class ButtonCoverStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ButtonCoverStatus[] $VALUES;
    public static final ButtonCoverStatus Cover;
    public static final ButtonCoverStatus None;
    public static final ButtonCoverStatus Placeholder;

    public static EnumEntries<ButtonCoverStatus> getEntries() {
        return $ENTRIES;
    }

    public static ButtonCoverStatus[] values() {
        return (ButtonCoverStatus[]) $VALUES.clone();
    }

    static {
        ButtonCoverStatus buttonCoverStatus = new ButtonCoverStatus("None", 0);
        None = buttonCoverStatus;
        ButtonCoverStatus buttonCoverStatus2 = new ButtonCoverStatus("Placeholder", 1);
        Placeholder = buttonCoverStatus2;
        ButtonCoverStatus buttonCoverStatus3 = new ButtonCoverStatus("Cover", 2);
        Cover = buttonCoverStatus3;
        ButtonCoverStatus[] buttonCoverStatusArr = {buttonCoverStatus, buttonCoverStatus2, buttonCoverStatus3};
        $VALUES = buttonCoverStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buttonCoverStatusArr);
    }

    public static ButtonCoverStatus valueOf(String str) {
        return (ButtonCoverStatus) Enum.valueOf(ButtonCoverStatus.class, str);
    }

    public ButtonCoverStatus(String str, int i) {
    }
}
