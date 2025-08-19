package com.ss.android.ugc.aweme.live;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class ShortVideoRoomType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShortVideoRoomType[] $VALUES;
    public static final ShortVideoRoomType ACQUAINTANCE_PRIVETE;
    public static final ShortVideoRoomType ACQUAINTANCE_PUBLIC;
    public static final ShortVideoRoomType NORMAL_ROOM;
    public final int value;

    public static EnumEntries<ShortVideoRoomType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ShortVideoRoomType[] values() {
        return (ShortVideoRoomType[]) $VALUES.clone();
    }

    static {
        ShortVideoRoomType shortVideoRoomType = new ShortVideoRoomType("NORMAL_ROOM", 0, 0);
        NORMAL_ROOM = shortVideoRoomType;
        ShortVideoRoomType shortVideoRoomType2 = new ShortVideoRoomType("ACQUAINTANCE_PRIVETE", 1, 1);
        ACQUAINTANCE_PRIVETE = shortVideoRoomType2;
        ShortVideoRoomType shortVideoRoomType3 = new ShortVideoRoomType("ACQUAINTANCE_PUBLIC", 2, 2);
        ACQUAINTANCE_PUBLIC = shortVideoRoomType3;
        ShortVideoRoomType[] shortVideoRoomTypeArr = {shortVideoRoomType, shortVideoRoomType2, shortVideoRoomType3};
        $VALUES = shortVideoRoomTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shortVideoRoomTypeArr);
    }

    public static ShortVideoRoomType valueOf(String str) {
        return (ShortVideoRoomType) Enum.valueOf(ShortVideoRoomType.class, str);
    }

    public ShortVideoRoomType(String str, int i, int i2) {
        this.value = i2;
    }
}
