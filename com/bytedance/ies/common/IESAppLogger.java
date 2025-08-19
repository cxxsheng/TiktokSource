package com.bytedance.ies.common;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class IESAppLogger {
    public String appId;
    public Boolean initFlag;
    public Boolean isAbroad;
    public static final Object object = new Object();
    public static volatile IESAppLogger instance = null;
    public final Set<String> mSampler = new HashSet();
    public IESAppLoggerCallback appLoggerCallback = null;

    public interface IESAppLoggerCallback {
        void onInternalEventV3(String str, JSONObject jSONObject, String str2);
    }

    public native void nativeSetSampler(Set<String> set);

    public IESAppLogger() {
        Boolean bool = Boolean.FALSE;
        this.initFlag = bool;
        this.appId = null;
        this.isAbroad = bool;
    }

    public static IESAppLogger sharedInstance() {
        IESAppLogger iESAppLogger;
        if (instance != null) {
            return instance;
        }
        synchronized (object) {
            if (instance == null) {
                instance = new IESAppLogger();
            }
            iESAppLogger = instance;
        }
        return iESAppLogger;
    }

    public boolean isSampled(String str) {
        if (str != null && !str.isEmpty() && !this.mSampler.isEmpty() && this.mSampler.contains(str)) {
            return true;
        }
        return false;
    }

    public synchronized void setSampler(Set<String> set) {
        if (set != null) {
            if (!set.isEmpty()) {
                this.mSampler.clear();
                this.mSampler.addAll(set);
                nativeSetSampler(this.mSampler);
            }
        }
    }

    public static JSONObject copyJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        LinkedList linkedList = new LinkedList();
        Iterator<String> itKeys = jSONObject.keys();
        if (itKeys == null) {
            return new JSONObject();
        }
        while (itKeys.hasNext()) {
            linkedList.add(itKeys.next());
        }
        try {
            return new JSONObject(jSONObject, (String[]) linkedList.toArray(new String[0]));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.com.IESAppLogger", "copyJson", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public void appLogOnEvent(String str, String str2, String str3) throws JSONException {
        appLogOnEvent(str, str2, str3, false);
    }

    public void appLogOnEvent(String str, JSONObject jSONObject, String str2) throws JSONException {
        appLogOnEvent(str, jSONObject, str2, false);
    }

    public void setAppLogCallback(String str, IESAppLoggerCallback iESAppLoggerCallback, boolean z) {
        if (this.initFlag.booleanValue()) {
            return;
        }
        synchronized (object) {
            if (!this.initFlag.booleanValue()) {
                this.appId = str;
                this.appLoggerCallback = iESAppLoggerCallback;
                this.initFlag = Boolean.TRUE;
                this.isAbroad = Boolean.valueOf(z);
            }
        }
    }

    public void appLogOnEvent(String str, JSONObject jSONObject, String str2, boolean z) throws JSONException {
        int i;
        if (z) {
            i = 3;
        } else {
            i = 1;
        }
        appLogOnEvent(str, jSONObject, str2, i);
    }

    public void appLogOnEvent(String str, String str2, String str3, boolean z) throws JSONException {
        JSONObject jSONObject;
        if (this.appLoggerCallback == null) {
            return;
        }
        try {
            jSONObject = new JSONObject(str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.com.IESAppLogger", "appLogOnEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            jSONObject = new JSONObject();
        }
        appLogOnEvent(str, jSONObject, str3, z);
    }

    public void appLogOnEvent(String str, JSONObject jSONObject, String str2, int i) throws JSONException {
        boolean z;
        boolean z2 = false;
        if ((i & 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 2) == 2) {
            z2 = true;
        }
        if (this.appLoggerCallback == null) {
            return;
        }
        if (!this.mSampler.isEmpty() && this.mSampler.contains(str)) {
            return;
        }
        if (z2) {
            this.appLoggerCallback.onInternalEventV3(str, copyJson(jSONObject), str2);
        }
        if (z) {
            JSONObject jSONObjectCopyJson = copyJson(jSONObject);
            try {
                if (this.isAbroad.booleanValue()) {
                    jSONObjectCopyJson.put("second_appid", "2780");
                    jSONObjectCopyJson.put("second_appname", "vesdk_abroad");
                } else {
                    jSONObjectCopyJson.put("second_appid", "1357");
                    jSONObjectCopyJson.put("second_appname", "video_editor_sdk");
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.com.IESAppLogger", "appLogOnEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.appLoggerCallback.onInternalEventV3(str, jSONObjectCopyJson, str2);
        }
    }

    public void appLogOnEvent(String str, String str2, String str3, int i) throws JSONException {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.com.IESAppLogger", "appLogOnEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            jSONObject = new JSONObject();
        }
        appLogOnEvent(str, jSONObject, str3, i);
    }
}
