package com.bytedance.realx.base;

import O.O;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes3.dex */
public class NetworkMonitor {
    public String cellularIfName;
    public Network cellularNetwork;
    public Boolean cellularNetworkRequested;
    public long cellularRequestCallback;
    public ConnectivityManager connectivityManager;
    public NetworkMonitoCallback networkMonitorCallback;
    public Boolean shouldEmitAvailable;

    public static void android_net_ConnectivityManager_fork_by_transmit_requestNetwork(ConnectivityManager connectivityManager, NetworkRequest networkRequest, ConnectivityManager.NetworkCallback networkCallback) {
        if (networkCallback != null) {
            CallbackContextCarrier.captureAndSet(networkCallback);
        }
        connectivityManager.requestNetwork(networkRequest, networkCallback);
    }

    public static NetworkMonitor create() {
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        return new NetworkMonitor();
    }

    public class NetworkMonitoCallback extends ConnectivityManager.NetworkCallback {
        public AsyncContext _async_context;

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_bytedance_realx_base_NetworkMonitor$NetworkMonitoCallback_fork_by_transmit_onAvailable(network);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onUnavailable() {
            synchronized (NetworkMonitor.this) {
                RXLogging.w("NetworkMonitor", "on unavailable");
                long j = NetworkMonitor.this.cellularRequestCallback;
                if (j != 0) {
                    NativeNetworkFunctions.nativeOnNetworkUnavailable(j);
                }
            }
        }

        public NetworkMonitoCallback() {
        }

        public void com_bytedance_realx_base_NetworkMonitor$NetworkMonitoCallback_fork_by_transmit_onAvailable(Network network) {
            synchronized (NetworkMonitor.this) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on available, network: ");
                sb.append(network.toString());
                RXLogging.w("NetworkMonitor", StringBuilderCache.release(sb));
                NetworkMonitor networkMonitor = NetworkMonitor.this;
                if (networkMonitor.cellularNetwork == null) {
                    networkMonitor.cellularNetwork = network;
                    networkMonitor.shouldEmitAvailable = Boolean.TRUE;
                }
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            String str;
            synchronized (NetworkMonitor.this) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on lost, network: ");
                sb.append(network.toString());
                RXLogging.w("NetworkMonitor", StringBuilderCache.release(sb));
                if (network.equals(NetworkMonitor.this.cellularNetwork)) {
                    NetworkMonitor networkMonitor = NetworkMonitor.this;
                    networkMonitor.cellularNetwork = null;
                    long j = networkMonitor.cellularRequestCallback;
                    if (j != 0 && (str = networkMonitor.cellularIfName) != null) {
                        NativeNetworkFunctions.nativeOnNetworkLost(str, j);
                    }
                }
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            synchronized (NetworkMonitor.this) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on capabilities changed, network: ");
                sb.append(network.toString());
                sb.append(", capabilities: ");
                sb.append(networkCapabilities.toString());
                RXLogging.w("NetworkMonitor", StringBuilderCache.release(sb));
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onBlockedStatusChanged(Network network, boolean z) {
            String str;
            synchronized (NetworkMonitor.this) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on network block status changed, network: ");
                sb.append(network.toString());
                sb.append(", blocked: ");
                sb.append(z);
                RXLogging.w("NetworkMonitor", StringBuilderCache.release(sb));
                if (network.equals(NetworkMonitor.this.cellularNetwork)) {
                    NetworkMonitor networkMonitor = NetworkMonitor.this;
                    long j = networkMonitor.cellularRequestCallback;
                    if (j != 0 && (str = networkMonitor.cellularIfName) != null) {
                        NativeNetworkFunctions.nativeOnBlockedStatusChanged(str, z, j);
                    }
                }
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            NetworkMonitor networkMonitor;
            String str;
            synchronized (NetworkMonitor.this) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on link properties changed, network: ");
                sb.append(network.toString());
                sb.append(", capabilities: ");
                sb.append(linkProperties.toString());
                RXLogging.w("NetworkMonitor", StringBuilderCache.release(sb));
                if (network.equals(NetworkMonitor.this.cellularNetwork)) {
                    NetworkMonitor.this.cellularIfName = linkProperties.getInterfaceName();
                    NetworkMonitor networkMonitor2 = NetworkMonitor.this;
                    if (networkMonitor2.cellularRequestCallback != 0 && networkMonitor2.shouldEmitAvailable.booleanValue() && (str = (networkMonitor = NetworkMonitor.this).cellularIfName) != null) {
                        NativeNetworkFunctions.nativeOnNetworkAvailable(str, networkMonitor.cellularRequestCallback);
                        NetworkMonitor.this.shouldEmitAvailable = Boolean.FALSE;
                    }
                }
            }
        }
    }

    public NetworkMonitor() {
        Boolean bool = Boolean.FALSE;
        this.cellularNetworkRequested = bool;
        this.shouldEmitAvailable = bool;
        this.networkMonitorCallback = null;
        this.connectivityManager = (ConnectivityManager) ContextUtils.getApplicationContext().getSystemService("connectivity");
    }

    public void cancelRequestCellularNetwork() {
        synchronized (this) {
            if (this.cellularNetworkRequested.booleanValue()) {
                try {
                    this.connectivityManager.unregisterNetworkCallback(this.networkMonitorCallback);
                    this.cellularNetwork = null;
                    this.cellularRequestCallback = 0L;
                    this.cellularNetworkRequested = Boolean.FALSE;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.rea.ba.NetworkMonitor", "cancelRequestCellularNetwork", "java/lang/Exception", ProfileManager.VERSION);
                    RXLogging.w("NetworkMonitor", O.C("Cancel request cellular network exception: ", e.toString()));
                }
            }
        }
    }

    public void requestCellularNetwork(long j) {
        synchronized (this) {
            if (!this.cellularNetworkRequested.booleanValue()) {
                try {
                    this.cellularRequestCallback = j;
                    NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(0).addCapability(12).build();
                    NetworkMonitoCallback networkMonitoCallback = new NetworkMonitoCallback();
                    this.networkMonitorCallback = networkMonitoCallback;
                    android_net_ConnectivityManager_fork_by_transmit_requestNetwork(this.connectivityManager, networkRequestBuild, networkMonitoCallback);
                    this.cellularNetworkRequested = Boolean.TRUE;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.rea.ba.NetworkMonitor", "requestCellularNetwork", "java/lang/Exception", ProfileManager.VERSION);
                    RXLogging.w("NetworkMonitor", O.C("Request cellular network exception: ", e.toString()));
                }
            }
        }
    }

    public int bindSocketToCellularNetwork(int i, String str) {
        int i2;
        synchronized (this) {
            if (this.cellularNetwork != null && str.equals(this.cellularIfName)) {
                RXLogging.w("NetworkMonitor", "bind socket to network, fd: " + i);
                try {
                    ParcelFileDescriptor parcelFileDescriptorFromFd = ParcelFileDescriptor.fromFd(i);
                    this.cellularNetwork.bindSocket(parcelFileDescriptorFromFd.getFileDescriptor());
                    parcelFileDescriptorFromFd.detachFd();
                    parcelFileDescriptorFromFd.close();
                    i2 = 0;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.rea.ba.NetworkMonitor", "bindSocketToCellularNetwork", "java/lang/Exception", ProfileManager.VERSION);
                    RXLogging.w("NetworkMonitor", "bind socket to network exception: " + e.toString());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else {
                i2 = -1;
            }
        }
        return i2;
    }
}
