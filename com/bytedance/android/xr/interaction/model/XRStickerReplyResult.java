package com.bytedance.android.xr.interaction.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class XRStickerReplyResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XRStickerReplyResult[] $VALUES;
    public static final XRStickerReplyResult APPLY;
    public static final XRStickerReplyResult REFUSE;
    public int value;

    public static EnumEntries<XRStickerReplyResult> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static XRStickerReplyResult[] values() {
        return (XRStickerReplyResult[]) $VALUES.clone();
    }

    static {
        XRStickerReplyResult xRStickerReplyResult = new XRStickerReplyResult("APPLY", 0, 1);
        APPLY = xRStickerReplyResult;
        XRStickerReplyResult xRStickerReplyResult2 = new XRStickerReplyResult("REFUSE", 1, 0);
        REFUSE = xRStickerReplyResult2;
        XRStickerReplyResult[] xRStickerReplyResultArr = {xRStickerReplyResult, xRStickerReplyResult2};
        $VALUES = xRStickerReplyResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xRStickerReplyResultArr);
    }

    public final void setValue(int i) {
        this.value = i;
    }

    public static XRStickerReplyResult valueOf(String str) {
        return (XRStickerReplyResult) Enum.valueOf(XRStickerReplyResult.class, str);
    }

    public XRStickerReplyResult(String str, int i, int i2) {
        this.value = i2;
    }
}
