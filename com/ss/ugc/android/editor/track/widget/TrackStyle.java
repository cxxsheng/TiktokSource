package com.ss.ugc.android.editor.track.widget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class TrackStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TrackStyle[] $VALUES;
    public static final TrackStyle CLIP;
    public static final TrackStyle LINE;
    public static final TrackStyle NONE;

    public static EnumEntries<TrackStyle> getEntries() {
        return $ENTRIES;
    }

    public static TrackStyle[] values() {
        return (TrackStyle[]) $VALUES.clone();
    }

    static {
        TrackStyle trackStyle = new TrackStyle("NONE", 0);
        NONE = trackStyle;
        TrackStyle trackStyle2 = new TrackStyle("CLIP", 1);
        CLIP = trackStyle2;
        TrackStyle trackStyle3 = new TrackStyle("LINE", 2);
        LINE = trackStyle3;
        TrackStyle[] trackStyleArr = {trackStyle, trackStyle2, trackStyle3};
        $VALUES = trackStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(trackStyleArr);
    }

    public static TrackStyle valueOf(String str) {
        return (TrackStyle) Enum.valueOf(TrackStyle.class, str);
    }

    public TrackStyle(String str, int i) {
    }
}
