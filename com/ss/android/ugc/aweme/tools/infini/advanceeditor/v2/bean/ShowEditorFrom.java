package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class ShowEditorFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShowEditorFrom[] $VALUES;
    public static final ShowEditorFrom UNKNOWN = new ShowEditorFrom("UNKNOWN", 0);
    public static final ShowEditorFrom TOOLBAR = new ShowEditorFrom("TOOLBAR", 1);
    public static final ShowEditorFrom RETAKE = new ShowEditorFrom("RETAKE", 2);
    public static final ShowEditorFrom FILTER_PANEL = new ShowEditorFrom("FILTER_PANEL", 3);
    public static final ShowEditorFrom DRAFT_RESTORE_MUSIC_INVALID = new ShowEditorFrom("DRAFT_RESTORE_MUSIC_INVALID", 4);
    public static final ShowEditorFrom MUSIC_PANEL = new ShowEditorFrom("MUSIC_PANEL", 5);

    public static final /* synthetic */ ShowEditorFrom[] $values() {
        return new ShowEditorFrom[]{UNKNOWN, TOOLBAR, RETAKE, FILTER_PANEL, DRAFT_RESTORE_MUSIC_INVALID, MUSIC_PANEL};
    }

    public static EnumEntries<ShowEditorFrom> getEntries() {
        return $ENTRIES;
    }

    public static ShowEditorFrom[] values() {
        return (ShowEditorFrom[]) $VALUES.clone();
    }

    static {
        ShowEditorFrom[] showEditorFromArr$values = $values();
        $VALUES = showEditorFromArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(showEditorFromArr$values);
    }

    public static ShowEditorFrom valueOf(String str) {
        return (ShowEditorFrom) Enum.valueOf(ShowEditorFrom.class, str);
    }

    public ShowEditorFrom(String str, int i) {
    }
}
