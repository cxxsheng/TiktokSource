package com.ss.android.socialbase.downloader.cleaner;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Semaphore;

/* loaded from: classes35.dex */
public class Detecter {
    public ExecutorService mDetecterThreadPool;
    public volatile IDetecterEventCallback mEventCallback;
    public volatile boolean mIsStop;
    public volatile Handler mMainThreadHandler;
    public volatile Semaphore mMainThreadResponseSem;
    public int mSmoothHitCount;
    public volatile DetecterState mState = DetecterState.DETECTER_INIT;
    public int mStuckHitCount;

    public enum DetecterState {
        DETECTER_INIT,
        DETECTER_STUCK,
        DETECTER_SMOOTH
    }

    public interface IDetecterEventCallback {
        void onSmooth();

        void onStuck();
    }

    public boolean isSmooth() {
        if (DetecterState.DETECTER_SMOOTH == this.mState) {
            return true;
        }
        return false;
    }

    public boolean isStuck() {
        if (DetecterState.DETECTER_STUCK == this.mState) {
            return true;
        }
        return false;
    }

    public void stop() {
        this.mIsStop = true;
        this.mEventCallback = null;
        this.mMainThreadResponseSem.release();
    }

    public void start() {
        synchronized (this) {
            if (this.mState == DetecterState.DETECTER_INIT) {
                this.mState = DetecterState.DETECTER_SMOOTH;
                this.mDetecterThreadPool.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.cleaner.Detecter.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() throws InterruptedException {
                        while (true) {
                            Detecter.this.mMainThreadHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.cleaner.Detecter.1.1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public void run() {
                                    Detecter.this.mMainThreadResponseSem.release();
                                }
                            });
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            try {
                                Detecter.this.mMainThreadResponseSem.acquire();
                            } catch (InterruptedException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.cle9.Detecter$1", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            if (Detecter.this.mIsStop) {
                                Detecter.this.mIsStop = false;
                                return;
                            }
                            Detecter.this.checkStuck(jCurrentTimeMillis, System.currentTimeMillis());
                            try {
                                Thread.sleep(500L);
                            } catch (InterruptedException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.soc26.dow.cle9.Detecter$1", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                            }
                        }
                    }
                });
            }
        }
    }

    public void transToNewState(final DetecterState detecterState) {
        this.mState = detecterState;
        this.mDetecterThreadPool.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.cleaner.Detecter.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    DetecterState detecterState2 = DetecterState.DETECTER_STUCK;
                    DetecterState detecterState3 = detecterState;
                    if (detecterState2 == detecterState3) {
                        if (Logger.debug()) {
                            Logger.globalDebug("Detecter", "transToNewState", "transToNewState to stuck");
                        }
                        if (Detecter.this.mEventCallback != null) {
                            Detecter.this.mEventCallback.onStuck();
                            return;
                        }
                        return;
                    }
                    if (DetecterState.DETECTER_SMOOTH == detecterState3) {
                        if (Logger.debug()) {
                            Logger.globalDebug("Detecter", "transToNewState", "transToNewState to smooth");
                        }
                        if (Detecter.this.mEventCallback != null) {
                            Detecter.this.mEventCallback.onSmooth();
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.cle9.Detecter$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
    }

    public Detecter(IDetecterEventCallback iDetecterEventCallback) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "Detecter_<init>_mMainThreadHandler");
        this.mMainThreadHandler = transmitHandler;
        this.mMainThreadResponseSem = new Semaphore(0);
        this.mDetecterThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
        this.mIsStop = false;
        this.mSmoothHitCount = 0;
        this.mStuckHitCount = 0;
        this.mEventCallback = iDetecterEventCallback;
    }

    private void tryUpdateState(long j) {
        if (j >= 200) {
            if (Logger.debug()) {
                Logger.globalDebug("Detecter", "tryUpdateState", ">200ms enter real stuck");
            }
            this.mSmoothHitCount = 0;
            if (isStuck()) {
                return;
            }
            this.mStuckHitCount = 0;
            transToNewState(DetecterState.DETECTER_STUCK);
            return;
        }
        if (j >= 50) {
            if (Logger.debug()) {
                Logger.globalDebug("Detecter", "tryUpdateState", "50ms<=duration<=200ms enter maybe stuck");
            }
            this.mSmoothHitCount = 0;
            if (isStuck()) {
                return;
            }
            int i = this.mStuckHitCount + 1;
            this.mStuckHitCount = i;
            if (i >= 3) {
                this.mStuckHitCount = 0;
                transToNewState(DetecterState.DETECTER_STUCK);
                return;
            }
            return;
        }
        this.mStuckHitCount = 0;
        if (isSmooth()) {
            return;
        }
        int i2 = this.mSmoothHitCount;
        if (i2 == 15) {
            transToNewState(DetecterState.DETECTER_SMOOTH);
            this.mSmoothHitCount++;
        } else if (i2 < 15) {
            this.mSmoothHitCount = i2 + 1;
        }
    }

    public void checkStuck(long j, long j2) {
        long j3 = j2 - j;
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ping main thread duration=");
            sb.append(j3);
            Logger.globalDebug("Detecter", "CheckStuck", StringBuilderCache.release(sb));
        }
        tryUpdateState(j3);
    }
}
