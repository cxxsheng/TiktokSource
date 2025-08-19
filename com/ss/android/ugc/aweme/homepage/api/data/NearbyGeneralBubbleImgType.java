package com.ss.android.ugc.aweme.homepage.api.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class NearbyGeneralBubbleImgType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyGeneralBubbleImgType[] $VALUES;
    public static final NearbyGeneralBubbleImgType TYPE_CIRCLE;
    public static final NearbyGeneralBubbleImgType TYPE_RECTANGLE;
    public final int value;

    public static EnumEntries<NearbyGeneralBubbleImgType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static NearbyGeneralBubbleImgType[] values() {
        return (NearbyGeneralBubbleImgType[]) $VALUES.clone();
    }

    static {
        NearbyGeneralBubbleImgType nearbyGeneralBubbleImgType = new NearbyGeneralBubbleImgType("TYPE_RECTANGLE", 0, 0);
        TYPE_RECTANGLE = nearbyGeneralBubbleImgType;
        NearbyGeneralBubbleImgType nearbyGeneralBubbleImgType2 = new NearbyGeneralBubbleImgType("TYPE_CIRCLE", 1, 1);
        TYPE_CIRCLE = nearbyGeneralBubbleImgType2;
        NearbyGeneralBubbleImgType[] nearbyGeneralBubbleImgTypeArr = {nearbyGeneralBubbleImgType, nearbyGeneralBubbleImgType2};
        $VALUES = nearbyGeneralBubbleImgTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyGeneralBubbleImgTypeArr);
    }

    public static NearbyGeneralBubbleImgType valueOf(String str) {
        return (NearbyGeneralBubbleImgType) Enum.valueOf(NearbyGeneralBubbleImgType.class, str);
    }

    public NearbyGeneralBubbleImgType(String str, int i, int i2) {
        this.value = i2;
    }
}
