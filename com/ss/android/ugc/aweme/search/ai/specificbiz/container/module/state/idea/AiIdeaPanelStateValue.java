package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.idea;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AiIdeaPanelStateValue {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiIdeaPanelStateValue[] $VALUES;
    public static final AiIdeaPanelStateValue DISMISS;
    public static final AiIdeaPanelStateValue EXPAND;

    public static EnumEntries<AiIdeaPanelStateValue> getEntries() {
        return $ENTRIES;
    }

    public static AiIdeaPanelStateValue[] values() {
        return (AiIdeaPanelStateValue[]) $VALUES.clone();
    }

    static {
        AiIdeaPanelStateValue aiIdeaPanelStateValue = new AiIdeaPanelStateValue("DISMISS", 0);
        DISMISS = aiIdeaPanelStateValue;
        AiIdeaPanelStateValue aiIdeaPanelStateValue2 = new AiIdeaPanelStateValue("EXPAND", 1);
        EXPAND = aiIdeaPanelStateValue2;
        AiIdeaPanelStateValue[] aiIdeaPanelStateValueArr = {aiIdeaPanelStateValue, aiIdeaPanelStateValue2};
        $VALUES = aiIdeaPanelStateValueArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiIdeaPanelStateValueArr);
    }

    public static AiIdeaPanelStateValue valueOf(String str) {
        return (AiIdeaPanelStateValue) Enum.valueOf(AiIdeaPanelStateValue.class, str);
    }

    public AiIdeaPanelStateValue(String str, int i) {
    }
}
