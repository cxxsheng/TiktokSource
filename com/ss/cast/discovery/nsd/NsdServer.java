package com.ss.cast.discovery.nsd;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.Logger;
import com.byted.cast.common.StringUtil;
import com.byted.cast.common.api.ICastSink;
import com.byted.cast.common.api.ILibraryLoader;
import com.byted.cast.common.api.IServerListener;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.sink.IServer;
import com.byted.cast.common.sink.ServiceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.cast.discovery.mdns.INsdHelper;
import com.ss.cast.discovery.mdns.NsdFactory;
import com.ss.cast.discovery.mdns.NsdListener;
import com.ss.cast.discovery.mdns.NsdService;
import com.ss.cast.discovery.mdns.NsdUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes43.dex */
public class NsdServer implements IServer {
    public ICastSink bdlinkSink;
    public ICastSink bytelinkSink;
    public Context mContext;
    public String mCustomInfo;
    public boolean mDebug;
    public Handler mHandler;
    public ILibraryLoader mLibraryLoader;
    public INsdHelper mNsdHelper;
    public String mRegisterId;
    public IServerListener mServerListener;
    public String mServiceName;
    public String privateChannel = "";
    public String mServiceType = "_BDLink._tcp.";
    public List<String> protocols = new ArrayList();
    public int portInvite = 3230;
    public NsdListener mNsdListener = new NsdListener() { // from class: com.ss.cast.discovery.nsd.NsdServer.1
        @Override // com.ss.cast.discovery.mdns.NsdListener
        public void onNsdDiscoveryFinished() {
        }

        @Override // com.ss.cast.discovery.mdns.NsdListener
        public void onNsdServiceFound(NsdService nsdService) {
        }

        @Override // com.ss.cast.discovery.mdns.NsdListener
        public void onNsdServiceLost(NsdService nsdService) {
        }

        @Override // com.ss.cast.discovery.mdns.NsdListener
        public void onNsdServiceResolved(NsdService nsdService) {
        }

        @Override // com.ss.cast.discovery.mdns.NsdListener
        public void onNsdUnRegistered(NsdService nsdService) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNsdUnRegistered: ");
            sb.append(nsdService);
            Logger.i("NsdServer", StringBuilderCache.release(sb));
        }

        @Override // com.ss.cast.discovery.mdns.NsdListener
        public void onNsdRegistered(NsdService nsdService) {
            String name;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNsdRegistered: ");
            sb.append(nsdService);
            Logger.i("NsdServer", StringBuilderCache.release(sb));
            if (nsdService == null) {
                name = "";
            } else {
                name = nsdService.getName();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mServiceName is ");
            sb2.append(NsdServer.this.mServiceName);
            sb2.append(", registerName is ");
            sb2.append(name);
            Logger.i("NsdServer", StringBuilderCache.release(sb2));
            if (!TextUtils.isEmpty(NsdServer.this.mServiceName) && !TextUtils.isEmpty(name) && !TextUtils.equals(NsdServer.this.mServiceName, name) && name.startsWith(NsdServer.this.mServiceName)) {
                NsdServer nsdServer = NsdServer.this;
                nsdServer.mServiceName = name;
                ICastSink iCastSink = nsdServer.bdlinkSink;
                if (iCastSink != null) {
                    iCastSink.upDateServerName(name);
                }
            }
        }

        @Override // com.ss.cast.discovery.mdns.NsdListener
        public void onNsdError(String str, int i, String str2) {
            IServerListener iServerListener = NsdServer.this.mServerListener;
            if (iServerListener != null) {
                iServerListener.onError(5, 10009, i);
            }
        }
    };

