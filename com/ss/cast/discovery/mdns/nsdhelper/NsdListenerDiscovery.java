package com.ss.cast.discovery.mdns.nsdhelper;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.config.Config;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.cast.discovery.mdns.NsdListener;
import com.ss.cast.discovery.mdns.NsdService;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class NsdListenerDiscovery implements NsdManager.DiscoveryListener {
    public NsdListener mClientListener;
    public Config mConfig;
    public String mListenerId;
    public CastLogger mLogger;
    public CastMonitor mMonitor;
    public final NsdHelper mNsdHelper;
    public int mResolvedCount;
    public String mServiceType;
    public TeaEventTrack mTeaEventTrack;

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public void onDiscoveryStarted(String str) throws JSONException {
        this.mLogger.i("NsdHelper.NsdListenerDiscovery", "onDiscoveryStarted");
        TeaEventTrack teaEventTrack = this.mTeaEventTrack;
        if (teaEventTrack != null) {
            teaEventTrack.trackMdnsDiscovery("success", "nsdmanager", "", "");
        }
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public void onDiscoveryStopped(String str) throws JSONException {
        this.mLogger.i("NsdHelper.NsdListenerDiscovery", "onDiscoveryStopped");
        TeaEventTrack teaEventTrack = this.mTeaEventTrack;
        if (teaEventTrack != null) {
            teaEventTrack.trackMdnsStopDiscovery("success", "nsdmanager", "", "");
        }
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public void onServiceFound(NsdServiceInfo nsdServiceInfo) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onServiceFound, serviceInfo:");
        sb.append(nsdServiceInfo);
        castLogger.i("NsdHelper.NsdListenerDiscovery", StringBuilderCache.release(sb));
        if (this.mClientListener != null) {
            this.mNsdHelper.onNsdServiceFound(nsdServiceInfo, this.mListenerId);
        }
        try {
            this.mMonitor.getSourceMonitor().trackBrowseEvent("nsdmanager", "Nsd_Service_Found", new NsdService(nsdServiceInfo, this.mConfig).toString());
            TeaEventTrack teaEventTrack = this.mTeaEventTrack;
            if (teaEventTrack != null) {
                teaEventTrack.trackMdnsServiceFound("nsdmanager");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.cas.dis.md.ns.NsdListenerDiscovery", "onServiceFound", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public void onServiceLost(NsdServiceInfo nsdServiceInfo) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onServiceLost, serviceName:");
        sb.append(nsdServiceInfo.getServiceName());
        castLogger.i("NsdHelper.NsdListenerDiscovery", StringBuilderCache.release(sb));
        NsdListener nsdListener = this.mClientListener;
        if (nsdListener != null) {
            nsdListener.onNsdServiceLost(new NsdService(nsdServiceInfo, this.mConfig));
        }
        try {
            this.mMonitor.getSourceMonitor().trackBrowseEvent("nsdmanager", "Nsd_Service_Lost", new NsdService(nsdServiceInfo, this.mConfig).toString());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.cas.dis.md.ns.NsdListenerDiscovery", "onServiceLost", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public void onStartDiscoveryFailed(String str, int i) throws JSONException {
        int i2 = i + 262144;
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStartDiscoveryFailed, serviceType:");
        sb.append(str);
        sb.append(", errorCode:");
        sb.append(i2);
        castLogger.i("NsdHelper.NsdListenerDiscovery", StringBuilderCache.release(sb));
        NsdListener nsdListener = this.mClientListener;
        if (nsdListener != null) {
            nsdListener.onNsdError("Starting service discovery failed!", i2, "android.net.nsd.NsdHelper.DiscoveryListener");
            this.mClientListener.onNsdDiscoveryFinished();
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errorCode", i2);
            jSONObject.put("serviceType", str);
            this.mMonitor.getSourceMonitor().trackBrowseEvent("nsdmanager", "Nsd_Service_Discovery_Failure", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            TeaEventTrack teaEventTrack = this.mTeaEventTrack;
            if (teaEventTrack != null) {
                teaEventTrack.trackMdnsDiscovery("failure", "nsdmanager", String.valueOf(2), String.valueOf(i2));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.cas.dis.md.ns.NsdListenerDiscovery", "onStartDiscoveryFailed", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public void onStopDiscoveryFailed(String str, int i) throws JSONException {
        int i2 = i + 262144;
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStopDiscoveryFailed, serviceType:");
        sb.append(str);
        sb.append(", errorCode:");
        sb.append(i2);
        castLogger.i("NsdHelper.NsdListenerDiscovery", StringBuilderCache.release(sb));
        NsdListener nsdListener = this.mClientListener;
        if (nsdListener != null) {
            nsdListener.onNsdError("Stopping service discovery failed!", i2, "android.net.nsd.NsdHelper.DiscoveryListener");
            this.mClientListener.onNsdDiscoveryFinished();
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errorCode", i2);
            jSONObject.put("serviceType", str);
            this.mMonitor.getSourceMonitor().trackBrowseEvent("nsdmanager", "Nsd_Service_Stop_Discovery_Failure", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            TeaEventTrack teaEventTrack = this.mTeaEventTrack;
            if (teaEventTrack != null) {
                teaEventTrack.trackMdnsStopDiscovery("failure", "nsdmanager", String.valueOf(1), String.valueOf(i2));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.cas.dis.md.ns.NsdListenerDiscovery", "onStopDiscoveryFailed", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public NsdListenerDiscovery(ContextManager.CastContext castContext, NsdHelper nsdHelper, NsdListener nsdListener, String str) {
        this.mNsdHelper = nsdHelper;
        this.mMonitor = ContextManager.getMonitor(castContext);
        this.mLogger = ContextManager.getLogger(castContext);
        this.mTeaEventTrack = ContextManager.getTeaEventTrack(castContext);
        this.mConfig = ContextManager.getConfigManager(castContext).getInitConfig();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NsdListenerDiscovery_");
        sb.append(System.identityHashCode(this));
        this.mListenerId = StringBuilderCache.release(sb);
        this.mClientListener = nsdListener;
        this.mServiceType = str;
    }
}
