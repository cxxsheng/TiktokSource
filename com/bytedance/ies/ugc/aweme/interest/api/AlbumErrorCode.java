package com.bytedance.ies.ugc.aweme.interest.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class AlbumErrorCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlbumErrorCode[] $VALUES;
    public static final AlbumErrorCode ACTIVITY_INVALID;
    public final int value = 11003;

    public static EnumEntries<AlbumErrorCode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AlbumErrorCode[] values() {
        return (AlbumErrorCode[]) $VALUES.clone();
    }

    static {
        AlbumErrorCode albumErrorCode = new AlbumErrorCode();
        ACTIVITY_INVALID = albumErrorCode;
        AlbumErrorCode[] albumErrorCodeArr = {albumErrorCode};
        $VALUES = albumErrorCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(albumErrorCodeArr);
    }

    public static AlbumErrorCode valueOf(String str) {
        return (AlbumErrorCode) Enum.valueOf(AlbumErrorCode.class, str);
    }
}
