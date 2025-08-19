package com.ss.android.ugc.aweme.playlet.collect_guide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SeriesButtonColor {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeriesButtonColor[] $VALUES;
    public static final SeriesButtonColor LIGHT_COLOR;
    public static final SeriesButtonColor LIGHT_TO_RED_COLOR;
    public final int type;

    public static EnumEntries<SeriesButtonColor> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static SeriesButtonColor[] values() {
        return (SeriesButtonColor[]) $VALUES.clone();
    }

    static {
        SeriesButtonColor seriesButtonColor = new SeriesButtonColor("LIGHT_COLOR", 0, 1);
        LIGHT_COLOR = seriesButtonColor;
        SeriesButtonColor seriesButtonColor2 = new SeriesButtonColor("LIGHT_TO_RED_COLOR", 1, 2);
        LIGHT_TO_RED_COLOR = seriesButtonColor2;
        SeriesButtonColor[] seriesButtonColorArr = {seriesButtonColor, seriesButtonColor2};
        $VALUES = seriesButtonColorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seriesButtonColorArr);
    }

    public static SeriesButtonColor valueOf(String str) {
        return (SeriesButtonColor) Enum.valueOf(SeriesButtonColor.class, str);
    }

    public SeriesButtonColor(String str, int i, int i2) {
        this.type = i2;
    }
}
