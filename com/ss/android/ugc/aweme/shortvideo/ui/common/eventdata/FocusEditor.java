package com.ss.android.ugc.aweme.shortvideo.ui.common.eventdata;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class FocusEditor {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FocusEditor[] $VALUES;
    public static final FocusEditor AUTO;
    public static final FocusEditor CONTENT;
    public static final FocusEditor TITLE;

    public static EnumEntries<FocusEditor> getEntries() {
        return $ENTRIES;
    }

    public static FocusEditor[] values() {
        return (FocusEditor[]) $VALUES.clone();
    }

    static {
        FocusEditor focusEditor = new FocusEditor("AUTO", 0);
        AUTO = focusEditor;
        FocusEditor focusEditor2 = new FocusEditor("TITLE", 1);
        TITLE = focusEditor2;
        FocusEditor focusEditor3 = new FocusEditor("CONTENT", 2);
        CONTENT = focusEditor3;
        FocusEditor[] focusEditorArr = {focusEditor, focusEditor2, focusEditor3};
        $VALUES = focusEditorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(focusEditorArr);
    }

    public static FocusEditor valueOf(String str) {
        return (FocusEditor) Enum.valueOf(FocusEditor.class, str);
    }

    public FocusEditor(String str, int i) {
    }
}
