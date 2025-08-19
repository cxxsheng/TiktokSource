package com.ss.android.socialbase.downloader.network;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.network.NetTrafficManager;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes35.dex */
public class NetTrafficManagerImpl {
    public final AtomicReference<NetworkQuality> currentNetworkQuality;
    public volatile boolean initiateStateChange;
    public final List<NetTrafficManager.NetworkStateChangeListener> listenerList;
    public final ExponentialGeometricAverage mDownloadBandwidth;
    public AtomicReference<NetworkQuality> nextNetworkQuality;
    public int sampleCount;

    public static class ConnectionClassManagerHolder {
        public static final NetTrafficManagerImpl instance = new NetTrafficManagerImpl(null);
    }

    public static NetTrafficManagerImpl getInstance() {
        return ConnectionClassManagerHolder.instance;
    }

    public double getRealTimeSpeed() {
        ExponentialGeometricAverage exponentialGeometricAverage = this.mDownloadBandwidth;
        if (exponentialGeometricAverage == null) {
            return 0.0d;
        }
        return exponentialGeometricAverage.getRealTimeSpeed();
    }

    public synchronized double getDownloadKBitsPerSecond() {
        double average;
        ExponentialGeometricAverage exponentialGeometricAverage = this.mDownloadBandwidth;
        if (exponentialGeometricAverage != null) {
            average = exponentialGeometricAverage.getAverage();
        } else {
            average = -1.0d;
        }
        return average;
    }

    public void reset() {
        try {
            ExponentialGeometricAverage exponentialGeometricAverage = this.mDownloadBandwidth;
            if (exponentialGeometricAverage != null) {
                exponentialGeometricAverage.reset();
            }
            this.currentNetworkQuality.set(NetworkQuality.UNKNOWN);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.n.NetTrafficManagerImpl", "res6", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public NetTrafficManagerImpl() {
        this.mDownloadBandwidth = new ExponentialGeometricAverage(0.05d);
        this.initiateStateChange = false;
        this.currentNetworkQuality = new AtomicReference<>(NetworkQuality.UNKNOWN);
        this.listenerList = new CopyOnWriteArrayList();
    }

    private void notifyListeners() {
        try {
            int size = this.listenerList.size();
            for (int i = 0; i < size; i++) {
                this.listenerList.get(i).onBandwidthStateChange(this.currentNetworkQuality.get());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.n.NetTrafficManagerImpl", "nolis3", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public synchronized NetworkQuality getCurrentNetworkQuality() {
        ExponentialGeometricAverage exponentialGeometricAverage = this.mDownloadBandwidth;
        if (exponentialGeometricAverage == null) {
            return NetworkQuality.UNKNOWN;
        }
        try {
            return mapBandwidthQuality(exponentialGeometricAverage.getAverage());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.n.NetTrafficManagerImpl", "getCurrentNetworkQuality", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return NetworkQuality.UNKNOWN;
        }
    }

    /* renamed from: com.ss.android.socialbase.downloader.network.NetTrafficManagerImpl$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$android$socialbase$downloader$network$NetworkQuality;

        static {
            int[] iArr = new int[NetworkQuality.values().length];
            $SwitchMap$com$ss$android$socialbase$downloader$network$NetworkQuality = iArr;
            try {
                iArr[NetworkQuality.POOR.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.n.NetTrafficManagerImpl$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$socialbase$downloader$network$NetworkQuality[NetworkQuality.MODERATE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.soc26.dow.n.NetTrafficManagerImpl$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$socialbase$downloader$network$NetworkQuality[NetworkQuality.GOOD.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.soc26.dow.n.NetTrafficManagerImpl$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$socialbase$downloader$network$NetworkQuality[NetworkQuality.EXCELLENT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.soc26.dow.n.NetTrafficManagerImpl$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    private boolean significantlyOutsideCurrentBand() {
        double d;
        if (this.mDownloadBandwidth == null) {
            return false;
        }
        try {
            int i = AnonymousClass1.$SwitchMap$com$ss$android$socialbase$downloader$network$NetworkQuality[this.currentNetworkQuality.get().ordinal()];
            double d2 = 150.0d;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return true;
                        }
                        d2 = 3.4028234663852886E38d;
                        d = 2000.0d;
                    } else {
                        d = 550.0d;
                        d2 = 2000.0d;
                    }
                } else {
                    d2 = 550.0d;
                    d = 150.0d;
                }
            } else {
                d = 0.0d;
            }
            double average = this.mDownloadBandwidth.getAverage();
            if (average > d2) {
                if (average > d2 * 1.25d) {
                    return true;
                }
            } else if (average < d * 0.8d) {
                return true;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.n.NetTrafficManagerImpl", "significantlyOutsideCurrentBand", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return false;
    }

    public /* synthetic */ NetTrafficManagerImpl(AnonymousClass1 anonymousClass1) {
        this();
    }

    public void remove(NetTrafficManager.NetworkStateChangeListener networkStateChangeListener) {
        if (networkStateChangeListener != null) {
            this.listenerList.remove(networkStateChangeListener);
        }
    }

    public NetworkQuality register(NetTrafficManager.NetworkStateChangeListener networkStateChangeListener) {
        if (networkStateChangeListener != null) {
            this.listenerList.add(networkStateChangeListener);
        }
        return this.currentNetworkQuality.get();
    }

    private NetworkQuality mapBandwidthQuality(double d) {
        if (d < 0.0d) {
            return NetworkQuality.UNKNOWN;
        }
        if (d < 150.0d) {
            return NetworkQuality.POOR;
        }
        if (d < 550.0d) {
            return NetworkQuality.MODERATE;
        }
        if (d < 2000.0d) {
            return NetworkQuality.GOOD;
        }
        return NetworkQuality.EXCELLENT;
    }

    public synchronized void addBandwidth(long j, long j2) {
        NetworkQuality currentNetworkQuality;
        double d = ((j * 1.0d) / j2) * 8.0d;
        if (j2 != 0 && d >= 3.0d) {
            try {
                this.mDownloadBandwidth.addMeasurement(d);
                currentNetworkQuality = getCurrentNetworkQuality();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.n.NetTrafficManagerImpl", "addBandwidth", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (this.initiateStateChange) {
                this.sampleCount++;
                if (currentNetworkQuality != this.nextNetworkQuality.get()) {
                    this.initiateStateChange = false;
                    this.sampleCount = 1;
                }
                if (this.sampleCount >= 5.0d && significantlyOutsideCurrentBand()) {
                    this.initiateStateChange = false;
                    this.sampleCount = 1;
                    this.currentNetworkQuality.set(this.nextNetworkQuality.get());
                    notifyListeners();
                }
                return;
            }
            if (this.currentNetworkQuality.get() != currentNetworkQuality) {
                this.initiateStateChange = true;
                this.nextNetworkQuality = new AtomicReference<>(currentNetworkQuality);
            }
        }
    }
}
