package com.ss.ugc.aweme;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class EditorImportConfigType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EditorImportConfigType[] $VALUES;
    public static final EditorImportConfigType EDITOR_IMPORT_CONFIG_TYPE_AICLIP;
    public static final EditorImportConfigType EDITOR_IMPORT_CONFIG_TYPE_DEFAULT;
    public static final EditorImportConfigType EDITOR_IMPORT_CONFIG_TYPE_SLIDES;
    public final int value;

    public static EnumEntries<EditorImportConfigType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EditorImportConfigType[] values() {
        return (EditorImportConfigType[]) $VALUES.clone();
    }

    static {
        EditorImportConfigType editorImportConfigType = new EditorImportConfigType("EDITOR_IMPORT_CONFIG_TYPE_DEFAULT", 0, 0);
        EDITOR_IMPORT_CONFIG_TYPE_DEFAULT = editorImportConfigType;
        EditorImportConfigType editorImportConfigType2 = new EditorImportConfigType("EDITOR_IMPORT_CONFIG_TYPE_AICLIP", 1, 1);
        EDITOR_IMPORT_CONFIG_TYPE_AICLIP = editorImportConfigType2;
        EditorImportConfigType editorImportConfigType3 = new EditorImportConfigType("EDITOR_IMPORT_CONFIG_TYPE_SLIDES", 2, 2);
        EDITOR_IMPORT_CONFIG_TYPE_SLIDES = editorImportConfigType3;
        EditorImportConfigType[] editorImportConfigTypeArr = {editorImportConfigType, editorImportConfigType2, editorImportConfigType3};
        $VALUES = editorImportConfigTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(editorImportConfigTypeArr);
    }

    public static EditorImportConfigType valueOf(String str) {
        return (EditorImportConfigType) Enum.valueOf(EditorImportConfigType.class, str);
    }

    public EditorImportConfigType(String str, int i, int i2) {
        this.value = i2;
    }
}
