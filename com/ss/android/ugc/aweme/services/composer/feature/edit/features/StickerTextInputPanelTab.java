package com.ss.android.ugc.aweme.services.composer.feature.edit.features;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class StickerTextInputPanelTab {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StickerTextInputPanelTab[] $VALUES;
    public static final StickerTextInputPanelTab KEYBOARD = new StickerTextInputPanelTab("KEYBOARD", 0);
    public static final StickerTextInputPanelTab TEXT_TEMPLATE = new StickerTextInputPanelTab("TEXT_TEMPLATE", 1);
    public static final StickerTextInputPanelTab FONT = new StickerTextInputPanelTab("FONT", 2);
    public static final StickerTextInputPanelTab STYLE = new StickerTextInputPanelTab("STYLE", 3);

    public static final /* synthetic */ StickerTextInputPanelTab[] $values() {
        return new StickerTextInputPanelTab[]{KEYBOARD, TEXT_TEMPLATE, FONT, STYLE};
    }

    public static EnumEntries<StickerTextInputPanelTab> getEntries() {
        return $ENTRIES;
    }

    public static StickerTextInputPanelTab[] values() {
        return (StickerTextInputPanelTab[]) $VALUES.clone();
    }

    static {
        StickerTextInputPanelTab[] stickerTextInputPanelTabArr$values = $values();
        $VALUES = stickerTextInputPanelTabArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(stickerTextInputPanelTabArr$values);
    }

    public static StickerTextInputPanelTab valueOf(String str) {
        return (StickerTextInputPanelTab) Enum.valueOf(StickerTextInputPanelTab.class, str);
    }

    public StickerTextInputPanelTab(String str, int i) {
    }
}
