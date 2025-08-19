package com.ss.android.ugc.bytex.pthread.base.convergence.helper;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool;
import java.lang.reflect.Field;

/* loaded from: classes21.dex */
public class ThreadUtils {
    public static Field groupField = null;
    public static Thread mainThread = null;
    public static ThreadGroup mainThreadGroup = null;
    public static boolean threadGroupFetchable = true;

    public static ThreadGroup getThreadGroup(Thread thread, boolean z) throws NoSuchFieldException, SecurityException {
        if (z) {
            ThreadGroup threadGroup = mainThreadGroup;
            if (threadGroup != null) {
                return threadGroup;
            }
            ThreadGroup threadGroup2 = thread.getThreadGroup();
            mainThreadGroup = threadGroup2;
            return threadGroup2;
        }
        if (threadGroupFetchable) {
            if (groupField == null) {
                try {
                    Field declaredField = Thread.class.getDeclaredField("group");
                    declaredField.setAccessible(true);
                    groupField = declaredField;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.convergence.h.ThreadUtils", "getThreadGroup", "java/lang/Exception", ProfileManager.VERSION);
                    threadGroupFetchable = false;
                }
            }
            return (ThreadGroup) groupField.get(thread);
        }
        return thread.getThreadGroup();
    }

    public static ThreadGroup getThreadInitGroup(ThreadGroup threadGroup) {
        if (!SuperThreadPool.INSTANCE.getEnableThreadGroupOpt() || threadGroup != null) {
            return threadGroup;
        }
        Thread threadCurrentThread = Thread.currentThread();
        return getThreadGroup(threadCurrentThread, isMainThread(threadCurrentThread));
    }

    public static boolean isMainThread() {
        return isMainThread(Thread.currentThread());
    }

    public static boolean isMainThread(Thread thread) {
        Thread thread2 = mainThread;
        if (thread2 == null) {
            thread2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getThread();
            mainThread = thread2;
        }
        return thread2 == thread;
    }
}
