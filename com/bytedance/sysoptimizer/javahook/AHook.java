package com.bytedance.sysoptimizer.javahook;

import X.C1278600jGh;
import X.C698802hL;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.shadowhook.ShadowHook;
import com.bytedance.sysoptimizer.BitmapRecycleOpt;
import com.bytedance.sysoptimizer.FindCatchBlockOpt;
import com.bytedance.sysoptimizer.LogVerbosityUtil;
import com.bytedance.sysoptimizer.SysOptimizer;
import com.bytedance.sysoptimizer.perflock.DoubleReflectUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.io.PrintStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes21.dex */
public class AHook {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static Field artMethodField;
    public static Method dummyInvokeMethod;
    public static Method invokeMethod;
    public static Method invokeMethodFast;
    public static final AtomicBoolean sInit = new AtomicBoolean(false);
    public static ConcurrentHashMap<String, HookItem> sOriginMethod = new ConcurrentHashMap<>();
    public static ConcurrentHashMap<String, Constructor> sOriginConstructor = new ConcurrentHashMap<>();
    public static volatile ICallback sCallback = null;

    public interface ICallback {
        int d(String str, String str2);

        int e(String str, String str2);

        int e(String str, String str2, Throwable th);
    }

    public static native Object invoke(long j, String str, Object obj, Object obj2, Object... objArr);

    public static native int nClearTLSIgnoreFlag(long j, Class cls, boolean z);

    public static native void nDumpClz(Class cls);

    public static native void nDumpObj(Object obj);

    public static native void nEnsureFastNative(long j);

    public static native int nSetTLSIgnoreFlag(long j, Class cls, boolean z);

    public static native int nStart(long j, long j2, long[] jArr);

    public static native void reservedForJniOffset();

    public static class HookItem {
        public Method origin;
        public Constructor originConst;
        public Method proxy;
        public Constructor proxyConst;
        public boolean unHookVTableWhenInvokeOrigin;

        public HookItem() {
        }
    }

    public static Field getArtMethodField() {
        Field field = artMethodField;
        if (field == null) {
            Field field2 = DoubleReflectUtils.getField(Executable.class, "artMethod");
            artMethodField = field2;
            return field2;
        }
        return field;
    }

