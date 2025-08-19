package com.ss.android.ugc.pendant_base.enhance_pendant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class VideoPendantReceiveStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoPendantReceiveStyle[] $VALUES;
    public static final VideoPendantReceiveStyle AUTO;
    public static final VideoPendantReceiveStyle FULL_ENHANCE;
    public static final VideoPendantReceiveStyle HAND;
    public static final VideoPendantReceiveStyle NORMAL;

    public static EnumEntries<VideoPendantReceiveStyle> getEntries() {
        return $ENTRIES;
    }

    public static VideoPendantReceiveStyle[] values() {
        return (VideoPendantReceiveStyle[]) $VALUES.clone();
    }

    static {
        VideoPendantReceiveStyle videoPendantReceiveStyle = new VideoPendantReceiveStyle("AUTO", 0);
        AUTO = videoPendantReceiveStyle;
        VideoPendantReceiveStyle videoPendantReceiveStyle2 = new VideoPendantReceiveStyle("HAND", 1);
        HAND = videoPendantReceiveStyle2;
        VideoPendantReceiveStyle videoPendantReceiveStyle3 = new VideoPendantReceiveStyle("NORMAL", 2);
        NORMAL = videoPendantReceiveStyle3;
        VideoPendantReceiveStyle videoPendantReceiveStyle4 = new VideoPendantReceiveStyle("FULL_ENHANCE", 3);
        FULL_ENHANCE = videoPendantReceiveStyle4;
        VideoPendantReceiveStyle[] videoPendantReceiveStyleArr = {videoPendantReceiveStyle, videoPendantReceiveStyle2, videoPendantReceiveStyle3, videoPendantReceiveStyle4};
        $VALUES = videoPendantReceiveStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoPendantReceiveStyleArr);
    }

    public static VideoPendantReceiveStyle valueOf(String str) {
        return (VideoPendantReceiveStyle) Enum.valueOf(VideoPendantReceiveStyle.class, str);
    }

    public VideoPendantReceiveStyle(String str, int i) {
    }
}
