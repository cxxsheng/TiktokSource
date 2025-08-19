package com.ss.android.ugc.aweme.longvideoplus.ad.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class MidAdLoadStep {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MidAdLoadStep[] $VALUES;
    public static final MidAdLoadStep AD_DATA_INIT_COMPLETED;
    public static final MidAdLoadStep AD_DATA_INIT_FAILED;
    public static final MidAdLoadStep AD_DATA_NOT_INIT;
    public static final MidAdLoadStep AD_PLAYER_INIT_COMPLETED;
    public static final MidAdLoadStep AD_PLAYER_INIT_FAILED;
    public static final MidAdLoadStep AD_PLAY_FAILED;
    public static final MidAdLoadStep AD_PLAY_SUCCESS;
    public static final MidAdLoadStep DISLIKE_AD;
    public static final MidAdLoadStep ENTER_INTERSTITIAL_AD_FREE_SCENE;
    public static final MidAdLoadStep SURFACE_INIT_COMPLETED;
    public static final MidAdLoadStep SURFACE_INIT_FAILED;

    public static EnumEntries<MidAdLoadStep> getEntries() {
        return $ENTRIES;
    }

    public static MidAdLoadStep[] values() {
        return (MidAdLoadStep[]) $VALUES.clone();
    }

    static {
        MidAdLoadStep midAdLoadStep = new MidAdLoadStep("AD_DATA_NOT_INIT", 0);
        AD_DATA_NOT_INIT = midAdLoadStep;
        MidAdLoadStep midAdLoadStep2 = new MidAdLoadStep("AD_DATA_INIT_COMPLETED", 1);
        AD_DATA_INIT_COMPLETED = midAdLoadStep2;
        MidAdLoadStep midAdLoadStep3 = new MidAdLoadStep("AD_DATA_INIT_FAILED", 2);
        AD_DATA_INIT_FAILED = midAdLoadStep3;
        MidAdLoadStep midAdLoadStep4 = new MidAdLoadStep("SURFACE_INIT_COMPLETED", 3);
        SURFACE_INIT_COMPLETED = midAdLoadStep4;
        MidAdLoadStep midAdLoadStep5 = new MidAdLoadStep("SURFACE_INIT_FAILED", 4);
        SURFACE_INIT_FAILED = midAdLoadStep5;
        MidAdLoadStep midAdLoadStep6 = new MidAdLoadStep("AD_PLAYER_INIT_COMPLETED", 5);
        AD_PLAYER_INIT_COMPLETED = midAdLoadStep6;
        MidAdLoadStep midAdLoadStep7 = new MidAdLoadStep("AD_PLAYER_INIT_FAILED", 6);
        AD_PLAYER_INIT_FAILED = midAdLoadStep7;
        MidAdLoadStep midAdLoadStep8 = new MidAdLoadStep("AD_PLAY_SUCCESS", 7);
        AD_PLAY_SUCCESS = midAdLoadStep8;
        MidAdLoadStep midAdLoadStep9 = new MidAdLoadStep("AD_PLAY_FAILED", 8);
        AD_PLAY_FAILED = midAdLoadStep9;
        MidAdLoadStep midAdLoadStep10 = new MidAdLoadStep("ENTER_INTERSTITIAL_AD_FREE_SCENE", 9);
        ENTER_INTERSTITIAL_AD_FREE_SCENE = midAdLoadStep10;
        MidAdLoadStep midAdLoadStep11 = new MidAdLoadStep("DISLIKE_AD", 10);
        DISLIKE_AD = midAdLoadStep11;
        MidAdLoadStep[] midAdLoadStepArr = {midAdLoadStep, midAdLoadStep2, midAdLoadStep3, midAdLoadStep4, midAdLoadStep5, midAdLoadStep6, midAdLoadStep7, midAdLoadStep8, midAdLoadStep9, midAdLoadStep10, midAdLoadStep11};
        $VALUES = midAdLoadStepArr;
        $ENTRIES = EnumEntriesKt.enumEntries(midAdLoadStepArr);
    }

    public static MidAdLoadStep valueOf(String str) {
        return (MidAdLoadStep) Enum.valueOf(MidAdLoadStep.class, str);
    }

    public MidAdLoadStep(String str, int i) {
    }
}
