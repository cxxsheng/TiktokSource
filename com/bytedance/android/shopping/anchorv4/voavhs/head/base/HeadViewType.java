package com.bytedance.android.shopping.anchorv4.voavhs.head.base;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class HeadViewType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HeadViewType[] $VALUES;
    public static final HeadViewType COMBINATION;
    public static final HeadViewType COMMENT;
    public static final HeadViewType FIND_SAME;
    public static final HeadViewType GOOD_COMMENT;
    public static final HeadViewType PICTURE;
    public static final HeadViewType PIONEER;
    public static final HeadViewType SHOW;
    public static final HeadViewType SIMPLE_LINK;
    public static final HeadViewType SIZE;
    public static final HeadViewType SKU;
    public static final HeadViewType VIDEO;
    public final String type;

    public static EnumEntries<HeadViewType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static HeadViewType[] values() {
        return (HeadViewType[]) $VALUES.clone();
    }

    static {
        HeadViewType headViewType = new HeadViewType("VIDEO", 0, UGCMonitor.TYPE_VIDEO);
        VIDEO = headViewType;
        HeadViewType headViewType2 = new HeadViewType("PICTURE", 1, "image");
        PICTURE = headViewType2;
        HeadViewType headViewType3 = new HeadViewType("SIMPLE_LINK", 2, "simple_link");
        SIMPLE_LINK = headViewType3;
        HeadViewType headViewType4 = new HeadViewType("COMBINATION", 3, "combination");
        COMBINATION = headViewType4;
        HeadViewType headViewType5 = new HeadViewType("COMMENT", 4, UGCMonitor.EVENT_COMMENT);
        COMMENT = headViewType5;
        HeadViewType headViewType6 = new HeadViewType("SHOW", 5, "show");
        SHOW = headViewType6;
        HeadViewType headViewType7 = new HeadViewType("GOOD_COMMENT", 6, "good_comment");
        GOOD_COMMENT = headViewType7;
        HeadViewType headViewType8 = new HeadViewType("FIND_SAME", 7, "find_same");
        FIND_SAME = headViewType8;
        HeadViewType headViewType9 = new HeadViewType("SIZE", 8, "size");
        SIZE = headViewType9;
        HeadViewType headViewType10 = new HeadViewType("SKU", 9, "sku");
        SKU = headViewType10;
        HeadViewType headViewType11 = new HeadViewType("PIONEER", 10, "pioneer_test");
        PIONEER = headViewType11;
        HeadViewType[] headViewTypeArr = {headViewType, headViewType2, headViewType3, headViewType4, headViewType5, headViewType6, headViewType7, headViewType8, headViewType9, headViewType10, headViewType11};
        $VALUES = headViewTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(headViewTypeArr);
    }

    public static HeadViewType valueOf(String str) {
        return (HeadViewType) Enum.valueOf(HeadViewType.class, str);
    }

    public HeadViewType(String str, int i, String str2) {
        this.type = str2;
    }
}
