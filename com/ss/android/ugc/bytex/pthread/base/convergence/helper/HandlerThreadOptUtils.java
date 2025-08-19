package com.ss.android.ugc.bytex.pthread.base.convergence.helper;

import android.os.Looper;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.bytedance.aweme.coffee.hook.CoffeeNative;
import com.bytedance.aweme.coffee.hook.handlerthread.MessageQueueNativeHook;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class HandlerThreadOptUtils {
    public static Constructor<Looper> looperCst;
    public static Field looperMessageQueueField;
    public static Field looperThreadField;
    public static ThreadLocal looperThreadLocal;
    public static Field messageQueuePtr;
    public static Method nativeInitMethod;
    public static boolean nativeInitSuccess;
    public static volatile int optCode;

    public static MessageQueue getLooperMessageQueue(Looper looper) throws NoSuchFieldException, SecurityException {
        Field declaredField = looperMessageQueueField;
        if (declaredField == null) {
            try {
                declaredField = Looper.class.getDeclaredField("mQueue");
                declaredField.setAccessible(true);
                looperMessageQueueField = declaredField;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.convergence.h.HandlerThreadOptUtils", "getLooperMessageQueue", "java/lang/Exception", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
        return (MessageQueue) declaredField.get(looper);
    }

    public static ThreadLocal getLooperThreadLocal() throws NoSuchFieldException, SecurityException {
        ThreadLocal threadLocal = looperThreadLocal;
        if (threadLocal != null) {
            return threadLocal;
        }
        try {
            Field declaredField = Looper.class.getDeclaredField("sThreadLocal");
            declaredField.setAccessible(true);
            ThreadLocal threadLocal2 = (ThreadLocal) declaredField.get(Looper.class);
            looperThreadLocal = threadLocal2;
            return threadLocal2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.convergence.h.HandlerThreadOptUtils", "getLooperThreadLocal", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static long initMessageQueue() throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = nativeInitMethod;
            if (declaredMethod == null) {
                declaredMethod = MessageQueue.class.getDeclaredMethod("nativeInit", new Class[0]);
                declaredMethod.setAccessible(true);
                nativeInitMethod = declaredMethod;
            }
            return ((Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, MessageQueue.class, new Object[0])).longValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.convergence.h.HandlerThreadOptUtils", "initMessageQueue", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static boolean isHandlerThreadOptEnable() {
        if (optCode == 0 || !nativeInitSuccess) {
            return false;
        }
        return optCode == 1 || (optCode == 2 && ThreadUtils.isMainThread());
    }

    public static Looper newLooper() throws NoSuchMethodException, SecurityException {
        try {
            Constructor<Looper> declaredConstructor = looperCst;
            if (declaredConstructor == null) {
                declaredConstructor = Looper.class.getDeclaredConstructor(Boolean.TYPE);
                declaredConstructor.setAccessible(true);
                looperCst = declaredConstructor;
            }
            return declaredConstructor.newInstance(Boolean.TRUE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.convergence.h.HandlerThreadOptUtils", "newLooper", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static void setOptCode(int i) {
        optCode = i;
    }

    public static void setPtr(MessageQueue messageQueue, long j) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = messageQueuePtr;
            if (declaredField == null) {
                declaredField = MessageQueue.class.getDeclaredField("mPtr");
                declaredField.setAccessible(true);
                messageQueuePtr = declaredField;
            }
            declaredField.set(messageQueue, Long.valueOf(j));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.convergence.h.HandlerThreadOptUtils", "setPtr", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static boolean setupLooper(Looper looper, Thread thread) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (looper == null) {
            return false;
        }
        try {
            Field declaredField = looperThreadField;
            if (declaredField == null) {
                declaredField = Looper.class.getDeclaredField("mThread");
                declaredField.setAccessible(true);
                looperThreadField = declaredField;
            }
            declaredField.set(looper, thread);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.convergence.h.HandlerThreadOptUtils", "setupLooper", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static void initNative() {
        CoffeeNative.init();
        try {
            MessageQueueNativeHook.LIZ = MessageQueue.class.getDeclaredMethod("nativeInit", new Class[0]);
            Class cls = Long.TYPE;
            MessageQueueNativeHook.LIZIZ = MessageQueue.class.getDeclaredMethod("nativeDestroy", cls);
            MessageQueueNativeHook.LIZJ = MessageQueue.class.getDeclaredMethod("nativeWake", cls);
            MessageQueueNativeHook.LIZLLL = MessageQueue.class.getDeclaredMethod("nativePollOnce", cls, Integer.TYPE);
            MessageQueueNativeHook.LJ = 0;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.aw.coffee.hoo.handlerthread.MessageQueueNativeHook", "in", "java/lang/Throwable", ProfileManager.VERSION);
            MessageQueueNativeHook.LJ = 1;
        }
        nativeInitSuccess = MessageQueueNativeHook.LIZ();
    }
}
