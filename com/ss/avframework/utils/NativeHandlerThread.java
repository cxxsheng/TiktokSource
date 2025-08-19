package com.ss.avframework.utils;

import O.O;
import android.os.Looper;
import android.os.Process;
import android.util.AndroidRuntimeException;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.Thread;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class NativeHandlerThread extends TransmitHandlerThread implements Runnable {
    public CallbackRunnable _d_p;
    public boolean mIsAlive;
    public final boolean mIsNative;
    public Looper mLooper;
    public final String mName;
    public int mPriority;
    public volatile Thread.State mState;
    public int mTid;

    public static native int nativeCreatePThread(String str, Runnable runnable);

    @Override // com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2, android.os.HandlerThread
    public int getThreadId() {
        return this.mTid;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.HandlerThreadProxyWrapper, java.lang.Thread
    public Thread.State getState() {
        if (this.mIsNative) {
            return this.mState;
        }
        return super.getState();
    }

    public boolean isThreadAlive() {
        if (this.mIsNative) {
            return this.mIsAlive;
        }
        return ThreadMethodProxy.isAlive(this);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2, android.os.HandlerThread
    public Looper getLooper() {
        Looper looper;
        if (this.mIsNative) {
            synchronized (this) {
                while (true) {
                    looper = this.mLooper;
                    if (looper == null) {
                        try {
                            wait();
                        } catch (InterruptedException e) {
                            CatcherTrace.reportThrowable(e, "c.s.av.ut.nat3", "gloo1", "java/lang/InterruptedException", ProfileManager.VERSION);
                        }
                    }
                }
            }
            return looper;
        }
        return super.getLooper();
    }

    public void release() {
        AVLog.ioi("NativeHandlerThread", O.C("Release Native thread:", getName()));
        try {
            ThreadMethodProxy.quitSafely(getLooper());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.ut.nat3", "rel", "java/lang/Throwable", ProfileManager.VERSION);
            ThreadMethodProxy.quit(getLooper());
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2, android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        if (this.mIsNative) {
            this.mIsAlive = true;
            this.mTid = Process.myTid();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
            synchronized (this) {
                this.mLooper = Looper.myLooper();
                notifyAll();
            }
            Process.setThreadPriority(this.mPriority);
            onLooperPrepared();
            this.mState = Thread.State.RUNNABLE;
            Looper.loop();
            this.mTid = -1;
            this.mIsAlive = false;
            return;
        }
        super.run();
    }

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2, com.ss.android.ugc.bytex.pthread.base.convergence.hook.HandlerThreadProxyWrapper, java.lang.Thread
    public synchronized void start() {
        if (this.mIsNative) {
            int iNativeCreatePThread = nativeCreatePThread(this.mName, this);
            if (iNativeCreatePThread != 0) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("event", "create_thread_fail");
                    jSONObject.put("thread_name", this.mName);
                    jSONObject.put("ret", iNativeCreatePThread);
                    jSONObject.put("current_thread", Monitor.getThreadCount());
                    jSONObject.put("current_vss", Monitor.getAppVSSKB());
                    jSONObject.put("current_rss", Monitor.getAppRSSKB());
                    AVLog.logKibana(6, "NativeHandlerThread", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), null);
                    Thread.sleep(100L);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.ut.nat3", "st", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                throw new AndroidRuntimeException("OOM!", new Exception(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
            }
        } else {
            super.start();
        }
    }

    public void setThreadName(String str) {
        if (!this.mIsNative) {
            ThreadMethodProxy.setName(this, str);
            return;
        }
        throw new AndroidRuntimeException("NativeThread not support setThreadName");
    }

    public NativeHandlerThread(String str) {
        super(str);
        this.mPriority = 1;
        this.mTid = -1;
        this.mName = str;
        this.mState = Thread.State.NEW;
        this.mIsNative = SafeHandlerThreadPoolExecutor.usingNativeThread();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Create a NativeHandlerThread ");
        sb.append(str);
        AVLog.iod("NativeHandlerThread", StringBuilderCache.release(sb));
    }

    public static void onPThreadCreate(Runnable runnable) {
        if (runnable != null) {
            AVLog.ioi("NativeHandlerThread", "onNativeThreadStart:" + runnable);
            try {
                runnable.run();
                AVLog.ioi("NativeHandlerThread", "onNativeThreadStop:" + runnable);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.ut.nat3", "opthc", "java/lang/Throwable", ProfileManager.VERSION);
                AVLog.e("NativeHandlerThread-Crash", "onNativeThreadCrash:" + Log.getStackTraceString(th));
                AVLog.logKibana(6, "NativeHandlerThread", "onNativeThreadCrash: " + th, th);
                throw th;
            }
        }
    }
}
