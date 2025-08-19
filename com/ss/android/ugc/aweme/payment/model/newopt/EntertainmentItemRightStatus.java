package com.ss.android.ugc.aweme.payment.model.newopt;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class EntertainmentItemRightStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntertainmentItemRightStatus[] $VALUES;
    public static final EntertainmentItemRightStatus DEFAULT;
    public static final EntertainmentItemRightStatus PAID;
    public static final EntertainmentItemRightStatus UNPAID;
    public final int value;

    public static EnumEntries<EntertainmentItemRightStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EntertainmentItemRightStatus[] values() {
        return (EntertainmentItemRightStatus[]) $VALUES.clone();
    }

    static {
        EntertainmentItemRightStatus entertainmentItemRightStatus = new EntertainmentItemRightStatus("DEFAULT", 0, 0);
        DEFAULT = entertainmentItemRightStatus;
        EntertainmentItemRightStatus entertainmentItemRightStatus2 = new EntertainmentItemRightStatus("UNPAID", 1, 1);
        UNPAID = entertainmentItemRightStatus2;
        EntertainmentItemRightStatus entertainmentItemRightStatus3 = new EntertainmentItemRightStatus("PAID", 2, 2);
        PAID = entertainmentItemRightStatus3;
        EntertainmentItemRightStatus[] entertainmentItemRightStatusArr = {entertainmentItemRightStatus, entertainmentItemRightStatus2, entertainmentItemRightStatus3};
        $VALUES = entertainmentItemRightStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entertainmentItemRightStatusArr);
    }

    public static EntertainmentItemRightStatus valueOf(String str) {
        return (EntertainmentItemRightStatus) Enum.valueOf(EntertainmentItemRightStatus.class, str);
    }

    public EntertainmentItemRightStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
