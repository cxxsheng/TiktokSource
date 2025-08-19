package com.bytedance.pitaya.api;

import android.content.Context;
import com.bytedance.pitaya.api.PitayaProxy;
import com.bytedance.pitaya.api.bean.PTYProxySetting;
import com.bytedance.pitaya.api.feature.IPTYEventVerify;
import com.bytedance.pitaya.api.util.ContextContainer;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import com.ss.android.common.applog.GlobalEventCallback;
import com.ss.android.common.applog.TeaAgent;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class PitayaProxy implements ReflectionCall {
    public static final PitayaProxy INSTANCE = new PitayaProxy();
    public static final String TAG = "PTY-Proxy";
    public static volatile PitayaApplogProxy applogProxy;
    public static volatile IPTYEventVerify eventVerify;
    public static volatile boolean initOnce;
    public static volatile PTYProxySetting mSetting;

    public final IPTYEventVerify getEventVerify() {
        return eventVerify;
    }

    public final String getTAG() {
        return TAG;
    }

    @JvmStatic
    public static final int applogCacheSize() {
        PitayaApplogProxy pitayaApplogProxy = applogProxy;
        if (pitayaApplogProxy != null) {
            return pitayaApplogProxy.cacheSize();
        }
        return 0;
    }

    @JvmStatic
    public static final boolean isFeatureStoreProxyEnabled() {
        PTYProxySetting pTYProxySetting;
        if (!initOnce || (pTYProxySetting = mSetting) == null) {
            return false;
        }
        return pTYProxySetting.getFeatureStoreProxyEnabled();
    }

    public final void setEventVerify(IPTYEventVerify iPTYEventVerify) {
        eventVerify = iPTYEventVerify;
    }

    @JvmStatic
    public static final boolean isValidEvent(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IPTYEventVerify iPTYEventVerify = eventVerify;
        if (iPTYEventVerify != null) {
            return iPTYEventVerify.isValidEvent(eventName);
        }
        return false;
    }

    @JvmStatic
    public static final void processApplogCache(PTYApplogImplCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        PitayaApplogProxy pitayaApplogProxy = applogProxy;
        if (pitayaApplogProxy != null) {
            pitayaApplogProxy.storeCache(callback);
        }
        applogProxy = null;
    }

    @JvmStatic
    public static final void processApplogCacheOptimized(long j) {
        PitayaApplogProxy pitayaApplogProxy = applogProxy;
        if (pitayaApplogProxy != null) {
            pitayaApplogProxy.storeCacheOptimized(j);
        }
        applogProxy = null;
    }

    @JvmStatic
    public static final void onAppLogEvent(String eventName, String str) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        PitayaApplogProxy pitayaApplogProxy = applogProxy;
        if (pitayaApplogProxy != null) {
            pitayaApplogProxy.onEvent(eventName, str);
        }
    }

    @JvmStatic
    public static final void onAppLogEvent(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        PitayaApplogProxy pitayaApplogProxy = applogProxy;
        if (pitayaApplogProxy != null) {
            pitayaApplogProxy.onEvent(eventName, jSONObject);
        }
    }

    @JvmStatic
    public static final boolean init(Context context, PTYProxySetting setting) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(setting, "setting");
        synchronized (INSTANCE) {
            if (initOnce) {
                return false;
            }
            initOnce = true;
            ContextContainer.INSTANCE.setContext(context);
            mSetting = setting;
            if (setting.getApplogProxyEnabled()) {
                applogProxy = new PitayaApplogProxy();
                PitayaApplogProxy pitayaApplogProxy = applogProxy;
                if (pitayaApplogProxy != null) {
                    boolValueOf = Boolean.valueOf(pitayaApplogProxy.init(setting));
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                    applogProxy = null;
                } else {
                    eventVerify = applogProxy;
                    if (!setting.getProvideAppLog()) {
                        TeaAgent.registerGlobalEventCallback(new GlobalEventCallback() { // from class: X.0iig
                            @Override // com.ss.android.common.applog.GlobalEventCallback
                            public final void onEvent(String str, String str2, String str3, long j, long j2, boolean z, String str4) {
                                PitayaProxy.init$lambda$2(str, str2, str3, j, j2, z, str4);
                            }
                        });
                        return true;
                    }
                }
            }
            return true;
        }
    }

    public static final void init$lambda$2(String str, String str2, String str3, long j, long j2, boolean z, String str4) {
        PitayaApplogProxy pitayaApplogProxy;
        if (str2 != null && (pitayaApplogProxy = applogProxy) != null) {
            pitayaApplogProxy.onEvent(str2, str4);
        }
    }
}
