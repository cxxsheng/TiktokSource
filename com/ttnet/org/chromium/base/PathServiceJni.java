package com.ttnet.org.chromium.base;

import com.ttnet.org.chromium.base.PathService;
import com.ttnet.org.chromium.base.natives.GEN_JNI;

/* loaded from: classes50.dex */
public class PathServiceJni implements PathService.Natives {
    public static final JniStaticTestMocker<PathService.Natives> TEST_HOOKS = new JniStaticTestMocker<PathService.Natives>() { // from class: com.ttnet.org.chromium.base.PathServiceJni.1
        @Override // com.ttnet.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(PathService.Natives natives) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    public static PathService.Natives testInstance;

    public static PathService.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded(false);
        return new PathServiceJni();
    }

    @Override // com.ttnet.org.chromium.base.PathService.Natives
    public void override(int i, String str) {
        GEN_JNI.com_ttnet_org_chromium_base_PathService_override(i, str);
    }
}
