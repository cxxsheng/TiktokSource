package com.ss.android.ugc.aweme.poi.player.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PoiVideoStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PoiVideoStyle[] $VALUES;
    public static final PoiVideoStyle VIDEO_STYLE_LYNX;
    public final int style = 0;

    public static EnumEntries<PoiVideoStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getStyle() {
        return this.style;
    }

    public static PoiVideoStyle[] values() {
        return (PoiVideoStyle[]) $VALUES.clone();
    }

    static {
        PoiVideoStyle poiVideoStyle = new PoiVideoStyle();
        VIDEO_STYLE_LYNX = poiVideoStyle;
        PoiVideoStyle[] poiVideoStyleArr = {poiVideoStyle};
        $VALUES = poiVideoStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(poiVideoStyleArr);
    }

    public static PoiVideoStyle valueOf(String str) {
        return (PoiVideoStyle) Enum.valueOf(PoiVideoStyle.class, str);
    }
}
