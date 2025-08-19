package com.ttnet.org.chromium.net;

import com.ttnet.org.chromium.base.JniStaticTestMocker;
import com.ttnet.org.chromium.base.NativeLibraryLoadedStatus;
import com.ttnet.org.chromium.base.natives.GEN_JNI;
import com.ttnet.org.chromium.net.GURLUtils;

/* loaded from: classes50.dex */
public class GURLUtilsJni implements GURLUtils.Natives {
    public static final JniStaticTestMocker<GURLUtils.Natives> TEST_HOOKS = new JniStaticTestMocker<GURLUtils.Natives>() { // from class: com.ttnet.org.chromium.net.GURLUtilsJni.1
        @Override // com.ttnet.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(GURLUtils.Natives natives) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    public static GURLUtils.Natives testInstance;

    public static GURLUtils.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded(false);
        return new GURLUtilsJni();
    }

    @Override // com.ttnet.org.chromium.net.GURLUtils.Natives
    public String getOrigin(String str) {
        return GEN_JNI.com_ttnet_org_chromium_net_GURLUtils_getOrigin(str);
    }
}
