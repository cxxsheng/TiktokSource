package com.ss.android.ugc.aweme.note;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class NoteStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NoteStage[] $VALUES;
    public static final NoteStage CLICK_NOTE;
    public static final NoteStage EDIT_FIRST_FRAME;
    public static final NoteStage ENTER_EDIT;
    public static final NoteStage LOAD_TEMPLATE_LIST_FINISH;
    public static final NoteStage START_LOAD_TEMPLATE_LIST;

    public static EnumEntries<NoteStage> getEntries() {
        return $ENTRIES;
    }

    public static NoteStage[] values() {
        return (NoteStage[]) $VALUES.clone();
    }

    static {
        NoteStage noteStage = new NoteStage("CLICK_NOTE", 0);
        CLICK_NOTE = noteStage;
        NoteStage noteStage2 = new NoteStage("ENTER_EDIT", 1);
        ENTER_EDIT = noteStage2;
        NoteStage noteStage3 = new NoteStage("EDIT_FIRST_FRAME", 2);
        EDIT_FIRST_FRAME = noteStage3;
        NoteStage noteStage4 = new NoteStage("START_LOAD_TEMPLATE_LIST", 3);
        START_LOAD_TEMPLATE_LIST = noteStage4;
        NoteStage noteStage5 = new NoteStage("LOAD_TEMPLATE_LIST_FINISH", 4);
        LOAD_TEMPLATE_LIST_FINISH = noteStage5;
        NoteStage[] noteStageArr = {noteStage, noteStage2, noteStage3, noteStage4, noteStage5};
        $VALUES = noteStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(noteStageArr);
    }

    public static NoteStage valueOf(String str) {
        return (NoteStage) Enum.valueOf(NoteStage.class, str);
    }

    public NoteStage(String str, int i) {
    }
}
