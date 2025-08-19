package com.ss.android.ugc.tools.infosticker.view.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class StickerViewLoadState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StickerViewLoadState[] $VALUES;
    public static final StickerViewLoadState CANCEL;
    public static final StickerViewLoadState LOAD_FAIL;
    public static final StickerViewLoadState LOAD_SUCCESS;

    public static EnumEntries<StickerViewLoadState> getEntries() {
        return $ENTRIES;
    }

    public static StickerViewLoadState[] values() {
        return (StickerViewLoadState[]) $VALUES.clone();
    }

    static {
        StickerViewLoadState stickerViewLoadState = new StickerViewLoadState("LOAD_SUCCESS", 0);
        LOAD_SUCCESS = stickerViewLoadState;
        StickerViewLoadState stickerViewLoadState2 = new StickerViewLoadState("LOAD_FAIL", 1);
        LOAD_FAIL = stickerViewLoadState2;
        StickerViewLoadState stickerViewLoadState3 = new StickerViewLoadState("CANCEL", 2);
        CANCEL = stickerViewLoadState3;
        StickerViewLoadState[] stickerViewLoadStateArr = {stickerViewLoadState, stickerViewLoadState2, stickerViewLoadState3};
        $VALUES = stickerViewLoadStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stickerViewLoadStateArr);
    }

    public static StickerViewLoadState valueOf(String str) {
        return (StickerViewLoadState) Enum.valueOf(StickerViewLoadState.class, str);
    }

    public StickerViewLoadState(String str, int i) {
    }
}
