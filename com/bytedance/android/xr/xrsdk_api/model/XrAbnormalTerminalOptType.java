package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class XrAbnormalTerminalOptType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrAbnormalTerminalOptType[] $VALUES;
    public static final XrAbnormalTerminalOptType INTERRUPT_END;
    public static final XrAbnormalTerminalOptType INTERRUPT_START;
    public static final XrAbnormalTerminalOptType INVALID;
    public final int optInt;

    public static EnumEntries<XrAbnormalTerminalOptType> getEntries() {
        return $ENTRIES;
    }

    public final int getOptInt() {
        return this.optInt;
    }

    public static XrAbnormalTerminalOptType[] values() {
        return (XrAbnormalTerminalOptType[]) $VALUES.clone();
    }

    static {
        XrAbnormalTerminalOptType xrAbnormalTerminalOptType = new XrAbnormalTerminalOptType("INVALID", 0, 0);
        INVALID = xrAbnormalTerminalOptType;
        XrAbnormalTerminalOptType xrAbnormalTerminalOptType2 = new XrAbnormalTerminalOptType("INTERRUPT_START", 1, 1);
        INTERRUPT_START = xrAbnormalTerminalOptType2;
        XrAbnormalTerminalOptType xrAbnormalTerminalOptType3 = new XrAbnormalTerminalOptType("INTERRUPT_END", 2, 2);
        INTERRUPT_END = xrAbnormalTerminalOptType3;
        XrAbnormalTerminalOptType[] xrAbnormalTerminalOptTypeArr = {xrAbnormalTerminalOptType, xrAbnormalTerminalOptType2, xrAbnormalTerminalOptType3};
        $VALUES = xrAbnormalTerminalOptTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xrAbnormalTerminalOptTypeArr);
    }

    public static XrAbnormalTerminalOptType valueOf(String str) {
        return (XrAbnormalTerminalOptType) Enum.valueOf(XrAbnormalTerminalOptType.class, str);
    }

    public XrAbnormalTerminalOptType(String str, int i, int i2) {
        this.optInt = i2;
    }
}
