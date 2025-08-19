package com.bytedance.common.jato;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes14.dex */
public class JatoNativeLoader {
    public static final List<String> sBlockJNIMethods = new LinkedList();
    public static int sIsLoaded;

    public static native void addJNIGuardBlackList(String str);

    public static boolean isLoaded() {
        if (sIsLoaded > 0) {
            return true;
        }
        return false;
    }

    public static synchronized boolean loadLibrary() {
        int i = sIsLoaded;
        boolean z = false;
        if (i != 0) {
            if (i > 0) {
                z = true;
            }
            return z;
        }
        try {
            System.loadLibrary("jato");
            Iterator<String> it = sBlockJNIMethods.iterator();
            while (it.hasNext()) {
                addJNIGuardBlackList(it.next());
            }
            sBlockJNIMethods.clear();
            sIsLoaded = 1;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.JatoNativeLoader", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            sIsLoaded = -1;
        }
        if (sIsLoaded > 0) {
            z = true;
        }
        return z;
    }

    public static boolean addJNIGuardBlockFunc(List<String> list) {
        if (isLoaded()) {
            return false;
        }
        sBlockJNIMethods.addAll(list);
        return true;
    }
}
