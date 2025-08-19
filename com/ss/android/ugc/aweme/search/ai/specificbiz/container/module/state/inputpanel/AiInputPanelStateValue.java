package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.inputpanel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AiInputPanelStateValue {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiInputPanelStateValue[] $VALUES;
    public static final AiInputPanelStateValue DISMISS;
    public static final AiInputPanelStateValue EXPAND;

    public static EnumEntries<AiInputPanelStateValue> getEntries() {
        return $ENTRIES;
    }

    public static AiInputPanelStateValue[] values() {
        return (AiInputPanelStateValue[]) $VALUES.clone();
    }

    static {
        AiInputPanelStateValue aiInputPanelStateValue = new AiInputPanelStateValue("DISMISS", 0);
        DISMISS = aiInputPanelStateValue;
        AiInputPanelStateValue aiInputPanelStateValue2 = new AiInputPanelStateValue("EXPAND", 1);
        EXPAND = aiInputPanelStateValue2;
        AiInputPanelStateValue[] aiInputPanelStateValueArr = {aiInputPanelStateValue, aiInputPanelStateValue2};
        $VALUES = aiInputPanelStateValueArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiInputPanelStateValueArr);
    }

    public static AiInputPanelStateValue valueOf(String str) {
        return (AiInputPanelStateValue) Enum.valueOf(AiInputPanelStateValue.class, str);
    }

    public AiInputPanelStateValue(String str, int i) {
    }
}
