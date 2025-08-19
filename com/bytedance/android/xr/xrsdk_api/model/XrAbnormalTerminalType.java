package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class XrAbnormalTerminalType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrAbnormalTerminalType[] $VALUES;
    public static final XrAbnormalTerminalType AUDIO_SESSION;
    public static final XrAbnormalTerminalType NONE;
    public static final XrAbnormalTerminalType SYSTEM_CALL;
    public final int type;

    public static EnumEntries<XrAbnormalTerminalType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static XrAbnormalTerminalType[] values() {
        return (XrAbnormalTerminalType[]) $VALUES.clone();
    }

    static {
        XrAbnormalTerminalType xrAbnormalTerminalType = new XrAbnormalTerminalType("NONE", 0, 0);
        NONE = xrAbnormalTerminalType;
        XrAbnormalTerminalType xrAbnormalTerminalType2 = new XrAbnormalTerminalType("SYSTEM_CALL", 1, 1);
        SYSTEM_CALL = xrAbnormalTerminalType2;
        XrAbnormalTerminalType xrAbnormalTerminalType3 = new XrAbnormalTerminalType("AUDIO_SESSION", 2, 2);
        AUDIO_SESSION = xrAbnormalTerminalType3;
        XrAbnormalTerminalType[] xrAbnormalTerminalTypeArr = {xrAbnormalTerminalType, xrAbnormalTerminalType2, xrAbnormalTerminalType3};
        $VALUES = xrAbnormalTerminalTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xrAbnormalTerminalTypeArr);
    }

    public static XrAbnormalTerminalType valueOf(String str) {
        return (XrAbnormalTerminalType) Enum.valueOf(XrAbnormalTerminalType.class, str);
    }

    public XrAbnormalTerminalType(String str, int i, int i2) {
        this.type = i2;
    }
}
