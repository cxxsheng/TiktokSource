package com.bytedance.common.jato.adrenalin;

import O.O;
import android.app.Application;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import com.bytedance.common.jato.JatoListener;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* loaded from: classes49.dex */
public class Adrenalin {
    public Application application;
    public long deadThreshold;
    public long maxThreshold;
    public long minThreshold;
    public Handler sAdrenalinHandler;
    public HandlerThread sAdrenalinHandlerThread;
    public boolean sInitReady;
    public JatoListener sJatoListener;
    public long sLastStartTimeStamp;
    public AdrenalinStatus sStatus;

    public static class AdrenalinConfig {
        public static long sDeadThreshold = -1;
        public static long sMaxThreshold = -1;
        public static long sMinThreshold = -1;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public void start() {
        start(this.maxThreshold);
    }

    public static class Builder {
        public Application sApplication;
        public long sMinThreshold = 2000;
        public long sMaxThreshold = 5000;
        public long sDeadThreshold = -1;

        public Adrenalin build() {
            if (this.sDeadThreshold < 0) {
                this.sDeadThreshold = this.sMaxThreshold * 2;
            }
            return new Adrenalin(this.sApplication, this.sMinThreshold, this.sMaxThreshold, this.sDeadThreshold);
        }

        public Builder setApplication(Application application) {
            this.sApplication = application;
            return this;
        }

        public Builder setDeadThreshold(long j) {
            if (j > 0) {
                this.sDeadThreshold = j;
            }
            return this;
        }

        public Builder setMaxThreshold(long j) {
            if (j > 0) {
                this.sMaxThreshold = j;
            }
            return this;
        }

        public Builder setMinThreshold(long j) {
            if (j > 0) {
                this.sMinThreshold = j;
            }
            return this;
        }
    }

    public void stop() {
        if (!ThreadMethodProxy.isAlive(this.sAdrenalinHandlerThread)) {
            this.sJatoListener.onErrorInfo("StopBeforeLooperReady", new RuntimeException("StopBeforeLooperReady"));
        } else if (!this.sInitReady) {
            this.sJatoListener.onErrorInfo("StopBeforeAdrenalinInited", new RuntimeException("StopBeforeAdrenalinInited"));
        } else {
            this.sAdrenalinHandler.post(new Runnable() { // from class: com.bytedance.common.jato.adrenalin.Adrenalin.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    long jElapsedRealtime;
                    Adrenalin.this.sJatoListener.onDebugInfo("stop and remove all stop messages");
                    Handler handler = Adrenalin.this.sAdrenalinHandler;
                    AdrenalinMessage adrenalinMessage = AdrenalinMessage.STOP;
                    QmiHandler.removeMessages2(handler, adrenalinMessage.value);
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    Adrenalin adrenalin = Adrenalin.this;
                    long j = adrenalin.sLastStartTimeStamp;
                    long j2 = jElapsedRealtime2 - j;
                    long j3 = adrenalin.minThreshold;
                    if (j2 < j3) {
                        jElapsedRealtime = (j3 + j) - SystemClock.elapsedRealtime();
                    } else {
                        jElapsedRealtime = 0;
                    }
                    JatoListener jatoListener = Adrenalin.this.sJatoListener;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("insert stop message with delay = ");
                    sb.append(jElapsedRealtime);
                    jatoListener.onDebugInfo(StringBuilderCache.release(sb));
                    Adrenalin.this.sAdrenalinHandler.sendEmptyMessageDelayed(adrenalinMessage.value, jElapsedRealtime);
                }
            });
        }
    }

