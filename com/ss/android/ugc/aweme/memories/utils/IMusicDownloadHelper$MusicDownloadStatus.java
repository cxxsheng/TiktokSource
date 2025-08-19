package com.ss.android.ugc.aweme.memories.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class IMusicDownloadHelper$MusicDownloadStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IMusicDownloadHelper$MusicDownloadStatus[] $VALUES;
    public static final IMusicDownloadHelper$MusicDownloadStatus DOWNING;
    public static final IMusicDownloadHelper$MusicDownloadStatus EXISTED;
    public static final IMusicDownloadHelper$MusicDownloadStatus NONE;

    public static EnumEntries<IMusicDownloadHelper$MusicDownloadStatus> getEntries() {
        return $ENTRIES;
    }

    public static IMusicDownloadHelper$MusicDownloadStatus[] values() {
        return (IMusicDownloadHelper$MusicDownloadStatus[]) $VALUES.clone();
    }

    static {
        IMusicDownloadHelper$MusicDownloadStatus iMusicDownloadHelper$MusicDownloadStatus = new IMusicDownloadHelper$MusicDownloadStatus("DOWNING", 0);
        DOWNING = iMusicDownloadHelper$MusicDownloadStatus;
        IMusicDownloadHelper$MusicDownloadStatus iMusicDownloadHelper$MusicDownloadStatus2 = new IMusicDownloadHelper$MusicDownloadStatus("EXISTED", 1);
        EXISTED = iMusicDownloadHelper$MusicDownloadStatus2;
        IMusicDownloadHelper$MusicDownloadStatus iMusicDownloadHelper$MusicDownloadStatus3 = new IMusicDownloadHelper$MusicDownloadStatus("NONE", 2);
        NONE = iMusicDownloadHelper$MusicDownloadStatus3;
        IMusicDownloadHelper$MusicDownloadStatus[] iMusicDownloadHelper$MusicDownloadStatusArr = {iMusicDownloadHelper$MusicDownloadStatus, iMusicDownloadHelper$MusicDownloadStatus2, iMusicDownloadHelper$MusicDownloadStatus3};
        $VALUES = iMusicDownloadHelper$MusicDownloadStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iMusicDownloadHelper$MusicDownloadStatusArr);
    }

    public static IMusicDownloadHelper$MusicDownloadStatus valueOf(String str) {
        return (IMusicDownloadHelper$MusicDownloadStatus) Enum.valueOf(IMusicDownloadHelper$MusicDownloadStatus.class, str);
    }

    public IMusicDownloadHelper$MusicDownloadStatus(String str, int i) {
    }
}
