package com.ss.android.ugc.aweme.services.composer.feature.edit.features;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class TextStickerClickAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TextStickerClickAction[] $VALUES;
    public static final TextStickerClickAction EnterEditMode = new TextStickerClickAction("EnterEditMode", 0, 1);
    public final int value;

    public static final /* synthetic */ TextStickerClickAction[] $values() {
        return new TextStickerClickAction[]{EnterEditMode};
    }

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
        TextStickerClickAction[] textStickerClickActionArr$values = $values();
        $VALUES = textStickerClickActionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(textStickerClickActionArr$values);
    }

    public static TextStickerClickAction valueOf(String str) {
        return (TextStickerClickAction) Enum.valueOf(TextStickerClickAction.class, str);
    }

    public TextStickerClickAction(String str, int i, int i2) {
        this.value = i2;
    }
}
