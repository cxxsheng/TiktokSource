package com.bytedance.locallife.aweme.groupon.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class TriggerCloseHalfType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TriggerCloseHalfType[] $VALUES;
    public static final TriggerCloseHalfType CLICK_BACK;
    public static final TriggerCloseHalfType CLICK_CLOSE;
    public static final TriggerCloseHalfType CLICK_FULL_CLOSE;
    public static final TriggerCloseHalfType CLICK_MASK;
    public static final TriggerCloseHalfType KEY_BACK;
    public static final TriggerCloseHalfType OTHER_ANIM;
    public static final TriggerCloseHalfType OTHER_NORMAL;
    public final String description;

    public static EnumEntries<TriggerCloseHalfType> getEntries() {
        return $ENTRIES;
    }

    public final String getDescription() {
        return this.description;
    }

    public static TriggerCloseHalfType[] values() {
        return (TriggerCloseHalfType[]) $VALUES.clone();
    }

    static {
        TriggerCloseHalfType triggerCloseHalfType = new TriggerCloseHalfType("CLICK_CLOSE", 0, "close_btn");
        CLICK_CLOSE = triggerCloseHalfType;
        TriggerCloseHalfType triggerCloseHalfType2 = new TriggerCloseHalfType("CLICK_MASK", 1, "mask");
        CLICK_MASK = triggerCloseHalfType2;
        TriggerCloseHalfType triggerCloseHalfType3 = new TriggerCloseHalfType("CLICK_FULL_CLOSE", 2, "full_close_btn");
        CLICK_FULL_CLOSE = triggerCloseHalfType3;
        TriggerCloseHalfType triggerCloseHalfType4 = new TriggerCloseHalfType("CLICK_BACK", 3, "back_float");
        CLICK_BACK = triggerCloseHalfType4;
        TriggerCloseHalfType triggerCloseHalfType5 = new TriggerCloseHalfType("KEY_BACK", 4, "default");
        KEY_BACK = triggerCloseHalfType5;
        TriggerCloseHalfType triggerCloseHalfType6 = new TriggerCloseHalfType("OTHER_ANIM", 5, "default");
        OTHER_ANIM = triggerCloseHalfType6;
        TriggerCloseHalfType triggerCloseHalfType7 = new TriggerCloseHalfType("OTHER_NORMAL", 6, "default");
        OTHER_NORMAL = triggerCloseHalfType7;
        TriggerCloseHalfType[] triggerCloseHalfTypeArr = {triggerCloseHalfType, triggerCloseHalfType2, triggerCloseHalfType3, triggerCloseHalfType4, triggerCloseHalfType5, triggerCloseHalfType6, triggerCloseHalfType7};
        $VALUES = triggerCloseHalfTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(triggerCloseHalfTypeArr);
    }

    public static TriggerCloseHalfType valueOf(String str) {
        return (TriggerCloseHalfType) Enum.valueOf(TriggerCloseHalfType.class, str);
    }

    public TriggerCloseHalfType(String str, int i, String str2) {
        this.description = str2;
    }
}
