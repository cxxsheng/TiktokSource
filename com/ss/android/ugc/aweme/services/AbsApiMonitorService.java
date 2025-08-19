package com.ss.android.ugc.aweme.services;

import X.C664002bj;
import android.net.Uri;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public abstract class AbsApiMonitorService {
    public static final Companion Companion = new Companion();
    public final Handler handler;

    public static final class Companion {
    }

    public AbsApiMonitorService() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AbsApiMonitorService_<init>_handler");
        this.handler = transmitHandler;
    }

    public final void addALog(String url, SsResponse<?> res) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(res, "res");
        try {
            ArrayList<String> arrayList = C664002bj.LIZ;
            C664002bj.LIZ(url, res.headers());
        } catch (NoSuchMethodError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.abs40", "aal", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void apiMonitor(String url, String str, String body) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(body, "body");
        Uri uri = Uri.parse(url);
        if (uri != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", url);
                jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, uri.getPath());
                jSONObject.put("host", uri.getHost());
                jSONObject.put("body", body);
                jSONObject.put("requestid", str);
                jSONObject.put("debug", false);
                TerminalMonitor.monitorCommonLog("api_error_service_log", "", jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.abs40", "apimo", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
