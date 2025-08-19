package com.ss.ugc.android.editor.base.theme.resource;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class DownloadIconPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DownloadIconPosition[] $VALUES;
    public static final DownloadIconPosition RIGHT_BOTTOM;
    public static final DownloadIconPosition RIGHT_TOP;

    public static EnumEntries<DownloadIconPosition> getEntries() {
        return $ENTRIES;
    }

    public static DownloadIconPosition[] values() {
        return (DownloadIconPosition[]) $VALUES.clone();
    }

    static {
        DownloadIconPosition downloadIconPosition = new DownloadIconPosition("RIGHT_TOP", 0);
        RIGHT_TOP = downloadIconPosition;
        DownloadIconPosition downloadIconPosition2 = new DownloadIconPosition("RIGHT_BOTTOM", 1);
        RIGHT_BOTTOM = downloadIconPosition2;
        DownloadIconPosition[] downloadIconPositionArr = {downloadIconPosition, downloadIconPosition2};
        $VALUES = downloadIconPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(downloadIconPositionArr);
    }

    public static DownloadIconPosition valueOf(String str) {
        return (DownloadIconPosition) Enum.valueOf(DownloadIconPosition.class, str);
    }

    public DownloadIconPosition(String str, int i) {
    }
}
