package com.ss.android.socialbase.downloader.network;

import android.net.TrafficStats;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.thread.DownloadWatchDog;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes35.dex */
public class DeviceBandwidthSampler {
    public final SamplingHandler mHandler;
    public long mLastTimeReading;
    public static final String TAG = "DeviceBandwidthSampler";
    public static volatile int sNetworkType = 0;
    public static long sPreviousBytes = -1;
    public static volatile DeviceBandwidthSampler instance = null;
    public final List<ISampleListener> listenerList = new CopyOnWriteArrayList();
    public volatile long mCurrRunningTime = 0;
    public long mStartTime = 0;
    public final NetTrafficManager mNetTrafficManager = NetTrafficManager.getInstance();
    public final AtomicInteger mSamplingCounter = new AtomicInteger();

    public interface ISampleListener {
        void addSample();
    }

    public long getTaskRunningTime() {
        return this.mCurrRunningTime;
    }

    /* loaded from: classes30.dex */
    public class SamplingHandler extends TransmitHandler {
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_ss_android_socialbase_downloader_network_DeviceBandwidthSampler$SamplingHandler_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public void startSamplingThread() {
            sendEmptyMessage(1);
        }

        public void stopSamplingThread() {
            QmiHandler.removeMessages2(this, 1);
        }

        public void com_ss_android_socialbase_downloader_network_DeviceBandwidthSampler$SamplingHandler_fork_by_async_handleMessage(Message message) {
            if (message.what == 1) {
                DeviceBandwidthSampler.this.addSample();
                sendEmptyMessageDelayed(1, 1000L);
            }
        }

        public SamplingHandler(Looper looper) {
            super(looper);
        }
    }

    public static boolean isWifi() {
        if (sNetworkType == 1) {
            return true;
        }
        return false;
    }

    public static long getAllRxBytesWifi() {
        return TrafficStats.getTotalRxBytes() - TrafficStats.getMobileRxBytes();
    }

    public static boolean isMobileNet() {
        if (sNetworkType == 2) {
            return true;
        }
        return false;
    }

    public static void updateNetworkStatus() {
        sNetworkType = DownloadUtils.getNetworkType(DownloadComponentManager.getAppContext());
    }

    public void addFinalSample() {
        this.mCurrRunningTime = 0L;
        addSample();
        sPreviousBytes = -1L;
    }

    public boolean isSampling() {
        if (this.mSamplingCounter.get() != 0) {
            return true;
        }
        return false;
    }

    public static DeviceBandwidthSampler getInstance() {
        if (instance == null) {
            synchronized (DeviceBandwidthSampler.class) {
                if (instance == null) {
                    instance = new DeviceBandwidthSampler();
                }
            }
        }
        return instance;
    }

    public DeviceBandwidthSampler() {
        SamplingHandler samplingHandler = new SamplingHandler(DownloadWatchDog.getThreadLooper());
        QmiHandler.setName2(samplingHandler, "DeviceBandwidthSampler_<init>_mHandler");
        this.mHandler = samplingHandler;
    }

    public void stopSampling() {
        try {
            if (Logger.debug()) {
                Logger.globalDebug(TAG, "stopSampling", "SamplingCounter = " + this.mSamplingCounter);
            }
            if (this.mSamplingCounter.decrementAndGet() == 0) {
                this.mHandler.stopSamplingThread();
                addFinalSample();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.n.DeviceBandwidthSampler", "stopSampling", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void addSample() {
        long mobileRxBytes;
        try {
            this.mCurrRunningTime = System.currentTimeMillis() - this.mStartTime;
            updateNetworkStatus();
            if (isWifi()) {
                mobileRxBytes = getAllRxBytesWifi();
            } else {
                mobileRxBytes = TrafficStats.getMobileRxBytes();
            }
            long j = sPreviousBytes;
            long j2 = mobileRxBytes - j;
            if (j >= 0) {
                synchronized (this) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    this.mNetTrafficManager.addBandwidth(j2, jUptimeMillis - this.mLastTimeReading);
                    this.mLastTimeReading = jUptimeMillis;
                }
            }
            sPreviousBytes = mobileRxBytes;
            Iterator<ISampleListener> it = this.listenerList.iterator();
            while (it.hasNext()) {
                it.next().addSample();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.n.DeviceBandwidthSampler", "addSample", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void startSampling() {
        try {
            if (Logger.debug()) {
                Logger.globalDebug(TAG, "startSampling", "SamplingCounter = " + this.mSamplingCounter);
            }
            if (this.mSamplingCounter.getAndIncrement() == 0) {
                this.mHandler.startSamplingThread();
                this.mLastTimeReading = SystemClock.uptimeMillis();
                this.mStartTime = System.currentTimeMillis();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.n.DeviceBandwidthSampler", "startSampling", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void registerSampleListener(ISampleListener iSampleListener) {
        this.listenerList.add(iSampleListener);
    }

    public void removeSampleListener(ISampleListener iSampleListener) {
        this.listenerList.remove(iSampleListener);
    }
}
