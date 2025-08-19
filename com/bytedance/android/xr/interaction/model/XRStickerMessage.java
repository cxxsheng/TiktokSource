package com.bytedance.android.xr.interaction.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class XRStickerMessage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XRStickerMessage[] $VALUES;
    public static final XRStickerMessage MSG_DOWNLOAD_FAIL;
    public static final XRStickerMessage MSG_UNKNOWN;
    public int value;

    public static EnumEntries<XRStickerMessage> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static XRStickerMessage[] values() {
        return (XRStickerMessage[]) $VALUES.clone();
    }

    static {
        XRStickerMessage xRStickerMessage = new XRStickerMessage("MSG_DOWNLOAD_FAIL", 0, 1);
        MSG_DOWNLOAD_FAIL = xRStickerMessage;
        XRStickerMessage xRStickerMessage2 = new XRStickerMessage("MSG_UNKNOWN", 1, 2);
        MSG_UNKNOWN = xRStickerMessage2;
        XRStickerMessage[] xRStickerMessageArr = {xRStickerMessage, xRStickerMessage2};
        $VALUES = xRStickerMessageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xRStickerMessageArr);
    }

    public final void setValue(int i) {
        this.value = i;
    }

    public static XRStickerMessage valueOf(String str) {
        return (XRStickerMessage) Enum.valueOf(XRStickerMessage.class, str);
    }

    public XRStickerMessage(String str, int i, int i2) {
        this.value = i2;
    }
}
