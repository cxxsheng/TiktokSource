package com.bytedance.android.xr.business.helper.feedsharehelper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class XrFeedShareDebugInfoType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrFeedShareDebugInfoType[] $VALUES;
    public static final XrFeedShareDebugInfoType TYPE_AID_LIST;
    public static final XrFeedShareDebugInfoType TYPE_MIX_MSG;
    public static final XrFeedShareDebugInfoType TYPE_RECEIVE_MSG;
    public static final XrFeedShareDebugInfoType TYPE_SEND_MSG;
    public final int VALUE;

    public static EnumEntries<XrFeedShareDebugInfoType> getEntries() {
        return $ENTRIES;
    }

    public final int getVALUE() {
        return this.VALUE;
    }

    public static XrFeedShareDebugInfoType[] values() {
        return (XrFeedShareDebugInfoType[]) $VALUES.clone();
    }

    static {
        XrFeedShareDebugInfoType xrFeedShareDebugInfoType = new XrFeedShareDebugInfoType("TYPE_SEND_MSG", 0, 1);
        TYPE_SEND_MSG = xrFeedShareDebugInfoType;
        XrFeedShareDebugInfoType xrFeedShareDebugInfoType2 = new XrFeedShareDebugInfoType("TYPE_RECEIVE_MSG", 1, 2);
        TYPE_RECEIVE_MSG = xrFeedShareDebugInfoType2;
        XrFeedShareDebugInfoType xrFeedShareDebugInfoType3 = new XrFeedShareDebugInfoType("TYPE_AID_LIST", 2, 3);
        TYPE_AID_LIST = xrFeedShareDebugInfoType3;
        XrFeedShareDebugInfoType xrFeedShareDebugInfoType4 = new XrFeedShareDebugInfoType("TYPE_MIX_MSG", 3, 4);
        TYPE_MIX_MSG = xrFeedShareDebugInfoType4;
        XrFeedShareDebugInfoType[] xrFeedShareDebugInfoTypeArr = {xrFeedShareDebugInfoType, xrFeedShareDebugInfoType2, xrFeedShareDebugInfoType3, xrFeedShareDebugInfoType4};
        $VALUES = xrFeedShareDebugInfoTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xrFeedShareDebugInfoTypeArr);
    }

    public static XrFeedShareDebugInfoType valueOf(String str) {
        return (XrFeedShareDebugInfoType) Enum.valueOf(XrFeedShareDebugInfoType.class, str);
    }

    public XrFeedShareDebugInfoType(String str, int i, int i2) {
        this.VALUE = i2;
    }
}
