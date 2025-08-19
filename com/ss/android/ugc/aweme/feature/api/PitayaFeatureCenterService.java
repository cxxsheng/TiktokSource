package com.ss.android.ugc.aweme.feature.api;

import X.C135Z;
import X.C199947135a;
import kotlin.jvm.JvmStatic;

/* loaded from: classes36.dex */
public abstract class PitayaFeatureCenterService implements IPitayaFeatureCenterService {
    public static final C135Z Companion = new Object() { // from class: X.135Z
    };

    @Override // com.ss.android.ugc.aweme.feature.api.IPitayaFeatureCenterService
    public abstract /* synthetic */ void checkAndInit();

    @Override // com.ss.android.ugc.aweme.feature.api.IPitayaFeatureCenterService
    public abstract /* synthetic */ void onContinuousClicksUpdate(float f, float f2, float f3, float f4);

    @Override // com.ss.android.ugc.aweme.feature.api.IPitayaFeatureCenterService
    public abstract /* synthetic */ void onSlideSpeedUpdate(Float f, Float f2, Float f3);

    @Override // com.ss.android.ugc.aweme.feature.api.IPitayaFeatureCenterService
    public abstract /* synthetic */ void onTaskPageStatusChanged(String str, String str2);

    @JvmStatic
    public static final IPitayaFeatureCenterService instance() {
        Companion.getClass();
        return C199947135a.LIZ;
    }
}
