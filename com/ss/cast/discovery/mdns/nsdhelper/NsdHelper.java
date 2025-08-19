package com.ss.cast.discovery.mdns.nsdhelper;

import O.O;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.Constants;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.StringUtil;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.api.ILibraryLoader;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.threadpool.CastThreadExecutorsUtils;
import com.byted.cast.common.threadpool.CastThreadFactory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.cast.discovery.mdns.BuriPointInfo;
import com.ss.cast.discovery.mdns.DiscoveryTimer;
import com.ss.cast.discovery.mdns.INsdHelper;
import com.ss.cast.discovery.mdns.NsdListener;
import com.ss.cast.discovery.mdns.NsdService;
import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class NsdHelper implements INsdHelper, DiscoveryTimer.OnTimeoutListener {
    public static NsdManager mNsdManager;
    public static WifiManager.MulticastLock wifiLock;
    public final ContextManager.CastContext mCastContext;
    public Config mConfig;
    public Handler mHandler;
    public String mLinkName;
    public CastLogger mLogger;
    public CastMonitor mMonitor;
    public NsdListener mNsdListener;
    public TeaEventTrack mTeaEventTrack;
    public static final ExecutorService sExecutor = CastThreadExecutorsUtils.newSingleThreadExecutor(new CastThreadFactory("NsdHelper"));
    public static final Object mLock = new Object();
    public static boolean bLocked = false;
    public static final Object sMultiCastAcquireLock = new Object();
    public final Object mServiceLock = new Object();
    public long mDiscoveryTimeout = 15;
    public final Object mDiscoveryLock = new Object();
    public Map<String, BuriPointInfo> mBuriPointInfos = new ConcurrentHashMap();
    public Map<String, NsdListenerRegistration> mRegistrationListeners = new ConcurrentHashMap();
    public Map<String, NsdListenerDiscovery> mDiscoveryListeners = new ConcurrentHashMap();
    public Map<String, NsdListenerResolve> mResolveListeners = new ConcurrentHashMap();
    public boolean mLogEnabled = false;
    public DiscoveryTimer mDiscoveryTimer = new DiscoveryTimer(this, this.mDiscoveryTimeout);

    @Override // com.ss.cast.discovery.mdns.INsdHelper
    public int getNsdHelperType() {
        return 1;
    }

    @Override // com.ss.cast.discovery.mdns.DiscoveryTimer.OnTimeoutListener
    public void onNsdDiscoveryTimeout() {
    }

    @Override // com.ss.cast.discovery.mdns.INsdHelper
    public final /* synthetic */ void setLibraryLoader(ILibraryLoader iLibraryLoader) {
        INsdHelper.CC.$default$setLibraryLoader(this, iLibraryLoader);
    }

    @Override // com.ss.cast.discovery.mdns.INsdHelper
    public void setNsdListener(NsdListener nsdListener) {
    }

    public Config getConfig() {
        return this.mConfig;
    }

    public boolean isLogEnabled() {
        return this.mLogEnabled;
    }

    public void finalize() throws Throwable {
        Object obj = mLock;
        synchronized (obj) {
            obj.notify();
        }
        super.finalize();
    }

    @Override // com.ss.cast.discovery.mdns.INsdHelper
    public void setLogEnabled(boolean z) {
        this.mLogEnabled = z;
    }

    /* loaded from: classes19.dex */
    public class NsdHandler extends TransmitHandler {
        public WeakReference<NsdHelper> mNsdHelper;

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_ss_cast_discovery_mdns_nsdhelper_NsdHelper$NsdHandler_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public void com_ss_cast_discovery_mdns_nsdhelper_NsdHelper$NsdHandler_fork_by_async_handleMessage(Message message) {
            if (this.mNsdHelper.get() == null) {
            }
        }

        public NsdHandler(WeakReference<NsdHelper> weakReference, Looper looper) {
            super(looper);
            this.mNsdHelper = weakReference;
        }
    }

    @Override // com.ss.cast.discovery.mdns.INsdHelper
    public void setDiscoveryTimeout(int i) {
        if (i >= 0) {
            if (i == 0) {
                this.mDiscoveryTimeout = 2147483647L;
            } else {
                this.mDiscoveryTimeout = i;
            }
            DiscoveryTimer discoveryTimer = this.mDiscoveryTimer;
            if (discoveryTimer != null) {
                discoveryTimer.timeout(this.mDiscoveryTimeout);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Timeout has to be greater or equal 0!");
    }

    private void ensureNsdManagerInitialized(NsdListener nsdListener) throws JSONException {
        boolean z;
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ensureNsdManagerInitialized: mNsdManager is null: ");
        if (mNsdManager == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        castLogger.i("NsdHelper", StringBuilderCache.release(sb));
        if (mNsdManager == null) {
            try {
                mNsdManager = (NsdManager) Constants.sAppContext.getSystemService("servicediscovery");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.cas.dis.md.ns.nsd", "ensnsmanini2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("NsdManager: getSystemService error: ");
                sb2.append(e.getMessage());
                onError(nsdListener, 272145, StringBuilderCache.release(sb2));
            }
        }
    }

    private void handleBuriPointInfo(NsdServiceInfo nsdServiceInfo) {
        String string = new NsdService(nsdServiceInfo, this.mConfig).toString();
        this.mLogger.d("NsdHelper", "onNsdServiceResolved:" + string + ", buri size:" + this.mBuriPointInfos.size());
        String serviceType = nsdServiceInfo.getServiceType();
        if (!serviceType.endsWith(".")) {
            serviceType = serviceType.concat(".");
        }
        if (serviceType.startsWith(".")) {
            serviceType = serviceType.substring(1);
        }
        for (Map.Entry<String, BuriPointInfo> entry : this.mBuriPointInfos.entrySet()) {
            this.mLogger.d("NsdHelper", "onNsdServiceResolved, key:" + entry.getKey() + ", value:" + entry.getValue());
        }
        BuriPointInfo buriPointInfo = this.mBuriPointInfos.get(serviceType);
        this.mLogger.i("NsdHelper", "onNsdServiceResolved, buriPointInfo:" + buriPointInfo + ", serviceType:" + serviceType);
        if (buriPointInfo != null && buriPointInfo.browseStarted && !buriPointInfo.resultFound) {
            buriPointInfo.resultFound = true;
            this.mLogger.d("NsdHelper", "sendCustomEvent, onNsdServiceResolved");
            try {
                this.mMonitor.getSourceMonitor().trackBrowseEvent("nsdmanager", "Nsd_Service_Resolved", string);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.cas.dis.md.ns.nsd", "hbur1poi1i", "java/lang/Exception", ProfileManager.VERSION);
            }
            try {
                this.mMonitor.getSourceMonitor().trackBrowseEvent("nsdmanager", "Nsd_Service_Resolved_Ext", string);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.cas.dis.md.ns.nsd", "hbur1poi1i", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.mLogger.d("NsdHelper", "already found one, send NSD_SERVICE_RESOLVED_EXT");
        }
    }

    @Override // com.ss.cast.discovery.mdns.INsdHelper
    public void stopDiscovery(final String str) {
        final NsdListenerDiscovery nsdListenerDiscovery = this.mDiscoveryListeners.get(str);
        if (nsdListenerDiscovery == null) {
            this.mLogger.w("NsdHelper", "stopDiscovery, disListener is null");
            return;
        }
        this.mDiscoveryTimer.cancel();
        String str2 = nsdListenerDiscovery.mServiceType;
        BuriPointInfo buriPointInfo = this.mBuriPointInfos.get(str2);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopDiscovery, buriInfo:");
        sb.append(buriPointInfo);
        castLogger.i("NsdHelper", StringBuilderCache.release(sb));
        this.mBuriPointInfos.remove(str2);
        try {
            this.mMonitor.getSourceMonitor().trackBrowseEvent("nsdmanager", "Nsd_Stop_Discovery", str2);
            TeaEventTrack teaEventTrack = this.mTeaEventTrack;
            if (teaEventTrack != null) {
                teaEventTrack.trackMdnsStopDiscovery("start", "nsdmanager", "", "");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.cas.dis.md.ns.nsd", "stodis6", "java/lang/Exception", ProfileManager.VERSION);
        }
        sExecutor.submit(new Runnable() { // from class: X.1BcE
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$stopDiscovery$3(nsdListenerDiscovery, str);
            }
        });
        synchronized (sMultiCastAcquireLock) {
            WifiManager.MulticastLock multicastLock = wifiLock;
            if (multicastLock != null && bLocked) {
                try {
                    bLocked = false;
                    multicastLock.release();
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.cas.dis.md.ns.nsd", "stodis6", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    NsdListener nsdListener = nsdListenerDiscovery.mClientListener;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("release wifi lock error: stopDiscovery: ");
                    sb2.append(e2.getMessage());
                    onError(nsdListener, 272150, StringBuilderCache.release(sb2));
                }
            }
        }
        Object obj = mLock;
        synchronized (obj) {
            obj.notify();
        }
        Handler handler = this.mHandler;
        if (handler != null) {
            QmiHandler.removeCallbacksAndMessages2(handler, null);
        }
    }

    @Override // com.ss.cast.discovery.mdns.INsdHelper
    public void unregisterService(final String str) throws JSONException {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unregisterService, listenerId:");
        sb.append(str);
        castLogger.i("NsdHelper", StringBuilderCache.release(sb));
        trackMdnsUnregisterEvent("start", "", "");
        try {
            this.mMonitor.getSourceMonitor().trackBrowseEvent("nsdmanager", "Nsd_Unregister_Service", str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.cas.dis.md.ns.nsd", "unr1ser", "java/lang/Exception", ProfileManager.VERSION);
        }
        final NsdListenerRegistration nsdListenerRegistration = this.mRegistrationListeners.get(str);
        if (nsdListenerRegistration != null) {
            sExecutor.submit(new Runnable() { // from class: X.1BcD
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.a.lambda$unregisterService$1(nsdListenerRegistration, str);
                }
            });
        }
        synchronized (sMultiCastAcquireLock) {
            WifiManager.MulticastLock multicastLock = wifiLock;
            if (multicastLock != null && bLocked) {
                try {
                    multicastLock.release();
                    bLocked = false;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.cas.dis.md.ns.nsd", "unr1ser", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    if (nsdListenerRegistration != null) {
                        NsdListener nsdListener = nsdListenerRegistration.mClientListener;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("release wifi lock error: unregister service: ");
                        sb2.append(th.getMessage());
                        onError(nsdListener, 272148, StringBuilderCache.release(sb2));
                    }
                }
            }
        }
    }

    @Override // com.ss.cast.discovery.mdns.INsdHelper
    public void stopDiscovery(ContextManager.CastContext castContext, String str) {
        stopDiscovery(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopDiscovery$3(NsdListenerDiscovery nsdListenerDiscovery, String str) {
        synchronized (this.mDiscoveryLock) {
            try {
                mNsdManager.stopServiceDiscovery(nsdListenerDiscovery);
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.s.cas.dis.md.ns.nsd", "lam75dis27", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                this.mLogger.w("NsdHelper", "stopDiscovery error:" + e);
            }
            NsdListener nsdListener = nsdListenerDiscovery.mClientListener;
            if (nsdListener != null) {
                nsdListener.onNsdDiscoveryFinished();
            }
            this.mDiscoveryListeners.remove(str);
        }
    }

    public void onNsdServiceFound(NsdServiceInfo nsdServiceInfo, String str) {
        NsdListener nsdListener;
        DiscoveryTimer discoveryTimer = this.mDiscoveryTimer;
        if (discoveryTimer != null) {
            discoveryTimer.reset();
        }
        NsdListenerDiscovery nsdListenerDiscovery = this.mDiscoveryListeners.get(str);
        if (nsdListenerDiscovery != null && (nsdListener = nsdListenerDiscovery.mClientListener) != null) {
            nsdListener.onNsdServiceFound(new NsdService(nsdServiceInfo, this.mConfig));
            handleFoundService(nsdServiceInfo, nsdListener, str, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$unregisterService$1(NsdListenerRegistration nsdListenerRegistration, String str) throws JSONException {
        try {
            synchronized (this.mServiceLock) {
                NsdManager nsdManager = mNsdManager;
                if (nsdManager != null) {
                    nsdManager.unregisterService(nsdListenerRegistration);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.cas.dis.md.ns.nsd", "lam140ser14", "java/lang/Exception", ProfileManager.VERSION);
            this.mLogger.w("NsdHelper", "unregisterService:" + e);
            trackMdnsUnregisterEvent("failure", String.valueOf(1), e.toString());
        }
        this.mRegistrationListeners.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onNsdResolveFailed$5(NsdServiceInfo nsdServiceInfo, NsdListenerResolve nsdListenerResolve, String str) {
        handleFoundService(nsdServiceInfo, nsdListenerResolve.mClientListener, str, true);
    }

    private void trackMdnsRegisterEvent(String str, String str2, String str3) throws JSONException {
        TeaEventTrack teaEventTrack = this.mTeaEventTrack;
        if (teaEventTrack != null) {
            teaEventTrack.trackMdnsRegisterEvent(str, "nsdmanager", str2, str3);
        }
    }

    private void trackMdnsUnregisterEvent(String str, String str2, String str3) throws JSONException {
        TeaEventTrack teaEventTrack = this.mTeaEventTrack;
        if (teaEventTrack != null) {
            teaEventTrack.trackMdnsUnregisterEvent(str, "nsdmanager", str2, str3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerService$0(NsdListener nsdListener, NsdServiceInfo nsdServiceInfo, NsdListenerRegistration nsdListenerRegistration) {
        synchronized (this.mServiceLock) {
            ensureNsdManagerInitialized(nsdListener);
            NsdManager nsdManager = mNsdManager;
            if (nsdManager != null) {
                nsdManager.registerService(nsdServiceInfo, 1, nsdListenerRegistration);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startDiscovery$2(NsdListener nsdListener, String str, NsdListenerDiscovery nsdListenerDiscovery) {
        synchronized (this.mDiscoveryLock) {
            ensureNsdManagerInitialized(nsdListener);
            NsdManager nsdManager = mNsdManager;
            if (nsdManager != null) {
                nsdManager.discoverServices(str, 1, nsdListenerDiscovery);
            }
        }
    }

    private void onError(NsdListener nsdListener, int i, String str) throws JSONException {
        this.mLogger.e("NsdHelper", "errorCode:" + i + ", errorMsg:" + str);
        if (nsdListener != null) {
            nsdListener.onNsdError(str, i, "NsdHelper");
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errorCode", i);
            jSONObject.put("errorMsg", str);
            jSONObject.put("serviceInfo", "");
            this.mMonitor.getSourceMonitor().trackBrowseEvent("nsdmanager", "Nsd_onError", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.cas.dis.md.ns.nsd", "oer", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.cast.discovery.mdns.INsdHelper
    public String startDiscovery(final String str, String str2, final NsdListener nsdListener) {
        try {
            this.mMonitor.getSourceMonitor().trackBrowseEvent("nsdmanager", "Nsd_Start_Discovery", String.format(Locale.SIMPLIFIED_CHINESE, "name:%s, type:%s", str2, str));
            TeaEventTrack teaEventTrack = this.mTeaEventTrack;
            if (teaEventTrack != null) {
                teaEventTrack.trackMdnsDiscovery("start", "nsdmanager", "", "");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.cas.dis.md.ns.nsd", "stdis6", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.mBuriPointInfos.put(str, new BuriPointInfo(str, true, false));
        this.mLogger.i("NsdHelper", "startDiscovery, type:" + str + ", name:" + str2 + ", buri size:" + this.mBuriPointInfos.size());
        this.mDiscoveryTimer.start();
        synchronized (sMultiCastAcquireLock) {
            WifiManager.MulticastLock multicastLock = wifiLock;
            if (multicastLock != null && !bLocked) {
                try {
                    multicastLock.acquire();
                    bLocked = true;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.cas.dis.md.ns.nsd", "stdis6", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("acquire wifi lock error: startDiscovery: ");
                    sb.append(th.getMessage());
                    onError(nsdListener, 272149, StringBuilderCache.release(sb));
                    TeaEventTrack teaEventTrack2 = this.mTeaEventTrack;
                    if (teaEventTrack2 != null) {
                        teaEventTrack2.trackMdnsDiscovery("failure", "nsdmanager", String.valueOf(1), "");
                    }
                    return null;
                }
            }
        }
        final NsdListenerDiscovery nsdListenerDiscovery = new NsdListenerDiscovery(this.mCastContext, this, nsdListener, str);
        this.mDiscoveryListeners.put(nsdListenerDiscovery.mListenerId, nsdListenerDiscovery);
        sExecutor.submit(new Runnable() { // from class: X.1BcC
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$startDiscovery$2(nsdListener, str, nsdListenerDiscovery);
            }
        });
        return nsdListenerDiscovery.mListenerId;
    }

    public static NsdHelper createInstance(Context context, ContextManager.CastContext castContext, NsdListener nsdListener, String str) {
        return new NsdHelper(context, castContext, nsdListener, str);
    }

    @Override // com.ss.cast.discovery.mdns.INsdHelper
    public String startDiscovery(ContextManager.CastContext castContext, String str, String str2, NsdListener nsdListener) {
        return startDiscovery(str, str2, nsdListener);
    }

    private void handleFoundService(final NsdServiceInfo nsdServiceInfo, final NsdListener nsdListener, final String str, final boolean z) {
        sExecutor.submit(new Runnable() { // from class: X.1BcA
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$handleFoundService$4(nsdServiceInfo, z, nsdListener, str);
            }
        });
    }

    public void onNsdServiceResolved(NsdServiceInfo nsdServiceInfo, String str, String str2, boolean z) {
        Object obj = mLock;
        synchronized (obj) {
            obj.notify();
        }
        NsdListenerResolve nsdListenerResolve = this.mResolveListeners.get(str);
        if (nsdListenerResolve == null) {
            this.mLogger.w("NsdHelper", "onNsdServiceResolved, resolveListener is null");
            TeaEventTrack teaEventTrack = this.mTeaEventTrack;
            if (teaEventTrack != null) {
                teaEventTrack.trackMdnsResolve("failure", "nsdmanager", String.valueOf(2), "", z);
                return;
            }
            return;
        }
        NsdListenerDiscovery nsdListenerDiscovery = this.mDiscoveryListeners.get(str2);
        if (nsdListenerDiscovery != null) {
            nsdListenerDiscovery.mResolvedCount = 0;
        }
        handleBuriPointInfo(nsdServiceInfo);
        DiscoveryTimer discoveryTimer = this.mDiscoveryTimer;
        if (discoveryTimer != null) {
            discoveryTimer.reset();
        }
        NsdListener nsdListener = nsdListenerResolve.mClientListener;
        if (nsdListener != null) {
            nsdListener.onNsdServiceResolved(new NsdService(nsdServiceInfo, this.mConfig));
            TeaEventTrack teaEventTrack2 = this.mTeaEventTrack;
            if (teaEventTrack2 != null) {
                teaEventTrack2.trackMdnsResolve("success", "nsdmanager", "", "", z);
            }
        } else {
            TeaEventTrack teaEventTrack3 = this.mTeaEventTrack;
            if (teaEventTrack3 != null) {
                teaEventTrack3.trackMdnsResolve("failure", "nsdmanager", String.valueOf(3), "", z);
            }
        }
        this.mResolveListeners.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleFoundService$4(NsdServiceInfo nsdServiceInfo, boolean z, NsdListener nsdListener, String str) {
        try {
            this.mMonitor.getSourceMonitor().trackBrowseEvent("nsdmanager", "Nsd_Start_Resolve", nsdServiceInfo.toString());
            TeaEventTrack teaEventTrack = this.mTeaEventTrack;
            if (teaEventTrack != null) {
                teaEventTrack.trackMdnsResolve("start", "nsdmanager", "", "", z);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.cas.dis.md.ns.nsd", "lam1fouser10", "java/lang/Exception", ProfileManager.VERSION);
        }
        Object obj = mLock;
        synchronized (obj) {
            NsdListenerResolve nsdListenerResolve = new NsdListenerResolve(this.mCastContext, this, nsdListener, str, z);
            this.mResolveListeners.put(nsdListenerResolve.mListenerId, nsdListenerResolve);
            NsdManager nsdManager = mNsdManager;
            if (nsdManager != null) {
                nsdManager.resolveService(nsdServiceInfo, nsdListenerResolve);
            }
            try {
                obj.wait(1000L);
            } catch (InterruptedException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.cas.dis.md.ns.nsd", "lam1fouser10", "java/lang/InterruptedException", ProfileManager.VERSION);
                ThreadMethodProxy.currentThread().interrupt();
            }
        }
        this.mLogger.i("NsdHelper", O.C("finished resolving service name:", nsdServiceInfo.getServiceName(), ", type:", nsdServiceInfo.getServiceType(), ", port:", Integer.valueOf(nsdServiceInfo.getPort()), "..."));
    }

    public NsdHelper(Context context, ContextManager.CastContext castContext, NsdListener nsdListener, String str) {
        String[] strArr;
        this.mLinkName = "";
        this.mNsdListener = nsdListener;
        this.mCastContext = castContext;
        this.mMonitor = ContextManager.getMonitor(castContext);
        this.mLogger = ContextManager.getLogger(castContext);
        this.mTeaEventTrack = ContextManager.getTeaEventTrack(castContext);
        this.mConfig = ContextManager.getConfigManager(castContext).getInitConfig();
        if (this.mHandler == null) {
            NsdHandler nsdHandler = new NsdHandler(new WeakReference(this), Dispatcher.getInstance().getByteCastThreadLooper());
            QmiHandler.setName2(nsdHandler, "NsdHelper_<init>_mHandler");
            this.mHandler = nsdHandler;
        }
        synchronized (sMultiCastAcquireLock) {
            try {
                strArr = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 4096).requestedPermissions;
            } catch (PackageManager.NameNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.cas.dis.md.ns.nsd", "<i", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get multicast lock failed:");
                sb.append(e.getMessage());
                onError(nsdListener, 272151, StringBuilderCache.release(sb));
            }
            if (strArr != null && strArr.length > 0) {
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    if (!"android.permission.CHANGE_WIFI_MULTICAST_STATE".equals(strArr[i])) {
                        i++;
                    } else if (wifiLock == null) {
                        WifiManager.MulticastLock multicastLockCreateMulticastLock = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).createMulticastLock("localWifi");
                        wifiLock = multicastLockCreateMulticastLock;
                        multicastLockCreateMulticastLock.setReferenceCounted(true);
                    }
                }
            }
        }
        if (mNsdManager == null) {
            mNsdManager = (NsdManager) context.getSystemService("servicediscovery");
        }
        this.mLinkName = str;
    }

    public void onNsdResolveFailed(final NsdServiceInfo nsdServiceInfo, String str, final String str2, int i, boolean z) {
        Object obj = mLock;
        synchronized (obj) {
            obj.notify();
        }
        final NsdListenerResolve nsdListenerResolve = this.mResolveListeners.get(str);
        if (nsdListenerResolve == null) {
            this.mLogger.w("NsdHelper", "onNsdResolveFailed, resolveListener is null");
            TeaEventTrack teaEventTrack = this.mTeaEventTrack;
            if (teaEventTrack != null) {
                teaEventTrack.trackMdnsResolve("failure", "nsdmanager", String.valueOf(2), String.valueOf(i), z);
                return;
            }
            return;
        }
        NsdListenerDiscovery nsdListenerDiscovery = this.mDiscoveryListeners.get(str2);
        if (nsdListenerDiscovery != null) {
            int i2 = nsdListenerDiscovery.mResolvedCount + 1;
            nsdListenerDiscovery.mResolvedCount = i2;
            if (i2 > 4) {
                nsdListenerDiscovery.mResolvedCount = 0;
                this.mResolveListeners.remove(str);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("errorCode", i);
                    jSONObject.put("serviceInfo", nsdServiceInfo);
                    this.mMonitor.getSourceMonitor().trackBrowseEvent("nsdmanager", "Nsd_Service_Resolve_Failure", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    TeaEventTrack teaEventTrack2 = this.mTeaEventTrack;
                    if (teaEventTrack2 != null) {
                        teaEventTrack2.trackMdnsResolve("failure", "nsdmanager", String.valueOf(1), String.valueOf(i), z);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.cas.dis.md.ns.nsd", "onsres5fai", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
            }
            this.mResolveListeners.remove(str);
            this.mHandler.postDelayed(new Runnable() { // from class: X.1BcB
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onNsdResolveFailed$5(nsdServiceInfo, nsdListenerResolve, str2);
                }
            }, 200L);
        }
    }

    @Override // com.ss.cast.discovery.mdns.INsdHelper
    public String registerService(String str, String str2, int i, Map<String, String> map, final NsdListener nsdListener) throws JSONException {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerService, serviceType:");
        sb.append(str2);
        sb.append(", attrs:");
        sb.append(StringUtil.transMapToString(map));
        castLogger.i("NsdHelper", StringBuilderCache.release(sb));
        trackMdnsRegisterEvent("start", "", "");
        if (TextUtils.isEmpty(str)) {
            onError(nsdListener, 272146, "service name cannot empty");
            trackMdnsRegisterEvent("failure", String.valueOf(1), "");
            return null;
        }
        try {
            this.mMonitor.getSourceMonitor().trackBrowseEvent("nsdmanager", "Nsd_Register_Service", String.format(Locale.SIMPLIFIED_CHINESE, "name:%s, type:%s, port:%d, attrs:%s", str, str2, Integer.valueOf(i), StringUtil.transMapToString(map)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.cas.dis.md.ns.nsd", "regser", "java/lang/Exception", ProfileManager.VERSION);
        }
        synchronized (sMultiCastAcquireLock) {
            WifiManager.MulticastLock multicastLock = wifiLock;
            if (multicastLock != null && !bLocked) {
                try {
                    multicastLock.acquire();
                    bLocked = true;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.cas.dis.md.ns.nsd", "regser", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("acquire wifi lock error: register service: ");
                    sb2.append(th.getMessage());
                    onError(nsdListener, 272147, StringBuilderCache.release(sb2));
                    trackMdnsRegisterEvent("failure", String.valueOf(2), "");
                    return null;
                }
            }
        }
        final NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
        nsdServiceInfo.setServiceName(str);
        nsdServiceInfo.setServiceType(str2);
        nsdServiceInfo.setPort(i);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            nsdServiceInfo.setAttribute(entry.getKey(), entry.getValue());
        }
        final NsdListenerRegistration nsdListenerRegistration = new NsdListenerRegistration(this, nsdListener, this.mTeaEventTrack);
        this.mRegistrationListeners.put(nsdListenerRegistration.mListenerId, nsdListenerRegistration);
        CastLogger castLogger2 = this.mLogger;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("registerService, regInfo:");
        sb3.append(new NsdService(nsdServiceInfo, this.mConfig));
        castLogger2.i("NsdHelper", StringBuilderCache.release(sb3));
        sExecutor.submit(new Runnable() { // from class: X.1Bc9
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$registerService$0(nsdListener, nsdServiceInfo, nsdListenerRegistration);
            }
        });
        return nsdListenerRegistration.mListenerId;
    }
}
