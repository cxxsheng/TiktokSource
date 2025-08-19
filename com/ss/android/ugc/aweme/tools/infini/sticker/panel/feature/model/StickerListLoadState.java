package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class StickerListLoadState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StickerListLoadState[] $VALUES;
    public static final StickerListLoadState LOADING;
    public static final StickerListLoadState LOAD_END;
    public static final StickerListLoadState LOAD_ERROR;
    public static final StickerListLoadState NONE;

    public static EnumEntries<StickerListLoadState> getEntries() {
        return $ENTRIES;
    }

    public static StickerListLoadState[] values() {
        return (StickerListLoadState[]) $VALUES.clone();
    }

    static {
        StickerListLoadState stickerListLoadState = new StickerListLoadState("NONE", 0);
        NONE = stickerListLoadState;
        StickerListLoadState stickerListLoadState2 = new StickerListLoadState("LOADING", 1);
        LOADING = stickerListLoadState2;
        StickerListLoadState stickerListLoadState3 = new StickerListLoadState("LOAD_END", 2);
        LOAD_END = stickerListLoadState3;
        StickerListLoadState stickerListLoadState4 = new StickerListLoadState("LOAD_ERROR", 3);
        LOAD_ERROR = stickerListLoadState4;
        StickerListLoadState[] stickerListLoadStateArr = {stickerListLoadState, stickerListLoadState2, stickerListLoadState3, stickerListLoadState4};
        $VALUES = stickerListLoadStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stickerListLoadStateArr);
    }

    public static StickerListLoadState valueOf(String str) {
        return (StickerListLoadState) Enum.valueOf(StickerListLoadState.class, str);
    }

    public StickerListLoadState(String str, int i) {
    }
}
