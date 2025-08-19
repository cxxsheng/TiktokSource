package com.bytedance.ug.sdk.luckydog.api.task.taskmanager;

import X.C150M;
import X.C150N;
import X.C150T;
import X.C409280FuV;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IDoActionRequestCallback;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogMonitor;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class DoActionManager {
    public final String LIZ;
    public String LIZIZ;
    public final TransmitHandler LIZJ;
    public String LIZLLL;
    public String LJ;

    public static DoActionManager getInstance() {
        return C150T.LIZ;
    }

    public DoActionManager() {
        String str;
        String str2;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DoActionManager_<init>_mHandler");
        this.LIZJ = transmitHandler;
        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
        if (luckyDogApiConfigManager.getAppId() == 1128) {
            str = "https://activity-ag.awemeughun.com";
        } else {
            str = "https://polaris.zijieapi.com";
        }
        this.LIZ = str;
        if (luckyDogApiConfigManager.getAppId() == 1128) {
            str2 = "/aweme/ug/task/do_action";
        } else {
            str2 = "/polaris/task/do_action";
        }
        this.LIZIZ = str2;
        this.LIZLLL = str;
        this.LJ = str2;
    }

    public static void LIZIZ(Integer num, Integer num2, String str, int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("stage", "end");
            jSONObject.put("success", i);
            if (num != null) {
                jSONObject.put("status_code", num.intValue());
            }
            if (num2 != null) {
                jSONObject.put("error_num", num2.intValue());
            }
            if (str != null) {
                jSONObject.put("error_msg", str);
            }
            LuckyDogMonitor.onMonitorEvent("luckydog_do_action_request", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.ta.taskmanager.DoActionManager", "reportAfterRequest", "org/json/JSONException", ProfileManager.VERSION);
            LuckyDogLogger.e("DoActionManager", e.getLocalizedMessage());
        }
    }

    public void doActionWithToken(String str, String str2, String str3, JSONObject jSONObject, IDoActionRequestCallback iDoActionRequestCallback) {
        LIZ(null, str, str2, str3, jSONObject, iDoActionRequestCallback);
    }

    public final void LIZ(String str, String str2, String str3, String str4, JSONObject jSONObject, IDoActionRequestCallback iDoActionRequestCallback) {
        JSONObject jSONObject2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doActionWithToken on call, token:");
        sb.append(str2);
        sb.append(", uniqueId: ");
        sb.append(str3);
        sb.append(", extra: ");
        sb.append(str4);
        sb.append(",params: ");
        sb.append(jSONObject);
        LuckyDogLogger.i("DoActionManager", StringBuilderCache.release(sb));
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("stage", "start");
            LuckyDogMonitor.onMonitorEvent("luckydog_do_action_request", jSONObject3);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.ta.taskmanager.DoActionManager", "reportBeforeRequest", "org/json/JSONException", ProfileManager.VERSION);
            LuckyDogLogger.e("DoActionManager", e.getLocalizedMessage());
        }
        SharePrefHelper sharePrefHelper = C150M.LIZ;
        LuckyDogLogger.i("TaskFullPathManager", "服务端尝试获取全链路参数, gid:" + str);
        JSONObject jSONObject4 = null;
        if (str != null && C150M.LIZ(str)) {
            try {
                C409280FuV c409280FuVLIZLLL = C150M.LIZLLL(str);
                jSONObject2 = new JSONObject();
                if (c409280FuVLIZLLL != null) {
                    try {
                        jSONObject2.put("session_id", c409280FuVLIZLLL.LIZ);
                        jSONObject2.put("index", c409280FuVLIZLLL.LIZIZ);
                        jSONObject2.put("global_task_id", c409280FuVLIZLLL.LIZJ);
                    } catch (Throwable th) {
                        th = th;
                        jSONObject4 = jSONObject2;
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.taskmanager.TaskFullPathManager", "handleServerFullPathParams", "java/lang/Throwable", ProfileManager.VERSION);
                        LuckyDogLogger.e("TaskFullPathManager", th.getLocalizedMessage());
                        jSONObject2 = jSONObject4;
                        jSONObject4 = jSONObject2;
                        LuckyDogApiConfigManager.INSTANCE.execute(new C150N(this, jSONObject, str2, str3, str4, jSONObject4, iDoActionRequestCallback, str));
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
            jSONObject4 = jSONObject2;
        }
        LuckyDogApiConfigManager.INSTANCE.execute(new C150N(this, jSONObject, str2, str3, str4, jSONObject4, iDoActionRequestCallback, str));
    }
}
