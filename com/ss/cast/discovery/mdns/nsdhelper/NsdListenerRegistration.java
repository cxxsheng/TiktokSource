package com.ss.cast.discovery.mdns.nsdhelper;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import com.GlobalProxyLancet;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Logger;
import com.byted.cast.common.TeaEventTrack;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.cast.discovery.mdns.NsdListener;
import com.ss.cast.discovery.mdns.NsdService;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class NsdListenerRegistration implements NsdManager.RegistrationListener {
    public NsdListener mClientListener;
    public String mListenerId;
    public final NsdHelper mNsdHelper;
    public TeaEventTrack mTeaEventTrack;

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public void onServiceRegistered(NsdServiceInfo nsdServiceInfo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onServiceRegistered, serviceName:");
        sb.append(nsdServiceInfo.getServiceName());
        Logger.i("NsdHelper.NsdListenerRegistration", StringBuilderCache.release(sb));
        NsdListener nsdListener = this.mClientListener;
        if (nsdListener != null) {
            nsdListener.onNsdRegistered(new NsdService(nsdServiceInfo, this.mNsdHelper.getConfig()));
        }
        try {
            ContextManager.getMonitor(null).sendCustomEvent("nsdmanager", "Nsd_Service_Register_Success", new NsdService(nsdServiceInfo, this.mNsdHelper.getConfig()).toString());
            trackMdnsRegisterEvent("success", "", "");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.cas.dis.md.ns.NsdListenerRegistration", "onServiceRegistered", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public void onServiceUnregistered(NsdServiceInfo nsdServiceInfo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onServiceUnregistered, serviceName:");
        sb.append(nsdServiceInfo.getServiceName());
        Logger.i("NsdHelper.NsdListenerRegistration", StringBuilderCache.release(sb));
        NsdListener nsdListener = this.mClientListener;
        if (nsdListener != null) {
            nsdListener.onNsdUnRegistered(new NsdService(nsdServiceInfo, this.mNsdHelper.getConfig()));
        }
        try {
            ContextManager.getMonitor(null).sendCustomEvent("nsdmanager", "Nsd_Service_Unregistered", new NsdService(nsdServiceInfo, this.mNsdHelper.getConfig()).toString());
            trackMdnsUnregisterEvent("success", "", "");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.cas.dis.md.ns.NsdListenerRegistration", "onServiceUnregistered", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public void onRegistrationFailed(NsdServiceInfo nsdServiceInfo, int i) throws JSONException {
        int i2 = i + 262144;
        Logger.i("NsdHelper.NsdListenerRegistration", "onRegistrationFailed, errorCode:" + i2);
        NsdListener nsdListener = this.mClientListener;
        if (nsdListener != null) {
            nsdListener.onNsdError("Service registration failed!", 282151, "android.net.nsd.NsdManager.RegistrationListener");
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errorCode", i2);
            jSONObject.put("serviceInfo", nsdServiceInfo);
            ContextManager.getMonitor(null).sendCustomEvent("nsdmanager", "Nsd_Service_Register_Failure", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            trackMdnsRegisterEvent("failure", String.valueOf(3), String.valueOf(i2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.cas.dis.md.ns.NsdListenerRegistration", "onRegistrationFailed", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public void onUnregistrationFailed(NsdServiceInfo nsdServiceInfo, int i) throws JSONException {
        int i2 = i + 262144;
        Logger.i("NsdHelper.NsdListenerRegistration", "onUnregistrationFailed, errorCode:" + i2);
        NsdListener nsdListener = this.mClientListener;
        if (nsdListener != null) {
            nsdListener.onNsdError("Service unregistration failed!", i2, "android.net.nsd.NsdManager.RegistrationListener");
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errorCode", i2);
            jSONObject.put("serviceInfo", nsdServiceInfo);
            ContextManager.getMonitor(null).sendCustomEvent("nsdmanager", "Nsd_Service_Unregister_Failure", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            trackMdnsUnregisterEvent("failure", String.valueOf(2), String.valueOf(i2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.cas.dis.md.ns.NsdListenerRegistration", "onUnregistrationFailed", "java/lang/Exception", ProfileManager.VERSION);
        }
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

    public NsdListenerRegistration(NsdHelper nsdHelper, NsdListener nsdListener, TeaEventTrack teaEventTrack) {
        this.mNsdHelper = nsdHelper;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NsdListenerRegistration_");
        sb.append(System.identityHashCode(this));
        this.mListenerId = StringBuilderCache.release(sb);
        this.mClientListener = nsdListener;
        this.mTeaEventTrack = teaEventTrack;
    }
}
