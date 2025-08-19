package com.bytedance.common.jato.memory;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes.dex */
public class HeapReferenceCutter {
    public static native void nCutReference(Object[] objArr);

    public static native void nReplaceReference(Object[] objArr, Object[] objArr2, boolean z);

    public static void cutReference(Object[] objArr) {
        if (Build.VERSION.SDK_INT < 26 || objArr == null || objArr.length == 0 || !JatoNativeLoader.loadLibrary()) {
            return;
        }
        try {
            nCutReference(objArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.mem.HeapReferenceCutter", "cutReference", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void ReplaceReference(Object[] objArr, Object[] objArr2, boolean z) {
        if (Build.VERSION.SDK_INT < 26 || objArr == null || objArr.length == 0 || objArr2 == null || objArr2.length == 0 || objArr2.length != objArr.length || !JatoNativeLoader.loadLibrary()) {
            return;
        }
        try {
            nReplaceReference(objArr, objArr2, z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.mem.HeapReferenceCutter", "ReplaceReference", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
