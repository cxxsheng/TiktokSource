package com.ss.mediakit.net;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.FakeHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.HandlerHub;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.ss.mediakit.net.AVMDLMultiNetwork;
import java.util.Locale;

/* loaded from: classes49.dex */
public class AVMDLMultiNetwork {
    public static Runnable loopRefreshRunnable = new Runnable() { // from class: com.ss.mediakit.net.AVMDLMultiNetwork.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            AVMDLMultiNetwork.refreshIpReachable();
            AVMDLMultiNetwork.mHandler.postDelayed(this, 60000L);
        }
    };
    public static Network mCellularNetwork = null;
    public static ConnectivityManager mCm = null;
    public static long mCurNetId = 0;
    public static Network mCurNetwork = null;
    public static Handler mHandler = null;
    public static boolean mIsIPv4Reachable = true;
    public static boolean mIsIPv6Reachable = true;
    public static HandlerThread mThread;

    public static void android_net_ConnectivityManager_fork_by_transmit_requestNetwork(ConnectivityManager connectivityManager, NetworkRequest networkRequest, ConnectivityManager.NetworkCallback networkCallback) {
        if (networkCallback != null) {
            CallbackContextCarrier.captureAndSet(networkCallback);
        }
        connectivityManager.requestNetwork(networkRequest, networkCallback);
    }

    public static void refreshIpReachable() {
    }

    public static Network getCellularNetwork() {
        Network network;
        synchronized (AVMDLMultiNetwork.class) {
            network = mCellularNetwork;
        }
        return network;
    }

    public static Network getCurNetwork() {
        Network network;
        synchronized (AVMDLMultiNetwork.class) {
            network = mCurNetwork;
        }
        return network;
    }

    public static boolean isIPv4Reachable() {
        boolean z;
        synchronized (AVMDLMultiNetwork.class) {
            z = mIsIPv4Reachable;
        }
        return z;
    }

    public static boolean isIPv6Reachable() {
        boolean z;
        synchronized (AVMDLMultiNetwork.class) {
            z = mIsIPv6Reachable;
        }
        return z;
    }

    public static void switchToCellularNetwork() {
        if (mHandler != null) {
            Message message = new Message();
            message.what = 1;
            mHandler.sendMessage(message);
            AVMDLLog.d("AVMDLMultiNetwork", "send msg of switch to cellular network");
        }
    }

    public static void switchToDefaultNetwork() {
        if (mHandler != null) {
            Message message = new Message();
            message.what = 2;
            mHandler.sendMessage(message);
            AVMDLLog.d("AVMDLMultiNetwork", "send msg of switch to default network");
        }
    }

    public static void switchToDefaultNetworkInternal() {
        AVMDLLog.d("AVMDLMultiNetwork", "try switch to default network");
        if (mCurNetId != 0) {
            AVMDLLog.d("AVMDLMultiNetwork", "do switch");
            IPCache.getInstance().clear();
            AVMDLDataLoader.getInstance().onCellularAlwaysUp(0L);
            mCurNetId = 0L;
            setCurNetwork(null);
        }
        AVMDLLog.d("AVMDLMultiNetwork", "end try switch to default network");
    }

    public static void switchToCellularNetworkInternal() {
        int iOnCellularAlwaysUp;
        Network cellularNetwork = getCellularNetwork();
        if (cellularNetwork == null) {
            return;
        }
        long netId = getNetId(cellularNetwork);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try switch to cellular curNetId: ");
        sb.append(mCurNetId);
        sb.append(" netId:");
        sb.append(netId);
        AVMDLLog.d("AVMDLMultiNetwork", StringBuilderCache.release(sb));
        if (mCurNetId != netId) {
            AVMDLLog.d("AVMDLMultiNetwork", "do switch");
            IPCache.getInstance().clear();
            iOnCellularAlwaysUp = AVMDLDataLoader.getInstance().onCellularAlwaysUp(NetUtils.getNetId(cellularNetwork));
            mCurNetId = netId;
            setCurNetwork(cellularNetwork);
        } else {
            AVMDLLog.d("AVMDLMultiNetwork", "cur is cellular, not need switch");
            iOnCellularAlwaysUp = 0;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("end switch to cellular, ret:");
        sb2.append(iOnCellularAlwaysUp);
        AVMDLLog.d("AVMDLMultiNetwork", StringBuilderCache.release(sb2));
    }

    /* renamed from: com.ss.mediakit.net.AVMDLMultiNetwork$4, reason: invalid class name */
    public static class AnonymousClass4 extends TransmitHandler {
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_ss_mediakit_net_AVMDLMultiNetwork$4_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public AnonymousClass4(Looper looper) {
            super(looper);
        }

        public void com_ss_mediakit_net_AVMDLMultiNetwork$4_fork_by_async_handleMessage(Message message) {
            final Network network;
            Object obj = message.obj;
            if (obj != null) {
                network = (Network) obj;
            } else {
                network = null;
            }
            if (AVMDLLog.isLogLevelEnabled(1)) {
                final int i = message.what;
                AVMDLLog.d("AVMDLMultiNetwork", new AVMDLLog.LogMessageSupplier() { // from class: X.1HxH
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return AVMDLMultiNetwork.AnonymousClass4.lambda$handleMessage$0(i, network);
                    }
                });
            }
            int i2 = message.what;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            AVMDLMultiNetwork.refreshIpReachable();
                        }
                    } else {
                        AVMDLMultiNetwork.switchToDefaultNetworkInternal();
                    }
                } else {
                    AVMDLMultiNetwork.switchToCellularNetworkInternal();
                }
            } else {
                AVMDLMultiNetwork.onAvailableInternal(network);
            }
            if (AVMDLLog.isLogLevelEnabled(1)) {
                final int i3 = message.what;
                AVMDLLog.d("AVMDLMultiNetwork", new AVMDLLog.LogMessageSupplier() { // from class: X.1HxI
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return AVMDLMultiNetwork.AnonymousClass4.lambda$handleMessage$1(i3, network);
                    }
                });
            }
        }

        public static /* synthetic */ String lambda$handleMessage$0(int i, Network network) {
            return String.format(Locale.US, "----receive msg what:%d info:%s", Integer.valueOf(i), network);
        }

        public static /* synthetic */ String lambda$handleMessage$1(int i, Network network) {
            return String.format(Locale.US, "****end proc msg what:%d info:%s", Integer.valueOf(i), network);
        }
    }

    public static long getNetId(Network network) {
        return network.getNetworkHandle();
    }

    public static void onCellularNetwork(Network network) {
        synchronized (AVMDLMultiNetwork.class) {
            mCellularNetwork = network;
        }
    }

    public static void setCurNetwork(Network network) {
        synchronized (AVMDLMultiNetwork.class) {
            mCurNetwork = network;
        }
    }

    public static void setIPv4Reachable(boolean z) {
        synchronized (AVMDLMultiNetwork.class) {
            mIsIPv4Reachable = z;
        }
    }

    public static void setIPv6Reachable(boolean z) {
        synchronized (AVMDLMultiNetwork.class) {
            mIsIPv6Reachable = z;
        }
    }

    public static boolean alwayUpCellular(Context context) {
        initHandler(context);
        if (mCm == null) {
            AVMDLLog.d("AVMDLMultiNetwork", "cm is null");
            return false;
        }
        try {
            android_net_ConnectivityManager_fork_by_transmit_requestNetwork(mCm, new NetworkRequest.Builder().addCapability(12).addTransportType(0).build(), new ConnectivityManager.NetworkCallback() { // from class: com.ss.mediakit.net.AVMDLMultiNetwork.3
                public AsyncContext _async_context;

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        com_ss_mediakit_net_AVMDLMultiNetwork$3_fork_by_transmit_onAvailable(network);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                public void com_ss_mediakit_net_AVMDLMultiNetwork$3_fork_by_transmit_onAvailable(Network network) {
                    Message message = new Message();
                    message.obj = network;
                    message.what = 0;
                    AVMDLMultiNetwork.mHandler.sendMessage(message);
                    AVMDLLog.d("AVMDLMultiNetwork", "send msg of onavailable ");
                }
            });
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.mediakit.ne.AVMDLMultiNetwork", "alwayUpCellular", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static void initHandler(Context context) {
        synchronized (AVMDLMultiNetwork.class) {
            if (mThread == null) {
                FakeHandlerThread fakeHandlerThread = new FakeHandlerThread("AVMDLMultiNetwork");
                mThread = fakeHandlerThread;
                ThreadMethodProxy.start(fakeHandlerThread);
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(mThread.getLooper());
                QmiHandler.setName2(anonymousClass4, "AVMDLMultiNetwork_initHandler");
                mHandler = HandlerHub.createHandler(anonymousClass4);
            }
            if (context != null && mCm == null) {
                mCm = (ConnectivityManager) context.getSystemService("connectivity");
            }
        }
    }

    public static void onAvailableInternal(Network network) {
        ConnectivityManager connectivityManager;
        if (network != null && (connectivityManager = mCm) != null) {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo(connectivityManager, network);
            AVMDLLog.d("AVMDLMultiNetwork", "start on available");
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("network name: ");
                sb.append(networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo.getTypeName());
                sb.append("[");
                sb.append(networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo.getSubtypeName());
                sb.append("], state: ");
                sb.append(networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo.getDetailedState());
                sb.append(" netid:");
                sb.append(getNetId(network));
                AVMDLLog.d("AVMDLMultiNetwork", StringBuilderCache.release(sb));
            }
            NetworkCapabilities networkCapabilities = mCm.getNetworkCapabilities(network);
            if (networkCapabilities != null && networkCapabilities.hasTransport(0) && networkCapabilities.hasCapability(12)) {
                onCellularNetwork(network);
                AVMDLDataLoader.getInstance().onInitMultiNetworkEnv();
            } else {
                AVMDLDataLoader.getInstance().onCellularAlwaysUp(0L);
            }
            AVMDLLog.d("AVMDLMultiNetwork", "end on available");
        }
    }

    public static boolean registerNetworkChangeCallback(Context context) {
        initHandler(context);
        if (mCm == null) {
            AVMDLLog.d("AVMDLMultiNetwork", "cm is null");
            return false;
        }
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().build();
        try {
            if (AVMDLDataLoader.getInstance().getConfig().mEnableNetworkChangeNotify == 1) {
                mCm.registerNetworkCallback(networkRequestBuild, new ConnectivityManager.NetworkCallback() { // from class: com.ss.mediakit.net.AVMDLMultiNetwork.2
                    public AsyncContext _async_context;

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onLost(Network network) {
                        AVMDLLog.d("AVMDLMultiNetwork", "send msg of onLost ");
                        if (network != null && AVMDLMultiNetwork.mCm != null) {
                            Message message = new Message();
                            message.obj = network;
                            message.what = 3;
                            AVMDLMultiNetwork.mHandler.sendMessageDelayed(message, 200L);
                        }
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
                        AVMDLLog.d("AVMDLMultiNetwork", "send msg of onLinkPropertiesChanged");
                        if (network != null && AVMDLMultiNetwork.mCm != null) {
                            Message message = new Message();
                            message.obj = network;
                            message.what = 3;
                            AVMDLMultiNetwork.mHandler.sendMessage(message);
                        }
                    }
                });
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.mediakit.ne.AVMDLMultiNetwork", "registerNetworkChangeCallback", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }
}
