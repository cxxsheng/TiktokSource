package com.ss.android.ugc.gamora.editor.image.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class SelectionItemMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SelectionItemMode[] $VALUES;
    public static final SelectionItemMode LIVE_PHOTO;
    public static final SelectionItemMode PHOTO;
    public static final SelectionItemMode VIDEO;

    public static EnumEntries<SelectionItemMode> getEntries() {
        return $ENTRIES;
    }

    public static SelectionItemMode[] values() {
        return (SelectionItemMode[]) $VALUES.clone();
    }

    static {
        SelectionItemMode selectionItemMode = new SelectionItemMode("VIDEO", 0);
        VIDEO = selectionItemMode;
        SelectionItemMode selectionItemMode2 = new SelectionItemMode("PHOTO", 1);
        PHOTO = selectionItemMode2;
        SelectionItemMode selectionItemMode3 = new SelectionItemMode("LIVE_PHOTO", 2);
        LIVE_PHOTO = selectionItemMode3;
        SelectionItemMode[] selectionItemModeArr = {selectionItemMode, selectionItemMode2, selectionItemMode3};
        $VALUES = selectionItemModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(selectionItemModeArr);
    }

    public static SelectionItemMode valueOf(String str) {
        return (SelectionItemMode) Enum.valueOf(SelectionItemMode.class, str);
    }

    public SelectionItemMode(String str, int i) {
    }
}
