package com.bytedance.ies.ugc.aweme.classroom.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class ServiceEntranceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ServiceEntranceType[] $VALUES;
    public static final ServiceEntranceType HOMEWORK;
    public static final ServiceEntranceType IM;
    public static final ServiceEntranceType MATERIAL;
    public static final ServiceEntranceType NOTE;
    public static final ServiceEntranceType VIP_IM;
    public static final ServiceEntranceType VIP_LIVE;
    public static final ServiceEntranceType VIP_QA;
    public final String value;

    public static EnumEntries<ServiceEntranceType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ServiceEntranceType[] values() {
        return (ServiceEntranceType[]) $VALUES.clone();
    }

    static {
        ServiceEntranceType serviceEntranceType = new ServiceEntranceType("IM", 0, "im");
        IM = serviceEntranceType;
        ServiceEntranceType serviceEntranceType2 = new ServiceEntranceType("MATERIAL", 1, "material");
        MATERIAL = serviceEntranceType2;
        ServiceEntranceType serviceEntranceType3 = new ServiceEntranceType("HOMEWORK", 2, "paper");
        HOMEWORK = serviceEntranceType3;
        ServiceEntranceType serviceEntranceType4 = new ServiceEntranceType("NOTE", 3, "note");
        NOTE = serviceEntranceType4;
        ServiceEntranceType serviceEntranceType5 = new ServiceEntranceType("VIP_IM", 4, "subscribe_im");
        VIP_IM = serviceEntranceType5;
        ServiceEntranceType serviceEntranceType6 = new ServiceEntranceType("VIP_LIVE", 5, "subscribe_live");
        VIP_LIVE = serviceEntranceType6;
        ServiceEntranceType serviceEntranceType7 = new ServiceEntranceType("VIP_QA", 6, "subscribe_qa");
        VIP_QA = serviceEntranceType7;
        ServiceEntranceType[] serviceEntranceTypeArr = {serviceEntranceType, serviceEntranceType2, serviceEntranceType3, serviceEntranceType4, serviceEntranceType5, serviceEntranceType6, serviceEntranceType7};
        $VALUES = serviceEntranceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(serviceEntranceTypeArr);
    }

    public static ServiceEntranceType valueOf(String str) {
        return (ServiceEntranceType) Enum.valueOf(ServiceEntranceType.class, str);
    }

    public ServiceEntranceType(String str, int i, String str2) {
        this.value = str2;
    }
}
