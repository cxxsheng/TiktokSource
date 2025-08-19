package com.bytedance.im.core.metric;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.dependency.IImMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class TeaEventMonitorBuilder {
    public String LIZ;
    public JSONObject LIZIZ;
    public final IMSdkContext LIZJ;

    public final void LJFF() {
        String value;
        int imAppId;
        if (this.LIZIZ == null) {
            this.LIZIZ = new JSONObject();
        }
        try {
            IMSdkContext iMSdkContext = this.LIZJ;
            if (iMSdkContext != null) {
                imAppId = iMSdkContext.getBridge().getImAppId();
                value = this.LIZJ.LIZ.getBid().getValue();
            } else {
                value = "";
                imAppId = 0;
            }
            this.LIZIZ.put("im_appid", imAppId);
            this.LIZIZ.put("bid", value);
            if (this.LIZJ.getOptions().isMonitorSampleBySDK) {
                IMSdkContext iMSdkContext2 = this.LIZJ;
                iMSdkContext2.getClass();
                ((ImSdkMonitorHelper) iMSdkContext2.LJIILJJIL(ImSdkMonitorHelper.class)).g3(this.LIZ, this.LIZIZ, true);
                return;
            }
            IMSdkContext imSdkContext = this.LIZJ;
            String str = this.LIZ;
            JSONObject jSONObject = this.LIZIZ;
            Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
            IMMonitor.LIZ.getClass();
            IImMonitor iImMonitor = IMMonitor.LIZIZ;
            if (iImMonitor != null) {
                iImMonitor.LJ(str, jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.met5.tea1", "moigsam2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZLLL() {
        String value;
        int imAppId;
        if (this.LIZIZ == null) {
            this.LIZIZ = new JSONObject();
        }
        try {
            IMSdkContext iMSdkContext = this.LIZJ;
            if (iMSdkContext != null) {
                imAppId = iMSdkContext.getBridge().getImAppId();
                value = this.LIZJ.LIZ.getBid().getValue();
            } else {
                value = "";
                imAppId = 0;
            }
            this.LIZIZ.put("im_appid", imAppId);
            this.LIZIZ.put("bid", value);
            if (this.LIZJ.getOptions().isMonitorSampleBySDK) {
                IMSdkContext iMSdkContext2 = this.LIZJ;
                iMSdkContext2.getClass();
                ImSdkMonitorHelper imSdkMonitorHelper = (ImSdkMonitorHelper) iMSdkContext2.LJIILJJIL(ImSdkMonitorHelper.class);
                String event = this.LIZ;
                JSONObject data = this.LIZIZ;
                imSdkMonitorHelper.getClass();
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(data, "data");
                imSdkMonitorHelper.g3(event, data, false);
                return;
            }
            IMSdkContext imSdkContext = this.LIZJ;
            String str = this.LIZ;
            JSONObject jSONObject = this.LIZIZ;
            Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
            IMMonitor.LIZ.getClass();
            IImMonitor iImMonitor = IMMonitor.LIZIZ;
            if (iImMonitor != null) {
                iImMonitor.monitorTeaEvent(str, jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.met5.tea1", "mo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public TeaEventMonitorBuilder(IMSdkContext iMSdkContext) {
        this.LIZJ = iMSdkContext;
    }

    public final void LIZIZ(Map map) {
        if (this.LIZIZ == null) {
            this.LIZIZ = new JSONObject();
        }
        try {
            for (String str : map.keySet()) {
                try {
                    this.LIZIZ.put(str, map.get(str));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.met5.tea1", "appar", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.i.co.met5.tea1", "appar", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZJ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        if (this.LIZIZ == null) {
            this.LIZIZ = new JSONObject();
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    String next = itKeys.next();
                    if (!this.LIZIZ.has(next)) {
                        this.LIZIZ.put(next, jSONObject.get(next));
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.met5.tea1", "appar", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.i.co.met5.tea1", "appar", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJ(float f) {
        String value;
        int imAppId;
        if (this.LIZIZ == null) {
            this.LIZIZ = new JSONObject();
        }
        try {
            IMSdkContext iMSdkContext = this.LIZJ;
            if (iMSdkContext != null) {
                imAppId = iMSdkContext.getBridge().getImAppId();
                value = this.LIZJ.LIZ.getBid().getValue();
            } else {
                value = "";
                imAppId = 0;
            }
            this.LIZIZ.put("im_appid", imAppId);
            this.LIZIZ.put("bid", value);
            if (this.LIZJ.getOptions().isMonitorSampleBySDK) {
                IMSdkContext iMSdkContext2 = this.LIZJ;
                iMSdkContext2.getClass();
                ImSdkMonitorHelper imSdkMonitorHelper = (ImSdkMonitorHelper) iMSdkContext2.LJIILJJIL(ImSdkMonitorHelper.class);
                String event = this.LIZ;
                JSONObject data = this.LIZIZ;
                imSdkMonitorHelper.getClass();
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(data, "data");
                imSdkMonitorHelper.g3(event, data, false);
                return;
            }
            IMSdkContext imSdkContext = this.LIZJ;
            String str = this.LIZ;
            JSONObject jSONObject = this.LIZIZ;
            Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
            IMMonitor.LIZ.getClass();
            IImMonitor iImMonitor = IMMonitor.LIZIZ;
            if (iImMonitor != null) {
                iImMonitor.LJFF(jSONObject, str, f);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.met5.tea1", "mo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZ(Object obj, String str) {
        if (this.LIZIZ == null) {
            this.LIZIZ = new JSONObject();
        }
        try {
            this.LIZIZ.put(str, obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.met5.tea1", "appar", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
