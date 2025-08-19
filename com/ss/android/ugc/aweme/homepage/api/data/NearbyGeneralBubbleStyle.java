package com.ss.android.ugc.aweme.homepage.api.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class NearbyGeneralBubbleStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyGeneralBubbleStyle[] $VALUES;
    public static final NearbyGeneralBubbleStyle STYLE_DEFAULT;
    public static final NearbyGeneralBubbleStyle STYLE_ICON_TEXT;
    public static final NearbyGeneralBubbleStyle STYLE_IMG_TEXT;
    public final int value;

    public static EnumEntries<NearbyGeneralBubbleStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static NearbyGeneralBubbleStyle[] values() {
        return (NearbyGeneralBubbleStyle[]) $VALUES.clone();
    }

    static {
        NearbyGeneralBubbleStyle nearbyGeneralBubbleStyle = new NearbyGeneralBubbleStyle("STYLE_DEFAULT", 0, 1);
        STYLE_DEFAULT = nearbyGeneralBubbleStyle;
        NearbyGeneralBubbleStyle nearbyGeneralBubbleStyle2 = new NearbyGeneralBubbleStyle("STYLE_IMG_TEXT", 1, 2);
        STYLE_IMG_TEXT = nearbyGeneralBubbleStyle2;
        NearbyGeneralBubbleStyle nearbyGeneralBubbleStyle3 = new NearbyGeneralBubbleStyle("STYLE_ICON_TEXT", 2, 3);
        STYLE_ICON_TEXT = nearbyGeneralBubbleStyle3;
        NearbyGeneralBubbleStyle[] nearbyGeneralBubbleStyleArr = {nearbyGeneralBubbleStyle, nearbyGeneralBubbleStyle2, nearbyGeneralBubbleStyle3};
        $VALUES = nearbyGeneralBubbleStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyGeneralBubbleStyleArr);
    }

    public static NearbyGeneralBubbleStyle valueOf(String str) {
        return (NearbyGeneralBubbleStyle) Enum.valueOf(NearbyGeneralBubbleStyle.class, str);
    }

    public NearbyGeneralBubbleStyle(String str, int i, int i2) {
        this.value = i2;
    }
}
