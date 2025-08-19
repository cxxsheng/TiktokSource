package com.ss.android.ugc.aweme.live.livepublish;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class MatchMomentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MatchMomentType[] $VALUES;
    public static final MatchMomentType IMAGE;
    public static final MatchMomentType UNKNOWN;
    public static final MatchMomentType VIDEO;
    public final int type;

    public static EnumEntries<MatchMomentType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static MatchMomentType[] values() {
        return (MatchMomentType[]) $VALUES.clone();
    }

    static {
        MatchMomentType matchMomentType = new MatchMomentType("UNKNOWN", 0, 0);
        UNKNOWN = matchMomentType;
        MatchMomentType matchMomentType2 = new MatchMomentType("IMAGE", 1, 1);
        IMAGE = matchMomentType2;
        MatchMomentType matchMomentType3 = new MatchMomentType("VIDEO", 2, 2);
        VIDEO = matchMomentType3;
        MatchMomentType[] matchMomentTypeArr = {matchMomentType, matchMomentType2, matchMomentType3};
        $VALUES = matchMomentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(matchMomentTypeArr);
    }

    public static MatchMomentType valueOf(String str) {
        return (MatchMomentType) Enum.valueOf(MatchMomentType.class, str);
    }

    public MatchMomentType(String str, int i, int i2) {
        this.type = i2;
    }
}
