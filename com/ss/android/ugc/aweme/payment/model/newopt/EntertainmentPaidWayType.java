package com.ss.android.ugc.aweme.payment.model.newopt;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class EntertainmentPaidWayType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntertainmentPaidWayType[] $VALUES;
    public static final EntertainmentPaidWayType DEFAULT;
    public static final EntertainmentPaidWayType STANDBY;
    public final int value;

    public static EnumEntries<EntertainmentPaidWayType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EntertainmentPaidWayType[] values() {
        return (EntertainmentPaidWayType[]) $VALUES.clone();
    }

    static {
        EntertainmentPaidWayType entertainmentPaidWayType = new EntertainmentPaidWayType("DEFAULT", 0, 1);
        DEFAULT = entertainmentPaidWayType;
        EntertainmentPaidWayType entertainmentPaidWayType2 = new EntertainmentPaidWayType("STANDBY", 1, 2);
        STANDBY = entertainmentPaidWayType2;
        EntertainmentPaidWayType[] entertainmentPaidWayTypeArr = {entertainmentPaidWayType, entertainmentPaidWayType2};
        $VALUES = entertainmentPaidWayTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entertainmentPaidWayTypeArr);
    }

    public static EntertainmentPaidWayType valueOf(String str) {
        return (EntertainmentPaidWayType) Enum.valueOf(EntertainmentPaidWayType.class, str);
    }

    public EntertainmentPaidWayType(String str, int i, int i2) {
        this.value = i2;
    }
}
