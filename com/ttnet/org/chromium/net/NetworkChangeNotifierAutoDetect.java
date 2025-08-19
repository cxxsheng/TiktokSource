package com.ttnet.org.chromium.net;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ttnet.org.chromium.base.ApplicationStatus;
import com.ttnet.org.chromium.base.ContextUtils;
import com.ttnet.org.chromium.base.StrictModeContext;
import com.ttnet.org.chromium.base.TraceEvent;
import com.ttnet.org.chromium.base.compat.ApiHelperForM;
import com.ttnet.org.chromium.base.compat.ApiHelperForO;
import com.ttnet.org.chromium.base.compat.ApiHelperForP;
import com.ttnet.org.chromium.build.BuildConfig;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes3.dex */
public class NetworkChangeNotifierAutoDetect extends BroadcastReceiver {
    public static final String TAG = "NetworkChangeNotifierAutoDetect";
    public AsyncContext _async_context;
    public ConnectivityManagerDelegate mConnectivityManagerDelegate;
    public ConnectivityManager.NetworkCallback mDefaultNetworkCallback;
    public final Handler mHandler;
    public boolean mIgnoreNextBroadcast;
    public final NetworkConnectivityIntentFilter mIntentFilter;
    public final Looper mLooper;
    public MyNetworkCallback mNetworkCallback;
    public NetworkRequest mNetworkRequest;
    public NetworkState mNetworkState;
    public final Observer mObserver;
    public boolean mRegisterNetworkCallbackFailed;
    public boolean mRegistered;
    public final RegistrationPolicy mRegistrationPolicy;
    public boolean mShouldSignalObserver;
    public WifiManagerDelegate mWifiManagerDelegate;

    public interface Observer {
        void onConnectionCostChanged(int i);

        void onConnectionSubtypeChanged(int i);

        void onConnectionTypeChanged(int i);

        void onNetworkConnect(long j, int i, boolean z);

        void onNetworkDisconnect(long j, boolean z);

        void onNetworkSoonToDisconnect(long j);

        void purgeActiveNetworkList(long[] jArr);
    }

