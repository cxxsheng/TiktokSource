package com.ss.android.ugc.aweme.search.vision.model.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ToolBarStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ToolBarStyle[] $VALUES;
    public static final ToolBarStyle TRANSPARENT;
    public static final ToolBarStyle WHITE;
    public final int value;

    public static EnumEntries<ToolBarStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ToolBarStyle[] values() {
        return (ToolBarStyle[]) $VALUES.clone();
    }

    static {
        ToolBarStyle toolBarStyle = new ToolBarStyle("WHITE", 0, 0);
        WHITE = toolBarStyle;
        ToolBarStyle toolBarStyle2 = new ToolBarStyle("TRANSPARENT", 1, 1);
        TRANSPARENT = toolBarStyle2;
        ToolBarStyle[] toolBarStyleArr = {toolBarStyle, toolBarStyle2};
        $VALUES = toolBarStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(toolBarStyleArr);
    }

    public static ToolBarStyle valueOf(String str) {
        return (ToolBarStyle) Enum.valueOf(ToolBarStyle.class, str);
    }

    public ToolBarStyle(String str, int i, int i2) {
        this.value = i2;
    }
}
