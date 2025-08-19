package com.bytedance.android.livesdkapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Owner {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Owner[] $VALUES;
    public static final Owner BIXIAOPENG;
    public static final Owner CHAORUITAO;
    public static final Owner CHENJIAXIN;
    public static final Owner DENGYIZHENG;
    public static final Owner FUZHENGCHAO;
    public static final Owner LIJIANXIN;
    public static final Owner LIUSHILIN;
    public static final Owner LONGTENG;
    public static final Owner TANGQIHAO;
    public static final Owner WANGPENG;
    public static final Owner XIANGQILAI;
    public static final Owner YANGJINHAI;
    public static final Owner YAOXIANGYU;
    public static final Owner YUJUNYU;
    public static final Owner ZHANGKUNWEI;
    public static final Owner ZHANGLINWEI;
    public static final Owner ZHAOGUOLIANG;
    public static final Owner ZHENGJIALI;
    public static final Owner ZHUYIFAN;
    public static final Owner ZHUZIRAN;

    public static EnumEntries<Owner> getEntries() {
        return $ENTRIES;
    }

    public static Owner[] values() {
        return (Owner[]) $VALUES.clone();
    }

    static {
        Owner owner = new Owner("BIXIAOPENG", 0);
        BIXIAOPENG = owner;
        Owner owner2 = new Owner("FUZHENGCHAO", 1);
        FUZHENGCHAO = owner2;
        Owner owner3 = new Owner("LIJIANXIN", 2);
        LIJIANXIN = owner3;
        Owner owner4 = new Owner("LIUSHILIN", 3);
        LIUSHILIN = owner4;
        Owner owner5 = new Owner("XIANGQILAI", 4);
        XIANGQILAI = owner5;
        Owner owner6 = new Owner("DENGYIZHENG", 5);
        DENGYIZHENG = owner6;
        Owner owner7 = new Owner("ZHAOGUOLIANG", 6);
        ZHAOGUOLIANG = owner7;
        Owner owner8 = new Owner("ZHENGJIALI", 7);
        ZHENGJIALI = owner8;
        Owner owner9 = new Owner("ZHUZIRAN", 8);
        ZHUZIRAN = owner9;
        Owner owner10 = new Owner("TANGQIHAO", 9);
        TANGQIHAO = owner10;
        Owner owner11 = new Owner("YAOXIANGYU", 10);
        YAOXIANGYU = owner11;
        Owner owner12 = new Owner("ZHUYIFAN", 11);
        ZHUYIFAN = owner12;
        Owner owner13 = new Owner("LONGTENG", 12);
        LONGTENG = owner13;
        Owner owner14 = new Owner("CHAORUITAO", 13);
        CHAORUITAO = owner14;
        Owner owner15 = new Owner("YUJUNYU", 14);
        YUJUNYU = owner15;
        Owner owner16 = new Owner("WANGPENG", 15);
        WANGPENG = owner16;
        Owner owner17 = new Owner("ZHANGKUNWEI", 16);
        ZHANGKUNWEI = owner17;
        Owner owner18 = new Owner("ZHANGLINWEI", 17);
        ZHANGLINWEI = owner18;
        Owner owner19 = new Owner("CHENJIAXIN", 18);
        CHENJIAXIN = owner19;
        Owner owner20 = new Owner("YANGJINHAI", 19);
        YANGJINHAI = owner20;
        Owner[] ownerArr = {owner, owner2, owner3, owner4, owner5, owner6, owner7, owner8, owner9, owner10, owner11, owner12, owner13, owner14, owner15, owner16, owner17, owner18, owner19, owner20};
        $VALUES = ownerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ownerArr);
    }

    public static Owner valueOf(String str) {
        return (Owner) Enum.valueOf(Owner.class, str);
    }

    public Owner(String str, int i) {
    }
}
