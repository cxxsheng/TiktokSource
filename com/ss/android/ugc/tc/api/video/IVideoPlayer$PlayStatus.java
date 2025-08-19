package com.ss.android.ugc.tc.api.video;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class IVideoPlayer$PlayStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IVideoPlayer$PlayStatus[] $VALUES;
    public static final IVideoPlayer$PlayStatus ERROR;
    public static final IVideoPlayer$PlayStatus LOADING;
    public static final IVideoPlayer$PlayStatus PAUSED;
    public static final IVideoPlayer$PlayStatus PLAYING;
    public static final IVideoPlayer$PlayStatus STOPPED;
    public static final IVideoPlayer$PlayStatus UNKNOWN;
    public final int status;

    public static EnumEntries<IVideoPlayer$PlayStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static IVideoPlayer$PlayStatus[] values() {
        return (IVideoPlayer$PlayStatus[]) $VALUES.clone();
    }

    static {
        IVideoPlayer$PlayStatus iVideoPlayer$PlayStatus = new IVideoPlayer$PlayStatus("UNKNOWN", 0, 0);
        UNKNOWN = iVideoPlayer$PlayStatus;
        IVideoPlayer$PlayStatus iVideoPlayer$PlayStatus2 = new IVideoPlayer$PlayStatus("LOADING", 1, 1);
        LOADING = iVideoPlayer$PlayStatus2;
        IVideoPlayer$PlayStatus iVideoPlayer$PlayStatus3 = new IVideoPlayer$PlayStatus("PLAYING", 2, 2);
        PLAYING = iVideoPlayer$PlayStatus3;
        IVideoPlayer$PlayStatus iVideoPlayer$PlayStatus4 = new IVideoPlayer$PlayStatus("PAUSED", 3, 3);
        PAUSED = iVideoPlayer$PlayStatus4;
        IVideoPlayer$PlayStatus iVideoPlayer$PlayStatus5 = new IVideoPlayer$PlayStatus("STOPPED", 4, 4);
        STOPPED = iVideoPlayer$PlayStatus5;
        IVideoPlayer$PlayStatus iVideoPlayer$PlayStatus6 = new IVideoPlayer$PlayStatus("ERROR", 5, 5);
        ERROR = iVideoPlayer$PlayStatus6;
        IVideoPlayer$PlayStatus[] iVideoPlayer$PlayStatusArr = {iVideoPlayer$PlayStatus, iVideoPlayer$PlayStatus2, iVideoPlayer$PlayStatus3, iVideoPlayer$PlayStatus4, iVideoPlayer$PlayStatus5, iVideoPlayer$PlayStatus6};
        $VALUES = iVideoPlayer$PlayStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iVideoPlayer$PlayStatusArr);
    }

    public static IVideoPlayer$PlayStatus valueOf(String str) {
        return (IVideoPlayer$PlayStatus) Enum.valueOf(IVideoPlayer$PlayStatus.class, str);
    }

    public IVideoPlayer$PlayStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
