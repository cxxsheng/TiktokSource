package com.bytedance.gamecp.cloudgame_impl.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LiveStatusType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveStatusType[] $VALUES;
    public static final LiveStatusType NO_LIVE_ROOM;
    public static final LiveStatusType VIDEO_CLOSE_AUDIO_CLOSE;
    public static final LiveStatusType VIDEO_CLOSE_AUDIO_OPEN;
    public static final LiveStatusType VIDEO_OPEN_AUDIO_CLOSE;
    public static final LiveStatusType VIDEO_OPEN_AUDIO_OPEN;
    public final int type;

    public static EnumEntries<LiveStatusType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static LiveStatusType[] values() {
        return (LiveStatusType[]) $VALUES.clone();
    }

    static {
        LiveStatusType liveStatusType = new LiveStatusType("NO_LIVE_ROOM", 0, 0);
        NO_LIVE_ROOM = liveStatusType;
        LiveStatusType liveStatusType2 = new LiveStatusType("VIDEO_CLOSE_AUDIO_CLOSE", 1, 1);
        VIDEO_CLOSE_AUDIO_CLOSE = liveStatusType2;
        LiveStatusType liveStatusType3 = new LiveStatusType("VIDEO_CLOSE_AUDIO_OPEN", 2, 2);
        VIDEO_CLOSE_AUDIO_OPEN = liveStatusType3;
        LiveStatusType liveStatusType4 = new LiveStatusType("VIDEO_OPEN_AUDIO_CLOSE", 3, 3);
        VIDEO_OPEN_AUDIO_CLOSE = liveStatusType4;
        LiveStatusType liveStatusType5 = new LiveStatusType("VIDEO_OPEN_AUDIO_OPEN", 4, 4);
        VIDEO_OPEN_AUDIO_OPEN = liveStatusType5;
        LiveStatusType[] liveStatusTypeArr = {liveStatusType, liveStatusType2, liveStatusType3, liveStatusType4, liveStatusType5};
        $VALUES = liveStatusTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveStatusTypeArr);
    }

    public static LiveStatusType valueOf(String str) {
        return (LiveStatusType) Enum.valueOf(LiveStatusType.class, str);
    }

    public LiveStatusType(String str, int i, int i2) {
        this.type = i2;
    }
}
