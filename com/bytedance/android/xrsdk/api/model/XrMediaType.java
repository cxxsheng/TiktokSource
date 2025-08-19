package com.bytedance.android.xrsdk.api.model;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class XrMediaType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrMediaType[] $VALUES;
    public static final XrMediaType AUDIO;
    public static final XrMediaType CO_PLAY_GAME;
    public static final XrMediaType CO_PLAY_WATCH;
    public static final XrMediaType INVALID;
    public static final XrMediaType VIDEO;
    public final String value;

    public static EnumEntries<XrMediaType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static XrMediaType[] values() {
        return (XrMediaType[]) $VALUES.clone();
    }

    static {
        XrMediaType xrMediaType = new XrMediaType("AUDIO", 0, "audio");
        AUDIO = xrMediaType;
        XrMediaType xrMediaType2 = new XrMediaType("VIDEO", 1, UGCMonitor.TYPE_VIDEO);
        VIDEO = xrMediaType2;
        XrMediaType xrMediaType3 = new XrMediaType("CO_PLAY_WATCH", 2, "co_play_watch");
        CO_PLAY_WATCH = xrMediaType3;
        XrMediaType xrMediaType4 = new XrMediaType("CO_PLAY_GAME", 3, "co_play_game");
        CO_PLAY_GAME = xrMediaType4;
        XrMediaType xrMediaType5 = new XrMediaType("INVALID", 4, "invalid");
        INVALID = xrMediaType5;
        XrMediaType[] xrMediaTypeArr = {xrMediaType, xrMediaType2, xrMediaType3, xrMediaType4, xrMediaType5};
        $VALUES = xrMediaTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xrMediaTypeArr);
    }

    public static XrMediaType valueOf(String str) {
        return (XrMediaType) Enum.valueOf(XrMediaType.class, str);
    }

    public XrMediaType(String str, int i, String str2) {
        this.value = str2;
    }
}
