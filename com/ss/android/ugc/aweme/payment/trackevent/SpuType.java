package com.ss.android.ugc.aweme.payment.trackevent;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class SpuType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SpuType[] $VALUES;
    public static final SpuType AWEME;
    public static final SpuType LVIDEO;
    public static final SpuType MIX;
    public static final SpuType SERIES;
    public final String value;

    public static EnumEntries<SpuType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SpuType[] values() {
        return (SpuType[]) $VALUES.clone();
    }

    static {
        SpuType spuType = new SpuType("AWEME", 0, UGCMonitor.TYPE_VIDEO);
        AWEME = spuType;
        SpuType spuType2 = new SpuType("SERIES", 1, "playlet");
        SERIES = spuType2;
        SpuType spuType3 = new SpuType("MIX", 2, "compilation");
        MIX = spuType3;
        SpuType spuType4 = new SpuType("LVIDEO", 3, "long_video");
        LVIDEO = spuType4;
        SpuType[] spuTypeArr = {spuType, spuType2, spuType3, spuType4};
        $VALUES = spuTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(spuTypeArr);
    }

    public static SpuType valueOf(String str) {
        return (SpuType) Enum.valueOf(SpuType.class, str);
    }

    public SpuType(String str, int i, String str2) {
        this.value = str2;
    }
}
