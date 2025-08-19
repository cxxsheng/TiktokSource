package com.bytedance.ies.ugc.aweme.photos.detail.flow.card;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class FocusTrigger {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FocusTrigger[] $VALUES;
    public static final FocusTrigger APP_BAR;
    public static final FocusTrigger LIFECYCLE;
    public static final FocusTrigger UNSPECIFIC;
    public static final FocusTrigger VH_DETACH;

    public static EnumEntries<FocusTrigger> getEntries() {
        return $ENTRIES;
    }

    public static FocusTrigger[] values() {
        return (FocusTrigger[]) $VALUES.clone();
    }

    static {
        FocusTrigger focusTrigger = new FocusTrigger("UNSPECIFIC", 0);
        UNSPECIFIC = focusTrigger;
        FocusTrigger focusTrigger2 = new FocusTrigger("LIFECYCLE", 1);
        LIFECYCLE = focusTrigger2;
        FocusTrigger focusTrigger3 = new FocusTrigger("VH_DETACH", 2);
        VH_DETACH = focusTrigger3;
        FocusTrigger focusTrigger4 = new FocusTrigger("APP_BAR", 3);
        APP_BAR = focusTrigger4;
        FocusTrigger[] focusTriggerArr = {focusTrigger, focusTrigger2, focusTrigger3, focusTrigger4};
        $VALUES = focusTriggerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(focusTriggerArr);
    }

    public static FocusTrigger valueOf(String str) {
        return (FocusTrigger) Enum.valueOf(FocusTrigger.class, str);
    }

    public FocusTrigger(String str, int i) {
    }
}
