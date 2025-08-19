package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.situation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class FastReplySituation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FastReplySituation[] $VALUES;
    public static final FastReplySituation SituationTypeActiveFriendGreet;
    public static final FastReplySituation SituationTypeCommandReceive;
    public static final FastReplySituation SituationTypeForwardVideo;
    public static final FastReplySituation SituationTypeFromFriendListSingle;
    public static final FastReplySituation SituationTypeGroupOwnerActiveGuide;
    public static final FastReplySituation SituationTypeUndefined;
    public static final FastReplySituation SituationTypeWish;
    public final int situation;

    public static EnumEntries<FastReplySituation> getEntries() {
        return $ENTRIES;
    }

    public final int getSituation() {
        return this.situation;
    }

    public static FastReplySituation[] values() {
        return (FastReplySituation[]) $VALUES.clone();
    }

    static {
        FastReplySituation fastReplySituation = new FastReplySituation("SituationTypeUndefined", 0, 0);
        SituationTypeUndefined = fastReplySituation;
        FastReplySituation fastReplySituation2 = new FastReplySituation("SituationTypeForwardVideo", 1, 1);
        SituationTypeForwardVideo = fastReplySituation2;
        FastReplySituation fastReplySituation3 = new FastReplySituation("SituationTypeCommandReceive", 2, 2);
        SituationTypeCommandReceive = fastReplySituation3;
        FastReplySituation fastReplySituation4 = new FastReplySituation("SituationTypeActiveFriendGreet", 3, 3);
        SituationTypeActiveFriendGreet = fastReplySituation4;
        FastReplySituation fastReplySituation5 = new FastReplySituation("SituationTypeWish", 4, 4);
        SituationTypeWish = fastReplySituation5;
        FastReplySituation fastReplySituation6 = new FastReplySituation("SituationTypeGroupOwnerActiveGuide", 5, 5);
        SituationTypeGroupOwnerActiveGuide = fastReplySituation6;
        FastReplySituation fastReplySituation7 = new FastReplySituation("SituationTypeFromFriendListSingle", 6, 8);
        SituationTypeFromFriendListSingle = fastReplySituation7;
        FastReplySituation[] fastReplySituationArr = {fastReplySituation, fastReplySituation2, fastReplySituation3, fastReplySituation4, fastReplySituation5, fastReplySituation6, fastReplySituation7};
        $VALUES = fastReplySituationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fastReplySituationArr);
    }

    public static FastReplySituation valueOf(String str) {
        return (FastReplySituation) Enum.valueOf(FastReplySituation.class, str);
    }

    public FastReplySituation(String str, int i, int i2) {
        this.situation = i2;
    }
}
