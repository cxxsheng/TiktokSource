package com.ss.android.ugc.aweme.dsp.luna.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class DownLoadBtnClickArea {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DownLoadBtnClickArea[] $VALUES;
    public static final DownLoadBtnClickArea DOWNLOAD;
    public static final DownLoadBtnClickArea DOWNLOAD_ADJUST;
    public static final DownLoadBtnClickArea DOWNLOAD_PAUSE;
    public static final DownLoadBtnClickArea DURATION_DOWNLOAD;
    public static final DownLoadBtnClickArea INSTALLING;
    public static final DownLoadBtnClickArea RETRY_DOWNLOAD;
    public final String value;

    public static EnumEntries<DownLoadBtnClickArea> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static DownLoadBtnClickArea[] values() {
        return (DownLoadBtnClickArea[]) $VALUES.clone();
    }

    static {
        DownLoadBtnClickArea downLoadBtnClickArea = new DownLoadBtnClickArea("DOWNLOAD", 0, "download");
        DOWNLOAD = downLoadBtnClickArea;
        DownLoadBtnClickArea downLoadBtnClickArea2 = new DownLoadBtnClickArea("DOWNLOAD_PAUSE", 1, "download_pause");
        DOWNLOAD_PAUSE = downLoadBtnClickArea2;
        DownLoadBtnClickArea downLoadBtnClickArea3 = new DownLoadBtnClickArea("DURATION_DOWNLOAD", 2, "duration_download");
        DURATION_DOWNLOAD = downLoadBtnClickArea3;
        DownLoadBtnClickArea downLoadBtnClickArea4 = new DownLoadBtnClickArea("INSTALLING", 3, "installing");
        INSTALLING = downLoadBtnClickArea4;
        DownLoadBtnClickArea downLoadBtnClickArea5 = new DownLoadBtnClickArea("RETRY_DOWNLOAD", 4, "retry_download");
        RETRY_DOWNLOAD = downLoadBtnClickArea5;
        DownLoadBtnClickArea downLoadBtnClickArea6 = new DownLoadBtnClickArea("DOWNLOAD_ADJUST", 5, "download_adjust");
        DOWNLOAD_ADJUST = downLoadBtnClickArea6;
        DownLoadBtnClickArea[] downLoadBtnClickAreaArr = {downLoadBtnClickArea, downLoadBtnClickArea2, downLoadBtnClickArea3, downLoadBtnClickArea4, downLoadBtnClickArea5, downLoadBtnClickArea6};
        $VALUES = downLoadBtnClickAreaArr;
        $ENTRIES = EnumEntriesKt.enumEntries(downLoadBtnClickAreaArr);
    }

    public static DownLoadBtnClickArea valueOf(String str) {
        return (DownLoadBtnClickArea) Enum.valueOf(DownLoadBtnClickArea.class, str);
    }

    public DownLoadBtnClickArea(String str, int i, String str2) {
        this.value = str2;
    }
}
