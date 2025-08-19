package com.ss.android.ugc.tools.infosticker.repository.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class ProviderStickerState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProviderStickerState[] $VALUES;
    public static final ProviderStickerState PROVIDER_STICKER_STATE_DOWNLOADING;
    public static final ProviderStickerState PROVIDER_STICKER_STATE_DOWNLOAD_FAILED;
    public static final ProviderStickerState PROVIDER_STICKER_STATE_DOWNLOAD_SUCCESS;
    public static final ProviderStickerState PROVIDER_STICKER_STATE_NOT_DOWNLOAD;
    public static final ProviderStickerState PROVIDER_STICKER_STATE_UNKNOWN;

    public static EnumEntries<ProviderStickerState> getEntries() {
        return $ENTRIES;
    }

    public static ProviderStickerState[] values() {
        return (ProviderStickerState[]) $VALUES.clone();
    }

    static {
        ProviderStickerState providerStickerState = new ProviderStickerState("PROVIDER_STICKER_STATE_UNKNOWN", 0);
        PROVIDER_STICKER_STATE_UNKNOWN = providerStickerState;
        ProviderStickerState providerStickerState2 = new ProviderStickerState("PROVIDER_STICKER_STATE_NOT_DOWNLOAD", 1);
        PROVIDER_STICKER_STATE_NOT_DOWNLOAD = providerStickerState2;
        ProviderStickerState providerStickerState3 = new ProviderStickerState("PROVIDER_STICKER_STATE_DOWNLOADING", 2);
        PROVIDER_STICKER_STATE_DOWNLOADING = providerStickerState3;
        ProviderStickerState providerStickerState4 = new ProviderStickerState("PROVIDER_STICKER_STATE_DOWNLOAD_SUCCESS", 3);
        PROVIDER_STICKER_STATE_DOWNLOAD_SUCCESS = providerStickerState4;
        ProviderStickerState providerStickerState5 = new ProviderStickerState("PROVIDER_STICKER_STATE_DOWNLOAD_FAILED", 4);
        PROVIDER_STICKER_STATE_DOWNLOAD_FAILED = providerStickerState5;
        ProviderStickerState[] providerStickerStateArr = {providerStickerState, providerStickerState2, providerStickerState3, providerStickerState4, providerStickerState5};
        $VALUES = providerStickerStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(providerStickerStateArr);
    }

    public static ProviderStickerState valueOf(String str) {
        return (ProviderStickerState) Enum.valueOf(ProviderStickerState.class, str);
    }

    public ProviderStickerState(String str, int i) {
    }
}
