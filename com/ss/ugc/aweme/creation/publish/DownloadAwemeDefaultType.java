package com.ss.ugc.aweme.creation.publish;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class DownloadAwemeDefaultType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DownloadAwemeDefaultType[] $VALUES;
    public static final DownloadAwemeDefaultType AllowDownload;
    public static final DownloadAwemeDefaultType DenyDownload;
    public final int value;

    public static EnumEntries<DownloadAwemeDefaultType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DownloadAwemeDefaultType[] values() {
        return (DownloadAwemeDefaultType[]) $VALUES.clone();
    }

    static {
        DownloadAwemeDefaultType downloadAwemeDefaultType = new DownloadAwemeDefaultType("AllowDownload", 0, 1);
        AllowDownload = downloadAwemeDefaultType;
        DownloadAwemeDefaultType downloadAwemeDefaultType2 = new DownloadAwemeDefaultType("DenyDownload", 1, 2);
        DenyDownload = downloadAwemeDefaultType2;
        DownloadAwemeDefaultType[] downloadAwemeDefaultTypeArr = {downloadAwemeDefaultType, downloadAwemeDefaultType2};
        $VALUES = downloadAwemeDefaultTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(downloadAwemeDefaultTypeArr);
    }

    public static DownloadAwemeDefaultType valueOf(String str) {
        return (DownloadAwemeDefaultType) Enum.valueOf(DownloadAwemeDefaultType.class, str);
    }

    public DownloadAwemeDefaultType(String str, int i, int i2) {
        this.value = i2;
    }
}
