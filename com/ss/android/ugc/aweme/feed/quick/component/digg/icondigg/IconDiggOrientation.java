package com.ss.android.ugc.aweme.feed.quick.component.digg.icondigg;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class IconDiggOrientation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IconDiggOrientation[] $VALUES;
    public static final IconDiggOrientation HORIZONTAL;
    public static final IconDiggOrientation VERTICAL;

    public static EnumEntries<IconDiggOrientation> getEntries() {
        return $ENTRIES;
    }

    public static IconDiggOrientation[] values() {
        return (IconDiggOrientation[]) $VALUES.clone();
    }

    static {
        IconDiggOrientation iconDiggOrientation = new IconDiggOrientation("VERTICAL", 0);
        VERTICAL = iconDiggOrientation;
        IconDiggOrientation iconDiggOrientation2 = new IconDiggOrientation("HORIZONTAL", 1);
        HORIZONTAL = iconDiggOrientation2;
        IconDiggOrientation[] iconDiggOrientationArr = {iconDiggOrientation, iconDiggOrientation2};
        $VALUES = iconDiggOrientationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iconDiggOrientationArr);
    }

    public static IconDiggOrientation valueOf(String str) {
        return (IconDiggOrientation) Enum.valueOf(IconDiggOrientation.class, str);
    }

    public IconDiggOrientation(String str, int i) {
    }
}
