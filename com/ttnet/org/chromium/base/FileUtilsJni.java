package com.ttnet.org.chromium.base;

import com.ttnet.org.chromium.base.FileUtils;
import com.ttnet.org.chromium.base.natives.GEN_JNI;

/* loaded from: classes50.dex */
public class FileUtilsJni implements FileUtils.Natives {
    public static final JniStaticTestMocker<FileUtils.Natives> TEST_HOOKS = new JniStaticTestMocker<FileUtils.Natives>() { // from class: com.ttnet.org.chromium.base.FileUtilsJni.1
        @Override // com.ttnet.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(FileUtils.Natives natives) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    public static FileUtils.Natives testInstance;

    public static FileUtils.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded(false);
        return new FileUtilsJni();
    }

    @Override // com.ttnet.org.chromium.base.FileUtils.Natives
    public String getAbsoluteFilePath(String str) {
        return GEN_JNI.com_ttnet_org_chromium_base_FileUtils_getAbsoluteFilePath(str);
    }
}
