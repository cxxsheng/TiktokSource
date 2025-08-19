package com.bytedance.common.jato.boost;

import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public class ModifyVsyncRate {
    public static volatile int inited;
    public static Field mDisplayEventReceiver;
    public static Field mReceiverPtr;

    public static native boolean nativeInit(long j);

    public static native int nativeSetRate(int i);

    static {
        JatoNativeLoader.loadLibrary();
        inited = -1;
        mDisplayEventReceiver = null;
        mReceiverPtr = null;
    }

    public static void initInner() throws NoSuchFieldException, SecurityException {
        Field declaredField = Choreographer.class.getDeclaredField("mDisplayEventReceiver");
        mDisplayEventReceiver = declaredField;
        declaredField.setAccessible(true);
        Field declaredField2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.DisplayEventReceiver").getDeclaredField("mReceiverPtr");
        mReceiverPtr = declaredField2;
        declaredField2.setAccessible(true);
    }

    public static int setRate(int i) {
        return nativeSetRate(Math.min(Math.max(i, 1), 120));
    }

    public static int setVsyncFps(int i) {
        if (i < 60 && i > 0) {
            return setRate(Math.round(60 / i));
        }
        return setRate(1);
    }

    public static boolean init(Choreographer choreographer) throws IllegalAccessException, IllegalArgumentException {
        if (inited == -1) {
            try {
                initInner();
                inited = 1;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.boo3.ModifyVsyncRate", "in", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                inited = 0;
            }
        }
        if (inited == 1) {
            try {
                return nativeInit(((Long) mReceiverPtr.get(mDisplayEventReceiver.get(choreographer))).longValue());
            } catch (IllegalAccessException | UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.com.jat5.boo3.ModifyVsyncRate", "in", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
