package com.ss.android.ugc.aweme.aweme_luckydog_impl;

import X.C1147990fs2;
import X.InterfaceC1151290fxM;
import X.InterfaceC1525430pgo;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ad.download.api.JsDownloadListener;
import com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LuckyCatAppDownloadImpl implements JsDownloadListener, InterfaceC1151290fxM {
    public final InterfaceC1525430pgo a;
    public final String b;
    public final HashMap<String, String> c;
    public final Lazy d;

    public final IJsAppDownloadManager LIZIZ() {
        return (IJsAppDownloadManager) this.d.getValue();
    }

    @Override // X.InterfaceC1151290fxM
    public final void onDestroy() {
        IJsAppDownloadManager iJsAppDownloadManagerLIZIZ = LIZIZ();
        if (iJsAppDownloadManagerLIZIZ != null) {
            iJsAppDownloadManagerLIZIZ.onDestroy();
        }
    }

    @Override // X.InterfaceC1151290fxM
    public final void LIZ(JSONObject jSONObject) {
        IJsAppDownloadManager iJsAppDownloadManagerLIZIZ = LIZIZ();
        if (iJsAppDownloadManagerLIZIZ != null) {
            iJsAppDownloadManagerLIZIZ.cancelDownload(jSONObject);
        }
    }

    @Override // X.InterfaceC1151290fxM
    public final void unSubscribeApp(JSONObject jSONObject) {
        IJsAppDownloadManager iJsAppDownloadManagerLIZIZ = LIZIZ();
        if (iJsAppDownloadManagerLIZIZ != null) {
            iJsAppDownloadManagerLIZIZ.unSubscribe(jSONObject);
        }
    }

    public LuckyCatAppDownloadImpl(InterfaceC1525430pgo callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = callback;
        this.b = "LuckyCatAppDownloadImpl";
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 293));
        this.c = new HashMap<>();
    }

    @Override // X.InterfaceC1151290fxM
    public final void subscribeApp(Context context, JSONObject jSONObject) {
        IJsAppDownloadManager iJsAppDownloadManagerLIZIZ = LIZIZ();
        if (iJsAppDownloadManagerLIZIZ != null) {
            iJsAppDownloadManagerLIZIZ.subscribe(context, jSONObject);
        }
    }

    @Override // X.InterfaceC1151290fxM
    public final void downloadApp(Context context, JSONObject jSONObject) {
        String strOptString;
        String strOptString2;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        String str = null;
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("download_url");
            strOptString2 = jSONObjectOptJSONObject.optString("action");
        } else {
            strOptString = null;
            strOptString2 = null;
        }
        HashMap<String, String> map = this.c;
        if (map != null) {
            str = map.get(strOptString);
        }
        if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" action: ");
            sb.append(strOptString2);
            sb.append(" status: ");
            sb.append(str);
            sb.append(" downloadUrl: ");
            sb.append(strOptString);
            C1147990fs2.LIZLLL("LuckyCatAppDownloadImpl", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" action: ");
            sb2.append(strOptString2);
            sb2.append(" status: ");
            sb2.append(str);
            sb2.append(" downloadUrl: ");
            sb2.append(strOptString);
            C1147990fs2.LIZ("LuckyCatAppDownloadImpl", StringBuilderCache.release(sb2));
            if (TextUtils.equals(str, "download_active") && TextUtils.equals("pause", strOptString2)) {
                IJsAppDownloadManager iJsAppDownloadManagerLIZIZ = LIZIZ();
                if (iJsAppDownloadManagerLIZIZ != null) {
                    iJsAppDownloadManagerLIZIZ.download(context, jSONObject);
                    return;
                }
                return;
            }
            if (TextUtils.equals("download_active", str) && TextUtils.equals("start", strOptString2)) {
                return;
            }
            if (TextUtils.equals(str, "download_paused") && TextUtils.equals("start", strOptString2)) {
                IJsAppDownloadManager iJsAppDownloadManagerLIZIZ2 = LIZIZ();
                if (iJsAppDownloadManagerLIZIZ2 != null) {
                    iJsAppDownloadManagerLIZIZ2.download(context, jSONObject);
                    return;
                }
                return;
            }
            if (TextUtils.equals("download_paused", str) && TextUtils.equals("pause", strOptString2)) {
                return;
            }
        }
        IJsAppDownloadManager iJsAppDownloadManagerLIZIZ3 = LIZIZ();
        if (iJsAppDownloadManagerLIZIZ3 != null) {
            iJsAppDownloadManagerLIZIZ3.download(context, jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.JsDownloadListener
    public final void sendJsMsg(String str, JSONObject jSONObject) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strOptString;
        HashMap<String, String> map;
        String str2 = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendJsMsg() called; key : ");
        sb.append(str);
        sb.append(" + value : ");
        String strOptString2 = null;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        C1147990fs2.LIZLLL(str2, StringBuilderCache.release(sb));
        if (jSONObject != null) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("appad");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("status", jSONObject.optString("status", ""));
                jSONObject2.put("current_bytes", jSONObject.optString("current_bytes", ""));
                jSONObject2.put("total_bytes", jSONObject.optString("total_bytes", ""));
                if (jSONObjectOptJSONObject == null) {
                    strOptString = null;
                } else {
                    strOptString = jSONObjectOptJSONObject.optString("task_key", "");
                }
                jSONObject2.put("task_key", strOptString);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 0);
                jSONObject3.put("data", jSONObject2);
                if (jSONObjectOptJSONObject != null) {
                    strOptString2 = jSONObjectOptJSONObject.optString("download_url");
                }
                String strOptString3 = jSONObject.optString("status");
                if (strOptString2 != null && strOptString3 != null && (map = this.c) != null) {
                    map.put(strOptString2, strOptString3);
                }
                InterfaceC1525430pgo interfaceC1525430pgo = this.a;
                if (interfaceC1525430pgo != null) {
                    interfaceC1525430pgo.LIZ(jSONObject3);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe1.luc76", "senjsms", "java/lang/Exception", ProfileManager.VERSION);
                String message = e.getMessage();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("AwemeDog_");
                sb2.append("LuckyCatAppDownloadImpl");
                ALog.i(StringBuilderCache.release(sb2), message);
            }
        }
    }
}
