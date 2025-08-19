package com.ttnet.org.chromium.base;

import com.ttnet.org.chromium.base.JavaExceptionReporter;
import com.ttnet.org.chromium.base.natives.GEN_JNI;

/* loaded from: classes50.dex */
public class JavaExceptionReporterJni implements JavaExceptionReporter.Natives {
    public static final JniStaticTestMocker<JavaExceptionReporter.Natives> TEST_HOOKS = new JniStaticTestMocker<JavaExceptionReporter.Natives>() { // from class: com.ttnet.org.chromium.base.JavaExceptionReporterJni.1
        @Override // com.ttnet.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(JavaExceptionReporter.Natives natives) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    public static JavaExceptionReporter.Natives testInstance;

    public static JavaExceptionReporter.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded(true);
        return new JavaExceptionReporterJni();
    }

    @Override // com.ttnet.org.chromium.base.JavaExceptionReporter.Natives
    public void reportJavaStackTrace(String str) {
        GEN_JNI.com_ttnet_org_chromium_base_JavaExceptionReporter_reportJavaStackTrace(str);
    }

    @Override // com.ttnet.org.chromium.base.JavaExceptionReporter.Natives
    public void reportJavaException(boolean z, Throwable th) {
        GEN_JNI.com_ttnet_org_chromium_base_JavaExceptionReporter_reportJavaException(z, th);
    }
}
