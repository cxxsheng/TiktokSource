package com.ss.android.ugc.asve.editor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class EditorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EditorType[] $VALUES;
    public static final EditorType NLEEditorType;
    public static final EditorType VEEditorTYPE;
    public final String type;

    public static EnumEntries<EditorType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static EditorType[] values() {
        return (EditorType[]) $VALUES.clone();
    }

    static {
        EditorType editorType = new EditorType("VEEditorTYPE", 0, "type_ve_editor");
        VEEditorTYPE = editorType;
        EditorType editorType2 = new EditorType("NLEEditorType", 1, "type_NLE_editor");
        NLEEditorType = editorType2;
        EditorType[] editorTypeArr = {editorType, editorType2};
        $VALUES = editorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(editorTypeArr);
    }

    public static EditorType valueOf(String str) {
        return (EditorType) Enum.valueOf(EditorType.class, str);
    }

    public EditorType(String str, int i, String str2) {
        this.type = str2;
    }
}
