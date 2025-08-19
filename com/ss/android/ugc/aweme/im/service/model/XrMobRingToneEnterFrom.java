package com.ss.android.ugc.aweme.im.service.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class XrMobRingToneEnterFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrMobRingToneEnterFrom[] $VALUES;
    public static final XrMobRingToneEnterFrom CHAT;
    public static final XrMobRingToneEnterFrom CHAT_CALL_DETAIL;
    public static final XrMobRingToneEnterFrom CHAT_HALF;
    public static final XrMobRingToneEnterFrom SETTING_CHAT_AND_CALL;
    public final String value;

    public static EnumEntries<XrMobRingToneEnterFrom> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static XrMobRingToneEnterFrom[] values() {
        return (XrMobRingToneEnterFrom[]) $VALUES.clone();
    }

    static {
        XrMobRingToneEnterFrom xrMobRingToneEnterFrom = new XrMobRingToneEnterFrom("CHAT", 0, "chat");
        CHAT = xrMobRingToneEnterFrom;
        XrMobRingToneEnterFrom xrMobRingToneEnterFrom2 = new XrMobRingToneEnterFrom("CHAT_HALF", 1, "chat_half");
        CHAT_HALF = xrMobRingToneEnterFrom2;
        XrMobRingToneEnterFrom xrMobRingToneEnterFrom3 = new XrMobRingToneEnterFrom("CHAT_CALL_DETAIL", 2, "chat_call_detail");
        CHAT_CALL_DETAIL = xrMobRingToneEnterFrom3;
        XrMobRingToneEnterFrom xrMobRingToneEnterFrom4 = new XrMobRingToneEnterFrom("SETTING_CHAT_AND_CALL", 3, "setting_chat_and_call");
        SETTING_CHAT_AND_CALL = xrMobRingToneEnterFrom4;
        XrMobRingToneEnterFrom[] xrMobRingToneEnterFromArr = {xrMobRingToneEnterFrom, xrMobRingToneEnterFrom2, xrMobRingToneEnterFrom3, xrMobRingToneEnterFrom4};
        $VALUES = xrMobRingToneEnterFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xrMobRingToneEnterFromArr);
    }

    public static XrMobRingToneEnterFrom valueOf(String str) {
        return (XrMobRingToneEnterFrom) Enum.valueOf(XrMobRingToneEnterFrom.class, str);
    }

    public XrMobRingToneEnterFrom(String str, int i, String str2) {
        this.value = str2;
    }
}
