package com.ss.android.ugc.bytex.pthread.base.convergence.helper;

import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class SystemUtils {
    public static Constructor<Looper> looperCst;
    public static Method looperPrepareMethod;
    public static Field looperQueueField;
    public static Field looperThreadField;
    public static Method messageNextMethod;
    public static Method messageRecycleMethod;
    public static Field messageWorkSourceUidField;
    public static Constructor publicMessageQueueConstructor;
    public static Object sThreadLocal;
    public static Method threadLocalWorkSourceRestoreMethod;
    public static Method threadLocalWorkSourceSetUidMethod;
    public static Field threadLocalsField;

    public static MessageQueue getLooperMessageQueue(Looper looper) {
        return looper.getQueue();
    }

    public static ThreadLocal<Looper> getLooperThreadLocal() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Object obj = sThreadLocal;
        if (obj != null) {
            return (ThreadLocal) obj;
        }
        try {
            Field declaredField = Looper.class.getDeclaredField("sThreadLocal");
            declaredField.setAccessible(true);
            obj = declaredField.get(null);
            sThreadLocal = obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.convergence.h.sys1", "getLooperThreadLocal", "java/lang/Exception", ProfileManager.VERSION);
        }
        return (ThreadLocal) obj;
    }

    public static int getMessageWorkSourceUid(Message message) {
        Field declaredField = messageWorkSourceUidField;
        if (declaredField == null) {
            try {
                declaredField = Message.class.getDeclaredField("workSourceUid");
                declaredField.setAccessible(true);
                messageWorkSourceUidField = declaredField;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.byt9.pt.ba.convergence.h.sys1", "getMessageWorkSourceUid", "java/lang/Throwable", ProfileManager.VERSION);
                return -1;
            }
        }
        return ((Integer) declaredField.get(message)).intValue();
    }

    public static Object getThreadLocals(Thread thread) throws NoSuchFieldException, SecurityException {
        Field declaredField = threadLocalsField;
        if (declaredField == null) {
            try {
                declaredField = Thread.class.getDeclaredField("threadLocals");
                declaredField.setAccessible(true);
                threadLocalsField = declaredField;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.convergence.h.sys1", "getThreadLocals", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return declaredField.get(thread);
    }

    public static void messageRecycleUnchecked(Message message) throws NoSuchMethodException, SecurityException {
        Method declaredMethod = messageRecycleMethod;
        if (declaredMethod == null) {
            try {
                declaredMethod = Message.class.getDeclaredMethod("recycleUnchecked", new Class[0]);
                declaredMethod.setAccessible(true);
                messageRecycleMethod = declaredMethod;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.convergence.h.sys1", "messageRecycleUnchecked", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, message, new Object[0]);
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.convergence.h.sys1", "newLooper", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static MessageQueue newPublicMessageQueue() throws NoSuchMethodException, SecurityException {
        Constructor declaredConstructor = publicMessageQueueConstructor;
        if (declaredConstructor == null) {
            try {
                declaredConstructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.PublicMessageQueue", true, SystemUtils.class.getClassLoader()).getDeclaredConstructor(Boolean.TYPE);
                declaredConstructor.setAccessible(true);
                publicMessageQueueConstructor = declaredConstructor;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.convergence.h.sys1", "newPublicMessageQueue", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return (MessageQueue) declaredConstructor.newInstance(Boolean.FALSE);
    }

    public static Message nextMessage(MessageQueue messageQueue) throws NoSuchMethodException, SecurityException {
        Method declaredMethod = messageNextMethod;
        if (declaredMethod == null) {
            try {
                declaredMethod = MessageQueue.class.getDeclaredMethod("next", new Class[0]);
                declaredMethod.setAccessible(true);
                messageNextMethod = declaredMethod;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.convergence.h.sys1", "nexme", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return (Message) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, messageQueue, new Object[0]);
    }

    public static void prepareUnquitAllowedLooper() throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = looperPrepareMethod;
            if (declaredMethod == null) {
                declaredMethod = Looper.class.getDeclaredMethod("prepare", Boolean.TYPE);
                declaredMethod.setAccessible(true);
                looperPrepareMethod = declaredMethod;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, Looper.class, new Object[]{Boolean.FALSE});
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.convergence.h.sys1", "prepareUnquitAllowedLooper", "java/lang/RuntimeException", ProfileManager.VERSION);
            throw e;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.byt9.pt.ba.convergence.h.sys1", "prepareUnquitAllowedLooper", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void setThreadLocals(Thread thread, Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Field declaredField = threadLocalsField;
        if (declaredField == null) {
            try {
                declaredField = Thread.class.getDeclaredField("threadLocals");
                declaredField.setAccessible(true);
                threadLocalsField = declaredField;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.convergence.h.sys1", "setThreadLocals", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        declaredField.set(thread, obj);
    }

    public static boolean setupLooper(Looper looper, MessageQueue messageQueue, Thread thread) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (looper == null) {
            return false;
        }
        try {
            Field declaredField = looperQueueField;
            if (declaredField == null) {
                declaredField = Looper.class.getDeclaredField("mQueue");
                declaredField.setAccessible(true);
                looperQueueField = declaredField;
            }
            declaredField.set(looper, messageQueue);
            Field declaredField2 = looperThreadField;
            if (declaredField2 == null) {
                declaredField2 = Looper.class.getDeclaredField("mThread");
                declaredField2.setAccessible(true);
                looperThreadField = declaredField2;
            }
            declaredField2.set(looper, thread);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.convergence.h.sys1", "setupLooper", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean setupLooperV2(Looper looper, Thread thread) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.convergence.h.sys1", "setupLooperV2", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static void threadLocalWorkSourceRestore(long j) throws NoSuchMethodException, SecurityException {
        if (j == -1) {
            return;
        }
        Method declaredMethod = threadLocalWorkSourceRestoreMethod;
        if (declaredMethod == null) {
            try {
                declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.ThreadLocalWorkSource").getDeclaredMethod("restore", Long.TYPE);
                declaredMethod.setAccessible(true);
                threadLocalWorkSourceRestoreMethod = declaredMethod;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.convergence.h.sys1", "threadLocalWorkSourceRestore", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[]{Long.valueOf(j)});
    }

    public static long threadLocalWorkSourceSetUid(int i) throws NoSuchMethodException, SecurityException {
        Method declaredMethod = threadLocalWorkSourceSetUidMethod;
        if (declaredMethod == null) {
            try {
                declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.ThreadLocalWorkSource").getDeclaredMethod("setUid", Integer.TYPE);
                declaredMethod.setAccessible(true);
                threadLocalWorkSourceSetUidMethod = declaredMethod;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.convergence.h.sys1", "threadLocalWorkSourceSetUid", "java/lang/Exception", ProfileManager.VERSION);
                return -1L;
            }
        }
        ((Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[]{Integer.valueOf(i)})).longValue();
        return -1L;
    }
}
