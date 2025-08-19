package com.ss.android.ugc.aweme.o.share.iconstyle;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class IconShareOrientation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IconShareOrientation[] $VALUES;
    public static final IconShareOrientation HORIZONTAL;
    public static final IconShareOrientation VERTICAL;

    public static EnumEntries<IconShareOrientation> getEntries() {
        return $ENTRIES;
    }

    public static IconShareOrientation[] values() {
        return (IconShareOrientation[]) $VALUES.clone();
    }

    static {
        IconShareOrientation iconShareOrientation = new IconShareOrientation("HORIZONTAL", 0);
        HORIZONTAL = iconShareOrientation;
        IconShareOrientation iconShareOrientation2 = new IconShareOrientation("VERTICAL", 1);
        VERTICAL = iconShareOrientation2;
        IconShareOrientation[] iconShareOrientationArr = {iconShareOrientation, iconShareOrientation2};
        $VALUES = iconShareOrientationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iconShareOrientationArr);
    }

    public static IconShareOrientation valueOf(String str) {
        return (IconShareOrientation) Enum.valueOf(IconShareOrientation.class, str);
    }

    public IconShareOrientation(String str, int i) {
    }
}
