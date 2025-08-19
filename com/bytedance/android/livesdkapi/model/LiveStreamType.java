package com.bytedance.android.livesdkapi.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class LiveStreamType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveStreamType[] $VALUES;
    public static final LiveStreamType VIDEO = new LiveStreamType("VIDEO", 0);
    public static final LiveStreamType AUDIO = new LiveStreamType("AUDIO", 1);
    public static final LiveStreamType UNDEFINED = new LiveStreamType("UNDEFINED", 2);

    public static final /* synthetic */ LiveStreamType[] $values() {
        return new LiveStreamType[]{VIDEO, AUDIO, UNDEFINED};
    }

    public static EnumEntries<LiveStreamType> getEntries() {
        return $ENTRIES;
    }

    public static LiveStreamType[] values() {
        return (LiveStreamType[]) $VALUES.clone();
    }

    static {
        LiveStreamType[] liveStreamTypeArr$values = $values();
        $VALUES = liveStreamTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(liveStreamTypeArr$values);
    }

    public static LiveStreamType valueOf(String str) {
        return (LiveStreamType) Enum.valueOf(LiveStreamType.class, str);
    }

    public LiveStreamType(String str, int i) {
    }
}
