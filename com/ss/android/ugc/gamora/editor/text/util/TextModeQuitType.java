package com.ss.android.ugc.gamora.editor.text.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class TextModeQuitType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TextModeQuitType[] $VALUES;
    public static final TextModeQuitType ClearContent;
    public static final TextModeQuitType SaveEdit;
    public static final TextModeQuitType Share;
    public final String type;

    public static EnumEntries<TextModeQuitType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static TextModeQuitType[] values() {
        return (TextModeQuitType[]) $VALUES.clone();
    }

    static {
        TextModeQuitType textModeQuitType = new TextModeQuitType("ClearContent", 0, "clear_content");
        ClearContent = textModeQuitType;
        TextModeQuitType textModeQuitType2 = new TextModeQuitType("SaveEdit", 1, " save_edit");
        SaveEdit = textModeQuitType2;
        TextModeQuitType textModeQuitType3 = new TextModeQuitType("Share", 2, " share");
        Share = textModeQuitType3;
        TextModeQuitType[] textModeQuitTypeArr = {textModeQuitType, textModeQuitType2, textModeQuitType3};
        $VALUES = textModeQuitTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(textModeQuitTypeArr);
    }

    public static TextModeQuitType valueOf(String str) {
        return (TextModeQuitType) Enum.valueOf(TextModeQuitType.class, str);
    }

    public TextModeQuitType(String str, int i, String str2) {
        this.type = str2;
    }
}
