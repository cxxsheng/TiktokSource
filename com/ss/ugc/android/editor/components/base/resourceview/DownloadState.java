package com.ss.ugc.android.editor.components.base.resourceview;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class DownloadState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DownloadState[] $VALUES;
    public static final DownloadState INIT;
    public static final DownloadState LOADING;
    public static final DownloadState SUCCESS;

    public static EnumEntries<DownloadState> getEntries() {
        return $ENTRIES;
    }

    public static DownloadState[] values() {
        return (DownloadState[]) $VALUES.clone();
    }

    static {
        DownloadState downloadState = new DownloadState("INIT", 0);
        INIT = downloadState;
        DownloadState downloadState2 = new DownloadState("LOADING", 1);
        LOADING = downloadState2;
        DownloadState downloadState3 = new DownloadState("SUCCESS", 2);
        SUCCESS = downloadState3;
        DownloadState[] downloadStateArr = {downloadState, downloadState2, downloadState3};
        $VALUES = downloadStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(downloadStateArr);
    }

    public static DownloadState valueOf(String str) {
        return (DownloadState) Enum.valueOf(DownloadState.class, str);
    }

    public DownloadState(String str, int i) {
    }
}
