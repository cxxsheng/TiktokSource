package com.ss.android.ugc.aweme.nativetext;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class NativeStylePanelTab {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NativeStylePanelTab[] $VALUES;
    public static final NativeStylePanelTab FONT;
    public static final NativeStylePanelTab KEYBOARD;
    public static final NativeStylePanelTab STYLE;

    public static EnumEntries<NativeStylePanelTab> getEntries() {
        return $ENTRIES;
    }

    public static NativeStylePanelTab[] values() {
        return (NativeStylePanelTab[]) $VALUES.clone();
    }

    static {
        NativeStylePanelTab nativeStylePanelTab = new NativeStylePanelTab("KEYBOARD", 0);
        KEYBOARD = nativeStylePanelTab;
        NativeStylePanelTab nativeStylePanelTab2 = new NativeStylePanelTab("FONT", 1);
        FONT = nativeStylePanelTab2;
        NativeStylePanelTab nativeStylePanelTab3 = new NativeStylePanelTab("STYLE", 2);
        STYLE = nativeStylePanelTab3;
        NativeStylePanelTab[] nativeStylePanelTabArr = {nativeStylePanelTab, nativeStylePanelTab2, nativeStylePanelTab3};
        $VALUES = nativeStylePanelTabArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nativeStylePanelTabArr);
    }

    public static NativeStylePanelTab valueOf(String str) {
        return (NativeStylePanelTab) Enum.valueOf(NativeStylePanelTab.class, str);
    }

    public NativeStylePanelTab(String str, int i) {
    }
}
