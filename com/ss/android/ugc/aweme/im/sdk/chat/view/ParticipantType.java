package com.ss.android.ugc.aweme.im.sdk.chat.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ParticipantType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ParticipantType[] $VALUES;
    public static final ParticipantType TYPE_LACK;
    public static final ParticipantType TYPE_USER;
    public final int value;

    public static EnumEntries<ParticipantType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ParticipantType[] values() {
        return (ParticipantType[]) $VALUES.clone();
    }

    static {
        ParticipantType participantType = new ParticipantType("TYPE_USER", 0, 1);
        TYPE_USER = participantType;
        ParticipantType participantType2 = new ParticipantType("TYPE_LACK", 1, 2);
        TYPE_LACK = participantType2;
        ParticipantType[] participantTypeArr = {participantType, participantType2};
        $VALUES = participantTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(participantTypeArr);
    }

    public static ParticipantType valueOf(String str) {
        return (ParticipantType) Enum.valueOf(ParticipantType.class, str);
    }

    public ParticipantType(String str, int i, int i2) {
        this.value = i2;
    }
}
