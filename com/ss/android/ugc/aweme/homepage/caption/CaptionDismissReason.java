package com.ss.android.ugc.aweme.homepage.caption;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class CaptionDismissReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CaptionDismissReason[] $VALUES;
    public static final CaptionDismissReason AUTO_DISMISS;
    public static final CaptionDismissReason CLICK_CAPTION;
    public static final CaptionDismissReason CLICK_CLOSE_ICON;
    public static final CaptionDismissReason OTHER;
    public final int code;

    public static EnumEntries<CaptionDismissReason> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static CaptionDismissReason[] values() {
        return (CaptionDismissReason[]) $VALUES.clone();
    }

    static {
        CaptionDismissReason captionDismissReason = new CaptionDismissReason("AUTO_DISMISS", 0, 0);
        AUTO_DISMISS = captionDismissReason;
        CaptionDismissReason captionDismissReason2 = new CaptionDismissReason("CLICK_CAPTION", 1, 1);
        CLICK_CAPTION = captionDismissReason2;
        CaptionDismissReason captionDismissReason3 = new CaptionDismissReason("CLICK_CLOSE_ICON", 2, 2);
        CLICK_CLOSE_ICON = captionDismissReason3;
        CaptionDismissReason captionDismissReason4 = new CaptionDismissReason("OTHER", 3, 3);
        OTHER = captionDismissReason4;
        CaptionDismissReason[] captionDismissReasonArr = {captionDismissReason, captionDismissReason2, captionDismissReason3, captionDismissReason4};
        $VALUES = captionDismissReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(captionDismissReasonArr);
    }

    public static CaptionDismissReason valueOf(String str) {
        return (CaptionDismissReason) Enum.valueOf(CaptionDismissReason.class, str);
    }

    public CaptionDismissReason(String str, int i, int i2) {
        this.code = i2;
    }
}
