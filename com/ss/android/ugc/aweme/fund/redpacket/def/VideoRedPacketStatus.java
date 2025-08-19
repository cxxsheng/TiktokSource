package com.ss.android.ugc.aweme.fund.redpacket.def;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class VideoRedPacketStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoRedPacketStatus[] $VALUES;
    public static final VideoRedPacketStatus CANT_OPEN;
    public static final VideoRedPacketStatus DUE;
    public static final VideoRedPacketStatus HAS_RECEIVED;
    public static final VideoRedPacketStatus OVER;
    public static final VideoRedPacketStatus RECEIVE_LIMIT;
    public static final VideoRedPacketStatus UN_OPEN;
    public final int value;

    public static EnumEntries<VideoRedPacketStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static VideoRedPacketStatus[] values() {
        return (VideoRedPacketStatus[]) $VALUES.clone();
    }

    static {
        VideoRedPacketStatus videoRedPacketStatus = new VideoRedPacketStatus("UN_OPEN", 0, 0);
        UN_OPEN = videoRedPacketStatus;
        VideoRedPacketStatus videoRedPacketStatus2 = new VideoRedPacketStatus("HAS_RECEIVED", 1, 1);
        HAS_RECEIVED = videoRedPacketStatus2;
        VideoRedPacketStatus videoRedPacketStatus3 = new VideoRedPacketStatus("DUE", 2, 2);
        DUE = videoRedPacketStatus3;
        VideoRedPacketStatus videoRedPacketStatus4 = new VideoRedPacketStatus("RECEIVE_LIMIT", 3, 3);
        RECEIVE_LIMIT = videoRedPacketStatus4;
        VideoRedPacketStatus videoRedPacketStatus5 = new VideoRedPacketStatus("OVER", 4, 4);
        OVER = videoRedPacketStatus5;
        VideoRedPacketStatus videoRedPacketStatus6 = new VideoRedPacketStatus("CANT_OPEN", 5, 6);
        CANT_OPEN = videoRedPacketStatus6;
        VideoRedPacketStatus[] videoRedPacketStatusArr = {videoRedPacketStatus, videoRedPacketStatus2, videoRedPacketStatus3, videoRedPacketStatus4, videoRedPacketStatus5, videoRedPacketStatus6};
        $VALUES = videoRedPacketStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoRedPacketStatusArr);
    }

    public static VideoRedPacketStatus valueOf(String str) {
        return (VideoRedPacketStatus) Enum.valueOf(VideoRedPacketStatus.class, str);
    }

    public VideoRedPacketStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
