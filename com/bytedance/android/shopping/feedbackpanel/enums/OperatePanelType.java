package com.bytedance.android.shopping.feedbackpanel.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class OperatePanelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OperatePanelType[] $VALUES;
    public static final OperatePanelType CLOSE;
    public static final OperatePanelType SHOW;

    public static EnumEntries<OperatePanelType> getEntries() {
        return $ENTRIES;
    }

    public static OperatePanelType[] values() {
        return (OperatePanelType[]) $VALUES.clone();
    }

    static {
        OperatePanelType operatePanelType = new OperatePanelType("SHOW", 0);
        SHOW = operatePanelType;
        OperatePanelType operatePanelType2 = new OperatePanelType("CLOSE", 1);
        CLOSE = operatePanelType2;
        OperatePanelType[] operatePanelTypeArr = {operatePanelType, operatePanelType2};
        $VALUES = operatePanelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(operatePanelTypeArr);
    }

    public static OperatePanelType valueOf(String str) {
        return (OperatePanelType) Enum.valueOf(OperatePanelType.class, str);
    }

    public OperatePanelType(String str, int i) {
    }
}