    public synchronized void init() {
        if (!JatoXL.isInited()) {
            return;
        }
        if (this.sInitReady) {
            this.sJatoListener.onDebugInfo("Adrenalin has already inited");
            return;
        }
        if (JatoXL.getConfig().isDebug()) {
            this.sJatoListener = new JatoListener() { // from class: com.bytedance.common.jato.adrenalin.Adrenalin.2
                @Override // com.bytedance.common.jato.JatoListener
                public void onDebugInfo(String str) {
                }

                @Override // com.bytedance.common.jato.JatoListener
                public void onErrorInfo(String str, Throwable th) {
                }
            };
        }
        JatoListener jatoListener = this.sJatoListener;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init with isDebug = ");
        sb.append(JatoXL.getConfig().isDebug());
        jatoListener.onDebugInfo(StringBuilderCache.release(sb));
        this.sInitReady = false;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("adrenalin");
        this.sAdrenalinHandlerThread = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(this.sAdrenalinHandlerThread.getLooper()) { // from class: com.bytedance.common.jato.adrenalin.Adrenalin.3
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_bytedance_common_jato_adrenalin_Adrenalin$3_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public void com_bytedance_common_jato_adrenalin_Adrenalin$3_fork_by_async_handleMessage(Message message) {
                JatoListener jatoListener2 = Adrenalin.this.sJatoListener;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handlemsg -> ");
                sb2.append(message);
                jatoListener2.onDebugInfo(StringBuilderCache.release(sb2));
                int i = message.what;
                if (i == AdrenalinMessage.START.value) {
                    Adrenalin.this.startReal();
                } else {
                    if (i != AdrenalinMessage.STOP.value && i != AdrenalinMessage.FORCE_STOP.value) {
                        return;
                    }
                    Adrenalin.this.stopReal();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "Adrenalin_init_sAdrenalinHandler");
        this.sAdrenalinHandler = (AnonymousClass3) transmitHandler;
        this.sInitReady = true;
        this.sJatoListener.onDebugInfo("Adrenalin init end");
    }

    public void startReal() {
        this.sJatoListener.onDebugInfo(O.C("real start with status = ", this.sStatus.name()));
        QmiHandler.removeMessages2(this.sAdrenalinHandler, AdrenalinMessage.FORCE_STOP.value);
        QmiHandler.removeMessages2(this.sAdrenalinHandler, AdrenalinMessage.STOP.value);
        if (this.sStatus == AdrenalinStatus.STOPPED) {
            try {
                this.sLastStartTimeStamp = SystemClock.elapsedRealtime();
                JatoXL.tryCpuBoost(this.maxThreshold);
                JatoXL.tryGpuBoost(this.maxThreshold);
                JatoXL.startBlockGc(Adrenalin.class.getCanonicalName());
                JatoXL.boostRenderThread(this.application, -20);
                this.sStatus = AdrenalinStatus.RUNNNING;
                this.sJatoListener.onDebugInfo("real start success");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.jat5.adrenalin.Adrenalin", "startReal", "java/lang/Throwable", ProfileManager.VERSION);
                this.sJatoListener.onErrorInfo("startReal failed", th);
            }
        }
    }

    public void stopReal() {
        this.sJatoListener.onDebugInfo(O.C("real stop with status = ", this.sStatus.name()));
        if (this.sStatus == AdrenalinStatus.RUNNNING) {
            try {
                JatoXL.releaseBoost();
                JatoXL.stopBlockGc(Adrenalin.class.getCanonicalName());
                JatoXL.boostRenderThread(this.application, 19);
                this.sJatoListener.onDebugInfo("real stop success");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.jat5.adrenalin.Adrenalin", "stopReal", "java/lang/Throwable", ProfileManager.VERSION);
                this.sJatoListener.onErrorInfo("stopReal failed", th);
            }
        }
    }

    public void start(final long j) {
        if (!ThreadMethodProxy.isAlive(this.sAdrenalinHandlerThread)) {
            this.sJatoListener.onErrorInfo("StartBeforeLooperReady", new RuntimeException("StartBeforeLooperReady"));
        } else if (!this.sInitReady) {
            this.sJatoListener.onErrorInfo("StartBeforeAdrenalinInited", new RuntimeException("StartBeforeAdrenalinInited"));
        } else {
            this.sAdrenalinHandler.post(new Runnable() { // from class: com.bytedance.common.jato.adrenalin.Adrenalin.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    JatoListener jatoListener = Adrenalin.this.sJatoListener;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start with duration ");
                    sb.append(j);
                    jatoListener.onDebugInfo(StringBuilderCache.release(sb));
                    Handler handler = Adrenalin.this.sAdrenalinHandler;
                    AdrenalinMessage adrenalinMessage = AdrenalinMessage.START;
                    if (!QmiHandler.hasMessages2(handler, adrenalinMessage.value)) {
                        Adrenalin.this.sJatoListener.onDebugInfo("insert start message");
                        Adrenalin.this.sAdrenalinHandler.sendEmptyMessage(adrenalinMessage.value);
                    }
                    Handler handler2 = Adrenalin.this.sAdrenalinHandler;
                    AdrenalinMessage adrenalinMessage2 = AdrenalinMessage.STOP;
                    QmiHandler.removeMessages2(handler2, adrenalinMessage2.value);
                    Adrenalin.this.sJatoListener.onDebugInfo("remove all stop messages");
                    Adrenalin.this.sAdrenalinHandler.sendEmptyMessageDelayed(adrenalinMessage2.value, j);
                    JatoListener jatoListener2 = Adrenalin.this.sJatoListener;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("insert stop message with duration = ");
                    sb2.append(j);
                    jatoListener2.onDebugInfo(StringBuilderCache.release(sb2));
                    Handler handler3 = Adrenalin.this.sAdrenalinHandler;
                    AdrenalinMessage adrenalinMessage3 = AdrenalinMessage.FORCE_STOP;
                    if (!QmiHandler.hasMessages2(handler3, adrenalinMessage3.value)) {
                        Adrenalin adrenalin = Adrenalin.this;
                        adrenalin.sAdrenalinHandler.sendEmptyMessageDelayed(adrenalinMessage3.value, adrenalin.deadThreshold);
                    }
                }
            });
        }
    }

    public Adrenalin(Application application, long j, long j2, long j3) {
        this.sStatus = AdrenalinStatus.STOPPED;
        this.sLastStartTimeStamp = -1L;
        this.sJatoListener = new JatoListener() { // from class: com.bytedance.common.jato.adrenalin.Adrenalin.1
            @Override // com.bytedance.common.jato.JatoListener
            public void onDebugInfo(String str) {
            }

            @Override // com.bytedance.common.jato.JatoListener
            public void onErrorInfo(String str, Throwable th) {
            }
        };
        this.application = application;
        this.minThreshold = j;
        this.maxThreshold = j2;
        this.deadThreshold = j3;
    }
}
