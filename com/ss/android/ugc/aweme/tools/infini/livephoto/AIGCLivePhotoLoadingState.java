package com.ss.android.ugc.aweme.tools.infini.livephoto;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AIGCLivePhotoLoadingState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AIGCLivePhotoLoadingState[] $VALUES;
    public static final AIGCLivePhotoLoadingState CANCEL;
    public static final AIGCLivePhotoLoadingState IDLE;
    public static final AIGCLivePhotoLoadingState PROGRESSING;
    public static final AIGCLivePhotoLoadingState RESULT;

    public static EnumEntries<AIGCLivePhotoLoadingState> getEntries() {
        return $ENTRIES;
    }

    public static AIGCLivePhotoLoadingState[] values() {
        return (AIGCLivePhotoLoadingState[]) $VALUES.clone();
    }

    static {
        AIGCLivePhotoLoadingState aIGCLivePhotoLoadingState = new AIGCLivePhotoLoadingState("IDLE", 0);
        IDLE = aIGCLivePhotoLoadingState;
        AIGCLivePhotoLoadingState aIGCLivePhotoLoadingState2 = new AIGCLivePhotoLoadingState("PROGRESSING", 1);
        PROGRESSING = aIGCLivePhotoLoadingState2;
        AIGCLivePhotoLoadingState aIGCLivePhotoLoadingState3 = new AIGCLivePhotoLoadingState("CANCEL", 2);
        CANCEL = aIGCLivePhotoLoadingState3;
        AIGCLivePhotoLoadingState aIGCLivePhotoLoadingState4 = new AIGCLivePhotoLoadingState("RESULT", 3);
        RESULT = aIGCLivePhotoLoadingState4;
        AIGCLivePhotoLoadingState[] aIGCLivePhotoLoadingStateArr = {aIGCLivePhotoLoadingState, aIGCLivePhotoLoadingState2, aIGCLivePhotoLoadingState3, aIGCLivePhotoLoadingState4};
        $VALUES = aIGCLivePhotoLoadingStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aIGCLivePhotoLoadingStateArr);
    }

    public static AIGCLivePhotoLoadingState valueOf(String str) {
        return (AIGCLivePhotoLoadingState) Enum.valueOf(AIGCLivePhotoLoadingState.class, str);
    }

    public AIGCLivePhotoLoadingState(String str, int i) {
    }
}
