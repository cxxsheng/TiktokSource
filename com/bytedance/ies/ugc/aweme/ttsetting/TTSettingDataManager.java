package com.bytedance.ies.ugc.aweme.ttsetting;

import X.RunnableC1295200jhT;
import android.text.TextUtils;
import com.bytedance.ies.ugc.aweme.ttsetting.model.TTSettingDataResponse;
import com.bytedance.keva.Keva;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class TTSettingDataManager {
    public static volatile JSONObject LIZIZ;
    public static boolean LIZJ;
    public static final TTSettingDataManager INSTANCE = new TTSettingDataManager();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(122));
    public static final boolean LIZLLL = Keva.getRepo("ab_repo_cold_boot").getBoolean("clear_red_point_cost", false);
    public static final Keva LJ = Keva.getRepo("repo_settings_time_for_v2");

    public static CopyOnWriteArrayList LIZ() {
        return (CopyOnWriteArrayList) LIZ.getValue();
    }

    public static void LIZIZ() {
        ALog.i("TTSettingDataManager", "loadDataFromNetFail");
        String string = Keva.getRepo("TTSettingData").getString("settingData", "");
        if (TextUtils.isEmpty(string)) {
            LJ();
        } else {
            Intrinsics.checkNotNull(string);
            ThreadPoolHelper.getBackgroundExecutor().submit(new RunnableC1295200jhT(string));
        }
    }

    public static void LJ() {
        LIZJ = true;
        Iterator it = LIZ().iterator();
        while (it.hasNext()) {
            ((TTSettingJSONObjectCallback) it.next()).onFailed(new Exception("no data to show"));
        }
        LIZ().clear();
    }

    public static void LJFF() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Iterator it = LIZ().iterator();
        while (it.hasNext()) {
            TTSettingJSONObjectCallback tTSettingJSONObjectCallback = (TTSettingJSONObjectCallback) it.next();
            TTSettingDataManager tTSettingDataManager = INSTANCE;
            JSONObject jSONObject = LIZIZ;
            tTSettingDataManager.getClass();
            if (jSONObject != null && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data")) != null) {
                jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("app");
            } else {
                jSONObjectOptJSONObject = null;
            }
            tTSettingJSONObjectCallback.onSuccess(jSONObjectOptJSONObject);
        }
        LIZ().clear();
    }

    public final void registerTTSettingDataJSONObjectCallback(TTSettingJSONObjectCallback callback) {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObject = LIZIZ;
        if (jSONObject != null) {
            INSTANCE.getClass();
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject2 != null) {
                jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("app");
            } else {
                jSONObjectOptJSONObject = null;
            }
            callback.onSuccess(jSONObjectOptJSONObject);
            return;
        }
        if (LIZJ) {
            callback.onFailed(new Exception("no data to show"));
        } else {
            LIZ().add(callback);
        }
    }

    public static void LIZLLL(String str, boolean z) {
        ALog.i("TTSettingDataManager", "getTTSettingDataFromNet success:" + z + ",message:" + str);
        HashMap map = new HashMap();
        map.put("issuccess", String.valueOf(z));
        map.put("message", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("settings_v2_response_state", map, "com.bytedance.ies.ugc.aweme.ttsetting.TTSettingDataManager", "com.bytedance.ies.ugc.aweme.ttsetting.TTSettingDataManager", "mobResponse", "(ZLjava/lang/String;)V", "0");
    }

    public static void LIZJ(TTSettingDataResponse tTSettingDataResponse, String str) {
        ALog.i("TTSettingDataManager", "loadDataFromNetSuccess");
        tTSettingDataResponse.getTtSettingData();
        LIZIZ = tTSettingDataResponse.getTtSettingDataJSONObject();
        Keva repo = Keva.getRepo("TTSettingData");
        if (!TextUtils.isEmpty(str)) {
            repo.storeString("settingData", str);
            repo.storeLong("last_get_setting_time", System.currentTimeMillis());
            LJFF();
        } else {
            String string = repo.getString("settingData", "");
            if (TextUtils.isEmpty(string)) {
                LJ();
            } else {
                Intrinsics.checkNotNull(string);
                ThreadPoolHelper.getBackgroundExecutor().submit(new RunnableC1295200jhT(string));
            }
        }
    }
}
