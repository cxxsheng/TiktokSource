package com.ss.videoarch.liveplayer.utils;

import com.ss.videoarch.liveplayer.VeLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel;

/* loaded from: classes16.dex */
public enum BmfSharpenLevel {
    VeryWeak(2.0f, 3.0f, 0.1f),
    Weak(3.0f, 3.0f, 0.1f),
    Medium(4.0f, 3.0f, 0.2f),
    Strong(5.0f, 3.0f, 0.3f),
    GAME1(4.5f, 5.0f, 0.1f),
    GAME2(5.0f, 5.0f, 0.15f);

    public float bmfGlobalThres;
    public float bmfOverflowRatio;
    public float bmfWeightThres;
    public int enableBMFAdaptive = 1;
    public float bmfInitialWeight = 1200.0f;
    public float lowWeightThres = 1.0f;

    BmfSharpenLevel(float f, float f2, float f3) {
        this.bmfWeightThres = f;
        this.bmfGlobalThres = f2;
        this.bmfOverflowRatio = f3;
    }

    public static VeLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel toVeLivePlayerVideoEffectSharpenLevel(float f, float f2, float f3, int i, float f4, float f5) {
        BmfSharpenLevel bmfSharpenLevel = VeryWeak;
        if (bmfSharpenLevel.bmfWeightThres == f && bmfSharpenLevel.bmfGlobalThres == f2 && bmfSharpenLevel.bmfOverflowRatio == f3 && bmfSharpenLevel.enableBMFAdaptive == i && bmfSharpenLevel.bmfInitialWeight == f4 && bmfSharpenLevel.lowWeightThres == f5) {
            return VeLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel.VeLivePlayerSharpenLevelVeryWeak;
        }
        BmfSharpenLevel bmfSharpenLevel2 = Weak;
        if (bmfSharpenLevel2.bmfWeightThres == f && bmfSharpenLevel2.bmfGlobalThres == f2 && bmfSharpenLevel2.bmfOverflowRatio == f3 && bmfSharpenLevel2.enableBMFAdaptive == i && bmfSharpenLevel2.bmfInitialWeight == f4 && bmfSharpenLevel2.lowWeightThres == f5) {
            return VeLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel.VeLivePlayerSharpenLevelWeak;
        }
        BmfSharpenLevel bmfSharpenLevel3 = Medium;
        if (bmfSharpenLevel3.bmfWeightThres == f && bmfSharpenLevel3.bmfGlobalThres == f2 && bmfSharpenLevel3.bmfOverflowRatio == f3 && bmfSharpenLevel3.enableBMFAdaptive == i && bmfSharpenLevel3.bmfInitialWeight == f4 && bmfSharpenLevel3.lowWeightThres == f5) {
            return VeLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel.VeLivePlayerSharpenLevelMedium;
        }
        BmfSharpenLevel bmfSharpenLevel4 = Strong;
        if (bmfSharpenLevel4.bmfWeightThres == f && bmfSharpenLevel4.bmfGlobalThres == f2 && bmfSharpenLevel4.bmfOverflowRatio == f3 && bmfSharpenLevel4.enableBMFAdaptive == i && bmfSharpenLevel4.bmfInitialWeight == f4 && bmfSharpenLevel4.lowWeightThres == f5) {
            return VeLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel.VeLivePlayerSharpenLevelStrong;
        }
        BmfSharpenLevel bmfSharpenLevel5 = GAME1;
        if (bmfSharpenLevel5.bmfWeightThres == f && bmfSharpenLevel5.bmfGlobalThres == f2 && bmfSharpenLevel5.bmfOverflowRatio == f3 && bmfSharpenLevel5.enableBMFAdaptive == i && bmfSharpenLevel5.bmfInitialWeight == f4 && bmfSharpenLevel5.lowWeightThres == f5) {
            return VeLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel.VeLivePlayerSharpenLevelGAME1;
        }
        BmfSharpenLevel bmfSharpenLevel6 = GAME2;
        if (bmfSharpenLevel6.bmfWeightThres == f && bmfSharpenLevel6.bmfGlobalThres == f2 && bmfSharpenLevel6.bmfOverflowRatio == f3 && bmfSharpenLevel6.enableBMFAdaptive == i && bmfSharpenLevel6.bmfInitialWeight == f4 && bmfSharpenLevel6.lowWeightThres == f5) {
            return VeLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel.VeLivePlayerSharpenLevelGAME2;
        }
        return VeLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel.VeLivePlayerSharpenLevelUnknown;
    }
}
