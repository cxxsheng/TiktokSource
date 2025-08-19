package com.ss.android.ugc.tools.infosticker.repository.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class InfoStickerState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InfoStickerState[] $VALUES;
    public static final InfoStickerState INFO_STICKER_STATE_DOWNLOADING;
    public static final InfoStickerState INFO_STICKER_STATE_DOWNLOAD_FAILED;
    public static final InfoStickerState INFO_STICKER_STATE_DOWNLOAD_SUCCESS;
    public static final InfoStickerState INFO_STICKER_STATE_NOT_DOWNLOAD;
    public static final InfoStickerState INFO_STICKER_STATE_UNKNOWN;

    public static EnumEntries<InfoStickerState> getEntries() {
        return $ENTRIES;
    }

    public static InfoStickerState[] values() {
        return (InfoStickerState[]) $VALUES.clone();
    }

    static {
        InfoStickerState infoStickerState = new InfoStickerState("INFO_STICKER_STATE_UNKNOWN", 0);
        INFO_STICKER_STATE_UNKNOWN = infoStickerState;
        InfoStickerState infoStickerState2 = new InfoStickerState("INFO_STICKER_STATE_NOT_DOWNLOAD", 1);
        INFO_STICKER_STATE_NOT_DOWNLOAD = infoStickerState2;
        InfoStickerState infoStickerState3 = new InfoStickerState("INFO_STICKER_STATE_DOWNLOADING", 2);
        INFO_STICKER_STATE_DOWNLOADING = infoStickerState3;
        InfoStickerState infoStickerState4 = new InfoStickerState("INFO_STICKER_STATE_DOWNLOAD_SUCCESS", 3);
        INFO_STICKER_STATE_DOWNLOAD_SUCCESS = infoStickerState4;
        InfoStickerState infoStickerState5 = new InfoStickerState("INFO_STICKER_STATE_DOWNLOAD_FAILED", 4);
        INFO_STICKER_STATE_DOWNLOAD_FAILED = infoStickerState5;
        InfoStickerState[] infoStickerStateArr = {infoStickerState, infoStickerState2, infoStickerState3, infoStickerState4, infoStickerState5};
        $VALUES = infoStickerStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(infoStickerStateArr);
    }

    public static InfoStickerState valueOf(String str) {
        return (InfoStickerState) Enum.valueOf(InfoStickerState.class, str);
    }

    public InfoStickerState(String str, int i) {
    }
}
