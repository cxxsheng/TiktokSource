package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class DataBindingBizType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DataBindingBizType[] $VALUES;
    public static final DataBindingBizType TYPE_ADJUSTMENT;
    public static final DataBindingBizType TYPE_AUDIO;
    public static final DataBindingBizType TYPE_BIZ_DATA;
    public static final DataBindingBizType TYPE_CUTOUT_TEMPLATE;
    public static final DataBindingBizType TYPE_EFFECT;
    public static final DataBindingBizType TYPE_FILTER;
    public static final DataBindingBizType TYPE_INFO_IMAGE;
    public static final DataBindingBizType TYPE_INFO_STICKER;
    public static final DataBindingBizType TYPE_NATIVE_TEXT_STICKER;
    public static final DataBindingBizType TYPE_NEW_TEXT_TEMPLATE;
    public static final DataBindingBizType TYPE_PIP;
    public static final DataBindingBizType TYPE_READ_TEXT;
    public static final DataBindingBizType TYPE_SUBTITLE_TEXT_TEMPLATE;
    public static final DataBindingBizType TYPE_SUB_TITLE_STICKER;
    public static final DataBindingBizType TYPE_TEXT_TEMPLATE;

    public static EnumEntries<DataBindingBizType> getEntries() {
        return $ENTRIES;
    }

    public static DataBindingBizType[] values() {
        return (DataBindingBizType[]) $VALUES.clone();
    }

    static {
        DataBindingBizType dataBindingBizType = new DataBindingBizType("TYPE_INFO_STICKER", 0);
        TYPE_INFO_STICKER = dataBindingBizType;
        DataBindingBizType dataBindingBizType2 = new DataBindingBizType("TYPE_TEXT_TEMPLATE", 1);
        TYPE_TEXT_TEMPLATE = dataBindingBizType2;
        DataBindingBizType dataBindingBizType3 = new DataBindingBizType("TYPE_PIP", 2);
        TYPE_PIP = dataBindingBizType3;
        DataBindingBizType dataBindingBizType4 = new DataBindingBizType("TYPE_NATIVE_TEXT_STICKER", 3);
        TYPE_NATIVE_TEXT_STICKER = dataBindingBizType4;
        DataBindingBizType dataBindingBizType5 = new DataBindingBizType("TYPE_SUB_TITLE_STICKER", 4);
        TYPE_SUB_TITLE_STICKER = dataBindingBizType5;
        DataBindingBizType dataBindingBizType6 = new DataBindingBizType("TYPE_BIZ_DATA", 5);
        TYPE_BIZ_DATA = dataBindingBizType6;
        DataBindingBizType dataBindingBizType7 = new DataBindingBizType("TYPE_AUDIO", 6);
        TYPE_AUDIO = dataBindingBizType7;
        DataBindingBizType dataBindingBizType8 = new DataBindingBizType("TYPE_INFO_IMAGE", 7);
        TYPE_INFO_IMAGE = dataBindingBizType8;
        DataBindingBizType dataBindingBizType9 = new DataBindingBizType("TYPE_CUTOUT_TEMPLATE", 8);
        TYPE_CUTOUT_TEMPLATE = dataBindingBizType9;
        DataBindingBizType dataBindingBizType10 = new DataBindingBizType("TYPE_FILTER", 9);
        TYPE_FILTER = dataBindingBizType10;
        DataBindingBizType dataBindingBizType11 = new DataBindingBizType("TYPE_EFFECT", 10);
        TYPE_EFFECT = dataBindingBizType11;
        DataBindingBizType dataBindingBizType12 = new DataBindingBizType("TYPE_ADJUSTMENT", 11);
        TYPE_ADJUSTMENT = dataBindingBizType12;
        DataBindingBizType dataBindingBizType13 = new DataBindingBizType("TYPE_SUBTITLE_TEXT_TEMPLATE", 12);
        TYPE_SUBTITLE_TEXT_TEMPLATE = dataBindingBizType13;
        DataBindingBizType dataBindingBizType14 = new DataBindingBizType("TYPE_NEW_TEXT_TEMPLATE", 13);
        TYPE_NEW_TEXT_TEMPLATE = dataBindingBizType14;
        DataBindingBizType dataBindingBizType15 = new DataBindingBizType("TYPE_READ_TEXT", 14);
        TYPE_READ_TEXT = dataBindingBizType15;
        DataBindingBizType[] dataBindingBizTypeArr = {dataBindingBizType, dataBindingBizType2, dataBindingBizType3, dataBindingBizType4, dataBindingBizType5, dataBindingBizType6, dataBindingBizType7, dataBindingBizType8, dataBindingBizType9, dataBindingBizType10, dataBindingBizType11, dataBindingBizType12, dataBindingBizType13, dataBindingBizType14, dataBindingBizType15};
        $VALUES = dataBindingBizTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dataBindingBizTypeArr);
    }

    public static DataBindingBizType valueOf(String str) {
        return (DataBindingBizType) Enum.valueOf(DataBindingBizType.class, str);
    }

    public DataBindingBizType(String str, int i) {
    }
}
