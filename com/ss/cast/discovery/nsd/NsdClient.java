package com.ss.cast.discovery.nsd;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.MainThreadExecutor;
import com.byted.cast.common.NetworkUtil;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.api.IBrowseListener;
import com.byted.cast.common.api.ICastSource;
import com.byted.cast.common.api.IConnectListener;
import com.byted.cast.common.api.ILibraryLoader;
import com.byted.cast.common.api.ILogger;
import com.byted.cast.common.api.IPlayerListener;
import com.byted.cast.common.api.IWriteCacheListener;
import com.byted.cast.common.bean.DeviceInfo;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.network.NetworkMonitor;
import com.byted.cast.common.source.IClient;
import com.byted.cast.common.source.SearchType;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.cast.common.threadpool.CastThreadFactory;
import com.byted.cast.common.threadpool.CastThreadPoolExecutor;
import com.byted.cast.common.utils.DLNAOptionUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.cast.discovery.mdns.INsdHelper;
import com.ss.cast.discovery.mdns.NsdFactory;
import com.ss.cast.discovery.mdns.NsdListener;
import com.ss.cast.discovery.mdns.NsdService;
import com.ss.cast.discovery.mdns.NsdUtils;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class NsdClient implements IClient {
    public List<String> linkProtocols;
    public ICastSource mBdlinkSource;
    public IBrowseListener mBrowseListener;
    public ICastSource mBytelinkSource;
    public ContextManager.CastContext mCastContext;
    public CastLogger mCastLogger;
    public CastMonitor mCastMonitor;
    public IConnectListener mConnectListener;
    public Context mContext;
    public boolean mDebug;
    public String mDiscoveryId;
    public ILibraryLoader mLibraryLoader;
    public ILogger mLogger;
    public NetworkMonitor mNetworkMonitor;
    public ExecutorService mNsdExecutor;
    public INsdHelper mNsdHelper;
    public IPlayerListener mPlayerListener;
    public TeaEventTrack mTeaEventTrack;
    public IWriteCacheListener mWriteCacheListener;
    public List<String> mirrorProtocols;
    public MainThreadExecutor mMainThreadExecutor = new MainThreadExecutor();
    public String mPrivateChannel = "BDLink";
    public String mServiceType = "_BDLink._tcp.";
    public Map<String, NsdService> mNsdServiceMap = new ConcurrentHashMap();
    public Map<String, ServiceInfo> mServiceInfoMap = new ConcurrentHashMap();
    public boolean mInited = false;
    public boolean mBrowsed = false;
    public boolean isEnableIpv6 = false;
    public boolean mEnableNsdClient = false;
    public boolean mEnableBDLink = false;
    public final Object mLock = new Object();
    public final NsdListener mNsdListener = new AnonymousClass3();

    /* loaded from: classes13.dex */
    public enum NsdInfoType {
        NSD_RESOLVED,
        NSD_LOST
    }

    @Override // com.byted.cast.common.source.IClient
    public void setBrowseTime(int i) {
    }

    public ContextManager.CastContext getCastContext() {
        return this.mCastContext;
    }

    /* renamed from: com.ss.cast.discovery.nsd.NsdClient$3, reason: invalid class name */
    public class AnonymousClass3 implements NsdListener {
        @Override // com.ss.cast.discovery.mdns.NsdListener
        public void onNsdRegistered(NsdService nsdService) {
        }

        @Override // com.ss.cast.discovery.mdns.NsdListener
        public void onNsdUnRegistered(NsdService nsdService) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onNsdDiscoveryFinished$0() {
            IBrowseListener iBrowseListener = NsdClient.this.mBrowseListener;
            if (iBrowseListener != null) {
                iBrowseListener.onBrowse(2, new ArrayList());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onNsdError$1() {
            IBrowseListener iBrowseListener = NsdClient.this.mBrowseListener;
            if (iBrowseListener != null) {
                iBrowseListener.onBrowse(4, null);
            }
        }

        @Override // com.ss.cast.discovery.mdns.NsdListener
        public void onNsdDiscoveryFinished() {
            NsdClient.this.mCastLogger.i("NsdClient", "onNsdDiscoveryFinished");
            NsdClient.this.mMainThreadExecutor.execute(new Runnable() { // from class: X.1Bbi
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onNsdDiscoveryFinished$0();
                }
            });
        }

        public AnonymousClass3() {
        }

        @Override // com.ss.cast.discovery.mdns.NsdListener
        public void onNsdServiceFound(NsdService nsdService) {
            CastLogger castLogger = NsdClient.this.mCastLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNsdServiceFound: ");
            sb.append(nsdService);
            castLogger.i("NsdClient", StringBuilderCache.release(sb));
        }

        @Override // com.ss.cast.discovery.mdns.NsdListener
        public void onNsdServiceLost(NsdService nsdService) {
            NsdClient.this.mNsdServiceMap.remove(nsdService.getName());
            CastLogger castLogger = NsdClient.this.mCastLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNsdServiceLost:");
            sb.append(nsdService);
            sb.append(", size:");
            sb.append(NsdClient.this.mNsdServiceMap.size());
            castLogger.i("NsdClient", StringBuilderCache.release(sb));
            NsdClient.this.handNsdServiceLost(nsdService);
        }

        @Override // com.ss.cast.discovery.mdns.NsdListener
        public void onNsdServiceResolved(NsdService nsdService) {
            NsdClient.this.mNsdServiceMap.put(nsdService.getName(), nsdService);
            CastLogger castLogger = NsdClient.this.mCastLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNsdServiceResolved:");
            sb.append(nsdService);
            sb.append(", size:");
            sb.append(NsdClient.this.mNsdServiceMap.size());
            castLogger.i("NsdClient", StringBuilderCache.release(sb));
            NsdClient.this.handleResolvedService(nsdService);
        }

        @Override // com.ss.cast.discovery.mdns.NsdListener
        public void onNsdError(String str, int i, String str2) {
            CastLogger castLogger = NsdClient.this.mCastLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNsdError, errorMessage:");
            sb.append(str);
            sb.append(", errorCode:");
            sb.append(i);
            sb.append(", errorSource:");
            sb.append(str2);
            castLogger.w("NsdClient", StringBuilderCache.release(sb));
            IPlayerListener iPlayerListener = NsdClient.this.mPlayerListener;
            if (iPlayerListener != null) {
                iPlayerListener.onError(212001, i);
            }
            NsdClient.this.mMainThreadExecutor.execute(new Runnable() { // from class: X.1Bbj
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onNsdError$1();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyBrowseSuccess$0() {
        IBrowseListener iBrowseListener = this.mBrowseListener;
        if (iBrowseListener != null) {
            iBrowseListener.onBrowse(1, new ArrayList(this.mServiceInfoMap.values()));
        }
    }

    public void onNetworkLost() {
        this.mCastLogger.i("NsdClient", "onLost, clear all browse list!");
        if (this.mBrowsed) {
            stopBrowse();
            this.mBrowsed = true;
        }
    }

    @Override // com.byted.cast.common.source.IClient
    public void destroy() {
        this.mCastLogger.i("NsdClient", "destroy");
        if (!this.mInited) {
            this.mCastLogger.w("NsdClient", "destroy, not inited!");
            return;
        }
        synchronized (this.mLock) {
            ExecutorService executorService = this.mNsdExecutor;
            if (executorService != null) {
                executorService.shutdownNow();
                this.mNsdExecutor = null;
            }
        }
        NetworkMonitor networkMonitor = this.mNetworkMonitor;
        if (networkMonitor != null) {
            networkMonitor.stop();
        }
        this.mInited = false;
    }

    public void onNetworkAvailable() {
        CastLogger castLogger = this.mCastLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAvailable:");
        sb.append(this.mBrowsed);
        castLogger.i("NsdClient", StringBuilderCache.release(sb));
        if (this.mBrowsed) {
            Dispatcher.getInstance().getByteCastHandler().postDelayed(new Runnable() { // from class: com.ss.cast.discovery.nsd.NsdClient.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    NsdClient.this.startBrowse();
                }
            }, 200L);
        }
    }

    @Override // com.byted.cast.common.source.IClient
    public synchronized void stopBrowse() {
        String str;
        if (!DLNAOptionUtils.isEnableMdnsSearch(this.mCastContext)) {
            this.mCastLogger.d("NsdClient", "stopBrowse, isEnableMdnsSearch is false");
            return;
        }
        CastLogger castLogger = this.mCastLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopBrowse, mServiceType: ");
        sb.append(this.mServiceType);
        castLogger.i("NsdClient", StringBuilderCache.release(sb));
        INsdHelper iNsdHelper = this.mNsdHelper;
        if (iNsdHelper != null && (str = this.mDiscoveryId) != null) {
            iNsdHelper.stopDiscovery(this.mCastContext, str);
            CastLogger castLogger2 = this.mCastLogger;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mNsdHelper.stopDiscovery, mDiscoveryId: ");
            sb2.append(this.mDiscoveryId);
            castLogger2.i("NsdClient", StringBuilderCache.release(sb2));
            this.mNsdHelper = null;
        }
        this.mNsdServiceMap.clear();
        this.mServiceInfoMap.clear();
        notifyBrowseSuccess("stop");
        this.mBrowsed = false;
    }

    @Override // com.byted.cast.common.source.IClient
    public synchronized void startBrowse() {
        String str;
        if (!DLNAOptionUtils.isEnableMdnsSearch(this.mCastContext)) {
            this.mCastLogger.d("NsdClient", "startBrowse, isEnableMdnsSearch is false");
            return;
        }
        CastLogger castLogger = this.mCastLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startBrowse, mServiceType:");
        sb.append(this.mServiceType);
        castLogger.i("NsdClient", StringBuilderCache.release(sb));
        INsdHelper iNsdHelper = this.mNsdHelper;
        if (iNsdHelper != null && (str = this.mDiscoveryId) != null) {
            iNsdHelper.stopDiscovery(this.mCastContext, str);
            this.mNsdHelper = null;
        }
        boolean zIsDnssdEnabledFromGrayConfig = NsdUtils.isDnssdEnabledFromGrayConfig(this.mCastContext);
        boolean zIsDnssdEnabledFromLocalConfig = NsdUtils.isDnssdEnabledFromLocalConfig(this.mCastContext);
        NsdFactory.Type nsdType = NsdUtils.getNsdType(this.mCastContext);
        CastLogger castLogger2 = this.mCastLogger;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startBrowse, enableDnssd:");
        sb2.append(zIsDnssdEnabledFromGrayConfig);
        sb2.append(", forceDnssd: ");
        sb2.append(zIsDnssdEnabledFromLocalConfig);
        sb2.append(", type:");
        sb2.append(nsdType);
        castLogger2.i("NsdClient", StringBuilderCache.release(sb2));
        INsdHelper iNsdHelperCreateNsdHelper = NsdFactory.createNsdHelper(nsdType, this.mContext, this.mCastContext, this.mNsdListener, "NsdClient", this.mLibraryLoader);
        this.mNsdHelper = iNsdHelperCreateNsdHelper;
        if (iNsdHelperCreateNsdHelper != null) {
            iNsdHelperCreateNsdHelper.setDiscoveryTimeout(0);
            this.mNsdHelper.setLogEnabled(this.mDebug);
            this.mDiscoveryId = this.mNsdHelper.startDiscovery(this.mCastContext, this.mServiceType, "BDLink", this.mNsdListener);
            CastLogger castLogger3 = this.mCastLogger;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("mNsdHelper.startDiscovery, mDiscoveryId:");
            sb3.append(this.mDiscoveryId);
            castLogger3.i("NsdClient", StringBuilderCache.release(sb3));
        }
        if (!this.mServiceInfoMap.isEmpty()) {
            notifyBrowseSuccess("cache");
        }
        this.mBrowsed = true;
    }

    @Override // com.byted.cast.common.source.IClient
    public void setBrowseResultListener(IBrowseListener iBrowseListener) {
        this.mBrowseListener = iBrowseListener;
    }

    @Override // com.byted.cast.common.source.IClient
    public void setConnectListener(IConnectListener iConnectListener) {
        this.mConnectListener = iConnectListener;
    }

    @Override // com.byted.cast.common.source.IClient
    public void setLibraryLoader(ILibraryLoader iLibraryLoader) {
        this.mLibraryLoader = iLibraryLoader;
    }

    @Override // com.byted.cast.common.source.IClient
    public void setLogger(ILogger iLogger) {
        this.mLogger = iLogger;
    }

    @Override // com.byted.cast.common.source.IClient
    public void setPlayerListener(IPlayerListener iPlayerListener) {
        this.mPlayerListener = iPlayerListener;
    }

    @Override // com.byted.cast.common.source.IClient
    public void setWriteCacheListener(IWriteCacheListener iWriteCacheListener) {
        this.mWriteCacheListener = iWriteCacheListener;
    }

    @Override // com.byted.cast.common.source.IClient
    public List<ServiceInfo> getDeviceList(SearchType searchType) {
        return new ArrayList(this.mServiceInfoMap.values());
    }

    public void handleResolvedService(final NsdService nsdService) {
        synchronized (this.mLock) {
            ExecutorService executorService = this.mNsdExecutor;
            if (executorService == null) {
                this.mCastLogger.i("NsdClient", "handleResolvedService: mNsdExecutor is null");
            } else {
                executorService.submit(new Runnable() { // from class: com.ss.cast.discovery.nsd.NsdClient.4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() throws JSONException, NumberFormatException {
                        CastLogger castLogger = NsdClient.this.mCastLogger;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("resolved, NsdService:");
                        sb.append(nsdService);
                        castLogger.i("NsdClient", StringBuilderCache.release(sb));
                        ServiceInfo serviceInfoFromNsdService = NsdClient.this.fromNsdService(nsdService);
                        if (NsdClient.this.hasSameDevice(serviceInfoFromNsdService)) {
                            NsdClient.this.removeServiceInfo(serviceInfoFromNsdService);
                        }
                        if (serviceInfoFromNsdService != null) {
                            NsdClient.this.mServiceInfoMap.put(nsdService.getName(), serviceInfoFromNsdService);
                        }
                        CastLogger castLogger2 = NsdClient.this.mCastLogger;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("before onBrowse, serviceInfo:");
                        sb2.append(serviceInfoFromNsdService);
                        castLogger2.i("NsdClient", StringBuilderCache.release(sb2));
                        NsdClient.this.notifyBrowseSuccess("resolved");
                    }
                });
            }
        }
    }

    public void notifyBrowseSuccess(String str) throws JSONException {
        this.mCastMonitor.getSourceMonitor().trackNsdBrowseSuccessEvent(str);
        this.mMainThreadExecutor.execute(new Runnable() { // from class: X.1Bbh
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$notifyBrowseSuccess$0();
            }
        });
    }

    public void handNsdServiceLost(final NsdService nsdService) {
        if (nsdService == null) {
            this.mCastLogger.i("NsdClient", "handNsdServiceLost: nsdService is null");
            return;
        }
        synchronized (this.mLock) {
            ExecutorService executorService = this.mNsdExecutor;
            if (executorService == null) {
                this.mCastLogger.w("NsdClient", "handNsdServiceLost: mNsdExecutor is null");
            } else {
                executorService.submit(new Runnable() { // from class: com.ss.cast.discovery.nsd.NsdClient.5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() throws JSONException {
                        CastLogger castLogger = NsdClient.this.mCastLogger;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("lost, NsdService:");
                        sb.append(nsdService);
                        castLogger.i("NsdClient", StringBuilderCache.release(sb));
                        for (Map.Entry<String, ServiceInfo> entry : NsdClient.this.mServiceInfoMap.entrySet()) {
                            if (TextUtils.equals(entry.getValue().name, nsdService.getName())) {
                                NsdClient.this.mServiceInfoMap.remove(entry.getKey());
                                NsdClient.this.notifyBrowseSuccess("lost");
                            }
                        }
                    }
                });
            }
        }
    }

    @Override // com.byted.cast.common.source.IClient
    public void onAppendBDLinkInfoSuccess(ServiceInfo serviceInfo) throws JSONException {
        NsdService nsdService = new NsdService(serviceInfo.name, this.mPrivateChannel, serviceInfo.ip, "", serviceInfo.port, null);
        serviceInfo.setSupportDetect(true);
        serviceInfo.setPrivateChannel(this.mPrivateChannel);
        this.mNsdServiceMap.put(nsdService.getName(), nsdService);
        this.mServiceInfoMap.put(serviceInfo.name, serviceInfo);
        notifyBrowseSuccess("append");
    }

    public void removeServiceInfo(ServiceInfo serviceInfo) {
        for (Map.Entry<String, ServiceInfo> entry : this.mServiceInfoMap.entrySet()) {
            if (TextUtils.equals(entry.getValue().ip, serviceInfo.ip) && entry.getValue().port == serviceInfo.port) {
                this.mServiceInfoMap.remove(entry.getKey());
            }
        }
    }

    @Override // com.byted.cast.common.source.IClient
    public void setPrivateChannel(String str) {
        CastLogger castLogger = this.mCastLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPrivateChannel: ");
        sb.append(str);
        castLogger.i("NsdClient", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            this.mPrivateChannel = "BDLink";
            this.mServiceType = "_BDLink._tcp.";
        } else {
            this.mPrivateChannel = str;
            this.mServiceType = String.format("_%s._tcp.", str);
        }
    }

    private int fromByteArray(byte[] bArr) throws NumberFormatException {
        if (bArr == null) {
            this.mCastLogger.i("NsdClient", "fromByteArray, bytes is null");
            return 0;
        }
        try {
            int i = Integer.parseInt(new String(bArr));
            this.mCastLogger.i("NsdClient", "fromByteArray, length:" + bArr.length + ", ret:" + i);
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.cas.dis.nsd1.nsd2", "fbytar", "java/lang/Exception", ProfileManager.VERSION);
            this.mCastLogger.i("NsdClient", "fromByteArray, exception: " + e);
            return 0;
        }
    }

    public boolean hasSameDevice(ServiceInfo serviceInfo) {
        if (serviceInfo == null) {
            return false;
        }
        CastLogger castLogger = this.mCastLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasSameDevice: serviceInfo:");
        sb.append(serviceInfo);
        castLogger.i("NsdClient", StringBuilderCache.release(sb));
        for (ServiceInfo serviceInfo2 : this.mServiceInfoMap.values()) {
            if (serviceInfo2 != null) {
                CastLogger castLogger2 = this.mCastLogger;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("hasSameDevice: serviceInfo in list:");
                sb2.append(serviceInfo2);
                castLogger2.v("NsdClient", StringBuilderCache.release(sb2));
                if (TextUtils.equals(serviceInfo2.ip, serviceInfo.ip) && serviceInfo2.port == serviceInfo.port) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.byted.cast.common.source.IClient
    public void onDiskCacheFoundService(ServiceInfo serviceInfo) throws JSONException {
        if (!DLNAOptionUtils.isEnableMdnsSearch(this.mCastContext)) {
            this.mCastLogger.d("NsdClient", "onDiskCacheFoundService, isEnableMdnsSearch is false");
            return;
        }
        serviceInfo.portMirror = 0;
        if (!hasSameDevice(serviceInfo)) {
            NsdService nsdService = new NsdService(serviceInfo.name, this.mPrivateChannel, serviceInfo.ip, "", serviceInfo.port, null);
            this.mNsdServiceMap.put(nsdService.getName(), nsdService);
            this.mServiceInfoMap.put(serviceInfo.name, serviceInfo);
            notifyBrowseSuccess("diskCache");
        }
    }

    private ServiceInfo checkByteLink(ServiceInfo serviceInfo) throws IOException {
        Socket socket;
        CastLogger castLogger = this.mCastLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkByteLink, serviceInfo:");
        sb.append(serviceInfo);
        castLogger.v("NsdClient", StringBuilderCache.release(sb));
        if (serviceInfo.portMirror <= 0) {
            return serviceInfo;
        }
        try {
            socket = new Socket();
            try {
                try {
                    socket.connect(new InetSocketAddress(serviceInfo.ip, serviceInfo.portMirror), 5000);
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
                    bufferedWriter.write(new char[]{1, 'M', 0, 1, 1});
                    bufferedWriter.flush();
                    try {
                        socket.close();
                        return serviceInfo;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.cas.dis.nsd1.nsd2", "chbytlin", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return serviceInfo;
                    }
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.s.cas.dis.nsd1.nsd2", "chbytlin", "java/lang/Exception", ProfileManager.VERSION);
                    CastLogger castLogger2 = this.mCastLogger;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("checkByteLink , portMirror:");
                    sb2.append(serviceInfo.portMirror);
                    sb2.append(" error:");
                    sb2.append(e);
                    castLogger2.w("NsdClient", StringBuilderCache.release(sb2));
                    if (socket != null) {
                        try {
                            socket.close();
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.cas.dis.nsd1.nsd2", "chbytlin", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        }
                    }
                    CastLogger castLogger3 = this.mCastLogger;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("checkByteLink, can't connect bytelink port:");
                    sb3.append(serviceInfo.portMirror);
                    castLogger3.w("NsdClient", StringBuilderCache.release(sb3));
                    serviceInfo.portMirror = 0;
                    return serviceInfo;
                }
            } catch (Throwable th) {
                if (socket != null) {
                    try {
                        socket.close();
                        throw th;
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.cas.dis.nsd1.nsd2", "chbytlin", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            socket = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public ServiceInfo fromNsdService(NsdService nsdService) throws JSONException, NumberFormatException {
        boolean z;
        String str;
        boolean z2;
        DeviceInfo sinkDeviceInfo = null;
        boolean z3 = false;
        if (!nsdService.getName().contains("TTLiveStudio") && this.mEnableBDLink && this.mBdlinkSource != null) {
            String hostIp = nsdService.getHostIp();
            Map<String, byte[]> attributes = nsdService.getAttributes();
            String str2 = "";
            if (attributes == null || attributes.size() <= 0) {
                str = "";
            } else {
                byte[] bArr = attributes.get("ip");
                if (bArr == null || bArr.length <= 0) {
                    str = "";
                } else {
                    str = new String(bArr);
                }
                byte[] bArr2 = attributes.get("ipv6");
                if (bArr2 != null && bArr2.length > 0) {
                    str2 = new String(bArr2);
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if ((TextUtils.isEmpty(hostIp) || (sinkDeviceInfo = this.mBdlinkSource.getSinkDeviceInfo(hostIp, nsdService.getPort())) == null) && !TextUtils.equals(hostIp, str) && !TextUtils.isEmpty(str)) {
                sinkDeviceInfo = this.mBdlinkSource.getSinkDeviceInfo(str, nsdService.getPort());
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.isEnableIpv6 && sinkDeviceInfo == null && !TextUtils.equals(hostIp, str2) && !TextUtils.isEmpty(str2)) {
                sinkDeviceInfo = this.mBdlinkSource.getSinkDeviceInfo(str2, nsdService.getPort());
                z3 = true;
            }
            trackNsdGetDeviceInfoResult(hostIp, str, sinkDeviceInfo, System.currentTimeMillis() - jCurrentTimeMillis, z2, z3);
            z = z3;
            z3 = z2;
        } else {
            z = false;
        }
        CastLogger castLogger = this.mCastLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("before generateServiceInfo, nsdService:");
        sb.append(nsdService);
        castLogger.i("NsdClient", StringBuilderCache.release(sb));
        ServiceInfo serviceInfoGenerateServiceInfo = generateServiceInfo(nsdService, sinkDeviceInfo, z3, z);
        serviceInfoGenerateServiceInfo.setPrivateChannel(this.mPrivateChannel);
        CastLogger castLogger2 = this.mCastLogger;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("after generateServiceInfo, serviceInfo:");
        sb2.append(serviceInfoGenerateServiceInfo);
        castLogger2.i("NsdClient", StringBuilderCache.release(sb2));
        if (DLNAOptionUtils.isEnableBdlinkDiskCache(this.mCastContext) && serviceInfoGenerateServiceInfo.isSupportDetect()) {
            IWriteCacheListener iWriteCacheListener = this.mWriteCacheListener;
            if (iWriteCacheListener != null) {
                iWriteCacheListener.writeCache(serviceInfoGenerateServiceInfo);
            } else {
                this.mCastLogger.i("NsdClient", "mWriteCacheListener is null");
                return serviceInfoGenerateServiceInfo;
            }
        }
        return serviceInfoGenerateServiceInfo;
    }

    @Override // com.byted.cast.common.source.IClient
    public void init(Context context) {
        boolean z;
        this.mCastLogger.i("NsdClient", "init");
        if (this.mInited) {
            this.mCastLogger.w("NsdClient", "init, already inited");
            return;
        }
        this.mContext = context;
        Config initConfig = ContextManager.getConfigManager(this.mCastContext).getInitConfig();
        this.mDebug = initConfig.isEnableDebug();
        this.isEnableIpv6 = initConfig.isEnableBdlinkSourceMdnsIpv6();
        setPrivateChannel(initConfig.getPrivateChannel());
        String localProtocols = initConfig.getLocalProtocols();
        boolean z2 = false;
        if (!TextUtils.isEmpty(localProtocols) && (localProtocols.contains("BDLink") || localProtocols.contains("ByteLink"))) {
            z = true;
        } else {
            z = false;
        }
        this.mEnableNsdClient = z;
        if (!TextUtils.isEmpty(localProtocols) && localProtocols.contains("BDLink")) {
            z2 = true;
        }
        this.mEnableBDLink = z2;
        if (this.mNetworkMonitor == null) {
            this.mNetworkMonitor = new NetworkMonitor(this.mCastContext, 1, new NetworkMonitor.INetworkChangeListener() { // from class: com.ss.cast.discovery.nsd.NsdClient.2
                @Override // com.byted.cast.common.network.NetworkMonitor.INetworkChangeListener
                public void onLost(NetworkUtil.NetworkType networkType) {
                    NsdClient nsdClient = NsdClient.this;
                    if (nsdClient.mEnableNsdClient) {
                        nsdClient.onNetworkLost();
                    }
                }

                @Override // com.byted.cast.common.network.NetworkMonitor.INetworkChangeListener
                public void onAvailable(NetworkUtil.NetworkType networkType, NetworkUtil.NetworkType networkType2) {
                    NsdClient nsdClient = NsdClient.this;
                    if (nsdClient.mEnableNsdClient) {
                        nsdClient.onNetworkAvailable();
                    }
                }
            });
        }
        this.mNsdExecutor = new CastThreadPoolExecutor(4, 32, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(64), new CastThreadFactory("NsdClient"));
        NetworkMonitor networkMonitor = this.mNetworkMonitor;
        if (networkMonitor != null) {
            networkMonitor.start();
        }
        this.mInited = true;
    }

    @Override // com.byted.cast.common.source.IClient
    public void onDeviceOffline(ServiceInfo serviceInfo) {
        if (!DLNAOptionUtils.isEnableMdnsSearch(this.mCastContext)) {
            this.mCastLogger.d("NsdClient", "onDeviceOffline, isEnableMdnsSearch is false");
            return;
        }
        synchronized (this) {
            INsdHelper iNsdHelper = this.mNsdHelper;
            if (iNsdHelper == null) {
                this.mCastLogger.w("NsdClient", "onDeviceOffline, mNsdHelper is null");
                return;
            }
            int nsdHelperType = iNsdHelper.getNsdHelperType();
            if (nsdHelperType == 1) {
                this.mCastMonitor.getSourceMonitor().trackBrowseEvent("nsdmanager", "Nsd_Service_Offline", serviceInfo.toString());
            } else if (nsdHelperType == 2) {
                this.mCastMonitor.getSourceMonitor().trackBrowseEvent("dnssd", "Nsd_Service_Offline", serviceInfo.toString());
            } else if (nsdHelperType == 3) {
                this.mCastMonitor.getSourceMonitor().trackBrowseEvent("jmdns", "Nsd_Service_Offline", serviceInfo.toString());
            }
            NsdService nsdService = this.mNsdServiceMap.get(serviceInfo.name);
            this.mNsdServiceMap.remove(serviceInfo.name);
            CastLogger castLogger = this.mCastLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDeviceOffline:");
            sb.append(serviceInfo);
            sb.append("offlineService ");
            sb.append(nsdService);
            sb.append(", size:");
            sb.append(this.mNsdServiceMap.size());
            castLogger.i("NsdClient", StringBuilderCache.release(sb));
            handNsdServiceLost(nsdService);
        }
    }

    @Override // com.byted.cast.common.source.IClient
    public void setOption(int i, Object... objArr) {
        if (i != 10011) {
            switch (i) {
                case 100041:
                    Object obj = objArr[0];
                    if (obj instanceof ILibraryLoader) {
                        this.mLibraryLoader = (ILibraryLoader) obj;
                        CastLogger castLogger = this.mCastLogger;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("OPTION_SET_LIBRARY_LOADER:");
                        sb.append(this.mLibraryLoader);
                        castLogger.i("NsdClient", StringBuilderCache.release(sb));
                        break;
                    }
                    break;
                case 100042:
                    Object obj2 = objArr[0];
                    if (obj2 instanceof ILogger) {
                        this.mLogger = (ILogger) obj2;
                        break;
                    }
                    break;
            }
            return;
        }
        Object obj3 = objArr[0];
        if (!(obj3 instanceof List)) {
            return;
        }
        Object obj4 = objArr[1];
        if (!(obj4 instanceof List)) {
            return;
        }
        this.linkProtocols = (List) obj3;
        this.mirrorProtocols = (List) obj4;
        CastLogger castLogger2 = this.mCastLogger;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("OPTION_PROTOCOLS_ENABLED, link:");
        sb2.append(this.linkProtocols);
        sb2.append(", mirror:");
        sb2.append(this.mirrorProtocols);
        castLogger2.i("NsdClient", StringBuilderCache.release(sb2));
    }

    public class MyNsdService {
        public NsdInfoType infoType;
        public NsdService nsdService;

        public MyNsdService(NsdInfoType nsdInfoType, NsdService nsdService) {
            this.infoType = nsdInfoType;
            this.nsdService = nsdService;
        }
    }

    public NsdClient(ContextManager.CastContext castContext, ICastSource iCastSource, ICastSource iCastSource2) {
        this.mCastContext = castContext;
        this.mCastLogger = ContextManager.getLogger(castContext);
        this.mCastMonitor = ContextManager.getMonitor(castContext);
        this.mTeaEventTrack = ContextManager.getTeaEventTrack(castContext);
        this.mBdlinkSource = iCastSource;
        this.mBytelinkSource = iCastSource2;
    }

    private ServiceInfo generateServiceInfo(NsdService nsdService, DeviceInfo deviceInfo, boolean z, boolean z2) throws NumberFormatException {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        int iFromByteArray;
        int iFromByteArray2;
        int iFromByteArray3;
        int iFromByteArray4;
        int iFromByteArray5;
        int iFromByteArray6;
        int iFromByteArray7;
        int iFromByteArray8;
        int iFromByteArray9;
        int iFromByteArray10;
        int iFromByteArray11;
        int iFromByteArray12;
        int iFromByteArray13;
        boolean z3;
        boolean z4;
        String str8;
        Map<String, byte[]> attributes = nsdService.getAttributes();
        String str9 = "";
        if (attributes == null || attributes.size() <= 0) {
            str = "";
            str2 = "";
            str3 = "";
            str4 = "";
            str5 = "";
            str6 = "";
            str7 = "";
            iFromByteArray = -1;
            iFromByteArray2 = -1;
            iFromByteArray3 = -1;
            iFromByteArray4 = -1;
            iFromByteArray5 = -1;
            iFromByteArray6 = -1;
            iFromByteArray7 = 0;
            iFromByteArray8 = -1;
            iFromByteArray9 = -1;
            iFromByteArray10 = -1;
            iFromByteArray11 = -1;
            iFromByteArray12 = -1;
            iFromByteArray13 = 0;
        } else {
            byte[] bArr = attributes.get("data");
            if (bArr == null || bArr.length <= 0) {
                str8 = "";
            } else {
                str8 = new String(bArr);
            }
            iFromByteArray8 = fromByteArray(attributes.get("portMirror"));
            iFromByteArray10 = fromByteArray(attributes.get("width"));
            iFromByteArray11 = fromByteArray(attributes.get("height"));
            iFromByteArray12 = fromByteArray(attributes.get("fps"));
            iFromByteArray7 = fromByteArray(attributes.get("features"));
            byte[] bArr2 = attributes.get("deviceID");
            if (bArr2 == null || bArr2.length <= 0) {
                str3 = "";
            } else {
                str3 = new String(bArr2);
            }
            byte[] bArr3 = attributes.get("bytelinkver");
            if (bArr3 == null || bArr3.length <= 0) {
                str4 = "";
            } else {
                str4 = new String(bArr3);
            }
            byte[] bArr4 = attributes.get("bdlinkver");
            if (bArr4 == null || bArr4.length <= 0) {
                str5 = "";
            } else {
                str5 = new String(bArr4);
            }
            byte[] bArr5 = attributes.get("protver");
            if (bArr5 == null || bArr5.length <= 0) {
                str2 = "";
            } else {
                str2 = new String(bArr5);
            }
            byte[] bArr6 = attributes.get("mediasdkFirewall");
            if (bArr6 != null && bArr6.length > 0) {
                iFromByteArray13 = fromByteArray(bArr6);
            } else {
                iFromByteArray13 = 0;
            }
            byte[] bArr7 = attributes.get("ip");
            if (bArr7 == null || bArr7.length <= 0) {
                str6 = "";
            } else {
                str6 = new String(bArr7);
            }
            byte[] bArr8 = attributes.get("ipv6");
            if (bArr8 == null || bArr8.length <= 0) {
                str7 = "";
            } else {
                str7 = new String(bArr8);
            }
            byte[] bArr9 = attributes.get("customInfo");
            if (bArr9 == null || bArr9.length <= 0) {
                str = "";
            } else {
                str = new String(bArr9);
            }
            byte[] bArr10 = attributes.get("portInvite");
            if (bArr10 != null) {
                iFromByteArray9 = fromByteArray(bArr10);
            } else {
                iFromByteArray9 = -1;
            }
            byte[] bArr11 = attributes.get("bitrate");
            if (bArr11 != null) {
                iFromByteArray = fromByteArray(bArr11);
            } else {
                iFromByteArray = -1;
            }
            byte[] bArr12 = attributes.get("micScale");
            if (bArr12 != null) {
                iFromByteArray2 = fromByteArray(bArr12);
            } else {
                iFromByteArray2 = -1;
            }
            byte[] bArr13 = attributes.get("audioSource");
            if (bArr13 != null) {
                iFromByteArray3 = fromByteArray(bArr13);
            } else {
                iFromByteArray3 = -1;
            }
            byte[] bArr14 = attributes.get("serverMode");
            if (bArr14 != null) {
                iFromByteArray4 = fromByteArray(bArr14);
            } else {
                iFromByteArray4 = -1;
            }
            byte[] bArr15 = attributes.get("landscape");
            if (bArr15 != null) {
                iFromByteArray5 = fromByteArray(bArr15);
            } else {
                iFromByteArray5 = -1;
            }
            byte[] bArr16 = attributes.get("sinkPC");
            if (bArr16 != null) {
                iFromByteArray6 = fromByteArray(bArr16);
                str9 = str8;
            } else {
                str9 = str8;
                iFromByteArray6 = -1;
            }
        }
        String name = nsdService.getName();
        CastLogger castLogger = this.mCastLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("generateServiceInfo nsdService, name: ");
        sb.append(name);
        sb.append(", data: ");
        sb.append(str9);
        sb.append(", protver: ");
        sb.append(str2);
        sb.append(", customInfo: ");
        sb.append(str);
        castLogger.i("NsdClient", StringBuilderCache.release(sb));
        if (deviceInfo != null) {
            CastLogger castLogger2 = this.mCastLogger;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("generateServiceInfo deviceInfo: ");
            sb2.append(deviceInfo);
            castLogger2.i("NsdClient", StringBuilderCache.release(sb2));
            str9 = deviceInfo.data;
            if (name.contains("BDLink")) {
                name = deviceInfo.name;
            }
            str5 = deviceInfo.version;
        }
        String hostIp = nsdService.getHostIp();
        if (!z || deviceInfo == null) {
            str6 = hostIp;
        }
        if (!z2 || deviceInfo == null) {
            str7 = str6;
        }
        ServiceInfo serviceInfo = new ServiceInfo(name, str7, nsdService.getPort(), str9, iFromByteArray8, iFromByteArray9, iFromByteArray10, iFromByteArray11, iFromByteArray12, iFromByteArray13);
        serviceInfo.bitrate = iFromByteArray;
        serviceInfo.micScale = iFromByteArray2;
        serviceInfo.audioSource = iFromByteArray3;
        serviceInfo.serverMode = iFromByteArray4;
        serviceInfo.landscape = iFromByteArray5;
        serviceInfo.sinkPC = iFromByteArray6;
        serviceInfo.features = iFromByteArray7;
        serviceInfo.deviceID = str3;
        boolean z5 = true;
        if (deviceInfo != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        serviceInfo.setSupportDetect(z3);
        if (deviceInfo != null && deviceInfo.supportPing()) {
            z4 = true;
        } else {
            z4 = false;
        }
        serviceInfo.setSupportPing(z4);
        Map<String, String> map = serviceInfo.deviceParams;
        if (deviceInfo == null) {
            z5 = false;
        }
        map.put("source_bdlink_has_device_info", String.valueOf(z5));
        if (!TextUtils.isEmpty(str2)) {
            serviceInfo.deviceParams.put("com.ss.cast:sink-mdns", str2);
        }
        if (!TextUtils.isEmpty(str4)) {
            serviceInfo.deviceParams.put("com.ss.cast:sink-mirror", str4);
        }
        if (!TextUtils.isEmpty(str5)) {
            serviceInfo.deviceParams.put("com.ss.cast:sink-bdlink", str5);
        } else if (TextUtils.isEmpty(str4)) {
            return serviceInfo;
        }
        if (!TextUtils.isEmpty(str)) {
            serviceInfo.deviceParams.put("sink-user-custom-info", str);
        }
        List<String> list = this.mirrorProtocols;
        if ((list != null && !list.contains("ByteLink")) || TextUtils.isEmpty(str4)) {
            serviceInfo.bytelinkEnabled = false;
        }
        List<String> list2 = this.linkProtocols;
        if ((list2 != null && !list2.contains("BDLink")) || TextUtils.isEmpty(str5)) {
            serviceInfo.bdlinkEnabled = false;
        }
        return serviceInfo;
    }

    private void trackNsdGetDeviceInfoResult(String str, String str2, DeviceInfo deviceInfo, long j, boolean z, boolean z2) throws JSONException {
        boolean z3;
        Object obj;
        boolean zEquals = TextUtils.equals(str, str2);
        if (deviceInfo != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        CastLogger castLogger = this.mCastLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mdnsIp is ");
        sb.append(str);
        sb.append(", attrIp is ");
        sb.append(str2);
        sb.append(", isSameIp = ");
        sb.append(zEquals);
        castLogger.d("NsdClient", StringBuilderCache.release(sb));
        HashMap map = new HashMap();
        map.put("is_same_ip", String.valueOf(zEquals));
        String str3 = "success";
        if (z3) {
            obj = "success";
        } else {
            obj = "failure";
        }
        map.put("get_device_info_result", obj);
        HashMap map2 = new HashMap();
        map2.put("mdns_ip", str);
        map2.put("attr_ip", str2);
        map2.put("rtt", String.valueOf(j));
        map2.put("is_use_attr_ip", String.valueOf(z));
        map2.put("is_use_ipv6", String.valueOf(z2));
        map2.put("is_enable_ipv6", String.valueOf(this.isEnableIpv6));
        this.mCastMonitor.sendSourceEvent("nsd_get_device_info_result", map, map2, null);
        TeaEventTrack teaEventTrack = this.mTeaEventTrack;
        if (teaEventTrack != null) {
            if (!z3) {
                str3 = "failure";
            }
            teaEventTrack.trackMdnsGetDeviceInfo(str3, zEquals, j, z, z2, this.isEnableIpv6);
        }
    }
}
