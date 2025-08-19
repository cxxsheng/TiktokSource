package com.bytedance.android.xr.interaction.constants;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class XROpPullReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XROpPullReason[] $VALUES;
    public static final XROpPullReason ACCEPT;
    public static final XROpPullReason FLOATWINDOW;
    public static final XROpPullReason FOREGROUND;
    public static final XROpPullReason NETWORK;
    public static final XROpPullReason UNKNOWN;
    public int VALUE;

    public static EnumEntries<XROpPullReason> getEntries() {
        return $ENTRIES;
    }

    public final int getVALUE() {
        return this.VALUE;
    }

    public static XROpPullReason[] values() {
        return (XROpPullReason[]) $VALUES.clone();
    }

    static {
        XROpPullReason xROpPullReason = new XROpPullReason("ACCEPT", 0, 1);
        ACCEPT = xROpPullReason;
        XROpPullReason xROpPullReason2 = new XROpPullReason("NETWORK", 1, 2);
        NETWORK = xROpPullReason2;
        XROpPullReason xROpPullReason3 = new XROpPullReason("FOREGROUND", 2, 3);
        FOREGROUND = xROpPullReason3;
        XROpPullReason xROpPullReason4 = new XROpPullReason("FLOATWINDOW", 3, 4);
        FLOATWINDOW = xROpPullReason4;
        XROpPullReason xROpPullReason5 = new XROpPullReason("UNKNOWN", 4, -1);
        UNKNOWN = xROpPullReason5;
        XROpPullReason[] xROpPullReasonArr = {xROpPullReason, xROpPullReason2, xROpPullReason3, xROpPullReason4, xROpPullReason5};
        $VALUES = xROpPullReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xROpPullReasonArr);
    }

    public final void setVALUE(int i) {
        this.VALUE = i;
    }

    public static XROpPullReason valueOf(String str) {
        return (XROpPullReason) Enum.valueOf(XROpPullReason.class, str);
    }

    public XROpPullReason(String str, int i, int i2) {
        this.VALUE = i2;
    }
}
