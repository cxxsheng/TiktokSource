package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.multipoicard;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class ServiceIconTypeEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ServiceIconTypeEnum[] $VALUES;
    public static final ServiceIconTypeEnum Book;
    public static final ServiceIconTypeEnum Delivery;
    public static final ServiceIconTypeEnum Groupon;
    public static final ServiceIconTypeEnum Menu;
    public static final ServiceIconTypeEnum Queue;
    public static final ServiceIconTypeEnum Reserve;
    public final int code;

    public static EnumEntries<ServiceIconTypeEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static ServiceIconTypeEnum[] values() {
        return (ServiceIconTypeEnum[]) $VALUES.clone();
    }

    static {
        ServiceIconTypeEnum serviceIconTypeEnum = new ServiceIconTypeEnum("Queue", 0, 10);
        Queue = serviceIconTypeEnum;
        ServiceIconTypeEnum serviceIconTypeEnum2 = new ServiceIconTypeEnum("Book", 1, 20);
        Book = serviceIconTypeEnum2;
        ServiceIconTypeEnum serviceIconTypeEnum3 = new ServiceIconTypeEnum("Menu", 2, 30);
        Menu = serviceIconTypeEnum3;
        ServiceIconTypeEnum serviceIconTypeEnum4 = new ServiceIconTypeEnum("Groupon", 3, 40);
        Groupon = serviceIconTypeEnum4;
        ServiceIconTypeEnum serviceIconTypeEnum5 = new ServiceIconTypeEnum("Reserve", 4, 50);
        Reserve = serviceIconTypeEnum5;
        ServiceIconTypeEnum serviceIconTypeEnum6 = new ServiceIconTypeEnum("Delivery", 5, 60);
        Delivery = serviceIconTypeEnum6;
        ServiceIconTypeEnum[] serviceIconTypeEnumArr = {serviceIconTypeEnum, serviceIconTypeEnum2, serviceIconTypeEnum3, serviceIconTypeEnum4, serviceIconTypeEnum5, serviceIconTypeEnum6};
        $VALUES = serviceIconTypeEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(serviceIconTypeEnumArr);
    }

    public static ServiceIconTypeEnum valueOf(String str) {
        return (ServiceIconTypeEnum) Enum.valueOf(ServiceIconTypeEnum.class, str);
    }

    public ServiceIconTypeEnum(String str, int i, int i2) {
        this.code = i2;
    }
}
