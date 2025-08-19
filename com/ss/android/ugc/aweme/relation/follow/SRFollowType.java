package com.ss.android.ugc.aweme.relation.follow;

import X.C381640Er1;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class SRFollowType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SRFollowType[] $VALUES;
    public static final SRFollowType CircleFriends;
    public static final C381640Er1 Companion;
    public static final SRFollowType Familiar;
    public static final SRFollowType Interest;
    public static final SRFollowType Negative;
    public static final SRFollowType Others;
    public static final SRFollowType Unknown;
    public final int value;

    public static EnumEntries<SRFollowType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SRFollowType[] values() {
        return (SRFollowType[]) $VALUES.clone();
    }

    static {
        SRFollowType sRFollowType = new SRFollowType("Unknown", 0, 0);
        Unknown = sRFollowType;
        SRFollowType sRFollowType2 = new SRFollowType("Familiar", 1, 1);
        Familiar = sRFollowType2;
        SRFollowType sRFollowType3 = new SRFollowType("Interest", 2, 2);
        Interest = sRFollowType3;
        SRFollowType sRFollowType4 = new SRFollowType("CircleFriends", 3, 3);
        CircleFriends = sRFollowType4;
        SRFollowType sRFollowType5 = new SRFollowType("Negative", 4, 4);
        Negative = sRFollowType5;
        SRFollowType sRFollowType6 = new SRFollowType("Others", 5, 5);
        Others = sRFollowType6;
        SRFollowType[] sRFollowTypeArr = {sRFollowType, sRFollowType2, sRFollowType3, sRFollowType4, sRFollowType5, sRFollowType6};
        $VALUES = sRFollowTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sRFollowTypeArr);
        Companion = new C381640Er1();
    }

    public static SRFollowType valueOf(String str) {
        return (SRFollowType) Enum.valueOf(SRFollowType.class, str);
    }

    public SRFollowType(String str, int i, int i2) {
        this.value = i2;
    }
}
