package com.bytedance.android.livesdkapi.depend.model.live;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class LiveRoomMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveRoomMode[] $VALUES;
    public static final LiveRoomMode Acquaintance;
    public static final LiveRoomMode Audio;
    public static final LiveRoomMode Media;
    public static final LiveRoomMode Normal;
    public static final LiveRoomMode Screenshot;
    public static final LiveRoomMode ThirdParty;
    public final long value;

    public static EnumEntries<LiveRoomMode> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static LiveRoomMode[] values() {
        return (LiveRoomMode[]) $VALUES.clone();
    }

    static {
        LiveRoomMode liveRoomMode = new LiveRoomMode("Normal", 0, 0L);
        Normal = liveRoomMode;
        LiveRoomMode liveRoomMode2 = new LiveRoomMode("ThirdParty", 1, 1L);
        ThirdParty = liveRoomMode2;
        LiveRoomMode liveRoomMode3 = new LiveRoomMode("Media", 2, 2L);
        Media = liveRoomMode3;
        LiveRoomMode liveRoomMode4 = new LiveRoomMode("Audio", 3, 3L);
        Audio = liveRoomMode4;
        LiveRoomMode liveRoomMode5 = new LiveRoomMode("Screenshot", 4, 4L);
        Screenshot = liveRoomMode5;
        LiveRoomMode liveRoomMode6 = new LiveRoomMode("Acquaintance", 5, 5L);
        Acquaintance = liveRoomMode6;
        LiveRoomMode[] liveRoomModeArr = {liveRoomMode, liveRoomMode2, liveRoomMode3, liveRoomMode4, liveRoomMode5, liveRoomMode6};
        $VALUES = liveRoomModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveRoomModeArr);
    }

    public static LiveRoomMode valueOf(String str) {
        return (LiveRoomMode) Enum.valueOf(LiveRoomMode.class, str);
    }

    public LiveRoomMode(String str, int i, long j) {
        this.value = j;
    }
}
