package com.ss.android.common.applog;

import X.C0IEA;
import X.InterfaceC21654019i3;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class EventVerify {
    public static volatile EventVerify sInstance;
    public InterfaceC21654019i3 mIEventsSender;

    public boolean isEnable() {
        return this.mIEventsSender.isEnable();
    }

    public EventVerify() {
        if (AppLog.getSwitchToBdtracker()) {
            this.mIEventsSender = new InterfaceC21654019i3() { // from class: X.19io
                @Override // X.InterfaceC21654019i3
                public final boolean isEnable() {
                    return C21658619in.LIZIZ(String.valueOf(DeviceRegisterManager.getAppId()));
                }

                @Override // X.InterfaceC21654019i3
                public final void LIZIZ(List<String> list) {
                    C21658619in.LJII(String.valueOf(DeviceRegisterManager.getAppId()), list);
                }

                @Override // X.InterfaceC21654019i3
                public final void LIZJ(String str) {
                    C21658619in.LJ(String.valueOf(DeviceRegisterManager.getAppId()), str);
                }

                @Override // X.InterfaceC21654019i3
                public final void LJFF(long j) {
                    C21658619in.LJFF(j, String.valueOf(DeviceRegisterManager.getAppId()));
                }

                @Override // X.InterfaceC21654019i3
                public final void LIZ(String str, Context context) {
                    C21658619in.LIZJ(context, String.valueOf(DeviceRegisterManager.getAppId()), str);
                }

                @Override // X.InterfaceC21654019i3
                public final void LIZLLL(String str, JSONArray jSONArray) {
                    C21658619in.LIZLLL(String.valueOf(DeviceRegisterManager.getAppId()), jSONArray, str);
                }

                @Override // X.InterfaceC21654019i3
                public final void LJ(boolean z, Context context) {
                    C21658619in.LJI(context, String.valueOf(DeviceRegisterManager.getAppId()), z);
                }
            };
        } else {
            this.mIEventsSender = new C0IEA();
        }
    }

    public static EventVerify inst() {
        if (sInstance == null) {
            synchronized (EventVerify.class) {
                if (sInstance == null) {
                    sInstance = new EventVerify();
                }
            }
        }
        return sInstance;
    }

    private void setEventVerifyInterval(long j) {
        this.mIEventsSender.LJFF(j);
    }

    public void setEventVerifyUrl(String str) {
        this.mIEventsSender.LIZJ(str);
    }

    public void setSpecialKeys(List<String> list) {
        this.mIEventsSender.LIZIZ(list);
    }

    public void loginEtWithScheme(String str, Context context) {
        this.mIEventsSender.LIZ(str, context);
    }

    public void putEvent(String str, JSONArray jSONArray) {
        this.mIEventsSender.LIZLLL(str, jSONArray);
    }

    public synchronized void setEnable(boolean z, Context context) {
        this.mIEventsSender.LJ(z, context);
    }

    public void putEvent(String str, String str2, String str3, long j, long j2, long j3, long j4, JSONObject jSONObject, String str4) {
        JSONObject jSONObject2;
        String str5;
        JSONObject jSONObject3;
        if (!isEnable()) {
            return;
        }
        if (jSONObject != null) {
            try {
                jSONObject2 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.EventVerify", "putEvent", "org/json/JSONException", ProfileManager.VERSION);
            }
        } else {
            jSONObject2 = new JSONObject();
        }
        if (!"event_v3".equals(str)) {
            str5 = "event";
            jSONObject3 = jSONObject2;
        } else {
            jSONObject3 = new JSONObject();
            str5 = "event_v3";
        }
        try {
            if ("event_v3".equals(str)) {
                if (jSONObject2.has("nt")) {
                    jSONObject3.put("nt", jSONObject2.optInt("nt"));
                }
                jSONObject2.remove("nt");
                jSONObject2.remove("_event_v3");
                if (jSONObject2.has("ab_sdk_version")) {
                    jSONObject3.put("ab_sdk_version", jSONObject2.optString("ab_sdk_version"));
                    jSONObject2.remove("ab_sdk_version");
                }
                jSONObject3.put("event", str2);
                jSONObject3.put("params", jSONObject2);
                jSONObject3.put("local_time_ms", j4);
            } else {
                jSONObject3.put("category", str);
                jSONObject3.put("tag", str2);
                if (!TextUtils.isEmpty(str3)) {
                    jSONObject3.put("label", str3);
                }
                if (j != 0) {
                    jSONObject3.put("value", j);
                }
                if (j2 != 0) {
                    jSONObject3.put("ext_value", j2);
                }
            }
            if (j3 > 0) {
                jSONObject3.put("user_id", j3);
            }
            String userUniqueId = AppLog.getUserUniqueId();
            if (!TextUtils.isEmpty(userUniqueId)) {
                jSONObject3.put("user_unique_id", userUniqueId);
            }
            jSONObject3.put("session_id", AppLog.getCurrentSessionId());
            jSONObject3.put("datetime", AppLog.formatDate(j4));
            jSONObject3.put("monitor_id", str4);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.com.app1.EventVerify", "putEvent", "org/json/JSONException", ProfileManager.VERSION);
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(jSONObject3);
        putEvent(str5, jSONArray);
    }
}
