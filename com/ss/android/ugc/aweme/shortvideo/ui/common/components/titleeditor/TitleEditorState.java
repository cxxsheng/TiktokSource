package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class TitleEditorState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TitleEditorState[] $VALUES;
    public static final TitleEditorState DEFAULT;
    public static final TitleEditorState EXPAND;
    public static final TitleEditorState EXPAND_SMALL;
    public static final TitleEditorState FLOAT;
    public static final TitleEditorState FLOAT_SMALL;

    public static EnumEntries<TitleEditorState> getEntries() {
        return $ENTRIES;
    }

    public static TitleEditorState[] values() {
        return (TitleEditorState[]) $VALUES.clone();
    }

    static {
        TitleEditorState titleEditorState = new TitleEditorState("DEFAULT", 0);
        DEFAULT = titleEditorState;
        TitleEditorState titleEditorState2 = new TitleEditorState("FLOAT", 1);
        FLOAT = titleEditorState2;
        TitleEditorState titleEditorState3 = new TitleEditorState("EXPAND", 2);
        EXPAND = titleEditorState3;
        TitleEditorState titleEditorState4 = new TitleEditorState("FLOAT_SMALL", 3);
        FLOAT_SMALL = titleEditorState4;
        TitleEditorState titleEditorState5 = new TitleEditorState("EXPAND_SMALL", 4);
        EXPAND_SMALL = titleEditorState5;
        TitleEditorState[] titleEditorStateArr = {titleEditorState, titleEditorState2, titleEditorState3, titleEditorState4, titleEditorState5};
        $VALUES = titleEditorStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(titleEditorStateArr);
    }

    public static TitleEditorState valueOf(String str) {
        return (TitleEditorState) Enum.valueOf(TitleEditorState.class, str);
    }

    public TitleEditorState(String str, int i) {
    }
}
