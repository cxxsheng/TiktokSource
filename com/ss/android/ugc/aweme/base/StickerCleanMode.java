package com.ss.android.ugc.aweme.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class StickerCleanMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StickerCleanMode[] $VALUES;
    public static final StickerCleanMode FAST_SPEED;
    public static final StickerCleanMode NORMAL;
    public static final StickerCleanMode PINCH;

    public static EnumEntries<StickerCleanMode> getEntries() {
        return $ENTRIES;
    }

    public static StickerCleanMode[] values() {
        return (StickerCleanMode[]) $VALUES.clone();
    }

    static {
        StickerCleanMode stickerCleanMode = new StickerCleanMode("NORMAL", 0);
        NORMAL = stickerCleanMode;
        StickerCleanMode stickerCleanMode2 = new StickerCleanMode("FAST_SPEED", 1);
        FAST_SPEED = stickerCleanMode2;
        StickerCleanMode stickerCleanMode3 = new StickerCleanMode("PINCH", 2);
        PINCH = stickerCleanMode3;
        StickerCleanMode[] stickerCleanModeArr = {stickerCleanMode, stickerCleanMode2, stickerCleanMode3};
        $VALUES = stickerCleanModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stickerCleanModeArr);
    }

    public static StickerCleanMode valueOf(String str) {
        return (StickerCleanMode) Enum.valueOf(StickerCleanMode.class, str);
    }

    public StickerCleanMode(String str, int i) {
    }
}
