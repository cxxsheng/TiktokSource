package com.bytedance.android.xferrari.livecore.api.v2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class StreamOptType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StreamOptType[] $VALUES;
    public static final StreamOptType AUDIO;
    public static final StreamOptType AUDIO_AND_VIDEO;
    public static final StreamOptType VIDEO;

    public static EnumEntries<StreamOptType> getEntries() {
        return $ENTRIES;
    }

    public static StreamOptType[] values() {
        return (StreamOptType[]) $VALUES.clone();
    }

    static {
        StreamOptType streamOptType = new StreamOptType("AUDIO", 0);
        AUDIO = streamOptType;
        StreamOptType streamOptType2 = new StreamOptType("VIDEO", 1);
        VIDEO = streamOptType2;
        StreamOptType streamOptType3 = new StreamOptType("AUDIO_AND_VIDEO", 2);
        AUDIO_AND_VIDEO = streamOptType3;
        StreamOptType[] streamOptTypeArr = {streamOptType, streamOptType2, streamOptType3};
        $VALUES = streamOptTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(streamOptTypeArr);
    }

    public static StreamOptType valueOf(String str) {
        return (StreamOptType) Enum.valueOf(StreamOptType.class, str);
    }

    public StreamOptType(String str, int i) {
    }
}
