package com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class PreloadTriggerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreloadTriggerType[] $VALUES;
    public static final PreloadTriggerType APP_COLD_START;
    public static final PreloadTriggerType BUTTON_CLICK;
    public static final PreloadTriggerType ENTER_PAGE;

    public static EnumEntries<PreloadTriggerType> getEntries() {
        return $ENTRIES;
    }

    public static PreloadTriggerType[] values() {
        return (PreloadTriggerType[]) $VALUES.clone();
    }

    static {
        PreloadTriggerType preloadTriggerType = new PreloadTriggerType("APP_COLD_START", 0);
        APP_COLD_START = preloadTriggerType;
        PreloadTriggerType preloadTriggerType2 = new PreloadTriggerType("ENTER_PAGE", 1);
        ENTER_PAGE = preloadTriggerType2;
        PreloadTriggerType preloadTriggerType3 = new PreloadTriggerType("BUTTON_CLICK", 2);
        BUTTON_CLICK = preloadTriggerType3;
        PreloadTriggerType[] preloadTriggerTypeArr = {preloadTriggerType, preloadTriggerType2, preloadTriggerType3};
        $VALUES = preloadTriggerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preloadTriggerTypeArr);
    }

    public static PreloadTriggerType valueOf(String str) {
        return (PreloadTriggerType) Enum.valueOf(PreloadTriggerType.class, str);
    }

    public PreloadTriggerType(String str, int i) {
    }
}