    public static int convertToConnectionType(int i, int i2) {
        if (i != 0) {
            if (i == 1) {
                return 2;
            }
            if (i != 4 && i != 5) {
                if (i == 6) {
                    return 5;
                }
                if (i != 7) {
                    return i != 9 ? 0 : 1;
                }
                return 7;
            }
        }
        if (i2 == 20) {
            return 8;
        }
        switch (i2) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return 3;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return 4;
            case 13:
                return 5;
            default:
                return 0;
        }
    }

    public void com_ttnet_org_chromium_net_NetworkChangeNotifierAutoDetect_fork_by_transmit_onReceive(Context context, Intent intent) {
        com_ttnet_org_chromium_net_NetworkChangeNotifierAutoDetect_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_ttnet_org_chromium_net_NetworkChangeNotifierAutoDetect_fork_by_transmit_onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public static class ConnectivityManagerDelegate {
        public static final /* synthetic */ boolean $assertionsDisabled = false;
        public final ConnectivityManager mConnectivityManager;

        /* renamed from: com_ttnet_org_chromium_net_NetworkChangeNotifierAutoDetect$ConnectivityManagerDelegate_-227606533_android_net_NetworkInfo_getExtraInfo, reason: not valid java name */
        public static String m1089xe5c22977(NetworkInfo networkInfo) {
            if (HeliosOptimize.shouldSkip(102026, networkInfo)) {
                return networkInfo.getExtraInfo();
            }
            Object[] objArr = new Object[0];
            if (HeliosOptimize.shouldSkip(102026, networkInfo, objArr)) {
                return networkInfo.getExtraInfo();
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
            extraInfo.setHashTokenValue(-227606533);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(102026, "android/net/NetworkInfo", "getExtraInfo", networkInfo, objArr, "java.lang.String", extraInfo);
            if (resultPreInvoke.isIntercept()) {
                heliosApiHook.postInvoke(102026, "android/net/NetworkInfo", "getExtraInfo", networkInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                return (String) resultPreInvoke.getReturnValue();
            }
            String extraInfo2 = networkInfo.getExtraInfo();
            heliosApiHook.postInvoke(102026, "android/net/NetworkInfo", "getExtraInfo", networkInfo, objArr, extraInfo2, extraInfo, true);
            return extraInfo2;
        }

        public ConnectivityManagerDelegate() {
        }

        public Network[] getAllNetworksUnfiltered() {
            Network[] allNetworks;
            try {
                allNetworks = this.mConnectivityManager.getAllNetworks();
            } catch (Throwable unused) {
                allNetworks = null;
            }
            if (allNetworks == null) {
                return new Network[0];
            }
            return allNetworks;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public android.net.Network getDefaultNetwork() {
            /*
                r11 = this;
                r8 = 0
                android.net.ConnectivityManager r0 = r11.mConnectivityManager     // Catch: java.lang.Throwable -> L8
                android.net.Network r2 = com.ttnet.org.chromium.base.compat.ApiHelperForM.getActiveNetwork(r0)     // Catch: java.lang.Throwable -> L8
                goto L9
            L8:
                r2 = r8
            L9:
                if (r2 == 0) goto Lc
                return r2
            Lc:
                android.net.ConnectivityManager r0 = r11.mConnectivityManager     // Catch: java.lang.Throwable -> L67
                android.net.NetworkInfo r10 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(r0)     // Catch: java.lang.Throwable -> L67
                if (r10 != 0) goto L15
                return r8
            L15:
                android.net.Network[] r7 = com.ttnet.org.chromium.net.NetworkChangeNotifierAutoDetect.getAllNetworksFiltered(r11, r8)
                int r6 = r7.length
                r5 = 0
                r4 = 0
            L1c:
                if (r4 >= r6) goto L66
                r3 = r7[r4]
                android.net.NetworkInfo r9 = r11.getRawNetworkInfo(r3)
                if (r9 == 0) goto L63
                int r1 = r9.getType()
                int r0 = r10.getType()
                if (r1 == r0) goto L38
                int r1 = r9.getType()
                r0 = 17
                if (r1 != r0) goto L63
            L38:
                if (r2 == 0) goto L57
                int r1 = android.os.Build.VERSION.SDK_INT
                r0 = 29
                if (r1 < r0) goto L57
                android.net.NetworkInfo$DetailedState r1 = r9.getDetailedState()
                android.net.NetworkInfo$DetailedState r0 = android.net.NetworkInfo.DetailedState.CONNECTING
                if (r1 == r0) goto L63
                android.net.NetworkInfo r0 = r11.getRawNetworkInfo(r2)
                if (r0 == 0) goto L57
                android.net.NetworkInfo$DetailedState r1 = r0.getDetailedState()
                android.net.NetworkInfo$DetailedState r0 = android.net.NetworkInfo.DetailedState.CONNECTING
                if (r1 != r0) goto L57
                r2 = r8
            L57:
                if (r2 == 0) goto L62
                java.lang.String r2 = com.ttnet.org.chromium.net.NetworkChangeNotifierAutoDetect.TAG
                java.lang.String r1 = "defaultNetwork != null"
                java.lang.Object[] r0 = new java.lang.Object[r5]
                com.ttnet.org.chromium.base.Log.e(r2, r1, r0)
            L62:
                r2 = r3
            L63:
                int r4 = r4 + 1
                goto L1c
            L66:
                return r2
            L67:
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ttnet.org.chromium.net.NetworkChangeNotifierAutoDetect.ConnectivityManagerDelegate.getDefaultNetwork():android.net.Network");
        }

        public void unregisterNetworkCallback(ConnectivityManager.NetworkCallback networkCallback) {
            try {
                this.mConnectivityManager.unregisterNetworkCallback(networkCallback);
            } catch (Throwable unused) {
            }
        }

        public ConnectivityManagerDelegate(Context context) {
            this.mConnectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        }

        public NetworkCapabilities getNetworkCapabilities(Network network) {
            for (int i = 0; i < 2; i++) {
                try {
                    return this.mConnectivityManager.getNetworkCapabilities(network);
                } catch (Throwable unused) {
                }
            }
            return null;
        }

        public NetworkInfo getRawNetworkInfo(Network network) {
            try {
                try {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo(this.mConnectivityManager, network);
                } catch (Throwable unused) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo(this.mConnectivityManager, network);
                }
            } catch (Throwable unused2) {
                return null;
            }
        }

        private NetworkInfo processActiveNetworkInfo(NetworkInfo networkInfo) {
            if (networkInfo == null) {
                return null;
            }
            if (networkInfo.isConnected()) {
                return networkInfo;
            }
            if (networkInfo.getDetailedState() != NetworkInfo.DetailedState.BLOCKED || ApplicationStatus.getStateForApplication() != 1) {
                return null;
            }
            return networkInfo;
        }

        public int getConnectionType(Network network) {
            NetworkInfo networkInfo = getNetworkInfo(network);
            if (networkInfo != null && networkInfo.isConnected()) {
                return NetworkChangeNotifierAutoDetect.convertToConnectionType(networkInfo.getType(), networkInfo.getSubtype());
            }
            return 6;
        }

        public NetworkInfo getNetworkInfo(Network network) {
            NetworkInfo rawNetworkInfo = getRawNetworkInfo(network);
            if (rawNetworkInfo != null && rawNetworkInfo.getType() == 17) {
                try {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(this.mConnectivityManager);
                } catch (Throwable unused) {
                    return null;
                }
            }
            return rawNetworkInfo;
        }

        public boolean vpnAccessible(Network network) throws IOException {
            Socket socket = new Socket();
            try {
                try {
                    StrictModeContext strictModeContextAllowAllVmPolicies = StrictModeContext.allowAllVmPolicies();
                    try {
                        network.bindSocket(socket);
                        if (strictModeContextAllowAllVmPolicies != null) {
                            strictModeContextAllowAllVmPolicies.close();
                        }
                        try {
                            socket.close();
                            return true;
                        } catch (IOException unused) {
                            return true;
                        }
                    } catch (Throwable th) {
                        if (strictModeContextAllowAllVmPolicies != null) {
                            try {
                                strictModeContextAllowAllVmPolicies.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (IOException unused2) {
                    return false;
                }
            } catch (IOException unused3) {
                socket.close();
                return false;
            } catch (Throwable th3) {
                try {
                    socket.close();
                } catch (IOException unused4) {
                }
                throw th3;
            }
        }

        public NetworkState getNetworkState(WifiManagerDelegate wifiManagerDelegate) {
            Network defaultNetwork;
            boolean z;
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = null;
            try {
                defaultNetwork = getDefaultNetwork();
                try {
                    NetworkInfo networkInfo = getNetworkInfo(defaultNetwork);
                    if (networkInfo != null && networkInfo.getType() == 17) {
                        networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(this.mConnectivityManager);
                    } else {
                        networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = networkInfo;
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                defaultNetwork = null;
            }
            NetworkInfo networkInfoProcessActiveNetworkInfo = processActiveNetworkInfo(networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo);
            if (networkInfoProcessActiveNetworkInfo == null) {
                return new NetworkState(false, -1, -1, false, null, null, false, "");
            }
            if (defaultNetwork != null) {
                NetworkCapabilities networkCapabilities = getNetworkCapabilities(defaultNetwork);
                if (networkCapabilities != null && !networkCapabilities.hasCapability(11)) {
                    z = true;
                } else {
                    z = false;
                }
                DnsStatus dnsStatus = AndroidNetworkLibrary.getDnsStatus(defaultNetwork);
                if (dnsStatus == null) {
                    return new NetworkState(true, networkInfoProcessActiveNetworkInfo.getType(), networkInfoProcessActiveNetworkInfo.getSubtype(), z, String.valueOf(NetworkChangeNotifierAutoDetect.networkToNetId(defaultNetwork)), null, false, "");
                }
                ArrayList arrayList = new ArrayList();
                try {
                    for (byte[] bArr : dnsStatus.getDnsServers()) {
                        arrayList.add(InetAddress.getByAddress(bArr));
                    }
                } catch (UnknownHostException unused3) {
                }
                return new NetworkState(true, networkInfoProcessActiveNetworkInfo.getType(), networkInfoProcessActiveNetworkInfo.getSubtype(), z, String.valueOf(NetworkChangeNotifierAutoDetect.networkToNetId(defaultNetwork)), arrayList, dnsStatus.getPrivateDnsActive(), dnsStatus.getPrivateDnsServerName());
            }
            networkInfoProcessActiveNetworkInfo.getType();
            return new NetworkState(true, networkInfoProcessActiveNetworkInfo.getType(), networkInfoProcessActiveNetworkInfo.getSubtype(), false, null, null, false, "");
        }

        public void registerDefaultNetworkCallback(ConnectivityManager.NetworkCallback networkCallback, Handler handler) {
            try {
                ApiHelperForO.registerDefaultNetworkCallback(this.mConnectivityManager, networkCallback, handler);
            } catch (Throwable unused) {
            }
        }

        public void registerNetworkCallback(NetworkRequest networkRequest, ConnectivityManager.NetworkCallback networkCallback, Handler handler) {
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    ApiHelperForO.registerNetworkCallback(this.mConnectivityManager, networkRequest, networkCallback, handler);
                } else {
                    this.mConnectivityManager.registerNetworkCallback(networkRequest, networkCallback);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static class NetworkState {
        public final boolean mConnected;
        public final List<InetAddress> mDnsServers;
        public final boolean mIsMetered;
        public final boolean mIsPrivateDnsActive;
        public final String mNetworkIdentifier;
        public final String mPrivateDnsServerName;
        public final int mSubtype;
        public final int mType;

        public List<InetAddress> getDnsServers() {
            return this.mDnsServers;
        }

        public String getNetworkIdentifier() {
            return this.mNetworkIdentifier;
        }

        public int getNetworkSubType() {
            return this.mSubtype;
        }

        public int getNetworkType() {
            return this.mType;
        }

        public String getPrivateDnsServerName() {
            return this.mPrivateDnsServerName;
        }

        public boolean isConnected() {
            return this.mConnected;
        }

        public boolean isMetered() {
            return this.mIsMetered;
        }

        public boolean isPrivateDnsActive() {
            return this.mIsPrivateDnsActive;
        }

        public int getConnectionCost() {
            if (isMetered()) {
                return 2;
            }
            return 1;
        }

        public int getConnectionType() {
            if (!isConnected()) {
                return 6;
            }
            return NetworkChangeNotifierAutoDetect.convertToConnectionType(getNetworkType(), getNetworkSubType());
        }

        public int getConnectionSubtype() {
            if (!isConnected()) {
                return 1;
            }
            int networkType = getNetworkType();
            if (networkType == 0 || networkType == 4 || networkType == 5) {
                switch (getNetworkSubType()) {
                }
                return 0;
            }
            return 0;
        }

        public NetworkState(boolean z, int i, int i2, boolean z2, String str, List<InetAddress> list, boolean z3, String str2) {
            this.mConnected = z;
            this.mType = i;
            this.mSubtype = i2;
            this.mIsMetered = z2;
            this.mNetworkIdentifier = str == null ? "" : str;
            this.mDnsServers = list == null ? new ArrayList<>() : list;
            this.mIsPrivateDnsActive = z3;
            this.mPrivateDnsServerName = str2 == null ? "" : str2;
        }
    }

    public RegistrationPolicy getRegistrationPolicy() {
        return this.mRegistrationPolicy;
    }

    public boolean isReceiverRegisteredForTesting() {
        return this.mRegistered;
    }

    public boolean registerNetworkCallbackFailed() {
        return this.mRegisterNetworkCallbackFailed;
    }

    public static abstract class RegistrationPolicy {
        public static final /* synthetic */ boolean $assertionsDisabled = false;
        public NetworkChangeNotifierAutoDetect mNotifier;

        public abstract void destroy();

        public final void register() {
            this.mNotifier.register();
        }

        public final void unregister() {
            this.mNotifier.unregister();
        }

        public void init(NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect) {
            this.mNotifier = networkChangeNotifierAutoDetect;
        }
    }

    public void connectionTypeChanged() {
        connectionTypeChangedTo(getCurrentNetworkState());
    }

    public class MyNetworkCallback extends ConnectivityManager.NetworkCallback {
        public static final /* synthetic */ boolean $assertionsDisabled = false;
        public AsyncContext _async_context;
        public Network mVpnInPlace;

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_ttnet_org_chromium_net_NetworkChangeNotifierAutoDetect$MyNetworkCallback_fork_by_transmit_onAvailable(network);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public long getVpnNetId() {
            Network network = this.mVpnInPlace;
            if (network == null) {
                return -1L;
            }
            return NetworkChangeNotifierAutoDetect.networkToNetId(network);
        }

        public void initializeVpnInPlace() {
            NetworkCapabilities networkCapabilities;
            Network[] allNetworksFiltered = NetworkChangeNotifierAutoDetect.getAllNetworksFiltered(NetworkChangeNotifierAutoDetect.this.mConnectivityManagerDelegate, null);
            this.mVpnInPlace = null;
            if (allNetworksFiltered.length == 1 && (networkCapabilities = NetworkChangeNotifierAutoDetect.this.mConnectivityManagerDelegate.getNetworkCapabilities(allNetworksFiltered[0])) != null && networkCapabilities.hasTransport(4)) {
                this.mVpnInPlace = allNetworksFiltered[0];
            }
        }

        public MyNetworkCallback() {
        }

        private boolean ignoreNetworkDueToVpn(Network network) {
            Network network2 = this.mVpnInPlace;
            if (network2 != null && !network2.equals(network)) {
                return true;
            }
            return false;
        }

        public void com_ttnet_org_chromium_net_NetworkChangeNotifierAutoDetect$MyNetworkCallback_fork_by_transmit_onAvailable(Network network) {
            Network network2;
            TraceEvent traceEventScoped = TraceEvent.scoped("NetworkChangeNotifierCallback::onAvailable");
            try {
                NetworkCapabilities networkCapabilities = NetworkChangeNotifierAutoDetect.this.mConnectivityManagerDelegate.getNetworkCapabilities(network);
                if (ignoreConnectedNetwork(network, networkCapabilities)) {
                    if (traceEventScoped != null) {
                        traceEventScoped.close();
                        return;
                    }
                    return;
                }
                final boolean z = false;
                if (networkCapabilities != null && networkCapabilities.hasTransport(4) && ((network2 = this.mVpnInPlace) == null || !network.equals(network2))) {
                    z = true;
                }
                if (z) {
                    this.mVpnInPlace = network;
                }
                final long jNetworkToNetId = NetworkChangeNotifierAutoDetect.networkToNetId(network);
                final int connectionType = NetworkChangeNotifierAutoDetect.this.mConnectivityManagerDelegate.getConnectionType(network);
                NetworkChangeNotifierAutoDetect.this.runOnThread(new Runnable() { // from class: com.ttnet.org.chromium.net.NetworkChangeNotifierAutoDetect.MyNetworkCallback.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        NetworkChangeNotifierAutoDetect.this.mObserver.onNetworkConnect(jNetworkToNetId, connectionType, z);
                        if (z) {
                            NetworkChangeNotifierAutoDetect.this.mObserver.onConnectionTypeChanged(connectionType);
                            NetworkChangeNotifierAutoDetect.this.mObserver.purgeActiveNetworkList(new long[]{jNetworkToNetId});
                        }
                    }
                });
                if (traceEventScoped != null) {
                    traceEventScoped.close();
                }
            } catch (Throwable th) {
                if (traceEventScoped != null) {
                    try {
                        traceEventScoped.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
                throw th;
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(final Network network) {
            final boolean z;
            TraceEvent traceEventScoped = TraceEvent.scoped("NetworkChangeNotifierCallback::onLost");
            try {
                if (ignoreNetworkDueToVpn(network)) {
                    if (traceEventScoped != null) {
                        traceEventScoped.close();
                        return;
                    }
                    return;
                }
                Network network2 = this.mVpnInPlace;
                if (network2 != null && network2.equals(network)) {
                    z = true;
                } else {
                    z = false;
                }
                NetworkChangeNotifierAutoDetect.this.runOnThread(new Runnable() { // from class: com.ttnet.org.chromium.net.NetworkChangeNotifierAutoDetect.MyNetworkCallback.4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        NetworkChangeNotifierAutoDetect.this.mObserver.onNetworkDisconnect(NetworkChangeNotifierAutoDetect.networkToNetId(network), z);
                    }
                });
                if (this.mVpnInPlace != null) {
                    this.mVpnInPlace = null;
                    for (Network network3 : NetworkChangeNotifierAutoDetect.getAllNetworksFiltered(NetworkChangeNotifierAutoDetect.this.mConnectivityManagerDelegate, network)) {
                        onAvailable(network3);
                    }
                    final int connectionType = NetworkChangeNotifierAutoDetect.this.getCurrentNetworkState().getConnectionType();
                    NetworkChangeNotifierAutoDetect.this.runOnThread(new Runnable() { // from class: com.ttnet.org.chromium.net.NetworkChangeNotifierAutoDetect.MyNetworkCallback.5
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            NetworkChangeNotifierAutoDetect.this.mObserver.onConnectionTypeChanged(connectionType);
                        }
                    });
                }
                if (traceEventScoped != null) {
                    traceEventScoped.close();
                }
            } catch (Throwable th) {
                if (traceEventScoped != null) {
                    try {
                        traceEventScoped.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
                throw th;
            }
        }

        private boolean ignoreConnectedNetwork(Network network, NetworkCapabilities networkCapabilities) {
            if (!ignoreNetworkDueToVpn(network) && !ignoreConnectedInaccessibleVpn(network, networkCapabilities)) {
                return false;
            }
            return true;
        }

        private boolean ignoreConnectedInaccessibleVpn(Network network, NetworkCapabilities networkCapabilities) {
            if (networkCapabilities != null || (networkCapabilities = NetworkChangeNotifierAutoDetect.this.mConnectivityManagerDelegate.getNetworkCapabilities(network)) != null) {
                if (networkCapabilities.hasTransport(4) && !NetworkChangeNotifierAutoDetect.this.mConnectivityManagerDelegate.vpnAccessible(network)) {
                    return true;
                }
                return false;
            }
            return true;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLosing(Network network, int i) {
            TraceEvent traceEventScoped = TraceEvent.scoped("NetworkChangeNotifierCallback::onLosing");
            try {
                if (ignoreConnectedNetwork(network, null)) {
                    if (traceEventScoped != null) {
                        traceEventScoped.close();
                    }
                } else {
                    final long jNetworkToNetId = NetworkChangeNotifierAutoDetect.networkToNetId(network);
                    NetworkChangeNotifierAutoDetect.this.runOnThread(new Runnable() { // from class: com.ttnet.org.chromium.net.NetworkChangeNotifierAutoDetect.MyNetworkCallback.3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            NetworkChangeNotifierAutoDetect.this.mObserver.onNetworkSoonToDisconnect(jNetworkToNetId);
                        }
                    });
                    if (traceEventScoped != null) {
                        traceEventScoped.close();
                    }
                }
            } catch (Throwable th) {
                if (traceEventScoped != null) {
                    try {
                        traceEventScoped.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
                throw th;
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            final boolean z;
            TraceEvent traceEventScoped = TraceEvent.scoped("NetworkChangeNotifierCallback::onCapabilitiesChanged");
            try {
                if (ignoreConnectedNetwork(network, networkCapabilities)) {
                    if (traceEventScoped != null) {
                        traceEventScoped.close();
                        return;
                    }
                    return;
                }
                final long jNetworkToNetId = NetworkChangeNotifierAutoDetect.networkToNetId(network);
                final int connectionType = NetworkChangeNotifierAutoDetect.this.mConnectivityManagerDelegate.getConnectionType(network);
                Network network2 = this.mVpnInPlace;
                if (network2 != null && network2.equals(network)) {
                    z = true;
                } else {
                    z = false;
                }
                NetworkChangeNotifierAutoDetect.this.runOnThread(new Runnable() { // from class: com.ttnet.org.chromium.net.NetworkChangeNotifierAutoDetect.MyNetworkCallback.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        NetworkChangeNotifierAutoDetect.this.mObserver.onNetworkConnect(jNetworkToNetId, connectionType, z);
                    }
                });
                if (traceEventScoped != null) {
                    traceEventScoped.close();
                }
            } catch (Throwable th) {
                if (traceEventScoped != null) {
                    try {
                        traceEventScoped.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
                throw th;
            }
        }
    }

    public static class NetworkConnectivityIntentFilter extends IntentFilter {
        public NetworkConnectivityIntentFilter() {
            addAction("android.net.conn.CONNECTIVITY_CHANGE");
        }
    }

    public static class WifiManagerDelegate {
        public static final /* synthetic */ boolean $assertionsDisabled = false;
        public final Context mContext;
        public boolean mHasWifiPermission;
        public boolean mHasWifiPermissionComputed;
        public final Object mLock;
        public WifiManager mWifiManager;

        public String getWifiSsid() {
            return "";
        }

        private WifiInfo getWifiInfoLocked() {
            try {
                try {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo(this.mWifiManager);
                } catch (NullPointerException unused) {
                    return null;
                }
            } catch (NullPointerException unused2) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo(this.mWifiManager);
            }
        }

        public WifiManagerDelegate() {
            this.mLock = new Object();
            this.mContext = null;
        }

        private boolean hasPermissionLocked() {
            boolean z;
            WifiManager wifiManager;
            if (this.mHasWifiPermissionComputed) {
                return this.mHasWifiPermission;
            }
            if (this.mContext.getPackageManager().checkPermission("android.permission.ACCESS_WIFI_STATE", this.mContext.getPackageName()) == 0) {
                z = true;
            } else {
                z = false;
            }
            this.mHasWifiPermission = z;
            if (z) {
                wifiManager = (WifiManager) this.mContext.getSystemService("wifi");
            } else {
                wifiManager = null;
            }
            this.mWifiManager = wifiManager;
            this.mHasWifiPermissionComputed = true;
            return this.mHasWifiPermission;
        }

        public WifiManagerDelegate(Context context) {
            this.mLock = new Object();
            this.mContext = context;
        }
    }

    private boolean onThread() {
        if (this.mLooper == Looper.myLooper()) {
            return true;
        }
        return false;
    }

    public void destroy() {
        assertOnThread();
        this.mRegistrationPolicy.destroy();
        unregister();
    }

    public NetworkState getCurrentNetworkState() {
        return this.mConnectivityManagerDelegate.getNetworkState(this.mWifiManagerDelegate);
    }

    public long getDefaultNetId() {
        Network defaultNetwork = this.mConnectivityManagerDelegate.getDefaultNetwork();
        if (defaultNetwork == null) {
            return -1L;
        }
        return networkToNetId(defaultNetwork);
    }

    public long getVpnNetId() {
        MyNetworkCallback myNetworkCallback = this.mNetworkCallback;
        if (myNetworkCallback == null) {
            return -1L;
        }
        return myNetworkCallback.getVpnNetId();
    }

    private void assertOnThread() {
        if (BuildConfig.ENABLE_ASSERTS && !onThread()) {
            throw new IllegalStateException("Must be called on NetworkChangeNotifierAutoDetect thread.");
        }
    }

    public long[] getNetworksAndTypes() {
        Network[] allNetworksFiltered = getAllNetworksFiltered(this.mConnectivityManagerDelegate, null);
        long[] jArr = new long[allNetworksFiltered.length * 2];
        int i = 0;
        for (Network network : allNetworksFiltered) {
            int i2 = i + 1;
            jArr[i] = networkToNetId(network);
            i = i2 + 1;
            jArr[i2] = this.mConnectivityManagerDelegate.getConnectionType(r3);
        }
        return jArr;
    }

    public void unregister() {
        assertOnThread();
        if (!this.mRegistered) {
            return;
        }
        this.mRegistered = false;
        MyNetworkCallback myNetworkCallback = this.mNetworkCallback;
        if (myNetworkCallback != null) {
            this.mConnectivityManagerDelegate.unregisterNetworkCallback(myNetworkCallback);
        }
        ConnectivityManager.NetworkCallback networkCallback = this.mDefaultNetworkCallback;
        if (networkCallback != null) {
            this.mConnectivityManagerDelegate.unregisterNetworkCallback(networkCallback);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(ContextUtils.getApplicationContext(), this);
        }
    }

    public void register() {
        boolean z;
        assertOnThread();
        if (this.mRegistered) {
            connectionTypeChanged();
            return;
        }
        if (this.mShouldSignalObserver) {
            connectionTypeChanged();
        }
        ConnectivityManager.NetworkCallback networkCallback = this.mDefaultNetworkCallback;
        if (networkCallback != null) {
            try {
                this.mConnectivityManagerDelegate.registerDefaultNetworkCallback(networkCallback, this.mHandler);
            } catch (RuntimeException unused) {
                this.mDefaultNetworkCallback = null;
            }
        }
        if (this.mDefaultNetworkCallback == null) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(ContextUtils.getApplicationContext(), this, this.mIntentFilter) != null) {
                    z = true;
                } else {
                    z = false;
                }
                this.mIgnoreNextBroadcast = z;
            } catch (RuntimeException unused2) {
                this.mIgnoreNextBroadcast = false;
            }
        }
        this.mRegistered = true;
        MyNetworkCallback myNetworkCallback = this.mNetworkCallback;
        if (myNetworkCallback != null) {
            myNetworkCallback.initializeVpnInPlace();
            try {
                this.mConnectivityManagerDelegate.registerNetworkCallback(this.mNetworkRequest, this.mNetworkCallback, this.mHandler);
            } catch (RuntimeException unused3) {
                this.mRegisterNetworkCallbackFailed = true;
                this.mNetworkCallback = null;
            }
            if (!this.mRegisterNetworkCallbackFailed && this.mShouldSignalObserver) {
                Network[] allNetworksFiltered = getAllNetworksFiltered(this.mConnectivityManagerDelegate, null);
                long[] jArr = new long[allNetworksFiltered.length];
                for (int i = 0; i < allNetworksFiltered.length; i++) {
                    jArr[i] = networkToNetId(allNetworksFiltered[i]);
                }
                this.mObserver.purgeActiveNetworkList(jArr);
            }
        }
    }

    public void setConnectivityManagerDelegateForTests(ConnectivityManagerDelegate connectivityManagerDelegate) {
        this.mConnectivityManagerDelegate = connectivityManagerDelegate;
    }

    public void setWifiManagerDelegateForTests(WifiManagerDelegate wifiManagerDelegate) {
        this.mWifiManagerDelegate = wifiManagerDelegate;
    }

    public class AndroidRDefaultNetworkCallback extends ConnectivityManager.NetworkCallback {
        public AsyncContext _async_context;
        public LinkProperties mLinkProperties;
        public NetworkCapabilities mNetworkCapabilities;

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_ttnet_org_chromium_net_NetworkChangeNotifierAutoDetect$AndroidRDefaultNetworkCallback_fork_by_transmit_onAvailable(network);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public AndroidRDefaultNetworkCallback() {
        }

        public void com_ttnet_org_chromium_net_NetworkChangeNotifierAutoDetect$AndroidRDefaultNetworkCallback_fork_by_transmit_onAvailable(Network network) {
            this.mLinkProperties = null;
            this.mNetworkCapabilities = null;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            this.mLinkProperties = null;
            this.mNetworkCapabilities = null;
            NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect = NetworkChangeNotifierAutoDetect.this;
            if (networkChangeNotifierAutoDetect.mRegistered) {
                networkChangeNotifierAutoDetect.connectionTypeChangedTo(new NetworkState(false, -1, -1, false, null, null, false, ""));
            }
        }

        private NetworkState getNetworkState(Network network) {
            int type;
            int subtype = -1;
            if (!this.mNetworkCapabilities.hasTransport(1) && !this.mNetworkCapabilities.hasTransport(5)) {
                if (this.mNetworkCapabilities.hasTransport(0)) {
                    NetworkInfo rawNetworkInfo = NetworkChangeNotifierAutoDetect.this.mConnectivityManagerDelegate.getRawNetworkInfo(network);
                    if (rawNetworkInfo != null) {
                        subtype = rawNetworkInfo.getSubtype();
                    }
                    type = 0;
                } else if (this.mNetworkCapabilities.hasTransport(3)) {
                    type = 9;
                } else if (this.mNetworkCapabilities.hasTransport(2)) {
                    type = 7;
                } else if (this.mNetworkCapabilities.hasTransport(4)) {
                    NetworkInfo networkInfo = NetworkChangeNotifierAutoDetect.this.mConnectivityManagerDelegate.getNetworkInfo(network);
                    if (networkInfo != null) {
                        type = networkInfo.getType();
                    } else {
                        type = 17;
                    }
                } else {
                    type = -1;
                    subtype = -1;
                }
                return new NetworkState(true, type, subtype, !this.mNetworkCapabilities.hasCapability(11), String.valueOf(NetworkChangeNotifierAutoDetect.networkToNetId(network)), null, ApiHelperForP.isPrivateDnsActive(this.mLinkProperties), ApiHelperForP.getPrivateDnsServerName(this.mLinkProperties));
            }
            type = 1;
            subtype = -1;
            return new NetworkState(true, type, subtype, !this.mNetworkCapabilities.hasCapability(11), String.valueOf(NetworkChangeNotifierAutoDetect.networkToNetId(network)), null, ApiHelperForP.isPrivateDnsActive(this.mLinkProperties), ApiHelperForP.getPrivateDnsServerName(this.mLinkProperties));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            this.mNetworkCapabilities = networkCapabilities;
            NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect = NetworkChangeNotifierAutoDetect.this;
            if (networkChangeNotifierAutoDetect.mRegistered && this.mLinkProperties != null && networkCapabilities != null) {
                networkChangeNotifierAutoDetect.connectionTypeChangedTo(getNetworkState(network));
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            this.mLinkProperties = linkProperties;
            NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect = NetworkChangeNotifierAutoDetect.this;
            if (networkChangeNotifierAutoDetect.mRegistered && linkProperties != null && this.mNetworkCapabilities != null) {
                networkChangeNotifierAutoDetect.connectionTypeChangedTo(getNetworkState(network));
            }
        }
    }

    public class DefaultNetworkCallback extends ConnectivityManager.NetworkCallback {
        public AsyncContext _async_context;

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_ttnet_org_chromium_net_NetworkChangeNotifierAutoDetect$DefaultNetworkCallback_fork_by_transmit_onAvailable(network);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public DefaultNetworkCallback() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            onAvailable(null);
        }

        public void com_ttnet_org_chromium_net_NetworkChangeNotifierAutoDetect$DefaultNetworkCallback_fork_by_transmit_onAvailable(Network network) {
            NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect = NetworkChangeNotifierAutoDetect.this;
            if (networkChangeNotifierAutoDetect.mRegistered) {
                networkChangeNotifierAutoDetect.connectionTypeChanged();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            onAvailable(null);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            onAvailable(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runOnThread$0(Runnable runnable) {
        if (this.mRegistered) {
            runnable.run();
        }
    }

    public static long networkToNetId(Network network) {
        return ApiHelperForM.getNetworkHandle(network);
    }

    public void runOnThread(final Runnable runnable) {
        if (onThread()) {
            runnable.run();
        } else {
            this.mHandler.post(new Runnable() { // from class: X.0HSb
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$runOnThread$0(runnable);
                }
            });
        }
    }

    public void connectionTypeChangedTo(NetworkState networkState) {
        if (networkState.getConnectionType() != this.mNetworkState.getConnectionType() || !networkState.getNetworkIdentifier().equals(this.mNetworkState.getNetworkIdentifier()) || !networkState.getDnsServers().equals(this.mNetworkState.getDnsServers()) || networkState.isPrivateDnsActive() != this.mNetworkState.isPrivateDnsActive() || !networkState.getPrivateDnsServerName().equals(this.mNetworkState.getPrivateDnsServerName())) {
            this.mObserver.onConnectionTypeChanged(networkState.getConnectionType());
        }
        if (networkState.getConnectionType() != this.mNetworkState.getConnectionType() || networkState.getConnectionSubtype() != this.mNetworkState.getConnectionSubtype()) {
            this.mObserver.onConnectionSubtypeChanged(networkState.getConnectionSubtype());
        }
        if (networkState.getConnectionCost() != this.mNetworkState.getConnectionCost()) {
            this.mObserver.onConnectionCostChanged(networkState.getConnectionCost());
        }
        this.mNetworkState = networkState;
    }

    public void com_ttnet_org_chromium_net_NetworkChangeNotifierAutoDetect__onReceive$___twin___(Context context, Intent intent) {
        runOnThread(new Runnable() { // from class: com.ttnet.org.chromium.net.NetworkChangeNotifierAutoDetect.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect = NetworkChangeNotifierAutoDetect.this;
                if (networkChangeNotifierAutoDetect.mIgnoreNextBroadcast) {
                    networkChangeNotifierAutoDetect.mIgnoreNextBroadcast = false;
                } else {
                    networkChangeNotifierAutoDetect.connectionTypeChanged();
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NetworkChangeNotifierAutoDetect(Observer observer, RegistrationPolicy registrationPolicy) {
        Looper looperMyLooper = Looper.myLooper();
        this.mLooper = looperMyLooper;
        TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
        QmiHandler.setName2(transmitHandler, "NetworkChangeNotifierAutoDetect_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mObserver = observer;
        this.mConnectivityManagerDelegate = new ConnectivityManagerDelegate(ContextUtils.getApplicationContext());
        int i = Build.VERSION.SDK_INT;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        this.mNetworkCallback = new MyNetworkCallback();
        this.mNetworkRequest = new NetworkRequest.Builder().addCapability(12).removeCapability(15).build();
        if (i >= 30) {
            this.mDefaultNetworkCallback = new AndroidRDefaultNetworkCallback();
        } else {
            this.mDefaultNetworkCallback = i >= 28 ? new DefaultNetworkCallback() : null;
        }
        this.mNetworkState = getCurrentNetworkState();
        this.mIntentFilter = new NetworkConnectivityIntentFilter();
        this.mIgnoreNextBroadcast = false;
        this.mShouldSignalObserver = false;
        this.mRegistrationPolicy = registrationPolicy;
        registrationPolicy.init(this);
        this.mShouldSignalObserver = true;
    }

    public static Network[] getAllNetworksFiltered(ConnectivityManagerDelegate connectivityManagerDelegate, Network network) {
        NetworkCapabilities networkCapabilities;
        Network[] allNetworksUnfiltered = connectivityManagerDelegate.getAllNetworksUnfiltered();
        int i = 0;
        for (Network network2 : allNetworksUnfiltered) {
            if (network2 != null && !network2.equals(network) && (networkCapabilities = connectivityManagerDelegate.getNetworkCapabilities(network2)) != null && networkCapabilities.hasCapability(12)) {
                if (networkCapabilities.hasTransport(4)) {
                    if (connectivityManagerDelegate.vpnAccessible(network2)) {
                        return new Network[]{network2};
                    }
                } else {
                    allNetworksUnfiltered[i] = network2;
                    i++;
                }
            }
        }
        return (Network[]) Arrays.copyOf(allNetworksUnfiltered, i);
    }

    public static void com_ttnet_org_chromium_net_NetworkChangeNotifierAutoDetect_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect, Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        com_ttnet_org_chromium_net_NetworkChangeNotifierAutoDetect_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(networkChangeNotifierAutoDetect, context, intent);
    }

    public static void com_ttnet_org_chromium_net_NetworkChangeNotifierAutoDetect_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect, Context context, Intent intent) {
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        networkChangeNotifierAutoDetect.com_ttnet_org_chromium_net_NetworkChangeNotifierAutoDetect__onReceive$___twin___(context, intent);
    }
}
