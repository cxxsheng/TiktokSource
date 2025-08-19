package com.bytedance.android.shopping.anchorv4.voavhs.logistics;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class ServiceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ServiceType[] $VALUES;
    public static final ServiceType ACTIVITY;
    public static final ServiceType CAR_MODEL;
    public static final ServiceType CHOOSE_PANEL;
    public static final ServiceType GUARANTEE;
    public static final ServiceType LOGISTICS;
    public static final ServiceType SPEC_INFO;
    public final int value;

    public static EnumEntries<ServiceType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ServiceType[] values() {
        return (ServiceType[]) $VALUES.clone();
    }

    static {
        ServiceType serviceType = new ServiceType("GUARANTEE", 0, 0);
        GUARANTEE = serviceType;
        ServiceType serviceType2 = new ServiceType("ACTIVITY", 1, 1);
        ACTIVITY = serviceType2;
        ServiceType serviceType3 = new ServiceType("LOGISTICS", 2, 2);
        LOGISTICS = serviceType3;
        ServiceType serviceType4 = new ServiceType("CHOOSE_PANEL", 3, 3);
        CHOOSE_PANEL = serviceType4;
        ServiceType serviceType5 = new ServiceType("SPEC_INFO", 4, 4);
        SPEC_INFO = serviceType5;
        ServiceType serviceType6 = new ServiceType("CAR_MODEL", 5, 5);
        CAR_MODEL = serviceType6;
        ServiceType[] serviceTypeArr = {serviceType, serviceType2, serviceType3, serviceType4, serviceType5, serviceType6};
        $VALUES = serviceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(serviceTypeArr);
    }

    public static ServiceType valueOf(String str) {
        return (ServiceType) Enum.valueOf(ServiceType.class, str);
    }

    public ServiceType(String str, int i, int i2) {
        this.value = i2;
    }
}
