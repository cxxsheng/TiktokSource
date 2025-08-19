package com.ttnet.org.chromium.base;

import com.ttnet.org.chromium.base.FeatureList;
import com.ttnet.org.chromium.base.natives.GEN_JNI;

/* loaded from: classes50.dex */
public class FeatureListJni implements FeatureList.Natives {
    public static final JniStaticTestMocker<FeatureList.Natives> TEST_HOOKS = new JniStaticTestMocker<FeatureList.Natives>() { // from class: com.ttnet.org.chromium.base.FeatureListJni.1
        @Override // com.ttnet.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(FeatureList.Natives natives) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    public static FeatureList.Natives testInstance;

    @Override // com.ttnet.org.chromium.base.FeatureList.Natives
    public boolean isInitialized() {
        return GEN_JNI.com_ttnet_org_chromium_base_FeatureList_isInitialized();
    }

    public static FeatureList.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded(true);
        return new FeatureListJni();
    }
}
