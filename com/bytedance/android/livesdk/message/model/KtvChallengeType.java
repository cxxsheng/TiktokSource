package com.bytedance.android.livesdk.message.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class KtvChallengeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KtvChallengeType[] $VALUES;
    public static final KtvChallengeType KTV_CHALLENGE_TYPE_GIFT;
    public static final KtvChallengeType KTV_CHALLENGE_TYPE_LIKE;
    public static final KtvChallengeType KTV_CHALLENGE_TYPE_MIDI;
    public static final KtvChallengeType KTV_CHALLENGE_TYPE_UNKNOWN;
    public final int value;

    public static EnumEntries<KtvChallengeType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static KtvChallengeType[] values() {
        return (KtvChallengeType[]) $VALUES.clone();
    }

    static {
        KtvChallengeType ktvChallengeType = new KtvChallengeType("KTV_CHALLENGE_TYPE_UNKNOWN", 0, 0);
        KTV_CHALLENGE_TYPE_UNKNOWN = ktvChallengeType;
        KtvChallengeType ktvChallengeType2 = new KtvChallengeType("KTV_CHALLENGE_TYPE_GIFT", 1, 1);
        KTV_CHALLENGE_TYPE_GIFT = ktvChallengeType2;
        KtvChallengeType ktvChallengeType3 = new KtvChallengeType("KTV_CHALLENGE_TYPE_MIDI", 2, 2);
        KTV_CHALLENGE_TYPE_MIDI = ktvChallengeType3;
        KtvChallengeType ktvChallengeType4 = new KtvChallengeType("KTV_CHALLENGE_TYPE_LIKE", 3, 3);
        KTV_CHALLENGE_TYPE_LIKE = ktvChallengeType4;
        KtvChallengeType[] ktvChallengeTypeArr = {ktvChallengeType, ktvChallengeType2, ktvChallengeType3, ktvChallengeType4};
        $VALUES = ktvChallengeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ktvChallengeTypeArr);
    }

    public static KtvChallengeType valueOf(String str) {
        return (KtvChallengeType) Enum.valueOf(KtvChallengeType.class, str);
    }

    public KtvChallengeType(String str, int i, int i2) {
        this.value = i2;
    }
}
