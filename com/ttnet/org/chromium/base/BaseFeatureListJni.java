package com.ttnet.org.chromium.base;

import com.ttnet.org.chromium.base.BaseFeatureList;
import com.ttnet.org.chromium.base.natives.GEN_JNI;

/* loaded from: classes50.dex */
public class BaseFeatureListJni implements BaseFeatureList.Natives {
    public static final JniStaticTestMocker<BaseFeatureList.Natives> TEST_HOOKS = new JniStaticTestMocker<BaseFeatureList.Natives>() { // from class: com.ttnet.org.chromium.base.BaseFeatureListJni.1
        @Override // com.ttnet.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(BaseFeatureList.Natives natives) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    public static BaseFeatureList.Natives testInstance;

    public static BaseFeatureList.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded(true);
        return new BaseFeatureListJni();
    }

    @Override // com.ttnet.org.chromium.base.BaseFeatureList.Natives
    public boolean isEnabled(String str) {
        return GEN_JNI.com_ttnet_org_chromium_base_BaseFeatureList_isEnabled(str);
    }
}
