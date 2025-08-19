package com.ss.android.ugc.aweme.o.collect.iconstyle;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class IconCollectOrientation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IconCollectOrientation[] $VALUES;
    public static final IconCollectOrientation HORIZONTAL;
    public static final IconCollectOrientation VERTICAL;

    public static EnumEntries<IconCollectOrientation> getEntries() {
        return $ENTRIES;
    }

    public static IconCollectOrientation[] values() {
        return (IconCollectOrientation[]) $VALUES.clone();
    }

    static {
        IconCollectOrientation iconCollectOrientation = new IconCollectOrientation("HORIZONTAL", 0);
        HORIZONTAL = iconCollectOrientation;
        IconCollectOrientation iconCollectOrientation2 = new IconCollectOrientation("VERTICAL", 1);
        VERTICAL = iconCollectOrientation2;
        IconCollectOrientation[] iconCollectOrientationArr = {iconCollectOrientation, iconCollectOrientation2};
        $VALUES = iconCollectOrientationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iconCollectOrientationArr);
    }

    public static IconCollectOrientation valueOf(String str) {
        return (IconCollectOrientation) Enum.valueOf(IconCollectOrientation.class, str);
    }

    public IconCollectOrientation(String str, int i) {
    }
}
