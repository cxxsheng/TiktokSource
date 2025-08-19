package com.ss.android.ugc.tools.effectplatform.api;

import X.C287160B7f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class DownloadUIState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DownloadUIState[] $VALUES;
    public static final C287160B7f Companion;
    public static final DownloadUIState DOWNLOADED;
    public static final DownloadUIState DOWNLOADING;
    public static final DownloadUIState NOT_DOWNLOAD;

    public static EnumEntries<DownloadUIState> getEntries() {
        return $ENTRIES;
    }

    public static DownloadUIState[] values() {
        return (DownloadUIState[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0B7f] */
    static {
        DownloadUIState downloadUIState = new DownloadUIState("DOWNLOADED", 0);
        DOWNLOADED = downloadUIState;
        DownloadUIState downloadUIState2 = new DownloadUIState("NOT_DOWNLOAD", 1);
        NOT_DOWNLOAD = downloadUIState2;
        DownloadUIState downloadUIState3 = new DownloadUIState("DOWNLOADING", 2);
        DOWNLOADING = downloadUIState3;
        DownloadUIState[] downloadUIStateArr = {downloadUIState, downloadUIState2, downloadUIState3};
        $VALUES = downloadUIStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(downloadUIStateArr);
        Companion = new Object() { // from class: X.0B7f
        };
    }

    public static DownloadUIState valueOf(String str) {
        return (DownloadUIState) Enum.valueOf(DownloadUIState.class, str);
    }

    public DownloadUIState(String str, int i) {
    }
}
