package com.bytedance.android.xr.impl.settings;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class XrGameCallType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrGameCallType[] $VALUES;
    public static final XrGameCallType AUDIO_CALL;
    public static final XrGameCallType VIDEO_CALL;
    public final int value;

    public static EnumEntries<XrGameCallType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static XrGameCallType[] values() {
        return (XrGameCallType[]) $VALUES.clone();
    }

    static {
        XrGameCallType xrGameCallType = new XrGameCallType("AUDIO_CALL", 0, 0);
        AUDIO_CALL = xrGameCallType;
        XrGameCallType xrGameCallType2 = new XrGameCallType("VIDEO_CALL", 1, 1);
        VIDEO_CALL = xrGameCallType2;
        XrGameCallType[] xrGameCallTypeArr = {xrGameCallType, xrGameCallType2};
        $VALUES = xrGameCallTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xrGameCallTypeArr);
    }

    public static XrGameCallType valueOf(String str) {
        return (XrGameCallType) Enum.valueOf(XrGameCallType.class, str);
    }

    public XrGameCallType(String str, int i, int i2) {
        this.value = i2;
    }
}
