package com.bytedance.common.jato.jit;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.jato.util.ArtVersion;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* loaded from: classes3.dex */
public class JitCompiler {
    public static int artVersion = -1;
    public static volatile boolean canForceSaveProfile;
    public static Handler handler;
    public static Field sArtMethodField;
    public static HandlerThread thread;

    public static native boolean checkCanJit(long j, String str);

    public static native boolean nativeCompile(long j, String str);

    public static native boolean nativeCompile14(long j, String str);

    public static native void nativeForceSaveProfile();

    public static native boolean nativeHookProfileSaverBug();

    public static native boolean nativeInit();

    public static void forceSaveProfile() {
        if (!canForceSaveProfile) {
            return;
        }
        nativeForceSaveProfile();
    }

    public static void hookProfileSaverBug() {
        int i = Build.VERSION.SDK_INT;
        if (i < 29) {
            return;
        }
        if (i < 31) {
            canForceSaveProfile = nativeHookProfileSaverBug();
        } else {
            canForceSaveProfile = true;
        }
    }

    static {
        if (JatoNativeLoader.loadLibrary()) {
            try {
                if (nativeInit()) {
                    artVersion = ArtVersion.getVersion();
                    Field declaredField = Method.class.getSuperclass().getDeclaredField("artMethod");
                    sArtMethodField = declaredField;
                    declaredField.setAccessible(true);
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("JatoJitCompiler");
                    thread = pthreadHandlerThreadV2;
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    TransmitHandler transmitHandler = new TransmitHandler(thread.getLooper());
                    QmiHandler.setName2(transmitHandler, "JitCompiler_<clinit>_handler");
                    handler = transmitHandler;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.jat5.jit.JitCompiler", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
                sArtMethodField = null;
            }
        }
    }

    public static boolean compileConstructor(Constructor constructor) {
        return compileInner(constructor);
    }

    public static void compile(final Object obj) {
        if (sArtMethodField == null) {
            return;
        }
        handler.post(new Runnable() { // from class: com.bytedance.common.jato.jit.JitCompiler.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                Object obj2 = obj;
                if (obj2 instanceof Method) {
                    JitCompiler.compileMethod((Method) obj2);
                } else {
                    if (!(obj2 instanceof Constructor)) {
                        return;
                    }
                    JitCompiler.compileConstructor((Constructor) obj2);
                }
            }
        });
    }

    public static boolean compileInner(Object obj) {
        int i = artVersion;
        try {
            long jLongValue = ((Long) sArtMethodField.get(obj)).longValue();
            String string = obj.toString();
            if (!checkCanJit(jLongValue, string)) {
                return false;
            }
            if (artVersion >= 34) {
                return nativeCompile14(jLongValue, string);
            }
            return nativeCompile(jLongValue, string);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.jit.JitCompiler", "compileInner", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean compileMethod(Method method) {
        if (!Modifier.isAbstract(method.getModifiers()) && !Modifier.isNative(method.getModifiers()) && !Modifier.isStatic(method.getModifiers())) {
            return compileInner(method);
        }
        return false;
    }
}
