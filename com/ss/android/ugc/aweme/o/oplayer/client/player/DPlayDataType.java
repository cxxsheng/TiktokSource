package com.ss.android.ugc.aweme.o.oplayer.client.player;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class DPlayDataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DPlayDataType[] $VALUES;
    public static final DPlayDataType AWEME;
    public static final DPlayDataType DASH_STR;
    public static final DPlayDataType URL;
    public static final DPlayDataType URL_MODEL;
    public static final DPlayDataType VIDEO;
    public final String value;

    public static EnumEntries<DPlayDataType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static DPlayDataType[] values() {
        return (DPlayDataType[]) $VALUES.clone();
    }

    static {
        DPlayDataType dPlayDataType = new DPlayDataType("AWEME", 0, "aweme");
        AWEME = dPlayDataType;
        DPlayDataType dPlayDataType2 = new DPlayDataType("DASH_STR", 1, "dash_str");
        DASH_STR = dPlayDataType2;
        DPlayDataType dPlayDataType3 = new DPlayDataType("URL", 2, "url");
        URL = dPlayDataType3;
        DPlayDataType dPlayDataType4 = new DPlayDataType("URL_MODEL", 3, "url_model");
        URL_MODEL = dPlayDataType4;
        DPlayDataType dPlayDataType5 = new DPlayDataType("VIDEO", 4, UGCMonitor.TYPE_VIDEO);
        VIDEO = dPlayDataType5;
        DPlayDataType[] dPlayDataTypeArr = {dPlayDataType, dPlayDataType2, dPlayDataType3, dPlayDataType4, dPlayDataType5};
        $VALUES = dPlayDataTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dPlayDataTypeArr);
    }

    public static DPlayDataType valueOf(String str) {
        return (DPlayDataType) Enum.valueOf(DPlayDataType.class, str);
    }

    public DPlayDataType(String str, int i, String str2) {
        this.value = str2;
    }
}
