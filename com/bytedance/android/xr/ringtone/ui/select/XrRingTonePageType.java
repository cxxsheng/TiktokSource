package com.bytedance.android.xr.ringtone.ui.select;

import com.ss.android.ugc.aweme.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class XrRingTonePageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrRingTonePageType[] $VALUES;
    public static final XrRingTonePageType COLLECT;
    public static final XrRingTonePageType HISTORY;
    public static final XrRingTonePageType HOT;
    public static final XrRingTonePageType RECOMMEND;
    public static final XrRingTonePageType SEARCH;
    public static final XrRingTonePageType UNKNOWN;
    public final int titleResId;

    public static EnumEntries<XrRingTonePageType> getEntries() {
        return $ENTRIES;
    }

    public final int getTitleResId() {
        return this.titleResId;
    }

    public static XrRingTonePageType[] values() {
        return (XrRingTonePageType[]) $VALUES.clone();
    }

    static {
        XrRingTonePageType xrRingTonePageType = new XrRingTonePageType("RECOMMEND", 0, R.string.__res_0x7f11bb35);
        RECOMMEND = xrRingTonePageType;
        XrRingTonePageType xrRingTonePageType2 = new XrRingTonePageType("HOT", 1, R.string.__res_0x7f11bb34);
        HOT = xrRingTonePageType2;
        XrRingTonePageType xrRingTonePageType3 = new XrRingTonePageType("HISTORY", 2, R.string.__res_0x7f11bb33);
        HISTORY = xrRingTonePageType3;
        XrRingTonePageType xrRingTonePageType4 = new XrRingTonePageType("COLLECT", 3, R.string.__res_0x7f11bb32);
        COLLECT = xrRingTonePageType4;
        XrRingTonePageType xrRingTonePageType5 = new XrRingTonePageType("SEARCH", 4, R.string.__res_0x7f11bb36);
        SEARCH = xrRingTonePageType5;
        XrRingTonePageType xrRingTonePageType6 = new XrRingTonePageType("UNKNOWN", 5, -1);
        UNKNOWN = xrRingTonePageType6;
        XrRingTonePageType[] xrRingTonePageTypeArr = {xrRingTonePageType, xrRingTonePageType2, xrRingTonePageType3, xrRingTonePageType4, xrRingTonePageType5, xrRingTonePageType6};
        $VALUES = xrRingTonePageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xrRingTonePageTypeArr);
    }

    public static XrRingTonePageType valueOf(String str) {
        return (XrRingTonePageType) Enum.valueOf(XrRingTonePageType.class, str);
    }

    public XrRingTonePageType(String str, int i, int i2) {
        this.titleResId = i2;
    }
}
