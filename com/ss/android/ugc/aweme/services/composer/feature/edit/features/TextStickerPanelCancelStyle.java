package com.ss.android.ugc.aweme.services.composer.feature.edit.features;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class TextStickerPanelCancelStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TextStickerPanelCancelStyle[] $VALUES;
    public final int value;
    public static final TextStickerPanelCancelStyle CANCEL_TEXT = new TextStickerPanelCancelStyle("CANCEL_TEXT", 0, 1);
    public static final TextStickerPanelCancelStyle BACK_ICON = new TextStickerPanelCancelStyle("BACK_ICON", 1, 2);

    public static final /* synthetic */ TextStickerPanelCancelStyle[] $values() {
        return new TextStickerPanelCancelStyle[]{CANCEL_TEXT, BACK_ICON};
    }

    public static EnumEntries<TextStickerPanelCancelStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TextStickerPanelCancelStyle[] values() {
        return (TextStickerPanelCancelStyle[]) $VALUES.clone();
    }

    static {
        TextStickerPanelCancelStyle[] textStickerPanelCancelStyleArr$values = $values();
        $VALUES = textStickerPanelCancelStyleArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(textStickerPanelCancelStyleArr$values);
    }

    public static TextStickerPanelCancelStyle valueOf(String str) {
        return (TextStickerPanelCancelStyle) Enum.valueOf(TextStickerPanelCancelStyle.class, str);
    }

    public TextStickerPanelCancelStyle(String str, int i, int i2) {
        this.value = i2;
    }
}
