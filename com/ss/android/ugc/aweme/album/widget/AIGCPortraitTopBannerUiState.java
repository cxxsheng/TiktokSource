package com.ss.android.ugc.aweme.album.widget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AIGCPortraitTopBannerUiState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AIGCPortraitTopBannerUiState[] $VALUES;
    public static final AIGCPortraitTopBannerUiState ADD_PORTRAIT;
    public static final AIGCPortraitTopBannerUiState SHOW_PORTRAIT;
    public static final AIGCPortraitTopBannerUiState SHOW_PORTRAIT_LOADING;

    public static EnumEntries<AIGCPortraitTopBannerUiState> getEntries() {
        return $ENTRIES;
    }

    public static AIGCPortraitTopBannerUiState[] values() {
        return (AIGCPortraitTopBannerUiState[]) $VALUES.clone();
    }

    static {
        AIGCPortraitTopBannerUiState aIGCPortraitTopBannerUiState = new AIGCPortraitTopBannerUiState("SHOW_PORTRAIT_LOADING", 0);
        SHOW_PORTRAIT_LOADING = aIGCPortraitTopBannerUiState;
        AIGCPortraitTopBannerUiState aIGCPortraitTopBannerUiState2 = new AIGCPortraitTopBannerUiState("SHOW_PORTRAIT", 1);
        SHOW_PORTRAIT = aIGCPortraitTopBannerUiState2;
        AIGCPortraitTopBannerUiState aIGCPortraitTopBannerUiState3 = new AIGCPortraitTopBannerUiState("ADD_PORTRAIT", 2);
        ADD_PORTRAIT = aIGCPortraitTopBannerUiState3;
        AIGCPortraitTopBannerUiState[] aIGCPortraitTopBannerUiStateArr = {aIGCPortraitTopBannerUiState, aIGCPortraitTopBannerUiState2, aIGCPortraitTopBannerUiState3};
        $VALUES = aIGCPortraitTopBannerUiStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aIGCPortraitTopBannerUiStateArr);
    }

    public static AIGCPortraitTopBannerUiState valueOf(String str) {
        return (AIGCPortraitTopBannerUiState) Enum.valueOf(AIGCPortraitTopBannerUiState.class, str);
    }

    public AIGCPortraitTopBannerUiState(String str, int i) {
    }
}
