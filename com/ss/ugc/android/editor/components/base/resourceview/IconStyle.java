package com.ss.ugc.android.editor.components.base.resourceview;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class IconStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IconStyle[] $VALUES;
    public static final IconStyle DRAWABLE;
    public static final IconStyle IMAGE;
    public static final IconStyle TEXT;
    public static final IconStyle VIDEO_FRAME;

    public static EnumEntries<IconStyle> getEntries() {
        return $ENTRIES;
    }

    public static IconStyle[] values() {
        return (IconStyle[]) $VALUES.clone();
    }

    static {
        IconStyle iconStyle = new IconStyle("IMAGE", 0);
        IMAGE = iconStyle;
        IconStyle iconStyle2 = new IconStyle("TEXT", 1);
        TEXT = iconStyle2;
        IconStyle iconStyle3 = new IconStyle("VIDEO_FRAME", 2);
        VIDEO_FRAME = iconStyle3;
        IconStyle iconStyle4 = new IconStyle("DRAWABLE", 3);
        DRAWABLE = iconStyle4;
        IconStyle[] iconStyleArr = {iconStyle, iconStyle2, iconStyle3, iconStyle4};
        $VALUES = iconStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iconStyleArr);
    }

    public static IconStyle valueOf(String str) {
        return (IconStyle) Enum.valueOf(IconStyle.class, str);
    }

    public IconStyle(String str, int i) {
    }
}
