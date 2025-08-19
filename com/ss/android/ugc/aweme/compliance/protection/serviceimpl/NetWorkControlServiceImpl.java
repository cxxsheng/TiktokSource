package com.ss.android.ugc.aweme.compliance.protection.serviceimpl;

import X.C374101Qq;
import X.C719402kf;
import X.C722102l6;
import X.C722402l9;
import X.InterfaceC1291470jbS;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.strategy.StrategyCenter;
import com.bytedance.timonbase.scene.ScenesDetector;
import com.bytedance.timonkit.Timon;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.network.INetWorkControlService;
import com.ss.android.ugc.aweme.compliance.common.monitor.ComplianceSettingsHandler;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.requesttask.idle.FetchComplianceSettingRequest;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class NetWorkControlServiceImpl implements INetWorkControlService {
    public static volatile NetWorkControlServiceImpl LIZIZ;
    public final Map<String, Long> LIZ = new LinkedHashMap();

    public static NetWorkControlServiceImpl LJ() {
        if (LIZIZ == null) {
            synchronized (NetWorkControlServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new NetWorkControlServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.network.INetWorkControlService
    public final InterfaceC1291470jbS LIZJ() {
        return ComplianceSettingsHandler.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.network.INetWorkControlService
    public final LegoRequest LIZ() {
        return new FetchComplianceSettingRequest();
    }

    public static void LIZLLL(Map map) {
        if (SettingsManager.getInstance().getBooleanValue("network_common_params_extra_enable", true)) {
            int i = !PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() ? 1 : 0;
            if (ComplianceServiceProvider.businessService().isGuestMode()) {
                i |= 2;
            }
            if (AppMonitor.INSTANCE.isAppBackground()) {
                i |= 8;
            }
            if (TeenModeServiceImpl.LIZ().isTeenModeON()) {
                i |= 4;
            }
            if (LargeFontModeService.LIZ().isElderModeEnable()) {
                i |= 16;
            }
            boolean z = Timon.LIZ;
            boolean z2 = ScenesDetector.LIZ;
            int iLIZLLL = ScenesDetector.LIZLLL();
            if (iLIZLLL != 1) {
                if (iLIZLLL != 2) {
                    if (iLIZLLL == 3) {
                        i |= 96;
                    }
                } else {
                    i |= 64;
                }
            } else {
                i |= 32;
            }
            map.put("md", String.valueOf(i));
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.network.INetWorkControlService
    public final void LIZIZ(Map<String, String> params, Map<String, String> map) {
        Object objCreateFailure;
        Object objCreateFailure2;
        String asString;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        JsonObject asJsonObject2;
        JsonElement jsonElement2;
        Intrinsics.checkNotNullParameter(params, "params");
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.ser3.net32", "filcomp", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (C374101Qq.LIZ()) {
            return;
        }
        LIZLLL(params);
        if (!SettingsManager.getInstance().getBooleanValue("network_common_params_enable", false)) {
            return;
        }
        String str = "";
        if (map.containsKey(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)) {
            String str2 = map.get(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            if (str2 != null) {
                str = str2;
            }
            map.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, StringsKt__StringsKt.trimEnd(str, '/'));
        } else {
            map.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "");
        }
        map.putAll(params);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C722102l6 c722102l6LJ = StrategyCenter.LJ("network_common_params", map);
        LJFF(c722102l6LJ, System.currentTimeMillis() - jCurrentTimeMillis, params, map);
        if (c722102l6LJ.LIZLLL != 0) {
            return;
        }
        Iterator<C722402l9> it = c722102l6LJ.LJIIIZ.iterator();
        while (it.hasNext()) {
            C722402l9 next = it.next();
            try {
                if (next.LIZ == 0) {
                    JsonElement jsonElement3 = next.LJ;
                    JsonArray asJsonArray = null;
                    if (jsonElement3 != null && (asJsonObject2 = jsonElement3.getAsJsonObject()) != null && (jsonElement2 = asJsonObject2.get("action")) != null) {
                        asString = jsonElement2.getAsString();
                    } else {
                        asString = null;
                    }
                    JsonElement jsonElement4 = next.LJ;
                    if (jsonElement4 != null && (asJsonObject = jsonElement4.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("params")) != null) {
                        asJsonArray = jsonElement.getAsJsonArray();
                    }
                    if (!Intrinsics.areEqual(asString, "mark") && Intrinsics.areEqual(asString, "rm") && asJsonArray != null) {
                        Iterator<JsonElement> it2 = asJsonArray.iterator();
                        while (it2.hasNext()) {
                            String asString2 = it2.next().getAsString();
                            Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
                            params.remove(StringsKt__StringsKt.trim((CharSequence) asString2).toString());
                        }
                    }
                }
                objCreateFailure2 = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com6.pro1.ser3.net32", "filcomp", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            Result.m1869exceptionOrNullimpl(objCreateFailure2);
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Result.m1869exceptionOrNullimpl(objCreateFailure);
    }

    public final void LJFF(C722102l6 c722102l6, long j, Map<String, String> map, Map<String, String> map2) throws JSONException {
        JsonObject asJsonObject;
        JsonElement jsonElement;
        JsonArray asJsonArray;
        String key;
        long longValue = SettingsManager.getInstance().getLongValue("timon_common_network_params_report_samplerate", 1000L);
        long jLongValue = 0;
        if (longValue != 1 && c722102l6.LIZLLL == 0 && SystemClock.elapsedRealtime() % longValue != 0) {
            return;
        }
        String str = map2.get(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = (Long) ((LinkedHashMap) this.LIZ).get(str);
        if (l != null) {
            jLongValue = l.longValue();
        }
        if (jCurrentTimeMillis - jLongValue < 60000) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_code", c722102l6.LIZLLL);
        jSONObject.put(PushMessageHelper.ERROR_MESSAGE, c722102l6.LJ);
        jSONObject.put("hit_cache", c722102l6.LJI.LIZIZ);
        jSONObject.put("time_cost", j);
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        Iterator<C722402l9> it = c722102l6.LJIIIZ.iterator();
        while (it.hasNext()) {
            C722402l9 next = it.next();
            C719402kf c719402kf = next.LIZJ;
            if (c719402kf != null && (key = c719402kf.getKey()) != null) {
                jSONArray.put(key);
            }
            JsonElement jsonElement2 = next.LJ;
            if (jsonElement2 != null && (asJsonObject = jsonElement2.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("params")) != null && (asJsonArray = jsonElement.getAsJsonArray()) != null) {
                Iterator<JsonElement> it2 = asJsonArray.iterator();
                while (it2.hasNext()) {
                    String asString = it2.next().getAsString();
                    Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                    jSONArray2.put(StringsKt__StringsKt.trim((CharSequence) asString).toString());
                }
            }
        }
        jSONObject.put("keys", jSONArray);
        jSONObject.put("remove_params", jSONArray2);
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
        jSONObject.put("host", map2.get("host"));
        jSONObject.put("scheme", map2.get("scheme"));
        JSONArray jSONArray3 = new JSONArray();
        Iterator<Map.Entry<String, String>> it3 = map.entrySet().iterator();
        while (it3.hasNext()) {
            jSONArray3.put(it3.next().getKey());
        }
        jSONObject.put("query", jSONArray3);
        jSONObject.put("md", map2.get("md"));
        if (Intrinsics.areEqual("/service/2/app_log", str) || Intrinsics.areEqual("/service/2/app_log_test", str)) {
            this.LIZ.put(str, Long.valueOf(System.currentTimeMillis()));
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("timon_common_params_result", jSONObject, "com.ss.android.ugc.aweme.compliance.protection.serviceimpl.NetWorkControlServiceImpl", "com.ss.android.ugc.aweme.compliance.protection.serviceimpl.NetWorkControlServiceImpl", "reportValidateResult", "(Lcom/bytedance/ruler/base/models/StrategyExecuteResult;JLjava/util/Map;Ljava/util/Map;)V", "0");
    }
}
