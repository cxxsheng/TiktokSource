package com.ss.android.ugc.aweme.im.business.huolongguo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class EnumTaskType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EnumTaskType[] $VALUES;
    public static final EnumTaskType Dati;
    public static final EnumTaskType ExchangeRedPakcet;
    public static final EnumTaskType Game;
    public static final EnumTaskType GroupRedPacket;
    public static final EnumTaskType GroupRedPacket2;
    public static final EnumTaskType HongBaoRain;
    public static final EnumTaskType Jika;
    public static final EnumTaskType Jika_Ask;
    public static final EnumTaskType Jika_Deliver;
    public static final EnumTaskType Jika_Deliver_Set;
    public static final EnumTaskType MergePhoto;
    public static final EnumTaskType PhotoChunlian;
    public static final EnumTaskType PhotoDenglong;
    public static final EnumTaskType PhotoFlower;
    public static final EnumTaskType PhotoFuzi;
    public static final EnumTaskType PhotoJiaozi;
    public static final EnumTaskType PhotoJuhui;
    public static final EnumTaskType PhotoNianhuo;
    public static final EnumTaskType PhotoNianye;
    public static final EnumTaskType PhotoTangyuan;
    public static final EnumTaskType PhotoWushi;
    public static final EnumTaskType PhotoYanhua;
    public static final EnumTaskType PhotoZhanyi;
    public static final EnumTaskType Tree;
    public static final EnumTaskType f2f;
    public final long taskType;

    public static EnumEntries<EnumTaskType> getEntries() {
        return $ENTRIES;
    }

    public final long getTaskType() {
        return this.taskType;
    }

    public static EnumTaskType[] values() {
        return (EnumTaskType[]) $VALUES.clone();
    }

    static {
        EnumTaskType enumTaskType = new EnumTaskType("ExchangeRedPakcet", 0, 1L);
        ExchangeRedPakcet = enumTaskType;
        EnumTaskType enumTaskType2 = new EnumTaskType("MergePhoto", 1, 2L);
        MergePhoto = enumTaskType2;
        EnumTaskType enumTaskType3 = new EnumTaskType("PhotoNianye", 2, 3L);
        PhotoNianye = enumTaskType3;
        EnumTaskType enumTaskType4 = new EnumTaskType("PhotoJuhui", 3, 4L);
        PhotoJuhui = enumTaskType4;
        EnumTaskType enumTaskType5 = new EnumTaskType("PhotoYanhua", 4, 5L);
        PhotoYanhua = enumTaskType5;
        EnumTaskType enumTaskType6 = new EnumTaskType("PhotoDenglong", 5, 6L);
        PhotoDenglong = enumTaskType6;
        EnumTaskType enumTaskType7 = new EnumTaskType("PhotoChunlian", 6, 7L);
        PhotoChunlian = enumTaskType7;
        EnumTaskType enumTaskType8 = new EnumTaskType("PhotoNianhuo", 7, 8L);
        PhotoNianhuo = enumTaskType8;
        EnumTaskType enumTaskType9 = new EnumTaskType("Dati", 8, 9L);
        Dati = enumTaskType9;
        EnumTaskType enumTaskType10 = new EnumTaskType("Tree", 9, 10L);
        Tree = enumTaskType10;
        EnumTaskType enumTaskType11 = new EnumTaskType("Game", 10, 11L);
        Game = enumTaskType11;
        EnumTaskType enumTaskType12 = new EnumTaskType("PhotoTangyuan", 11, 12L);
        PhotoTangyuan = enumTaskType12;
        EnumTaskType enumTaskType13 = new EnumTaskType("PhotoFuzi", 12, 13L);
        PhotoFuzi = enumTaskType13;
        EnumTaskType enumTaskType14 = new EnumTaskType("PhotoJiaozi", 13, 14L);
        PhotoJiaozi = enumTaskType14;
        EnumTaskType enumTaskType15 = new EnumTaskType("PhotoZhanyi", 14, 15L);
        PhotoZhanyi = enumTaskType15;
        EnumTaskType enumTaskType16 = new EnumTaskType("PhotoWushi", 15, 16L);
        PhotoWushi = enumTaskType16;
        EnumTaskType enumTaskType17 = new EnumTaskType("PhotoFlower", 16, 17L);
        PhotoFlower = enumTaskType17;
        EnumTaskType enumTaskType18 = new EnumTaskType("f2f", 17, 99L);
        f2f = enumTaskType18;
        EnumTaskType enumTaskType19 = new EnumTaskType("HongBaoRain", 18, 100L);
        HongBaoRain = enumTaskType19;
        EnumTaskType enumTaskType20 = new EnumTaskType("Jika", 19, -100L);
        Jika = enumTaskType20;
        EnumTaskType enumTaskType21 = new EnumTaskType("Jika_Ask", 20, -101L);
        Jika_Ask = enumTaskType21;
        EnumTaskType enumTaskType22 = new EnumTaskType("Jika_Deliver", 21, -102L);
        Jika_Deliver = enumTaskType22;
        EnumTaskType enumTaskType23 = new EnumTaskType("Jika_Deliver_Set", 22, -103L);
        Jika_Deliver_Set = enumTaskType23;
        EnumTaskType enumTaskType24 = new EnumTaskType("GroupRedPacket", 23, 9998L);
        GroupRedPacket = enumTaskType24;
        EnumTaskType enumTaskType25 = new EnumTaskType("GroupRedPacket2", 24, 9999L);
        GroupRedPacket2 = enumTaskType25;
        EnumTaskType[] enumTaskTypeArr = {enumTaskType, enumTaskType2, enumTaskType3, enumTaskType4, enumTaskType5, enumTaskType6, enumTaskType7, enumTaskType8, enumTaskType9, enumTaskType10, enumTaskType11, enumTaskType12, enumTaskType13, enumTaskType14, enumTaskType15, enumTaskType16, enumTaskType17, enumTaskType18, enumTaskType19, enumTaskType20, enumTaskType21, enumTaskType22, enumTaskType23, enumTaskType24, enumTaskType25};
        $VALUES = enumTaskTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(enumTaskTypeArr);
    }

    public static EnumTaskType valueOf(String str) {
        return (EnumTaskType) Enum.valueOf(EnumTaskType.class, str);
    }

    public EnumTaskType(String str, int i, long j) {
        this.taskType = j;
    }
}
