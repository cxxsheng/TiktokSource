package com.ss.android.ugc.aweme.tools.infini.filter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class InfiniFilterPanelCloseFunction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InfiniFilterPanelCloseFunction[] $VALUES;
    public static final InfiniFilterPanelCloseFunction CLOSE_FILTER_PANEL_ONLY;
    public static final InfiniFilterPanelCloseFunction CLOSE_SEPARATE_APPLICATION_PAGE;

    public static EnumEntries<InfiniFilterPanelCloseFunction> getEntries() {
        return $ENTRIES;
    }

    public static InfiniFilterPanelCloseFunction[] values() {
        return (InfiniFilterPanelCloseFunction[]) $VALUES.clone();
    }

    static {
        InfiniFilterPanelCloseFunction infiniFilterPanelCloseFunction = new InfiniFilterPanelCloseFunction("CLOSE_FILTER_PANEL_ONLY", 0);
        CLOSE_FILTER_PANEL_ONLY = infiniFilterPanelCloseFunction;
        InfiniFilterPanelCloseFunction infiniFilterPanelCloseFunction2 = new InfiniFilterPanelCloseFunction("CLOSE_SEPARATE_APPLICATION_PAGE", 1);
        CLOSE_SEPARATE_APPLICATION_PAGE = infiniFilterPanelCloseFunction2;
        InfiniFilterPanelCloseFunction[] infiniFilterPanelCloseFunctionArr = {infiniFilterPanelCloseFunction, infiniFilterPanelCloseFunction2};
        $VALUES = infiniFilterPanelCloseFunctionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(infiniFilterPanelCloseFunctionArr);
    }

    public static InfiniFilterPanelCloseFunction valueOf(String str) {
        return (InfiniFilterPanelCloseFunction) Enum.valueOf(InfiniFilterPanelCloseFunction.class, str);
    }

    public InfiniFilterPanelCloseFunction(String str, int i) {
    }
}
