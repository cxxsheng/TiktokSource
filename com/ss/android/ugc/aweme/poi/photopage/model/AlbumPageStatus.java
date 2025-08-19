package com.ss.android.ugc.aweme.poi.photopage.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class AlbumPageStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlbumPageStatus[] $VALUES;
    public static final AlbumPageStatus ERROR_REPORT;
    public static final AlbumPageStatus LOOK;
    public final int status;

    public static EnumEntries<AlbumPageStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static AlbumPageStatus[] values() {
        return (AlbumPageStatus[]) $VALUES.clone();
    }

    static {
        AlbumPageStatus albumPageStatus = new AlbumPageStatus("LOOK", 0, 0);
        LOOK = albumPageStatus;
        AlbumPageStatus albumPageStatus2 = new AlbumPageStatus("ERROR_REPORT", 1, 1);
        ERROR_REPORT = albumPageStatus2;
        AlbumPageStatus[] albumPageStatusArr = {albumPageStatus, albumPageStatus2};
        $VALUES = albumPageStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(albumPageStatusArr);
    }

    public static AlbumPageStatus valueOf(String str) {
        return (AlbumPageStatus) Enum.valueOf(AlbumPageStatus.class, str);
    }

    public AlbumPageStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
