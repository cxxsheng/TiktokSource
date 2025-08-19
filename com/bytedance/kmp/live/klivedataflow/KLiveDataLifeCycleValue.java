package com.bytedance.kmp.live.klivedataflow;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class KLiveDataLifeCycleValue {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KLiveDataLifeCycleValue[] $VALUES;
    public static final KLiveDataLifeCycleValue Active;
    public static final KLiveDataLifeCycleValue Destroy;

    public static EnumEntries<KLiveDataLifeCycleValue> getEntries() {
        return $ENTRIES;
    }

    public static KLiveDataLifeCycleValue[] values() {
        return (KLiveDataLifeCycleValue[]) $VALUES.clone();
    }

    static {
        KLiveDataLifeCycleValue kLiveDataLifeCycleValue = new KLiveDataLifeCycleValue("Active", 0);
        Active = kLiveDataLifeCycleValue;
        KLiveDataLifeCycleValue kLiveDataLifeCycleValue2 = new KLiveDataLifeCycleValue("Destroy", 1);
        Destroy = kLiveDataLifeCycleValue2;
        KLiveDataLifeCycleValue[] kLiveDataLifeCycleValueArr = {kLiveDataLifeCycleValue, kLiveDataLifeCycleValue2};
        $VALUES = kLiveDataLifeCycleValueArr;
        $ENTRIES = EnumEntriesKt.enumEntries(kLiveDataLifeCycleValueArr);
    }

    public static KLiveDataLifeCycleValue valueOf(String str) {
        return (KLiveDataLifeCycleValue) Enum.valueOf(KLiveDataLifeCycleValue.class, str);
    }

    public KLiveDataLifeCycleValue(String str, int i) {
    }
}
