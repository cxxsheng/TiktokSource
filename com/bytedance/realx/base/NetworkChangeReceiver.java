package com.bytedance.realx.base;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.NetworkTypeUtils;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes3.dex */
public class NetworkChangeReceiver extends BroadcastReceiver {
    public static Object threadLock = new Object();
    public AsyncContext _async_context;
    public boolean firstChanged;
    public Context mContext;
    public final long nativeNetworkReceiver;
    public Intent networkChangeIntent;
    public NetworkTypeThread networkTypeThread;
    public NetworkTypeUtils.NetworkType sNetworkType = NetworkTypeUtils.NetworkType.NONE;

    private native void nativeSetNetworkType(int i, String str, long j);

    public void com_bytedance_realx_base_NetworkChangeReceiver_fork_by_transmit_onReceive(Context context, Intent intent) {
        com_bytedance_realx_base_NetworkChangeReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_bytedance_realx_base_NetworkChangeReceiver_fork_by_transmit_onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public class NetworkTypeThread extends TransmitThread {
        public CallbackRunnable _d_p;
        public boolean keepAlive;

        @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                StackCarrier.replay((IContextGetter) this);
                com_bytedance_realx_base_NetworkChangeReceiver$NetworkTypeThread_fork_by_async_run();
            } finally {
                StackCarrier.restore((IContextGetter) this);
            }
        }

