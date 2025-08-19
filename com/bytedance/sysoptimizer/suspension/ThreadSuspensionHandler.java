package com.bytedance.sysoptimizer.suspension;

import android.os.Handler;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class ThreadSuspensionHandler extends TransmitHandlerThread implements Handler.Callback {
    public CallbackRunnable _d_p;
    public String[] ignoredThreadNameArray;
    public final Set<String> ignoredThreadNameSet;
    public final AtomicBoolean mCheckQuitFlag;
    public boolean mEnableCrash;
    public long mIntervalCheckDuration;
    public final int mMainThreadTid;
    public float mRatio;
    public long mSuspendDuration;
    public ThreadSuspendedCallback mSuspendedCallback;
    public Runnable mThreadFinishedCallback;
    public Handler mThreadHandler;
    public static final AtomicBoolean sNativeHasInited = new AtomicBoolean(false);
    public static boolean mJniInitSuccess = true;

    private void logI(String str) {
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_bytedance_sysoptimizer_suspension_ThreadSuspensionHandler_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    @Override // android.os.HandlerThread
    public void onLooperPrepared() {
        try {
            StackCarrier.replay((IContextGetter) this);
            com_bytedance_sysoptimizer_suspension_ThreadSuspensionHandler_fork_by_async_onLooperPrepared();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    private void doQuit() {
        quitSafely();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2, android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
    public void run() {
        super.run();
        Runnable runnable = this.mThreadFinishedCallback;
        if (runnable != null) {
            runnable.run();
        }
        this.mThreadFinishedCallback = null;
    }

    public void stopTask() {
        if (!this.mCheckQuitFlag.get()) {
            this.mCheckQuitFlag.set(true);
            QmiHandler.removeMessages2(this.mThreadHandler, 1);
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            this.mThreadHandler.sendMessage(messageObtain);
        }
    }

    public void com_bytedance_sysoptimizer_suspension_ThreadSuspensionHandler_fork_by_async_onLooperPrepared() {
        TransmitHandler transmitHandler = new TransmitHandler(getLooper(), this);
        QmiHandler.setName2(transmitHandler, "ThreadSuspensionHandler_com_bytedance_sysoptimizer_suspension_ThreadSuspensionHandler_fork_by_async_onLooperPrepared_mThreadHandler");
        this.mThreadHandler = transmitHandler;
        sNativeHasInited.getAndSet(true);
        if (!mJniInitSuccess) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            this.mThreadHandler.sendMessage(messageObtain);
        } else {
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 1;
            this.mThreadHandler.sendMessage(messageObtain2);
        }
    }

    public void setSuspendedCallback(ThreadSuspendedCallback threadSuspendedCallback) {
        this.mSuspendedCallback = threadSuspendedCallback;
    }

    public void setThreadFinishedCallback(Runnable runnable) {
        this.mThreadFinishedCallback = runnable;
    }

    private void setupParam(SuspensionParam suspensionParam) {
        if (suspensionParam == null) {
            return;
        }
        this.mSuspendDuration = suspensionParam.getThreadSuspendDuration();
        this.mIntervalCheckDuration = suspensionParam.getIntervalCheckSuspensionDuration();
        this.mRatio = suspensionParam.getRatio();
        this.mEnableCrash = suspensionParam.isEnableCrashWhenInitFailed();
        Set<String> ignoredThreadSet = suspensionParam.getIgnoredThreadSet();
        if (ignoredThreadSet != null && !ignoredThreadSet.isEmpty()) {
            this.ignoredThreadNameSet.addAll(ignoredThreadSet);
        }
    }

    public boolean com_bytedance_sysoptimizer_suspension_ThreadSuspensionHandler_fork_by_async_handleMessage(Message message) {
        int i = message.what;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    QmiHandler.removeMessages2(this.mThreadHandler, 1);
                    this.mSuspendedCallback = null;
                    if (!QmiHandler.hasMessages2(this.mThreadHandler, 0)) {
                        logI("MSG_QUIT do quit !!!");
                        doQuit();
                    }
                }
            } else if (!this.mCheckQuitFlag.get() && !this.mCheckQuitFlag.get()) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                this.mThreadHandler.sendMessageDelayed(messageObtain, this.mIntervalCheckDuration);
                return true;
            }
        } else if (this.mCheckQuitFlag.get() && !QmiHandler.hasMessages2(this.mThreadHandler, 0)) {
            logI("MSG_RESUME_THREAD do quit !!!");
            doQuit();
            return true;
        }
        return true;
    }

    private void delayResumeThread(long j, long j2) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        messageObtain.obj = Long.valueOf(j);
        this.mThreadHandler.sendMessageDelayed(messageObtain, j2);
    }

    public ThreadSuspensionHandler(String str, int i, SuspensionParam suspensionParam) {
        this(str, 0, i, suspensionParam, null, null);
    }

    private void onThreadSuspended(int i, String str, long j) {
        delayResumeThread(j, this.mSuspendDuration);
        ThreadSuspendedCallback threadSuspendedCallback = this.mSuspendedCallback;
        if (threadSuspendedCallback != null) {
            threadSuspendedCallback.onThreadSuspended(i, str);
        }
    }

    public ThreadSuspensionHandler(String str, int i, int i2, SuspensionParam suspensionParam, ThreadSuspendedCallback threadSuspendedCallback, Runnable runnable) {
        super(str, i);
        this.mCheckQuitFlag = new AtomicBoolean(false);
        this.mSuspendDuration = 500L;
        this.mIntervalCheckDuration = 2000L;
        this.mRatio = 1.0f;
        this.mSuspendedCallback = null;
        this.mThreadFinishedCallback = null;
        this.mEnableCrash = false;
        HashSet<String> hashSet = new HashSet<String>() { // from class: com.bytedance.sysoptimizer.suspension.ThreadSuspensionHandler.1
            {
                add("main");
            }
        };
        this.ignoredThreadNameSet = hashSet;
        this.mMainThreadTid = i2;
        hashSet.add(str);
        this.mSuspendedCallback = threadSuspendedCallback;
        this.mThreadFinishedCallback = runnable;
        setupParam(suspensionParam);
        int size = hashSet.size();
        String[] strArr = new String[size];
        this.ignoredThreadNameArray = strArr;
        if (size > 0) {
            this.ignoredThreadNameArray = (String[]) hashSet.toArray(strArr);
        }
    }
}
