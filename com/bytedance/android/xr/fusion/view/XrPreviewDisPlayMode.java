package com.bytedance.android.xr.fusion.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class XrPreviewDisPlayMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrPreviewDisPlayMode[] $VALUES;
    public static final XrPreviewDisPlayMode CALLING_PAGE;
    public static final XrPreviewDisPlayMode FLOAT_WINDOW;
    public static final XrPreviewDisPlayMode INTERACT_PAGE;

    public static EnumEntries<XrPreviewDisPlayMode> getEntries() {
        return $ENTRIES;
    }

    public static XrPreviewDisPlayMode[] values() {
        return (XrPreviewDisPlayMode[]) $VALUES.clone();
    }

    static {
        XrPreviewDisPlayMode xrPreviewDisPlayMode = new XrPreviewDisPlayMode("CALLING_PAGE", 0);
        CALLING_PAGE = xrPreviewDisPlayMode;
        XrPreviewDisPlayMode xrPreviewDisPlayMode2 = new XrPreviewDisPlayMode("FLOAT_WINDOW", 1);
        FLOAT_WINDOW = xrPreviewDisPlayMode2;
        XrPreviewDisPlayMode xrPreviewDisPlayMode3 = new XrPreviewDisPlayMode("INTERACT_PAGE", 2);
        INTERACT_PAGE = xrPreviewDisPlayMode3;
        XrPreviewDisPlayMode[] xrPreviewDisPlayModeArr = {xrPreviewDisPlayMode, xrPreviewDisPlayMode2, xrPreviewDisPlayMode3};
        $VALUES = xrPreviewDisPlayModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xrPreviewDisPlayModeArr);
    }

    public static XrPreviewDisPlayMode valueOf(String str) {
        return (XrPreviewDisPlayMode) Enum.valueOf(XrPreviewDisPlayMode.class, str);
    }

    public XrPreviewDisPlayMode(String str, int i) {
    }
}
