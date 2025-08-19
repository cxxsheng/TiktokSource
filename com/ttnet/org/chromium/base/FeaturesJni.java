package com.ttnet.org.chromium.base;

import com.ttnet.org.chromium.base.Features;
import com.ttnet.org.chromium.base.natives.GEN_JNI;

/* loaded from: classes50.dex */
public class FeaturesJni implements Features.Natives {
    public static final JniStaticTestMocker<Features.Natives> TEST_HOOKS = new JniStaticTestMocker<Features.Natives>() { // from class: com.ttnet.org.chromium.base.FeaturesJni.1
        @Override // com.ttnet.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(Features.Natives natives) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    public static Features.Natives testInstance;

    public static Features.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded(true);
        return new FeaturesJni();
    }

    @Override // com.ttnet.org.chromium.base.Features.Natives
    public boolean isEnabled(long j) {
        return GEN_JNI.com_ttnet_org_chromium_base_Features_isEnabled(j);
    }

    @Override // com.ttnet.org.chromium.base.Features.Natives
    public boolean getFieldTrialParamByFeatureAsBoolean(long j, String str, boolean z) {
        return GEN_JNI.com_ttnet_org_chromium_base_Features_getFieldTrialParamByFeatureAsBoolean(j, str, z);
    }
}
