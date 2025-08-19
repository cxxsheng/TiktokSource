package com.ss.android.ugc.aweme.services.social.memories.cloudalbum;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class AlbumFlag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlbumFlag[] $VALUES;
    public static final AlbumFlag FROM_CAMERA = new AlbumFlag("FROM_CAMERA", 0);

    public static final /* synthetic */ AlbumFlag[] $values() {
        return new AlbumFlag[]{FROM_CAMERA};
    }

    public static EnumEntries<AlbumFlag> getEntries() {
        return $ENTRIES;
    }

    public static AlbumFlag[] values() {
        return (AlbumFlag[]) $VALUES.clone();
    }

    static {
        AlbumFlag[] albumFlagArr$values = $values();
        $VALUES = albumFlagArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(albumFlagArr$values);
    }

    public static AlbumFlag valueOf(String str) {
        return (AlbumFlag) Enum.valueOf(AlbumFlag.class, str);
    }

    public AlbumFlag(String str, int i) {
    }
}
