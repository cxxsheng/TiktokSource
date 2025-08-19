package com.ss.android.ugc.aweme.commerce.sdk.feed.image;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LynxFrame {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LynxFrame[] $VALUES;
    public static final LynxFrame GUIDE_COMMENT;
    public static final LynxFrame GUIDE_SIZE;
    public static final LynxFrame GUIDE_STYLE;
    public static final LynxFrame PRODUCT;
    public final String reportName;

    public static EnumEntries<LynxFrame> getEntries() {
        return $ENTRIES;
    }

    public final String getReportName() {
        return this.reportName;
    }

    public static LynxFrame[] values() {
        return (LynxFrame[]) $VALUES.clone();
    }

    static {
        LynxFrame lynxFrame = new LynxFrame("GUIDE_STYLE", 0, "guide_style");
        GUIDE_STYLE = lynxFrame;
        LynxFrame lynxFrame2 = new LynxFrame("GUIDE_COMMENT", 1, "guide_comment");
        GUIDE_COMMENT = lynxFrame2;
        LynxFrame lynxFrame3 = new LynxFrame("GUIDE_SIZE", 2, "guide_size");
        GUIDE_SIZE = lynxFrame3;
        LynxFrame lynxFrame4 = new LynxFrame("PRODUCT", 3, "product");
        PRODUCT = lynxFrame4;
        LynxFrame[] lynxFrameArr = {lynxFrame, lynxFrame2, lynxFrame3, lynxFrame4};
        $VALUES = lynxFrameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lynxFrameArr);
    }

    public static LynxFrame valueOf(String str) {
        return (LynxFrame) Enum.valueOf(LynxFrame.class, str);
    }

    public LynxFrame(String str, int i, String str2) {
        this.reportName = str2;
    }
}
