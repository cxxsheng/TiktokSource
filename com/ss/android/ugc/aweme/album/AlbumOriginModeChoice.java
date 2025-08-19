package com.ss.android.ugc.aweme.album;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class AlbumOriginModeChoice {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlbumOriginModeChoice[] $VALUES;
    public static final AlbumOriginModeChoice CHOICE_COMPRESS;
    public static final AlbumOriginModeChoice CHOICE_DEFAULT;
    public static final AlbumOriginModeChoice CHOICE_OPTIONAL;
    public static final AlbumOriginModeChoice CHOICE_ORIGIN;
    public final int value;

    public static EnumEntries<AlbumOriginModeChoice> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AlbumOriginModeChoice[] values() {
        return (AlbumOriginModeChoice[]) $VALUES.clone();
    }

    static {
        AlbumOriginModeChoice albumOriginModeChoice = new AlbumOriginModeChoice("CHOICE_DEFAULT", 0, -1);
        CHOICE_DEFAULT = albumOriginModeChoice;
        AlbumOriginModeChoice albumOriginModeChoice2 = new AlbumOriginModeChoice("CHOICE_ORIGIN", 1, 0);
        CHOICE_ORIGIN = albumOriginModeChoice2;
        AlbumOriginModeChoice albumOriginModeChoice3 = new AlbumOriginModeChoice("CHOICE_OPTIONAL", 2, 1);
        CHOICE_OPTIONAL = albumOriginModeChoice3;
        AlbumOriginModeChoice albumOriginModeChoice4 = new AlbumOriginModeChoice("CHOICE_COMPRESS", 3, 2);
        CHOICE_COMPRESS = albumOriginModeChoice4;
        AlbumOriginModeChoice[] albumOriginModeChoiceArr = {albumOriginModeChoice, albumOriginModeChoice2, albumOriginModeChoice3, albumOriginModeChoice4};
        $VALUES = albumOriginModeChoiceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(albumOriginModeChoiceArr);
    }

    public static AlbumOriginModeChoice valueOf(String str) {
        return (AlbumOriginModeChoice) Enum.valueOf(AlbumOriginModeChoice.class, str);
    }

    public AlbumOriginModeChoice(String str, int i, int i2) {
        this.value = i2;
    }
}
