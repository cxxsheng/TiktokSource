package com.bytedance.android.livesdk.revenue.service.effect;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class RevStickerPanel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevStickerPanel[] $VALUES;
    public static final RevStickerPanel EFFECT_ATMOSPHERE;
    public static final RevStickerPanel EFFECT_GIFT;
    public static final RevStickerPanel STICKER;

    public static EnumEntries<RevStickerPanel> getEntries() {
        return $ENTRIES;
    }

    public static RevStickerPanel[] values() {
        return (RevStickerPanel[]) $VALUES.clone();
    }

    static {
        RevStickerPanel revStickerPanel = new RevStickerPanel("STICKER", 0);
        STICKER = revStickerPanel;
        RevStickerPanel revStickerPanel2 = new RevStickerPanel("EFFECT_GIFT", 1);
        EFFECT_GIFT = revStickerPanel2;
        RevStickerPanel revStickerPanel3 = new RevStickerPanel("EFFECT_ATMOSPHERE", 2);
        EFFECT_ATMOSPHERE = revStickerPanel3;
        RevStickerPanel[] revStickerPanelArr = {revStickerPanel, revStickerPanel2, revStickerPanel3};
        $VALUES = revStickerPanelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revStickerPanelArr);
    }

    public static RevStickerPanel valueOf(String str) {
        return (RevStickerPanel) Enum.valueOf(RevStickerPanel.class, str);
    }

    public RevStickerPanel(String str, int i) {
    }
}
