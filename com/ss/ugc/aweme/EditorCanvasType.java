package com.ss.ugc.aweme;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class EditorCanvasType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EditorCanvasType[] $VALUES;
    public static final EditorCanvasType EDITOR_CANVAS_TYPE_BLUR;
    public static final EditorCanvasType EDITOR_CANVAS_TYPE_GRADIENT_COLOR;
    public static final EditorCanvasType EDITOR_CANVAS_TYPE_PURE_COLOR;
    public final int value;

    public static EnumEntries<EditorCanvasType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EditorCanvasType[] values() {
        return (EditorCanvasType[]) $VALUES.clone();
    }

    static {
        EditorCanvasType editorCanvasType = new EditorCanvasType("EDITOR_CANVAS_TYPE_PURE_COLOR", 0, 0);
        EDITOR_CANVAS_TYPE_PURE_COLOR = editorCanvasType;
        EditorCanvasType editorCanvasType2 = new EditorCanvasType("EDITOR_CANVAS_TYPE_BLUR", 1, 1);
        EDITOR_CANVAS_TYPE_BLUR = editorCanvasType2;
        EditorCanvasType editorCanvasType3 = new EditorCanvasType("EDITOR_CANVAS_TYPE_GRADIENT_COLOR", 2, 3);
        EDITOR_CANVAS_TYPE_GRADIENT_COLOR = editorCanvasType3;
        EditorCanvasType[] editorCanvasTypeArr = {editorCanvasType, editorCanvasType2, editorCanvasType3};
        $VALUES = editorCanvasTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(editorCanvasTypeArr);
    }

    public static EditorCanvasType valueOf(String str) {
        return (EditorCanvasType) Enum.valueOf(EditorCanvasType.class, str);
    }

    public EditorCanvasType(String str, int i, int i2) {
        this.value = i2;
    }
}
