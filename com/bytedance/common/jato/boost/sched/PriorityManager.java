package com.bytedance.common.jato.boost.sched;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Process;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.jato.boost.ProcTidFetcher;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* loaded from: classes43.dex */
public class PriorityManager {
    public static Map<Integer, Integer> curPriorityMap = new ConcurrentHashMap();
    public static volatile boolean isAlreadyPromote = false;
    public static boolean isStartFetchAndPromote = false;
    public static volatile int renderThreadTid = -1;

    public static synchronized void resetRenderThread() {
        if (isAlreadyPromote && renderThreadTid != -1) {
            JatoXL.resetPriority(renderThreadTid);
            isAlreadyPromote = false;
        }
    }

    public static void resetPriority() {
        try {
            if (curPriorityMap.get(-1) == null) {
                return;
            }
            Process.setThreadPriority(0, curPriorityMap.get(-1).intValue());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.boo3.sched.PriorityManager", "resetPriority", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void setPriority(int i) {
        setPriority(-1, i);
    }

    public static void resetPriority(int i) {
        try {
            if (curPriorityMap.get(Integer.valueOf(i)) == null) {
                return;
            }
            Process.setThreadPriority(i, curPriorityMap.get(Integer.valueOf(i)).intValue());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.boo3.sched.PriorityManager", "resetPriority", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* renamed from: com.bytedance.common.jato.boost.sched.PriorityManager$1, reason: invalid class name */
    public class AnonymousClass1 implements Application.ActivityLifecycleCallbacks {
        public final /* synthetic */ Application val$application;
        public final /* synthetic */ int val$priority;
        public final /* synthetic */ ExecutorService val$singleThreadExecutor;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            this.val$application.unregisterActivityLifecycleCallbacks(this);
            this.val$singleThreadExecutor.execute(new Runnable() { // from class: com.bytedance.common.jato.boost.sched.PriorityManager.1.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    ProcTidFetcher.getTid(new ProcTidFetcher.IFetcher() { // from class: com.bytedance.common.jato.boost.sched.PriorityManager.1.1.1
                        @Override // com.bytedance.common.jato.boost.ProcTidFetcher.IFetcher
                        public void onError(Throwable th) {
                        }

                        @Override // com.bytedance.common.jato.boost.ProcTidFetcher.IFetcher
                        public void onFetch(int i) {
                            try {
                                PriorityManager.renderThreadTid = i;
                                PriorityManager.isAlreadyPromote = true;
                                PriorityManager.setPriority(i, AnonymousClass1.this.val$priority);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.com.jat5.boo3.sched.PriorityManager$1$1$1", "onFetch", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    });
                }
            });
        }

        public AnonymousClass1(Application application, ExecutorService executorService, int i) {
            this.val$application = application;
            this.val$singleThreadExecutor = executorService;
            this.val$priority = i;
        }
    }

    public static void setPriority(int i, int i2) {
        try {
            int threadPriority = 0;
            if (curPriorityMap.get(Integer.valueOf(i)) == null) {
                if (i == -1) {
                    threadPriority = Process.getThreadPriority(0);
                } else {
                    threadPriority = Process.getThreadPriority(i);
                }
                curPriorityMap.put(Integer.valueOf(i), Integer.valueOf(threadPriority));
            }
            if (threadPriority != i2) {
                if (i != -1) {
                    Process.setThreadPriority(i, i2);
                } else {
                    Process.setThreadPriority(i2);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.boo3.sched.PriorityManager", "setPriority", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static synchronized void promoteRenderThread(Application application, ExecutorService executorService, int i) {
        if (!isAlreadyPromote && renderThreadTid != -1) {
            isAlreadyPromote = true;
            setPriority(renderThreadTid, i);
        } else {
            if (!JatoNativeLoader.loadLibrary()) {
                return;
            }
            if (isStartFetchAndPromote) {
                return;
            }
            isStartFetchAndPromote = true;
            application.registerActivityLifecycleCallbacks(new AnonymousClass1(application, executorService, i));
        }
    }
}