    public static void beforeHook() {
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: com.bytedance.sysoptimizer.javahook.AHook.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(128, 128, Bitmap.Config.ARGB_8888).recycle();
                        SystemClock.sleep(1L);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sys2.javahook.AHook$4", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        throw new IllegalStateException(th);
                    }
                }
            }
        }));
        SystemClock.sleep(100L);
    }

    public static synchronized ICallback getCallback() {
        ICallback iCallback;
        iCallback = sCallback;
        if (iCallback == null) {
            iCallback = new ICallback() { // from class: com.bytedance.sysoptimizer.javahook.AHook.1
                @Override // com.bytedance.sysoptimizer.javahook.AHook.ICallback
                public int d(String str, String str2) {
                    PrintStream printStream = System.out;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(", ");
                    sb.append(str2);
                    printStream.println(StringBuilderCache.release(sb));
                    return 0;
                }

                @Override // com.bytedance.sysoptimizer.javahook.AHook.ICallback
                public int e(String str, String str2) {
                    PrintStream printStream = System.err;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(", ");
                    sb.append(str2);
                    printStream.println(StringBuilderCache.release(sb));
                    return 0;
                }

                @Override // com.bytedance.sysoptimizer.javahook.AHook.ICallback
                public int e(String str, String str2, Throwable th) {
                    PrintStream printStream = System.err;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(", ");
                    sb.append(str2);
                    sb.append(", ");
                    sb.append(th);
                    printStream.println(StringBuilderCache.release(sb));
                    return 0;
                }
            };
            updateCallback(iCallback);
        }
        return iCallback;
    }

    public final void dummyInvoke() {
        try {
            Object.class.hashCode();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sys2.javahook.AHook", "dummyInvoke", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void assertHookBitmapRecycle() {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(128, 128, Bitmap.Config.ARGB_8888);
        try {
            FindCatchBlockOpt.Util.printMethods("android.graphics.Bitmap", bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            BitmapRecycleOpt.start(null, false);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
            if (!bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.isRecycled()) {
            } else {
                throw new IllegalStateException();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sys2.javahook.AHook", "assertHookBitmapRecycle", "java/lang/Throwable", ProfileManager.VERSION);
            throw new IllegalStateException(th);
        }
    }

    public static void assertHookMessageQueue() {
        try {
            MessageQueue messageQueueMyQueue = Looper.myQueue();
            FindCatchBlockOpt.Util.printMethods("java.lang.Class", messageQueueMyQueue.getClass());
            FindCatchBlockOpt.Util.printMethods("android.os.MessageQueue", messageQueueMyQueue);
            callOrigin("android.os.MessageQueue.removeSyncBarrier(I)V", messageQueueMyQueue, 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sys2.javahook.AHook", "assertHookMessageQueue", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static Method getDummyInvokeMethod() {
        Method method = dummyInvokeMethod;
        if (method == null) {
            try {
                dummyInvokeMethod = DoubleReflectUtils.getMethodInner(AHook.class, "dummyInvoke", new Class[0]);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sys2.javahook.AHook", "getDummyInvokeMethod", "java/lang/Throwable", ProfileManager.VERSION);
                getCallback().e("AHook", "getDummyInvokeMethod", th);
            }
            return dummyInvokeMethod;
        }
        return method;
    }

    public static Method getMethodInvoke() {
        Method method = invokeMethod;
        if (method == null) {
            try {
                invokeMethod = DoubleReflectUtils.getMethodInner(Method.class, "invoke", Object.class, Object[].class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sys2.javahook.AHook", "getMethodInvoke", "java/lang/Throwable", ProfileManager.VERSION);
                getCallback().e("AHook", "getMethodInvoke", th);
            }
            return invokeMethod;
        }
        return method;
    }

    public static Method getMethodInvokeFast() {
        Method method = invokeMethodFast;
        if (method == null) {
            try {
                invokeMethodFast = DoubleReflectUtils.getMethodInner(AHook.class, "invoke", Long.TYPE, String.class, Object.class, Object.class, Object[].class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sys2.javahook.AHook", "getMethodInvokeFast", "java/lang/Throwable", ProfileManager.VERSION);
                getCallback().e("AHook", "getMethodInvokeFast", th);
            }
            return invokeMethodFast;
        }
        return method;
    }

    public static boolean isEnable() {
        ICallback callback = getCallback();
        int i = Build.VERSION.SDK_INT;
        if (i >= 27 && i <= 34) {
            if (!Process.is64Bit()) {
                callback.e("AHook", "NOT SUPPORT 32Bit");
                return false;
            }
            for (String str : Build.SUPPORTED_ABIS) {
                if (!TextUtils.isEmpty(str) && str.startsWith("x86")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ONLY SUPPORT arm64-v8a.But current are ");
                    sb.append(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, Build.SUPPORTED_ABIS));
                    callback.e("AHook", StringBuilderCache.release(sb));
                    return false;
                }
            }
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("NOT SUPPORT API LEVEL ");
        sb2.append(i);
        callback.e("AHook", StringBuilderCache.release(sb2));
        return false;
    }

    public static synchronized void updateCallback(ICallback iCallback) {
        sCallback = iCallback;
    }

    public static void assertHookMessageQueue(boolean z) {
        if (z) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AHook_assertHookMessageQueue");
            transmitHandler.postDelayed(new Runnable() { // from class: com.bytedance.sysoptimizer.javahook.AHook.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AHook.assertHookMessageQueue();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sys2.javahook.AHook$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        throw new IllegalStateException(th);
                    }
                }
            }, 1000L);
        }
    }

    public static long[] getArtMethods(Method[] methodArr) {
        if (methodArr != null && methodArr.length != 0) {
            int length = methodArr.length;
            long[] jArr = new long[length];
            for (int i = 0; i < length; i++) {
                jArr[i] = artMethodOf(methodArr[i]);
            }
            return jArr;
        }
        return new long[0];
    }

    public static String getKey(Constructor constructor) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(constructor.getName());
        sb.append(FindCatchBlockOpt.Util.getMethodSignature(constructor.getParameterTypes(), Void.TYPE));
        return StringBuilderCache.release(sb);
    }

    public static void mockMessageQueueCrash(boolean z) {
        if (z) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AHook_mockMessageQueueCrash");
            transmitHandler.postDelayed(new Runnable() { // from class: com.bytedance.sysoptimizer.javahook.AHook.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AHook.callOrigin("android.os.MessageQueue.removeSyncBarrier(I)V", Looper.myQueue(), 0);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sys2.javahook.AHook$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        throw new RuntimeException(th);
                    }
                }
            }, 2000L);
        }
    }

    public static long artMethodOf(Executable executable) throws SecurityException {
        Field artMethodField2 = getArtMethodField();
        artMethodField2.setAccessible(true);
        try {
            return ((Long) artMethodField2.get(executable)).longValue();
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.sys2.javahook.AHook", "artMethodOf", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0L;
        }
    }

    public static String getKey(Method method) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(method.getDeclaringClass().getName());
        sb.append(".");
        sb.append(method.getName());
        sb.append(FindCatchBlockOpt.Util.getMethodSignature(method.getParameterTypes(), method.getReturnType()));
        return StringBuilderCache.release(sb);
    }

    public static char[] getShorty(Executable executable) {
        Class<?>[] parameterTypes = executable.getParameterTypes();
        char[] cArr = new char[parameterTypes.length + 1];
        int i = 0;
        if (executable instanceof Method) {
            cArr[0] = getShorty(((Method) executable).getReturnType());
        } else {
            cArr[0] = 'V';
        }
        while (i < parameterTypes.length) {
            Class<?> cls = parameterTypes[i];
            i++;
            cArr[i] = getShorty(cls);
        }
        return cArr;
    }

    public static char getShorty(Class cls) {
        if (cls.isPrimitive()) {
            if (cls == Integer.TYPE) {
                return 'I';
            }
            if (cls == Byte.TYPE) {
                return 'B';
            }
            if (cls == Long.TYPE) {
                return 'J';
            }
            if (cls == Float.TYPE) {
                return 'F';
            }
            if (cls == Double.TYPE) {
                return 'D';
            }
            if (cls == Short.TYPE) {
                return 'S';
            }
            if (cls == Character.TYPE) {
                return 'C';
            }
            if (cls == Boolean.TYPE) {
                return 'Z';
            }
            if (cls == Void.TYPE) {
                return 'V';
            }
            throw new InternalError();
        }
        return 'L';
    }

    public static void addHookConstructor(Constructor constructor, Executable executable) throws SecurityException {
        if (!sInit.get()) {
            getCallback().e("AHook", "addHookConstructor() not init");
            return;
        }
        if (constructor != null && executable != null) {
            String key = getKey(constructor);
            ICallback callback = getCallback();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addHookConstructor() key=[");
            sb.append(key);
            sb.append("]");
            callback.d("AHook", StringBuilderCache.release(sb));
            sOriginConstructor.put(key, constructor);
            hookConstructor(constructor, executable, new Method[0]);
            getCallback().d("AHook", "addHookConstructor() end");
            return;
        }
        ICallback callback2 = getCallback();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("addHookConstructor() origin=[");
        sb2.append(constructor);
        sb2.append("], proxy=[");
        sb2.append(executable);
        sb2.append("]");
        callback2.e("AHook", StringBuilderCache.release(sb2));
    }

    public static void hook1(Method method, Method method2, Method... methodArr) throws SecurityException {
        ICallback callback = getCallback();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hook1() called with: origin = [");
        sb.append(method);
        sb.append("], proxy = [");
        sb.append(method2);
        sb.append("]");
        callback.d("AHook", StringBuilderCache.release(sb));
        if (SysOptimizer.loadOptimizerLibrary(null)) {
            C1278600jGh c1278600jGh = new C1278600jGh();
            c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
            c1278600jGh.LIZIZ = true;
            ShadowHook.init(c1278600jGh.LIZ());
            if (getArtMethodField() == null) {
                getCallback().e("AHook", "getArtMethodField() == null");
                return;
            }
            long jArtMethodOf = artMethodOf(method);
            long jArtMethodOf2 = artMethodOf(method2);
            ICallback callback2 = getCallback();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("hook1() called with: originArtMethod = [");
            sb2.append(Long.toHexString(jArtMethodOf));
            sb2.append("], proxyArtMethod = [");
            sb2.append(Long.toHexString(jArtMethodOf2));
            sb2.append("]");
            callback2.d("AHook", StringBuilderCache.release(sb2));
            reservedForJniOffset();
            nStart(jArtMethodOf, jArtMethodOf2, getArtMethods(methodArr));
        }
    }

    public static void hookConstructor(Constructor constructor, Executable executable, Method... methodArr) throws SecurityException {
        ICallback callback = getCallback();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hookConstructor() called with: origin = [");
        sb.append(constructor);
        sb.append("], proxy = [");
        sb.append(executable);
        sb.append("]");
        callback.d("AHook", StringBuilderCache.release(sb));
        if (SysOptimizer.loadOptimizerLibrary(null)) {
            C1278600jGh c1278600jGh = new C1278600jGh();
            c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
            c1278600jGh.LIZIZ = true;
            ShadowHook.init(c1278600jGh.LIZ());
            if (getArtMethodField() == null) {
                getCallback().e("AHook", "getArtMethodField() == null");
                return;
            }
            long jArtMethodOf = artMethodOf(constructor);
            long jArtMethodOf2 = artMethodOf(executable);
            ICallback callback2 = getCallback();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("hookConstructor() called with: originArtMethod = [");
            sb2.append(Long.toHexString(jArtMethodOf));
            sb2.append("], proxyArtMethod = [");
            sb2.append(Long.toHexString(jArtMethodOf2));
            sb2.append("]");
            callback2.d("AHook", StringBuilderCache.release(sb2));
            reservedForJniOffset();
            nStart(jArtMethodOf, jArtMethodOf2, getArtMethods(methodArr));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object callOrigin(String str, Object obj, Object... objArr) throws Throwable {
        Method method;
        Constructor constructor;
        Class<?> declaringClass;
        Method method2;
        boolean z;
        HookItem hookItem = sOriginMethod.get(str);
        if (hookItem != null) {
            method = hookItem.origin;
        } else {
            method = null;
        }
        if (method == null) {
            constructor = sOriginConstructor.get(str);
        } else {
            constructor = 0;
        }
        if (method != null) {
            declaringClass = method.getDeclaringClass();
        } else {
            declaringClass = constructor.getDeclaringClass();
        }
        if (method != null) {
            method2 = method;
        } else {
            method2 = constructor;
        }
        long jArtMethodOf = artMethodOf(method2);
        if (hookItem != null && hookItem.unHookVTableWhenInvokeOrigin) {
            z = true;
        } else {
            z = false;
        }
        try {
            nSetTLSIgnoreFlag(jArtMethodOf, declaringClass, z);
            if (method != null) {
                method.setAccessible(true);
                char[] shorty = getShorty(method);
                ICallback callback = getCallback();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("callOrigin method=");
                sb.append(method);
                sb.append(", obj=");
                sb.append(obj);
                sb.append(", args=");
                sb.append(Arrays.toString(objArr));
                sb.append(", shorty=");
                sb.append(Arrays.toString(shorty));
                callback.e("AHook", StringBuilderCache.release(sb));
                if (!Modifier.isStatic(method.getModifiers()) && !Modifier.isFinal(method.getDeclaringClass().getModifiers())) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(getDummyInvokeMethod(), new Object[]{method, obj, new String(shorty)}, objArr);
                }
                ICallback callback2 = getCallback();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("callOrigin by reflect ");
                sb2.append(method);
                callback2.e("AHook", StringBuilderCache.release(sb2));
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, objArr);
            }
            constructor.setAccessible(true);
            ICallback callback3 = getCallback();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("callOrigin c=");
            sb3.append(constructor);
            sb3.append(", args=");
            sb3.append(Arrays.toString(objArr));
            callback3.e("AHook", StringBuilderCache.release(sb3));
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(getDummyInvokeMethod(), new Object[]{constructor, obj}, objArr);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.sys2.javahook.AHook", "callOrigin", "java/lang/Throwable", ProfileManager.VERSION);
                getCallback().e("AHook", "callOrigin e", th);
                Throwable cause = th.getCause();
                getCallback().e("AHook", "callOrigin t", cause);
                if (cause == null) {
                    return null;
                }
                throw cause;
            } finally {
                nClearTLSIgnoreFlag(jArtMethodOf, declaringClass, z);
            }
        }
    }

    public static void addHook(Method method, Method method2, boolean z, Method... methodArr) throws SecurityException {
        if (!sInit.get()) {
            getCallback().e("AHook", "addHook() not init");
            return;
        }
        if (method != null && method2 != null) {
            String key = getKey(method);
            ICallback callback = getCallback();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addHook() key=[");
            sb.append(key);
            sb.append("]");
            callback.d("AHook", StringBuilderCache.release(sb));
            HookItem hookItem = new HookItem();
            hookItem.origin = method;
            hookItem.proxy = method2;
            hookItem.unHookVTableWhenInvokeOrigin = z;
            sOriginMethod.put(key, hookItem);
            hook1(method, method2, methodArr);
            getCallback().d("AHook", "addHook() end");
            return;
        }
        ICallback callback2 = getCallback();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("addHook() origin=[");
        sb2.append(method);
        sb2.append("], proxy=[");
        sb2.append(method2);
        sb2.append("]");
        callback2.e("AHook", StringBuilderCache.release(sb2));
    }

    public static void init(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, ICallback iCallback) {
        if (sInit.getAndSet(true)) {
            getCallback().e("AHook", "Already init");
            return;
        }
        if (!isEnable()) {
            return;
        }
        updateCallback(iCallback);
        if (z) {
            LogVerbosityUtil.open();
        }
        if (z2) {
            C698802hL.LIZ();
        }
    }
}
