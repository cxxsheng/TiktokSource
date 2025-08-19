package com.ss.avframework.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.opengl.GLThread;
import com.ss.avframework.utils.SafeHandlerThread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class SafeHandlerThreadPoolExecutor {
    public static JSONObject mSafeModeWhiteList;
    public static final List<SafeHandlerThread> mSafeHandlerThreadList = new ArrayList();
    public static boolean mThreadPoolMode = false;
    public static boolean mUsingNativeThread = false;
    public static boolean mCheckLeakWhenRef0 = true;
    public static long mThreadAliveTimeMs = 0;
    public static AtomicInteger mRefInUse = new AtomicInteger(0);

    public static boolean usingNativeThread() {
        return mUsingNativeThread;
    }

    public static void checkMemoryLeak() {
        if (mRefInUse.get() != 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Checking Memory Leak.Pool size: ");
        List<SafeHandlerThread> list = mSafeHandlerThreadList;
        sb.append(list.size());
        AVLog.ioi("SafeHandlerThreadPoolExecutor", StringBuilderCache.release(sb));
        synchronized (list) {
            for (final SafeHandlerThread safeHandlerThread : list) {
                if (safeHandlerThread.isThreadAlive() && !safeHandlerThread.isLocked()) {
                    safeHandlerThread.getHandler().postDelayed(new Runnable() { // from class: com.ss.avframework.utils.SafeHandlerThreadPoolExecutor.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            safeHandlerThread.release();
                        }
                    }, 500L);
                }
            }
            mSafeHandlerThreadList.clear();
        }
    }

    public static GLThread lockGLThread(String str) {
        if (mThreadPoolMode && !mUsingNativeThread) {
            return (GLThread) lockThread(str, true);
        }
        return new GLThread(str);
    }

    public static SafeHandlerThread lockThread(String str) {
        if (mThreadPoolMode && !mUsingNativeThread) {
            return lockThread(str, false);
        }
        return new SafeHandlerThread(str);
    }

    public static void unlockThread(final SafeHandlerThread safeHandlerThread) {
        if (safeHandlerThread == null) {
            return;
        }
        if (mThreadPoolMode && !mUsingNativeThread) {
            if (safeHandlerThread.isThreadAlive()) {
                safeHandlerThread.post(new Runnable() { // from class: com.ss.avframework.utils.SafeHandlerThreadPoolExecutor.4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        SafeHandlerThreadPoolExecutor.unlockThreadInner(safeHandlerThread);
                    }
                });
                return;
            }
            return;
        }
        safeHandlerThread.release();
    }

    public static void unlockThreadInner(final SafeHandlerThread safeHandlerThread) {
        if (safeHandlerThread.isLocked()) {
            safeHandlerThread.unlock(new Runnable() { // from class: com.ss.avframework.utils.SafeHandlerThreadPoolExecutor.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    List<SafeHandlerThread> list = SafeHandlerThreadPoolExecutor.mSafeHandlerThreadList;
                    synchronized (list) {
                        list.remove(safeHandlerThread);
                    }
                }
            });
            int iDecrementAndGet = mRefInUse.decrementAndGet();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unlockThread ");
            sb.append(safeHandlerThread.getName());
            sb.append(" with refCnt:");
            sb.append(iDecrementAndGet);
            AVLog.ioi("SafeHandlerThreadPoolExecutor", StringBuilderCache.release(sb));
            if (mCheckLeakWhenRef0) {
                checkMemoryLeak();
            }
        }
    }

    public static void enableSafeMode(SafeHandlerThread safeHandlerThread, String str) {
        final JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject = mSafeModeWhiteList;
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray(str)) != null) {
            safeHandlerThread.enableSafeMode(new SafeHandlerThread.IDispatchInterceptMainException() { // from class: com.ss.avframework.utils.SafeHandlerThreadPoolExecutor.1
                @Override // com.ss.avframework.utils.SafeHandlerThread.IDispatchInterceptMainException
                public boolean dispatchInterceptMainException(String str2, Throwable th) {
                    try {
                        String message = th.getMessage();
                        if (message != null) {
                            int length = jSONArrayOptJSONArray.length();
                            for (int i = 0; i < length; i++) {
                                if (message.contains(jSONArrayOptJSONArray.get(i).toString())) {
                                    return true;
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.ut.SafeHandlerThreadPoolExecutor$1", "dispatchInterceptMainException", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return false;
                }
            });
        }
    }

    public static SafeHandlerThread lockThread(String str, boolean z) {
        SafeHandlerThread safeHandlerThread;
        List<SafeHandlerThread> list = mSafeHandlerThreadList;
        synchronized (list) {
            Iterator<SafeHandlerThread> it = list.iterator();
            safeHandlerThread = null;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                SafeHandlerThread next = it.next();
                if (next != null) {
                    if (z) {
                        if (next instanceof GLThread) {
                            if (!next.isLocked() && ThreadMethodProxy.isAlive(next) && (safeHandlerThread = next.lock()) != null) {
                                safeHandlerThread.setThreadName(str);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Get Thread from ThreadPool, name:");
                                sb.append(str);
                                sb.append(", isGL:");
                                sb.append(z);
                                AVLog.ioi("SafeHandlerThreadPoolExecutor", StringBuilderCache.release(sb));
                                break;
                            }
                        }
                    } else if (next instanceof GLThread) {
                        continue;
                    } else if (!next.isLocked()) {
                        continue;
                    }
                }
            }
        }
        if (safeHandlerThread == null) {
            if (z) {
                safeHandlerThread = new GLThread(str);
            } else {
                safeHandlerThread = new SafeHandlerThread(str);
            }
            ThreadMethodProxy.start(safeHandlerThread);
            safeHandlerThread.setAliveTimeMs(mThreadAliveTimeMs);
            safeHandlerThread.lock();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Create new Thread, name:");
            sb2.append(str);
            sb2.append(", isGL:");
            sb2.append(z);
            AVLog.ioi("SafeHandlerThreadPoolExecutor", StringBuilderCache.release(sb2));
            List<SafeHandlerThread> list2 = mSafeHandlerThreadList;
            synchronized (list2) {
                list2.add(safeHandlerThread);
            }
        }
        int iIncrementAndGet = mRefInUse.incrementAndGet();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("lock thread with refCnt:");
        sb3.append(iIncrementAndGet);
        AVLog.ioi("SafeHandlerThreadPoolExecutor", StringBuilderCache.release(sb3));
        enableSafeMode(safeHandlerThread, str);
        return safeHandlerThread;
    }

    public static void setThreadPoolMode(boolean z, boolean z2, long j, JSONObject jSONObject, boolean z3) {
        mThreadPoolMode = z;
        mUsingNativeThread = z2;
        mThreadAliveTimeMs = j;
        mSafeModeWhiteList = jSONObject;
        mCheckLeakWhenRef0 = z3;
    }
}
