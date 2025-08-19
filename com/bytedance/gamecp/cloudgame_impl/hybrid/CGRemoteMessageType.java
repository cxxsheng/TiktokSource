package com.bytedance.gamecp.cloudgame_impl.hybrid;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class CGRemoteMessageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CGRemoteMessageType[] $VALUES;
    public static final CGRemoteMessageType GAME_SDK;
    public static final CGRemoteMessageType SERVER_PUSH;
    public final int value;

    public static EnumEntries<CGRemoteMessageType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CGRemoteMessageType[] values() {
        return (CGRemoteMessageType[]) $VALUES.clone();
    }

    static {
        CGRemoteMessageType cGRemoteMessageType = new CGRemoteMessageType("GAME_SDK", 0, 0);
        GAME_SDK = cGRemoteMessageType;
        CGRemoteMessageType cGRemoteMessageType2 = new CGRemoteMessageType("SERVER_PUSH", 1, 1);
        SERVER_PUSH = cGRemoteMessageType2;
        CGRemoteMessageType[] cGRemoteMessageTypeArr = {cGRemoteMessageType, cGRemoteMessageType2};
        $VALUES = cGRemoteMessageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cGRemoteMessageTypeArr);
    }

    public static CGRemoteMessageType valueOf(String str) {
        return (CGRemoteMessageType) Enum.valueOf(CGRemoteMessageType.class, str);
    }

    public CGRemoteMessageType(String str, int i, int i2) {
        this.value = i2;
    }
}
