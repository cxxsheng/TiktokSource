package com.bytedance.ies.ugc.aweme.classroom.course.video.gesture;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class TrackType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TrackType[] $VALUES;
    public static final TrackType BRIGHTNESS;
    public static final TrackType SEEK;
    public static final TrackType VOLUME;

    public static EnumEntries<TrackType> getEntries() {
        return $ENTRIES;
    }

    public static TrackType[] values() {
        return (TrackType[]) $VALUES.clone();
    }

    static {
        TrackType trackType = new TrackType("SEEK", 0);
        SEEK = trackType;
        TrackType trackType2 = new TrackType("VOLUME", 1);
        VOLUME = trackType2;
        TrackType trackType3 = new TrackType("BRIGHTNESS", 2);
        BRIGHTNESS = trackType3;
        TrackType[] trackTypeArr = {trackType, trackType2, trackType3};
        $VALUES = trackTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(trackTypeArr);
    }

    public static TrackType valueOf(String str) {
        return (TrackType) Enum.valueOf(TrackType.class, str);
    }

    public TrackType(String str, int i) {
    }
}
