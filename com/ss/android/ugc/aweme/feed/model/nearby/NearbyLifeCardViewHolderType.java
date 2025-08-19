package com.ss.android.ugc.aweme.feed.model.nearby;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class NearbyLifeCardViewHolderType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyLifeCardViewHolderType[] $VALUES;
    public static final NearbyLifeCardViewHolderType VIEW_HOLDER_MUSIC;
    public static final NearbyLifeCardViewHolderType VIEW_HOLDER_VIDEO;
    public final int type;

    public static EnumEntries<NearbyLifeCardViewHolderType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static NearbyLifeCardViewHolderType[] values() {
        return (NearbyLifeCardViewHolderType[]) $VALUES.clone();
    }

    static {
        NearbyLifeCardViewHolderType nearbyLifeCardViewHolderType = new NearbyLifeCardViewHolderType("VIEW_HOLDER_MUSIC", 0, 0);
        VIEW_HOLDER_MUSIC = nearbyLifeCardViewHolderType;
        NearbyLifeCardViewHolderType nearbyLifeCardViewHolderType2 = new NearbyLifeCardViewHolderType("VIEW_HOLDER_VIDEO", 1, 1);
        VIEW_HOLDER_VIDEO = nearbyLifeCardViewHolderType2;
        NearbyLifeCardViewHolderType[] nearbyLifeCardViewHolderTypeArr = {nearbyLifeCardViewHolderType, nearbyLifeCardViewHolderType2};
        $VALUES = nearbyLifeCardViewHolderTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyLifeCardViewHolderTypeArr);
    }

    public static NearbyLifeCardViewHolderType valueOf(String str) {
        return (NearbyLifeCardViewHolderType) Enum.valueOf(NearbyLifeCardViewHolderType.class, str);
    }

    public NearbyLifeCardViewHolderType(String str, int i, int i2) {
        this.type = i2;
    }
}
