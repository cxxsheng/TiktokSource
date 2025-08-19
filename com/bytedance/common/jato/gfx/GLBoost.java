package com.bytedance.common.jato.gfx;

import android.text.TextUtils;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes.dex */
public class GLBoost {
    public static native void nativePromote(int[] iArr);

    public static synchronized void promoteGLPriority(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (JatoXL.isInited() && JatoNativeLoader.loadLibrary()) {
            String strTrim = str.trim();
            int[] iArr = new int[4];
            for (int i = 0; i < strTrim.length(); i++) {
                if (i < 4) {
                    try {
                        iArr[i] = Integer.parseInt(String.valueOf(strTrim.charAt(i)));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.com.jat5.gfx.GLBoost", "promoteGLPriority", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
            nativePromote(iArr);
        }
    }
}
