package com.bytedance.android.xr.interaction.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class XRStickerReplyReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XRStickerReplyReason[] $VALUES;
    public static final XRStickerReplyReason FAIL;
    public static final XRStickerReplyReason TIMEOUT;
    public static final XRStickerReplyReason UNKNOWN;
    public static final XRStickerReplyReason UNSUPPORTED;
    public int value;

    public static EnumEntries<XRStickerReplyReason> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static XRStickerReplyReason[] values() {
        return (XRStickerReplyReason[]) $VALUES.clone();
    }

    static {
        XRStickerReplyReason xRStickerReplyReason = new XRStickerReplyReason("UNKNOWN", 0, 0);
        UNKNOWN = xRStickerReplyReason;
        XRStickerReplyReason xRStickerReplyReason2 = new XRStickerReplyReason("FAIL", 1, 1);
        FAIL = xRStickerReplyReason2;
        XRStickerReplyReason xRStickerReplyReason3 = new XRStickerReplyReason("UNSUPPORTED", 2, 2);
        UNSUPPORTED = xRStickerReplyReason3;
        XRStickerReplyReason xRStickerReplyReason4 = new XRStickerReplyReason("TIMEOUT", 3, 3);
        TIMEOUT = xRStickerReplyReason4;
        XRStickerReplyReason[] xRStickerReplyReasonArr = {xRStickerReplyReason, xRStickerReplyReason2, xRStickerReplyReason3, xRStickerReplyReason4};
        $VALUES = xRStickerReplyReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xRStickerReplyReasonArr);
    }

    public final void setValue(int i) {
        this.value = i;
    }

    public static XRStickerReplyReason valueOf(String str) {
        return (XRStickerReplyReason) Enum.valueOf(XRStickerReplyReason.class, str);
    }

    public XRStickerReplyReason(String str, int i, int i2) {
        this.value = i2;
    }
}
