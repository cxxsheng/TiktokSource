package com.ss.android.ugc.aweme.tools.infini.exit.v2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class ExitActionDescriptorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExitActionDescriptorType[] $VALUES;
    public static final ExitActionDescriptorType DoAction;
    public static final ExitActionDescriptorType NotMe;
    public static final ExitActionDescriptorType ShowExitDialog;

    public static EnumEntries<ExitActionDescriptorType> getEntries() {
        return $ENTRIES;
    }

    public static ExitActionDescriptorType[] values() {
        return (ExitActionDescriptorType[]) $VALUES.clone();
    }

    static {
        ExitActionDescriptorType exitActionDescriptorType = new ExitActionDescriptorType("NotMe", 0);
        NotMe = exitActionDescriptorType;
        ExitActionDescriptorType exitActionDescriptorType2 = new ExitActionDescriptorType("DoAction", 1);
        DoAction = exitActionDescriptorType2;
        ExitActionDescriptorType exitActionDescriptorType3 = new ExitActionDescriptorType("ShowExitDialog", 2);
        ShowExitDialog = exitActionDescriptorType3;
        ExitActionDescriptorType[] exitActionDescriptorTypeArr = {exitActionDescriptorType, exitActionDescriptorType2, exitActionDescriptorType3};
        $VALUES = exitActionDescriptorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(exitActionDescriptorTypeArr);
    }

    public static ExitActionDescriptorType valueOf(String str) {
        return (ExitActionDescriptorType) Enum.valueOf(ExitActionDescriptorType.class, str);
    }

    public ExitActionDescriptorType(String str, int i) {
    }
}
