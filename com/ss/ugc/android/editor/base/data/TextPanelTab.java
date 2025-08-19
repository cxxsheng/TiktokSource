package com.ss.ugc.android.editor.base.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class TextPanelTab {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TextPanelTab[] $VALUES;
    public static final TextPanelTab ANIM;
    public static final TextPanelTab BUBBLE;
    public static final TextPanelTab EFFECTS;
    public static final TextPanelTab SEARCH;
    public static final TextPanelTab STYLE;
    public static final TextPanelTab TEMPLATE_TEXT;

    public static EnumEntries<TextPanelTab> getEntries() {
        return $ENTRIES;
    }

    public static TextPanelTab[] values() {
        return (TextPanelTab[]) $VALUES.clone();
    }

    static {
        TextPanelTab textPanelTab = new TextPanelTab("STYLE", 0);
        STYLE = textPanelTab;
        TextPanelTab textPanelTab2 = new TextPanelTab("EFFECTS", 1);
        EFFECTS = textPanelTab2;
        TextPanelTab textPanelTab3 = new TextPanelTab("BUBBLE", 2);
        BUBBLE = textPanelTab3;
        TextPanelTab textPanelTab4 = new TextPanelTab("ANIM", 3);
        ANIM = textPanelTab4;
        TextPanelTab textPanelTab5 = new TextPanelTab("SEARCH", 4);
        SEARCH = textPanelTab5;
        TextPanelTab textPanelTab6 = new TextPanelTab("TEMPLATE_TEXT", 5);
        TEMPLATE_TEXT = textPanelTab6;
        TextPanelTab[] textPanelTabArr = {textPanelTab, textPanelTab2, textPanelTab3, textPanelTab4, textPanelTab5, textPanelTab6};
        $VALUES = textPanelTabArr;
        $ENTRIES = EnumEntriesKt.enumEntries(textPanelTabArr);
    }

    public static TextPanelTab valueOf(String str) {
        return (TextPanelTab) Enum.valueOf(TextPanelTab.class, str);
    }

    public TextPanelTab(String str, int i) {
    }
}
