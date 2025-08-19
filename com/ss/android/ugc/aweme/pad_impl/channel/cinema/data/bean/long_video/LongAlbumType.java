package com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.bean.long_video;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class LongAlbumType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LongAlbumType[] $VALUES;
    public static final LongAlbumType ANIM;
    public static final LongAlbumType CHILD;
    public static final LongAlbumType DOCUMENTARY;
    public static final LongAlbumType MOVIE;
    public static final LongAlbumType TELEPLAY;
    public static final LongAlbumType VS;
    public final int type;

    public static EnumEntries<LongAlbumType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static LongAlbumType[] values() {
        return (LongAlbumType[]) $VALUES.clone();
    }

    static {
        LongAlbumType longAlbumType = new LongAlbumType("MOVIE", 0, 1);
        MOVIE = longAlbumType;
        LongAlbumType longAlbumType2 = new LongAlbumType("TELEPLAY", 1, 2);
        TELEPLAY = longAlbumType2;
        LongAlbumType longAlbumType3 = new LongAlbumType("ANIM", 2, 3);
        ANIM = longAlbumType3;
        LongAlbumType longAlbumType4 = new LongAlbumType("VS", 3, 4);
        VS = longAlbumType4;
        LongAlbumType longAlbumType5 = new LongAlbumType("DOCUMENTARY", 4, 5);
        DOCUMENTARY = longAlbumType5;
        LongAlbumType longAlbumType6 = new LongAlbumType("CHILD", 5, 13);
        CHILD = longAlbumType6;
        LongAlbumType[] longAlbumTypeArr = {longAlbumType, longAlbumType2, longAlbumType3, longAlbumType4, longAlbumType5, longAlbumType6};
        $VALUES = longAlbumTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(longAlbumTypeArr);
    }

    public static LongAlbumType valueOf(String str) {
        return (LongAlbumType) Enum.valueOf(LongAlbumType.class, str);
    }

    public LongAlbumType(String str, int i, int i2) {
        this.type = i2;
    }
}
