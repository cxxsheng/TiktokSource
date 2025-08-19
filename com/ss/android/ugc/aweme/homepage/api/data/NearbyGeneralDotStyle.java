package com.ss.android.ugc.aweme.homepage.api.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class NearbyGeneralDotStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyGeneralDotStyle[] $VALUES;
    public static final NearbyGeneralDotStyle STYLE_COUNT;
    public static final NearbyGeneralDotStyle STYLE_NORMAL;
    public static final NearbyGeneralDotStyle STYLE_TEXT;
    public final int value;

    public static EnumEntries<NearbyGeneralDotStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static NearbyGeneralDotStyle[] values() {
        return (NearbyGeneralDotStyle[]) $VALUES.clone();
    }

    static {
        NearbyGeneralDotStyle nearbyGeneralDotStyle = new NearbyGeneralDotStyle("STYLE_NORMAL", 0, 1);
        STYLE_NORMAL = nearbyGeneralDotStyle;
        NearbyGeneralDotStyle nearbyGeneralDotStyle2 = new NearbyGeneralDotStyle("STYLE_COUNT", 1, 2);
        STYLE_COUNT = nearbyGeneralDotStyle2;
        NearbyGeneralDotStyle nearbyGeneralDotStyle3 = new NearbyGeneralDotStyle("STYLE_TEXT", 2, 3);
        STYLE_TEXT = nearbyGeneralDotStyle3;
        NearbyGeneralDotStyle[] nearbyGeneralDotStyleArr = {nearbyGeneralDotStyle, nearbyGeneralDotStyle2, nearbyGeneralDotStyle3};
        $VALUES = nearbyGeneralDotStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyGeneralDotStyleArr);
    }

    public static NearbyGeneralDotStyle valueOf(String str) {
        return (NearbyGeneralDotStyle) Enum.valueOf(NearbyGeneralDotStyle.class, str);
    }

    public NearbyGeneralDotStyle(String str, int i, int i2) {
        this.value = i2;
    }
}
