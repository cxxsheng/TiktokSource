package com.bytedance.android.xrsdk.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class XrChatMsgType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrChatMsgType[] $VALUES;
    public static final XrChatMsgType INTERACTIVE_EMOJI;
    public static final XrChatMsgType TEXT;
    public static final XrChatMsgType UNKNOWN;
    public final int value;

    public static EnumEntries<XrChatMsgType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static XrChatMsgType[] values() {
        return (XrChatMsgType[]) $VALUES.clone();
    }

    static {
        XrChatMsgType xrChatMsgType = new XrChatMsgType("UNKNOWN", 0, -1);
        UNKNOWN = xrChatMsgType;
        XrChatMsgType xrChatMsgType2 = new XrChatMsgType("TEXT", 1, 7);
        TEXT = xrChatMsgType2;
        XrChatMsgType xrChatMsgType3 = new XrChatMsgType("INTERACTIVE_EMOJI", 2, 5);
        INTERACTIVE_EMOJI = xrChatMsgType3;
        XrChatMsgType[] xrChatMsgTypeArr = {xrChatMsgType, xrChatMsgType2, xrChatMsgType3};
        $VALUES = xrChatMsgTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xrChatMsgTypeArr);
    }

    public static XrChatMsgType valueOf(String str) {
        return (XrChatMsgType) Enum.valueOf(XrChatMsgType.class, str);
    }

    public XrChatMsgType(String str, int i, int i2) {
        this.value = i2;
    }
}
