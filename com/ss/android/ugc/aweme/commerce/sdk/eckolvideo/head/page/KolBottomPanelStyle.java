package com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.head.page;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class KolBottomPanelStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KolBottomPanelStyle[] $VALUES;
    public static final KolBottomPanelStyle COMMENT;
    public static final KolBottomPanelStyle HORIZONTAL_BAR;
    public static final KolBottomPanelStyle LOADING;
    public static final KolBottomPanelStyle NONE;

    public static EnumEntries<KolBottomPanelStyle> getEntries() {
        return $ENTRIES;
    }

    public static KolBottomPanelStyle[] values() {
        return (KolBottomPanelStyle[]) $VALUES.clone();
    }

    static {
        KolBottomPanelStyle kolBottomPanelStyle = new KolBottomPanelStyle("COMMENT", 0);
        COMMENT = kolBottomPanelStyle;
        KolBottomPanelStyle kolBottomPanelStyle2 = new KolBottomPanelStyle("HORIZONTAL_BAR", 1);
        HORIZONTAL_BAR = kolBottomPanelStyle2;
        KolBottomPanelStyle kolBottomPanelStyle3 = new KolBottomPanelStyle("NONE", 2);
        NONE = kolBottomPanelStyle3;
        KolBottomPanelStyle kolBottomPanelStyle4 = new KolBottomPanelStyle("LOADING", 3);
        LOADING = kolBottomPanelStyle4;
        KolBottomPanelStyle[] kolBottomPanelStyleArr = {kolBottomPanelStyle, kolBottomPanelStyle2, kolBottomPanelStyle3, kolBottomPanelStyle4};
        $VALUES = kolBottomPanelStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(kolBottomPanelStyleArr);
    }

    public static KolBottomPanelStyle valueOf(String str) {
        return (KolBottomPanelStyle) Enum.valueOf(KolBottomPanelStyle.class, str);
    }

    public KolBottomPanelStyle(String str, int i) {
    }
}
