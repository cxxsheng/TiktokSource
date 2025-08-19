package com.ss.android.ugc.pendant_base.enhance_pendant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class VideoPendantCircleStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoPendantCircleStyle[] $VALUES;
    public static final VideoPendantCircleStyle ENHANCE;
    public static final VideoPendantCircleStyle NORMAL;

    public static EnumEntries<VideoPendantCircleStyle> getEntries() {
        return $ENTRIES;
    }

    public static VideoPendantCircleStyle[] values() {
        return (VideoPendantCircleStyle[]) $VALUES.clone();
    }

    static {
        VideoPendantCircleStyle videoPendantCircleStyle = new VideoPendantCircleStyle("NORMAL", 0);
        NORMAL = videoPendantCircleStyle;
        VideoPendantCircleStyle videoPendantCircleStyle2 = new VideoPendantCircleStyle("ENHANCE", 1);
        ENHANCE = videoPendantCircleStyle2;
        VideoPendantCircleStyle[] videoPendantCircleStyleArr = {videoPendantCircleStyle, videoPendantCircleStyle2};
        $VALUES = videoPendantCircleStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoPendantCircleStyleArr);
    }

    public static VideoPendantCircleStyle valueOf(String str) {
        return (VideoPendantCircleStyle) Enum.valueOf(VideoPendantCircleStyle.class, str);
    }

    public VideoPendantCircleStyle(String str, int i) {
    }
}
