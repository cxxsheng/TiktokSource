package com.bytedance.android.livesdkapi.message.minigame;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class MiniGameMessageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MiniGameMessageType[] $VALUES;
    public static final MiniGameMessageType CHAT;
    public static final MiniGameMessageType CONTROL;
    public static final MiniGameMessageType FANS_CLUB;
    public static final MiniGameMessageType GIFT;
    public static final MiniGameMessageType GIFT_GROUP;
    public static final MiniGameMessageType LIKE;
    public static final MiniGameMessageType MEMBER;
    public static final MiniGameMessageType REMIND;
    public static final MiniGameMessageType ROOM;
    public static final MiniGameMessageType SOCIAL;
    public final int code;

    public static EnumEntries<MiniGameMessageType> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static MiniGameMessageType[] values() {
        return (MiniGameMessageType[]) $VALUES.clone();
    }

    static {
        MiniGameMessageType miniGameMessageType = new MiniGameMessageType("CHAT", 0, 1);
        CHAT = miniGameMessageType;
        MiniGameMessageType miniGameMessageType2 = new MiniGameMessageType("GIFT", 1, 2);
        GIFT = miniGameMessageType2;
        MiniGameMessageType miniGameMessageType3 = new MiniGameMessageType("GIFT_GROUP", 2, 3);
        GIFT_GROUP = miniGameMessageType3;
        MiniGameMessageType miniGameMessageType4 = new MiniGameMessageType("REMIND", 3, 4);
        REMIND = miniGameMessageType4;
        MiniGameMessageType miniGameMessageType5 = new MiniGameMessageType("CONTROL", 4, 5);
        CONTROL = miniGameMessageType5;
        MiniGameMessageType miniGameMessageType6 = new MiniGameMessageType("MEMBER", 5, 6);
        MEMBER = miniGameMessageType6;
        MiniGameMessageType miniGameMessageType7 = new MiniGameMessageType("FANS_CLUB", 6, 7);
        FANS_CLUB = miniGameMessageType7;
        MiniGameMessageType miniGameMessageType8 = new MiniGameMessageType("ROOM", 7, 8);
        ROOM = miniGameMessageType8;
        MiniGameMessageType miniGameMessageType9 = new MiniGameMessageType("SOCIAL", 8, 9);
        SOCIAL = miniGameMessageType9;
        MiniGameMessageType miniGameMessageType10 = new MiniGameMessageType("LIKE", 9, 10);
        LIKE = miniGameMessageType10;
        MiniGameMessageType[] miniGameMessageTypeArr = {miniGameMessageType, miniGameMessageType2, miniGameMessageType3, miniGameMessageType4, miniGameMessageType5, miniGameMessageType6, miniGameMessageType7, miniGameMessageType8, miniGameMessageType9, miniGameMessageType10};
        $VALUES = miniGameMessageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(miniGameMessageTypeArr);
    }

    public static MiniGameMessageType valueOf(String str) {
        return (MiniGameMessageType) Enum.valueOf(MiniGameMessageType.class, str);
    }

    public MiniGameMessageType(String str, int i, int i2) {
        this.code = i2;
    }
}
