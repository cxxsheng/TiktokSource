package com.ss.android.ugc.aweme.fe.base;

import X.C1546420qEf;
import X.C1555040qSZ;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public abstract class BaseCommonJavaMethod implements IJavaMethod, ByteXGenericLifecycleObserver {
    public WeakReference<Context> mContextRef;
    public IESJsBridge mJsBridge;
    public WeakReference<C1546420qEf> mProviderFactoryRef;

    /* loaded from: classes13.dex */
    public interface IReturn {
        void onFailed(int i, String str);

        void onRawSuccess(JSONObject jSONObject);

        void onSuccess(Object obj);

        void onSuccess(Object obj, int i, String str);
    }

    public abstract void handle(JSONObject jSONObject, IReturn iReturn);

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public BaseCommonJavaMethod() {
    }

    public C1546420qEf getProviderFactory() {
        WeakReference<C1546420qEf> weakReference = this.mProviderFactoryRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public Context getActContext() {
        WeakReference<Context> weakReference = this.mContextRef;
        if (weakReference == null) {
            return null;
        }
        Activity activity = ViewUtils.getActivity(weakReference.get());
        if (activity == null) {
            return this.mContextRef.get();
        }
        return activity;
    }

    public C1555040qSZ getMonitorSession() {
        C1546420qEf providerFactory = getProviderFactory();
        if (providerFactory != null) {
            return (C1555040qSZ) providerFactory.LIZ(C1555040qSZ.class);
        }
        return null;
    }

    public BaseCommonJavaMethod attach(WeakReference<Context> weakReference) {
        this.mContextRef = weakReference;
        return this;
    }

    public BaseCommonJavaMethod(IESJsBridge iESJsBridge) {
        this.mJsBridge = iESJsBridge;
    }

    public BaseCommonJavaMethod attach(C1546420qEf c1546420qEf) {
        if (c1546420qEf != null) {
            this.mProviderFactoryRef = new WeakReference<>(c1546420qEf);
        }
        return this;
    }

    public Context getActContext(WeakReference<Context> weakReference) {
        if (weakReference == null) {
            return null;
        }
        Activity activity = ViewUtils.getActivity(weakReference.get());
        if (activity == null) {
            return weakReference.get();
        }
        return activity;
    }

    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObject2 = jsMsg.params;
            if (jSONObject2 != null) {
                jSONObject2.put("func", jsMsg.func);
                jSONObject2.put("permissionGroup", jsMsg.permissionGroup);
            }
            final String str = jsMsg.callback_id;
            jsMsg.needCallback = false;
            final String str2 = jsMsg.iFrameUrl;
            handle(jSONObject2, new IReturn() { // from class: X.0Kw6
                @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn
                public final void onRawSuccess(JSONObject jSONObject3) throws JSONException {
                    if (this.LIZJ.mJsBridge != null) {
                        if (!TextUtils.isEmpty(str2)) {
                            this.LIZJ.mJsBridge.invokeJsCallbackToIFrame(str2, str, jSONObject3);
                        } else {
                            this.LIZJ.mJsBridge.invokeJsCallback(str, jSONObject3);
                        }
                    }
                }

                @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn
                public final void onSuccess(Object obj) throws JSONException {
                    if (this.LIZJ.mJsBridge != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        try {
                            jSONObject3.put("code", 1);
                            jSONObject3.put("data", obj);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.ba.BaseCommonJavaMethod$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        if (!TextUtils.isEmpty(str2)) {
                            this.LIZJ.mJsBridge.invokeJsCallbackToIFrame(str2, str, jSONObject3);
                        } else {
                            this.LIZJ.mJsBridge.invokeJsCallback(str, jSONObject3);
                        }
                    }
                }

                @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn
                public final void onFailed(int i, String str3) throws JSONException {
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        jSONObject3.put("code", i);
                        jSONObject3.put("msg", str3);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.ba.BaseCommonJavaMethod$1", "ofai", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        this.LIZJ.mJsBridge.invokeJsCallbackToIFrame(str2, str, jSONObject3);
                    } else {
                        this.LIZJ.mJsBridge.invokeJsCallback(str, jSONObject3);
                    }
                }

                @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn
                public final void onSuccess(Object obj, int i, String str3) throws JSONException {
                    if (this.LIZJ.mJsBridge != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        try {
                            jSONObject3.put("code", i);
                            jSONObject3.put("msg", str3);
                            jSONObject3.put("data", obj);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.ba.BaseCommonJavaMethod$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        if (!TextUtils.isEmpty(str2)) {
                            this.LIZJ.mJsBridge.invokeJsCallbackToIFrame(str2, str, jSONObject3);
                        } else {
                            this.LIZJ.mJsBridge.invokeJsCallback(str, jSONObject3);
                        }
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.ba.bas149", "cal", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void sendEvent(String str, JSONObject jSONObject, int i) {
        IESJsBridge iESJsBridge;
        if ((i == 1 || i == 3) && (iESJsBridge = this.mJsBridge) != null) {
            iESJsBridge.sendJsEvent(str, jSONObject);
        }
    }
}
