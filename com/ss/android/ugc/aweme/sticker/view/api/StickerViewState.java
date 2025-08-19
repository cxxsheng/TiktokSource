package com.ss.android.ugc.aweme.sticker.view.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class StickerViewState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StickerViewState[] $VALUES;
    public static final StickerViewState HIDDEN;
    public static final StickerViewState PRE_HIDE;
    public static final StickerViewState PRE_SHOW;
    public static final StickerViewState SHOWN;

    public static EnumEntries<StickerViewState> getEntries() {
        return $ENTRIES;
    }

    public static StickerViewState[] values() {
        return (StickerViewState[]) $VALUES.clone();
    }

    static {
        StickerViewState stickerViewState = new StickerViewState("PRE_SHOW", 0);
        PRE_SHOW = stickerViewState;
        StickerViewState stickerViewState2 = new StickerViewState("SHOWN", 1);
        SHOWN = stickerViewState2;
        StickerViewState stickerViewState3 = new StickerViewState("PRE_HIDE", 2);
        PRE_HIDE = stickerViewState3;
        StickerViewState stickerViewState4 = new StickerViewState("HIDDEN", 3);
        HIDDEN = stickerViewState4;
        StickerViewState[] stickerViewStateArr = {stickerViewState, stickerViewState2, stickerViewState3, stickerViewState4};
        $VALUES = stickerViewStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stickerViewStateArr);
    }

    public static StickerViewState valueOf(String str) {
        return (StickerViewState) Enum.valueOf(StickerViewState.class, str);
    }

    public StickerViewState(String str, int i) {
    }
}
