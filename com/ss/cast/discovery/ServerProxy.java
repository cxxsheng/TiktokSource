package com.ss.cast.discovery;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.cast.common.NetworkUtil;
import com.byted.cast.common.api.ICastSink;
import com.byted.cast.common.api.IServerListener;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.network.NetworkMonitor;
import com.byted.cast.common.sink.IServer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.cast.discovery.nsd.NsdServer;
import com.ss.cast.discovery.upnp.SsdpServer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes43.dex */
public class ServerProxy implements IServer {
    public IServer mBleServer;
    public boolean mEnableServerProxy;
    public volatile boolean mIsInited;
    public NetworkMonitor mNetworkMonitor;
    public final IServer mNsdServer;
    public final IServer mSsdpServer;
    public String mServiceName = "ByteCast";
    public List<String> mProtocols = new CopyOnWriteArrayList();

    @Override // com.byted.cast.common.sink.IServer
    public void deInit() {
        NetworkMonitor networkMonitor = this.mNetworkMonitor;
        if (networkMonitor != null) {
            networkMonitor.stop();
        }
        this.mIsInited = false;
    }

    @Override // com.byted.cast.common.sink.IServer
    public void reStartServer() {
        if (!this.mEnableServerProxy) {
            return;
        }
        IServer iServer = this.mNsdServer;
        if (iServer != null) {
            iServer.reStartServer();
        }
        IServer iServer2 = this.mBleServer;
        if (iServer2 != null) {
            iServer2.reStartServer();
        }
        this.mSsdpServer.reStartServer();
    }

    @Override // com.byted.cast.common.sink.IServer
    public void stopServer() {
        if (!this.mEnableServerProxy) {
            return;
        }
        IServer iServer = this.mNsdServer;
        if (iServer != null) {
            iServer.stopServer();
        }
        IServer iServer2 = this.mBleServer;
        if (iServer2 != null) {
            iServer2.stopServer();
        }
        this.mSsdpServer.stopServer();
    }

    @Override // com.byted.cast.common.sink.IServer
    public void setPrivateChannel(String str) {
        IServer iServer = this.mNsdServer;
        if (iServer != null) {
            iServer.setPrivateChannel(str);
        }
        IServer iServer2 = this.mBleServer;
        if (iServer2 != null) {
            iServer2.setPrivateChannel(str);
        }
        this.mSsdpServer.setPrivateChannel(str);
    }

    @Override // com.byted.cast.common.sink.IServer
    public void setServerListener(IServerListener iServerListener) {
        IServer iServer = this.mNsdServer;
        if (iServer != null) {
            iServer.setServerListener(iServerListener);
        }
        IServer iServer2 = this.mBleServer;
        if (iServer2 != null) {
            iServer2.setServerListener(iServerListener);
        }
        this.mSsdpServer.setServerListener(iServerListener);
    }

    @Override // com.byted.cast.common.sink.IServer
    public void addProtocols(List<String> list) {
        if (list != null && list.size() > 0) {
            this.mProtocols.clear();
            this.mProtocols.addAll(list);
        }
        IServer iServer = this.mNsdServer;
        if (iServer != null) {
            iServer.addProtocols(list);
        }
        IServer iServer2 = this.mBleServer;
        if (iServer2 != null) {
            iServer2.addProtocols(list);
        }
        this.mSsdpServer.addProtocols(list);
    }

    @Override // com.byted.cast.common.sink.IServer
    public void setOption(int i, Object... objArr) {
        IServer iServer = this.mNsdServer;
        if (iServer != null) {
            iServer.setOption(i, objArr);
        }
        IServer iServer2 = this.mBleServer;
        if (iServer2 != null) {
            iServer2.setOption(i, objArr);
        }
        this.mSsdpServer.setOption(i, objArr);
    }

    @Override // com.byted.cast.common.sink.IServer
    public void startServer(String str, List<String> list) {
        if (!this.mEnableServerProxy) {
            return;
        }
        this.mServiceName = str;
        if (list != null && list.size() > 0) {
            ArrayList arrayList = new ArrayList(list);
            this.mProtocols.clear();
            this.mProtocols.addAll(arrayList);
        }
        IServer iServer = this.mNsdServer;
        if (iServer != null) {
            iServer.startServer(str, list);
        }
        IServer iServer2 = this.mBleServer;
        if (iServer2 != null) {
            iServer2.startServer(str, list);
        }
        this.mSsdpServer.startServer(str, list);
    }

    public ServerProxy(ICastSink iCastSink, ICastSink iCastSink2) {
        this.mNsdServer = new NsdServer(iCastSink, iCastSink2);
        this.mSsdpServer = new SsdpServer(iCastSink, iCastSink2);
        try {
            this.mBleServer = (IServer) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.cast.ble.BleServer").getDeclaredConstructor(ICastSink.class, ICastSink.class).newInstance(iCastSink, iCastSink2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.cas.dis.ser13", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.byted.cast.common.sink.IServer
    public void init(Context context, Config config) {
        boolean z;
        if (config == null) {
            return;
        }
        String localProtocols = config.getLocalProtocols();
        if (!TextUtils.isEmpty(localProtocols) && (localProtocols.contains("BDLink") || localProtocols.contains("ByteLink"))) {
            z = true;
        } else {
            z = false;
        }
        this.mEnableServerProxy = z;
        if (!TextUtils.isEmpty(config.getServiceName())) {
            this.mServiceName = config.getServiceName();
        }
        if (!this.mEnableServerProxy) {
            return;
        }
        IServer iServer = this.mNsdServer;
        if (iServer != null) {
            iServer.init(context, config);
        }
        IServer iServer2 = this.mBleServer;
        if (iServer2 != null) {
            iServer2.init(context, config);
        }
        this.mSsdpServer.init(context, config);
        if (this.mNetworkMonitor == null) {
            this.mNetworkMonitor = new NetworkMonitor(null, 1, CameraPositionSearchWaitTime.DEFAULT, new NetworkMonitor.INetworkChangeListener() { // from class: com.ss.cast.discovery.ServerProxy.1
                @Override // com.byted.cast.common.network.NetworkMonitor.INetworkChangeListener
                public void onLost(NetworkUtil.NetworkType networkType) {
                }

                @Override // com.byted.cast.common.network.NetworkMonitor.INetworkChangeListener
                public void onAvailable(NetworkUtil.NetworkType networkType, NetworkUtil.NetworkType networkType2) {
                    if (ServerProxy.this.mIsInited) {
                        ServerProxy serverProxy = ServerProxy.this;
                        if (serverProxy.mEnableServerProxy) {
                            serverProxy.stopServer();
                            ServerProxy serverProxy2 = ServerProxy.this;
                            serverProxy2.startServer(serverProxy2.mServiceName, serverProxy2.mProtocols);
                        }
                    }
                }
            });
        }
        stopServer();
        startServer(this.mServiceName, this.mProtocols);
        NetworkMonitor networkMonitor = this.mNetworkMonitor;
        if (networkMonitor != null) {
            networkMonitor.start();
        }
        this.mIsInited = true;
    }
}
