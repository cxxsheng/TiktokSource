package com.ss.android.ugc.aweme.pad_impl.channel.common.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class PadChannelAppointmentStatusType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PadChannelAppointmentStatusType[] $VALUES;
    public static final PadChannelAppointmentStatusType LIVE_STATE_AFTER;
    public static final PadChannelAppointmentStatusType LIVE_STATE_BEFORE;
    public static final PadChannelAppointmentStatusType LIVE_STATE_LIVING;
    public final int value;

    public static EnumEntries<PadChannelAppointmentStatusType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PadChannelAppointmentStatusType[] values() {
        return (PadChannelAppointmentStatusType[]) $VALUES.clone();
    }

    static {
        PadChannelAppointmentStatusType padChannelAppointmentStatusType = new PadChannelAppointmentStatusType("LIVE_STATE_BEFORE", 0, 1);
        LIVE_STATE_BEFORE = padChannelAppointmentStatusType;
        PadChannelAppointmentStatusType padChannelAppointmentStatusType2 = new PadChannelAppointmentStatusType("LIVE_STATE_LIVING", 1, 2);
        LIVE_STATE_LIVING = padChannelAppointmentStatusType2;
        PadChannelAppointmentStatusType padChannelAppointmentStatusType3 = new PadChannelAppointmentStatusType("LIVE_STATE_AFTER", 2, 3);
        LIVE_STATE_AFTER = padChannelAppointmentStatusType3;
        PadChannelAppointmentStatusType[] padChannelAppointmentStatusTypeArr = {padChannelAppointmentStatusType, padChannelAppointmentStatusType2, padChannelAppointmentStatusType3};
        $VALUES = padChannelAppointmentStatusTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(padChannelAppointmentStatusTypeArr);
    }

    public static PadChannelAppointmentStatusType valueOf(String str) {
        return (PadChannelAppointmentStatusType) Enum.valueOf(PadChannelAppointmentStatusType.class, str);
    }

    public PadChannelAppointmentStatusType(String str, int i, int i2) {
        this.value = i2;
    }
}
