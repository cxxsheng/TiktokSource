package com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.phoneinfo.network;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class EPNetWorkType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EPNetWorkType[] $VALUES;
    public static final EPNetWorkType NETWORK_NO = new EPNetWorkType("NETWORK_NO", 0);
    public static final EPNetWorkType NETWORK_WIFI = new EPNetWorkType("NETWORK_WIFI", 1);
    public static final EPNetWorkType NETWORK_MOBILE = new EPNetWorkType("NETWORK_MOBILE", 2);

    public static final /* synthetic */ EPNetWorkType[] $values() {
        return new EPNetWorkType[]{NETWORK_NO, NETWORK_WIFI, NETWORK_MOBILE};
    }

    public static EnumEntries<EPNetWorkType> getEntries() {
        return $ENTRIES;
    }

    public static EPNetWorkType[] values() {
        return (EPNetWorkType[]) $VALUES.clone();
    }

    static {
        EPNetWorkType[] ePNetWorkTypeArr$values = $values();
        $VALUES = ePNetWorkTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(ePNetWorkTypeArr$values);
    }

    public static EPNetWorkType valueOf(String str) {
        return (EPNetWorkType) Enum.valueOf(EPNetWorkType.class, str);
    }

    public EPNetWorkType(String str, int i) {
    }
}