    @Override // com.byted.cast.common.sink.IServer
    public final /* synthetic */ void deInit() {
        IServer.CC.$default$deInit(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopServer$1() {
        String str;
        INsdHelper iNsdHelper = this.mNsdHelper;
        if (iNsdHelper != null && (str = this.mRegisterId) != null) {
            iNsdHelper.unregisterService(str);
            this.mNsdHelper = null;
        }
    }

    @Override // com.byted.cast.common.sink.IServer
    public void reStartServer() {
        stopServer();
        startServer(this.mServiceName, this.protocols);
    }

    @Override // com.byted.cast.common.sink.IServer
    public synchronized void stopServer() {
        Logger.i("NsdServer", "stopServer");
        this.mHandler.post(new Runnable() { // from class: X.1Bbl
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$stopServer$1();
            }
        });
    }

    private Map<String, String> buildAttrs() {
        ServiceInfo serviceInfo;
        String str;
        HashMap map = new HashMap();
        ICastSink iCastSink = this.bdlinkSink;
        if (iCastSink != null) {
            serviceInfo = iCastSink.getServiceInfo();
        } else {
            serviceInfo = null;
        }
        ServiceInfo serviceInfo2 = new ServiceInfo();
        if (serviceInfo != null && this.protocols.contains("BDLink")) {
            serviceInfo2.ip = serviceInfo.ip;
            serviceInfo2.port = serviceInfo.port;
            serviceInfo2.data = serviceInfo.data;
            serviceInfo2.ipv6 = serviceInfo.ipv6;
            serviceInfo2.bdlinkVersion = serviceInfo.bdlinkVersion;
        }
        if (this.bytelinkSink != null && this.protocols.contains("ByteLink")) {
            ServiceInfo serviceInfo3 = this.bytelinkSink.getServiceInfo();
            String str2 = serviceInfo3.name;
            if (str2 == null) {
                str2 = this.mServiceName;
            }
            serviceInfo2.name = str2;
            serviceInfo2.portMirror = serviceInfo3.portMirror;
            serviceInfo2.width = serviceInfo3.width;
            serviceInfo2.height = serviceInfo3.height;
            serviceInfo2.fps = serviceInfo3.fps;
            serviceInfo2.features = serviceInfo3.features;
            serviceInfo2.deviceID = serviceInfo3.deviceID;
            serviceInfo2.bytelinkVersion = serviceInfo3.bytelinkVersion;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startServer, bytelinkServiceInfo:");
            sb.append(serviceInfo3);
            sb.append(", combinedServiceInfo:");
            sb.append(serviceInfo2);
            Logger.i("NsdServer", StringBuilderCache.release(sb));
        } else {
            serviceInfo2.name = this.mServiceName;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startServer, bdlinkServiceInfo:");
        sb2.append(serviceInfo);
        sb2.append(", combinedServiceInfo:");
        sb2.append(serviceInfo2);
        sb2.append(", mCustomInfo:");
        sb2.append(this.mCustomInfo);
        Logger.i("NsdServer", StringBuilderCache.release(sb2));
        map.put("ip", serviceInfo2.ip);
        if (TextUtils.isEmpty(serviceInfo2.ipv6)) {
            str = "";
        } else {
            str = serviceInfo2.ipv6;
        }
        map.put("ipv6", str);
        map.put("port", Integer.toString(serviceInfo2.port));
        map.put("data", serviceInfo2.data);
        map.put("name", serviceInfo2.name);
        map.put("portMirror", Integer.toString(serviceInfo2.portMirror));
        map.put("portInvite", Integer.toString(this.portInvite));
        map.put("width", Integer.toString(serviceInfo2.width));
        map.put("height", Integer.toString(serviceInfo2.height));
        map.put("fps", Integer.toString(serviceInfo2.fps));
        map.put("features", Integer.toString(serviceInfo2.features));
        map.put("deviceID", serviceInfo2.deviceID);
        map.put("bytelinkver", serviceInfo2.bytelinkVersion);
        map.put("bdlinkver", serviceInfo2.bdlinkVersion);
        map.put("protver", "4");
        if (!StringUtil.isEmpty(this.mCustomInfo)) {
            map.put("customInfo", this.mCustomInfo);
        }
        return map;
    }

    @Override // com.byted.cast.common.sink.IServer
    public void setServerListener(IServerListener iServerListener) {
        this.mServerListener = iServerListener;
    }

    @Override // com.byted.cast.common.sink.IServer
    public void addProtocols(List<String> list) {
        this.protocols.clear();
        this.protocols.addAll(list);
    }

    @Override // com.byted.cast.common.sink.IServer
    public void setPrivateChannel(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPrivateChannel, privateChannel:");
        sb.append(str);
        Logger.i("NsdServer", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.privateChannel = str;
        this.mServiceType = String.format("_%s._tcp.", str);
    }

    public static String constructDeviceIdentity(Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append(entry.getKey());
                sb.append("=");
                sb.append(entry.getValue());
                sb.append(',');
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
            return sb.toString();
        }
        return "";
    }

    @Override // com.byted.cast.common.sink.IServer
    public void init(Context context, Config config) {
        this.mContext = context;
        if (config != null) {
            this.mDebug = config.isEnableDebug();
            setPrivateChannel(config.getPrivateChannel());
            this.mCustomInfo = constructDeviceIdentity(config.getIdentityMap());
        }
    }

    public NsdServer(ICastSink iCastSink, ICastSink iCastSink2) {
        this.bdlinkSink = iCastSink;
        this.bytelinkSink = iCastSink2;
        TransmitHandler transmitHandler = new TransmitHandler(Dispatcher.getInstance().getByteCastThreadLooper());
        QmiHandler.setName2(transmitHandler, "NsdServer_<init>_mHandler");
        this.mHandler = transmitHandler;
    }

    @Override // com.byted.cast.common.sink.IServer
    public synchronized void startServer(final String str, final List<String> list) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startServer: ");
        sb.append(str);
        Logger.i("NsdServer", StringBuilderCache.release(sb));
        this.mHandler.post(new Runnable() { // from class: X.1Bbk
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$startServer$0(str, list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startServer$0(String str, List list) {
        ServiceInfo serviceInfo;
        int i;
        this.mServiceName = str;
        addProtocols(list);
        ICastSink iCastSink = this.bdlinkSink;
        if (iCastSink != null) {
            serviceInfo = iCastSink.getServiceInfo();
        } else {
            serviceInfo = null;
        }
        Map<String, String> mapBuildAttrs = buildAttrs();
        boolean zIsDnssdEnabledFromGrayConfig = NsdUtils.isDnssdEnabledFromGrayConfig();
        boolean zIsDnssdEnabledFromLocalConfig = NsdUtils.isDnssdEnabledFromLocalConfig();
        NsdFactory.Type nsdType = NsdUtils.getNsdType();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startServer, enableDnssd:");
        sb.append(zIsDnssdEnabledFromGrayConfig);
        sb.append(", forceDnssd: ");
        sb.append(zIsDnssdEnabledFromLocalConfig);
        sb.append(", type:");
        sb.append(nsdType);
        Logger.i("NsdServer", StringBuilderCache.release(sb));
        INsdHelper iNsdHelperCreateNsdHelper = NsdFactory.createNsdHelper(nsdType, this.mContext, this.mNsdListener, "NsdServer", this.mLibraryLoader);
        this.mNsdHelper = iNsdHelperCreateNsdHelper;
        if (iNsdHelperCreateNsdHelper != null) {
            iNsdHelperCreateNsdHelper.setLogEnabled(this.mDebug);
            INsdHelper iNsdHelper = this.mNsdHelper;
            String str2 = this.mServiceType;
            if (serviceInfo != null) {
                i = serviceInfo.port;
            } else {
                i = 3530;
            }
            this.mRegisterId = iNsdHelper.registerService(str, str2, i, mapBuildAttrs, this.mNsdListener);
        }
    }

    @Override // com.byted.cast.common.sink.IServer
    public void setOption(int i, Object... objArr) {
        if (i != 10093) {
            if (i == 100041) {
                Object obj = objArr[0];
                if (obj instanceof ILibraryLoader) {
                    this.mLibraryLoader = (ILibraryLoader) obj;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("OPTION_SET_LIBRARY_LOADER:");
                    sb.append(this.mLibraryLoader);
                    Logger.i("NsdServer", StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            return;
        }
        Object obj2 = objArr[0];
        if (!(obj2 instanceof Integer)) {
            return;
        }
        this.portInvite = ((Integer) obj2).intValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("OPTION_SOURCE_INVITE_PORT:");
        sb2.append(this.portInvite);
        Logger.i("NsdServer", StringBuilderCache.release(sb2));
    }
}