        public void stopThread() {
            synchronized (NetworkChangeReceiver.threadLock) {
                RXLogging.i("NetworkChangeReceiver", "stopThread");
                this.keepAlive = false;
                NetworkChangeReceiver.threadLock.notify();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0022 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0039 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void com_bytedance_realx_base_NetworkChangeReceiver$NetworkTypeThread_fork_by_async_run() {
            /*
                r6 = this;
            L0:
                java.lang.Object r5 = com.bytedance.realx.base.NetworkChangeReceiver.threadLock
                monitor-enter(r5)
                com.bytedance.realx.base.NetworkChangeReceiver r0 = com.bytedance.realx.base.NetworkChangeReceiver.this     // Catch: java.lang.Throwable -> L3b
                boolean r0 = r0.firstChanged     // Catch: java.lang.Throwable -> L3b
                if (r0 == 0) goto L1e
                java.lang.Object r0 = com.bytedance.realx.base.NetworkChangeReceiver.threadLock     // Catch: java.lang.InterruptedException -> Lf java.lang.Throwable -> L3b
                r0.wait()     // Catch: java.lang.InterruptedException -> Lf java.lang.Throwable -> L3b
                goto L1e
            Lf:
                r4 = move-exception
                java.lang.String r3 = "c.b.rea.ba.net71"
                java.lang.String r2 = "com_bytedance_realx_base_NetworkChangeReceiver$NetworkTypeThread_fork_by_async_run"
                java.lang.String r1 = "java/lang/InterruptedException"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L3b
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> L3b
            L1e:
                boolean r0 = r6.keepAlive     // Catch: java.lang.Throwable -> L3b
                if (r0 == 0) goto L39
                com.bytedance.realx.base.NetworkChangeReceiver r0 = com.bytedance.realx.base.NetworkChangeReceiver.this     // Catch: java.lang.UnsatisfiedLinkError -> L28 java.lang.Throwable -> L3b
                r0.getNetworkTypeInternal()     // Catch: java.lang.UnsatisfiedLinkError -> L28 java.lang.Throwable -> L3b
                goto L37
            L28:
                r4 = move-exception
                java.lang.String r3 = "c.b.rea.ba.net71"
                java.lang.String r2 = "com_bytedance_realx_base_NetworkChangeReceiver$NetworkTypeThread_fork_by_async_run"
                java.lang.String r1 = "java/lang/UnsatisfiedLinkError"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L3b
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> L3b
            L37:
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L3b
                goto L0
            L39:
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L3b
                return
            L3b:
                r0 = move-exception
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L3b
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.realx.base.NetworkChangeReceiver.NetworkTypeThread.com_bytedance_realx_base_NetworkChangeReceiver$NetworkTypeThread_fork_by_async_run():void");
        }

        public NetworkTypeThread(String str) {
            super(str);
            this.keepAlive = true;
        }
    }

    public void StartDetect() {
        if (this.networkTypeThread == null) {
            NetworkTypeThread networkTypeThread = new NetworkTypeThread("NetworkTypeThread");
            this.networkTypeThread = networkTypeThread;
            ThreadMethodProxy.start(networkTypeThread);
        }
    }

    public void StopDetect() {
        NetworkTypeThread networkTypeThread = this.networkTypeThread;
        if (networkTypeThread != null) {
            networkTypeThread.stopThread();
            this.networkTypeThread.interrupt();
            this.networkTypeThread = null;
            NetworkTypeUtils.unregisterReceiver(this.mContext, this);
        }
    }

    public void getNetworkTypeInternal() {
        NetworkTypeUtils.NetworkType networkType = NetworkTypeUtils.getNetworkType(this.mContext, this.networkChangeIntent);
        this.networkChangeIntent = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetNetworkType, networkType： ");
        sb.append(networkType);
        RXLogging.i("NetworkChangeReceiver", StringBuilderCache.release(sb));
        if (!this.firstChanged || this.sNetworkType != networkType) {
            this.firstChanged = true;
            nativeSetNetworkType(getConstantNetworkType(networkType), NetworkTypeUtils.getDebugInfo(), this.nativeNetworkReceiver);
            this.sNetworkType = networkType;
        }
    }

    /* renamed from: com.bytedance.realx.base.NetworkChangeReceiver$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$bytedance$realx$base$NetworkTypeUtils$NetworkType;

        static {
            int[] iArr = new int[NetworkTypeUtils.NetworkType.values().length];
            $SwitchMap$com$bytedance$realx$base$NetworkTypeUtils$NetworkType = iArr;
            try {
                iArr[NetworkTypeUtils.NetworkType.MOBILE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.rea.ba.NetworkChangeReceiver$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$realx$base$NetworkTypeUtils$NetworkType[NetworkTypeUtils.NetworkType.WIFI.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.rea.ba.NetworkChangeReceiver$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$realx$base$NetworkTypeUtils$NetworkType[NetworkTypeUtils.NetworkType.MOBILE_2G.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.rea.ba.NetworkChangeReceiver$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$realx$base$NetworkTypeUtils$NetworkType[NetworkTypeUtils.NetworkType.MOBILE_3G.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.rea.ba.NetworkChangeReceiver$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$realx$base$NetworkTypeUtils$NetworkType[NetworkTypeUtils.NetworkType.MOBILE_4G.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.rea.ba.NetworkChangeReceiver$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$realx$base$NetworkTypeUtils$NetworkType[NetworkTypeUtils.NetworkType.MOBILE_5G.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.b.rea.ba.NetworkChangeReceiver$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    private int getConstantNetworkType(NetworkTypeUtils.NetworkType networkType) {
        if (!networkType.isAvailable()) {
            return 0;
        }
        return getType(networkType);
    }

    public NetworkChangeReceiver(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init, nativeNetworkReceiver: ");
        sb.append(j);
        RXLogging.i("NetworkChangeReceiver", StringBuilderCache.release(sb));
        Context applicationContext = ContextUtils.getApplicationContext();
        this.mContext = applicationContext;
        this.nativeNetworkReceiver = j;
        NetworkTypeUtils.registerReceiver(applicationContext, this);
    }

    private int getType(NetworkTypeUtils.NetworkType networkType) {
        switch (AnonymousClass1.$SwitchMap$com$bytedance$realx$base$NetworkTypeUtils$NetworkType[networkType.ordinal()]) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            default:
                return -1;
        }
    }

    public void com_bytedance_realx_base_NetworkChangeReceiver__onReceive$___twin___(Context context, Intent intent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceive, action: ");
        sb.append(intent.getAction());
        RXLogging.i("NetworkChangeReceiver", StringBuilderCache.release(sb));
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) || "android.net.wifi.WIFI_STATE_CHANGED".equals(intent.getAction()) || "android.net.wifi.STATE_CHANGE".equals(intent.getAction())) {
            synchronized (threadLock) {
                this.networkChangeIntent = intent;
                threadLock.notify();
            }
        }
    }

    public static void com_bytedance_realx_base_NetworkChangeReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(NetworkChangeReceiver networkChangeReceiver, Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        com_bytedance_realx_base_NetworkChangeReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(networkChangeReceiver, context, intent);
    }

    public static void com_bytedance_realx_base_NetworkChangeReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(NetworkChangeReceiver networkChangeReceiver, Context context, Intent intent) {
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        networkChangeReceiver.com_bytedance_realx_base_NetworkChangeReceiver__onReceive$___twin___(context, intent);
    }
}
