package com.ss.android.ugc.aweme.im.sdk.xrtc;

import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class XrtcChatRoomEnterFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrtcChatRoomEnterFrom[] $VALUES;
    public static final XrtcChatRoomEnterFrom CHAT_CARD;
    public static final XrtcChatRoomEnterFrom COMMAND;
    public static final XrtcChatRoomEnterFrom IN_APP_PUSH;
    public static final XrtcChatRoomEnterFrom OUT_APP_PUSH;
    public final String value;

    public static EnumEntries<XrtcChatRoomEnterFrom> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static XrtcChatRoomEnterFrom[] values() {
        return (XrtcChatRoomEnterFrom[]) $VALUES.clone();
    }

    static {
        XrtcChatRoomEnterFrom xrtcChatRoomEnterFrom = new XrtcChatRoomEnterFrom("CHAT_CARD", 0, "chat_card");
        CHAT_CARD = xrtcChatRoomEnterFrom;
        XrtcChatRoomEnterFrom xrtcChatRoomEnterFrom2 = new XrtcChatRoomEnterFrom("OUT_APP_PUSH", 1, "out_app_push");
        OUT_APP_PUSH = xrtcChatRoomEnterFrom2;
        XrtcChatRoomEnterFrom xrtcChatRoomEnterFrom3 = new XrtcChatRoomEnterFrom("IN_APP_PUSH", 2, "in_app_push");
        IN_APP_PUSH = xrtcChatRoomEnterFrom3;
        XrtcChatRoomEnterFrom xrtcChatRoomEnterFrom4 = new XrtcChatRoomEnterFrom("COMMAND", 3, MiPushCommandMessage.KEY_COMMAND);
        COMMAND = xrtcChatRoomEnterFrom4;
        XrtcChatRoomEnterFrom[] xrtcChatRoomEnterFromArr = {xrtcChatRoomEnterFrom, xrtcChatRoomEnterFrom2, xrtcChatRoomEnterFrom3, xrtcChatRoomEnterFrom4};
        $VALUES = xrtcChatRoomEnterFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xrtcChatRoomEnterFromArr);
    }

    public static XrtcChatRoomEnterFrom valueOf(String str) {
        return (XrtcChatRoomEnterFrom) Enum.valueOf(XrtcChatRoomEnterFrom.class, str);
    }

    public XrtcChatRoomEnterFrom(String str, int i, String str2) {
        this.value = str2;
    }
}
