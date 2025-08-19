package com.bytedance.locallife.aweme.groupon.basicmodule.preload.precreate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class PrecreateTriggerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PrecreateTriggerType[] $VALUES;
    public static final PrecreateTriggerType APP_COLD_START;
    public static final PrecreateTriggerType BUTTON_CLICK;
    public static final PrecreateTriggerType ENTER_PAGE;

    public static EnumEntries<PrecreateTriggerType> getEntries() {
        return $ENTRIES;
    }

    public static PrecreateTriggerType[] values() {
        return (PrecreateTriggerType[]) $VALUES.clone();
    }

    static {
        PrecreateTriggerType precreateTriggerType = new PrecreateTriggerType("APP_COLD_START", 0);
        APP_COLD_START = precreateTriggerType;
        PrecreateTriggerType precreateTriggerType2 = new PrecreateTriggerType("ENTER_PAGE", 1);
        ENTER_PAGE = precreateTriggerType2;
        PrecreateTriggerType precreateTriggerType3 = new PrecreateTriggerType("BUTTON_CLICK", 2);
        BUTTON_CLICK = precreateTriggerType3;
        PrecreateTriggerType[] precreateTriggerTypeArr = {precreateTriggerType, precreateTriggerType2, precreateTriggerType3};
        $VALUES = precreateTriggerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(precreateTriggerTypeArr);
    }

    public static PrecreateTriggerType valueOf(String str) {
        return (PrecreateTriggerType) Enum.valueOf(PrecreateTriggerType.class, str);
    }

    public PrecreateTriggerType(String str, int i) {
    }
}
