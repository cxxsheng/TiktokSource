package com.ss.android.ugc.tools.repository.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class DownloadState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DownloadState[] $VALUES;
    public static final DownloadState FAILED;
    public static final DownloadState PENDING;
    public static final DownloadState START;
    public static final DownloadState SUCCESS;

    public static EnumEntries<DownloadState> getEntries() {
        return $ENTRIES;
    }

    public static DownloadState[] values() {
        return (DownloadState[]) $VALUES.clone();
    }

    static {
        DownloadState downloadState = new DownloadState("PENDING", 0);
        PENDING = downloadState;
        DownloadState downloadState2 = new DownloadState("START", 1);
        START = downloadState2;
        DownloadState downloadState3 = new DownloadState("SUCCESS", 2);
        SUCCESS = downloadState3;
        DownloadState downloadState4 = new DownloadState("FAILED", 3);
        FAILED = downloadState4;
        DownloadState[] downloadStateArr = {downloadState, downloadState2, downloadState3, downloadState4};
        $VALUES = downloadStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(downloadStateArr);
    }

    public static DownloadState valueOf(String str) {
        return (DownloadState) Enum.valueOf(DownloadState.class, str);
    }

    public DownloadState(String str, int i) {
    }
}
