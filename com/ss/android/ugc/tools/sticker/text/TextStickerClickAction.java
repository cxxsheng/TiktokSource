package com.ss.android.ugc.tools.sticker.text;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class TextStickerClickAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TextStickerClickAction[] $VALUES;
    public static final TextStickerClickAction EnterEditMode;
    public final int value = 1;

    public static EnumEntries<TextStickerClickAction> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TextStickerClickAction[] values() {
        return (TextStickerClickAction[]) $VALUES.clone();
    }

    static {
        TextStickerClickAction textStickerClickAction = new TextStickerClickAction();
        EnterEditMode = textStickerClickAction;
        TextStickerClickAction[] textStickerClickActionArr = {textStickerClickAction};
        $VALUES = textStickerClickActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(textStickerClickActionArr);
    }

    public static TextStickerClickAction valueOf(String str) {
        return (TextStickerClickAction) Enum.valueOf(TextStickerClickAction.class, str);
    }
}
