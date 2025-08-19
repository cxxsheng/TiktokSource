package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.data;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Deprecated(message = "try to use com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardExpType")
/* loaded from: classes51.dex */
public final class NearbyLifeCardExpType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyLifeCardExpType[] $VALUES;
    public static final NearbyLifeCardExpType LIFECARD_EXP_FORCE_INSERT;
    public static final NearbyLifeCardExpType LIFECARD_EXP_RELATED_AWEME;
    public final int type;

    public static EnumEntries<NearbyLifeCardExpType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static NearbyLifeCardExpType[] values() {
        return (NearbyLifeCardExpType[]) $VALUES.clone();
    }

    static {
        NearbyLifeCardExpType nearbyLifeCardExpType = new NearbyLifeCardExpType("LIFECARD_EXP_RELATED_AWEME", 0, 0);
        LIFECARD_EXP_RELATED_AWEME = nearbyLifeCardExpType;
        NearbyLifeCardExpType nearbyLifeCardExpType2 = new NearbyLifeCardExpType("LIFECARD_EXP_FORCE_INSERT", 1, 1);
        LIFECARD_EXP_FORCE_INSERT = nearbyLifeCardExpType2;
        NearbyLifeCardExpType[] nearbyLifeCardExpTypeArr = {nearbyLifeCardExpType, nearbyLifeCardExpType2};
        $VALUES = nearbyLifeCardExpTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyLifeCardExpTypeArr);
    }

    public static NearbyLifeCardExpType valueOf(String str) {
        return (NearbyLifeCardExpType) Enum.valueOf(NearbyLifeCardExpType.class, str);
    }

    public NearbyLifeCardExpType(String str, int i, int i2) {
        this.type = i2;
    }
}
