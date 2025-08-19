package com.bytedance.android.shopping.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class AlbumQrCodeStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlbumQrCodeStatus[] $VALUES;
    public static final AlbumQrCodeStatus CLOSE_ALBUM;
    public static final AlbumQrCodeStatus ERROR;
    public static final AlbumQrCodeStatus SUCCESS;
    public final int value;

    public static EnumEntries<AlbumQrCodeStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AlbumQrCodeStatus[] values() {
        return (AlbumQrCodeStatus[]) $VALUES.clone();
    }

    static {
        AlbumQrCodeStatus albumQrCodeStatus = new AlbumQrCodeStatus("CLOSE_ALBUM", 0, 0);
        CLOSE_ALBUM = albumQrCodeStatus;
        AlbumQrCodeStatus albumQrCodeStatus2 = new AlbumQrCodeStatus("SUCCESS", 1, 1);
        SUCCESS = albumQrCodeStatus2;
        AlbumQrCodeStatus albumQrCodeStatus3 = new AlbumQrCodeStatus("ERROR", 2, 2);
        ERROR = albumQrCodeStatus3;
        AlbumQrCodeStatus[] albumQrCodeStatusArr = {albumQrCodeStatus, albumQrCodeStatus2, albumQrCodeStatus3};
        $VALUES = albumQrCodeStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(albumQrCodeStatusArr);
    }

    public static AlbumQrCodeStatus valueOf(String str) {
        return (AlbumQrCodeStatus) Enum.valueOf(AlbumQrCodeStatus.class, str);
    }

    public AlbumQrCodeStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
