package com.bytedance.android.xr.business.helper.info;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class XrDebugInfoType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrDebugInfoType[] $VALUES;
    public static final XrDebugInfoType TYPE_ALOG;
    public static final XrDebugInfoType TYPE_PARTICIPANTS;
    public static final XrDebugInfoType TYPE_PERFORMANCE;
    public static final XrDebugInfoType TYPE_ROOM;
    public static final XrDebugInfoType TYPE_SETTINGS;
    public static final XrDebugInfoType TYPE_TEST;
    public final int VALUE;

    public static EnumEntries<XrDebugInfoType> getEntries() {
        return $ENTRIES;
    }

    public final int getVALUE() {
        return this.VALUE;
    }

    public static XrDebugInfoType[] values() {
        return (XrDebugInfoType[]) $VALUES.clone();
    }

    static {
        XrDebugInfoType xrDebugInfoType = new XrDebugInfoType("TYPE_ROOM", 0, 2);
        TYPE_ROOM = xrDebugInfoType;
        XrDebugInfoType xrDebugInfoType2 = new XrDebugInfoType("TYPE_PARTICIPANTS", 1, 3);
        TYPE_PARTICIPANTS = xrDebugInfoType2;
        XrDebugInfoType xrDebugInfoType3 = new XrDebugInfoType("TYPE_SETTINGS", 2, 4);
        TYPE_SETTINGS = xrDebugInfoType3;
        XrDebugInfoType xrDebugInfoType4 = new XrDebugInfoType("TYPE_ALOG", 3, 5);
        TYPE_ALOG = xrDebugInfoType4;
        XrDebugInfoType xrDebugInfoType5 = new XrDebugInfoType("TYPE_PERFORMANCE", 4, 6);
        TYPE_PERFORMANCE = xrDebugInfoType5;
        XrDebugInfoType xrDebugInfoType6 = new XrDebugInfoType("TYPE_TEST", 5, 7);
        TYPE_TEST = xrDebugInfoType6;
        XrDebugInfoType[] xrDebugInfoTypeArr = {xrDebugInfoType, xrDebugInfoType2, xrDebugInfoType3, xrDebugInfoType4, xrDebugInfoType5, xrDebugInfoType6};
        $VALUES = xrDebugInfoTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xrDebugInfoTypeArr);
    }

    public static XrDebugInfoType valueOf(String str) {
        return (XrDebugInfoType) Enum.valueOf(XrDebugInfoType.class, str);
    }

    public XrDebugInfoType(String str, int i, int i2) {
        this.VALUE = i2;
    }
}
