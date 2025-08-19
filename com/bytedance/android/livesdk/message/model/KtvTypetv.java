package com.bytedance.android.livesdk.message.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class KtvTypetv {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KtvTypetv[] $VALUES;
    public static final KtvTypetv KTVMVType_OFFICIAl;
    public static final KtvTypetv KTVMVType_PERSONAL;
    public static final KtvTypetv KTVMVType_Unknown;

    public static EnumEntries<KtvTypetv> getEntries() {
        return $ENTRIES;
    }

    public static KtvTypetv[] values() {
        return (KtvTypetv[]) $VALUES.clone();
    }

    static {
        KtvTypetv ktvTypetv = new KtvTypetv("KTVMVType_Unknown", 0);
        KTVMVType_Unknown = ktvTypetv;
        KtvTypetv ktvTypetv2 = new KtvTypetv("KTVMVType_OFFICIAl", 1);
        KTVMVType_OFFICIAl = ktvTypetv2;
        KtvTypetv ktvTypetv3 = new KtvTypetv("KTVMVType_PERSONAL", 2);
        KTVMVType_PERSONAL = ktvTypetv3;
        KtvTypetv[] ktvTypetvArr = {ktvTypetv, ktvTypetv2, ktvTypetv3};
        $VALUES = ktvTypetvArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ktvTypetvArr);
    }

    public static KtvTypetv valueOf(String str) {
        return (KtvTypetv) Enum.valueOf(KtvTypetv.class, str);
    }

    public KtvTypetv(String str, int i) {
    }
}
