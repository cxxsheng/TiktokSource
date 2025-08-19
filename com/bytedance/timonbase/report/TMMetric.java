package com.bytedance.timonbase.report;

import X.C1243520iM7;
import X.C1243540iM9;
import com.bytedance.helios.statichook.config.ApiHookConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.scene.ScenesDetector;
import com.bytedance.timonbase.utils.EnumUtils$WorkType;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class TMMetric {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(AFLambdaS318S0000000_20.get$arr$(155));
    }

    public static void LIZIZ(C1243540iM9 c1243540iM9, final boolean z) throws JSONException {
        c1243540iM9.LIZLLL.put(c1243540iM9.LIZIZ, System.currentTimeMillis() - c1243540iM9.LIZJ);
        final JSONObject jSONObject = c1243540iM9.LIZLLL;
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(new Function0<Unit>() { // from class: com.bytedance.timonbase.report.TMMetric$reportInit$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                Object objInvoke;
                Object objInvoke2;
                JSONObject jSONObject2 = jSONObject;
                boolean z2 = TMEnv.LIZ;
                jSONObject2.put("timon_config_sync_style", TMEnv.LJIIL);
                jSONObject.put("init_main_thread", z);
                jSONObject.put("is_teen_mode", false);
                JSONObject jSONObject3 = jSONObject;
                boolean z3 = ScenesDetector.LIZ;
                Function0<Boolean> function0 = ScenesDetector.LIZLLL;
                if (function0 == null || (objInvoke = function0.invoke()) == null) {
                    objInvoke = "no_privacy_window";
                }
                jSONObject3.put("is_agreed_privacy", objInvoke);
                JSONObject jSONObject4 = jSONObject;
                Function0<Boolean> function02 = ScenesDetector.LJ;
                if (function02 == null || (objInvoke2 = function02.invoke()) == null) {
                    objInvoke2 = "no_basic_mode";
                }
                jSONObject4.put("is_basic_mode", objInvoke2);
                jSONObject.put("sensitive_api_version", ApiHookConfig.LIZJ);
                jSONObject.put("sensitive_api_count", ApiHookConfig.LIZIZ.size());
                for (Map.Entry<String, String> entry : C1243520iM7.LIZ.entrySet()) {
                    JSONObject jSONObject5 = jSONObject;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("service_");
                    sb.append(entry.getKey());
                    jSONObject5.put(StringBuilderCache.release(sb), entry.getValue());
                }
                TMDataCollector.INSTANCE.reportAppLog("timon_init", jSONObject, false, null);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJFF(int i, String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", i);
        jSONObject.put("error_msg", str);
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(new ALambdaS842S0100000_11(jSONObject, 353));
    }

    public static void LIZLLL(C1243540iM9 c1243540iM9, EnumUtils$WorkType enumUtils$WorkType) throws JSONException {
        c1243540iM9.LIZLLL.put(c1243540iM9.LIZIZ, System.currentTimeMillis() - c1243540iM9.LIZJ);
        JSONObject jSONObject = c1243540iM9.LIZLLL;
        jSONObject.put("service_work_type", enumUtils$WorkType.name());
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(new ALambdaS858S0100000_27(jSONObject, 125));
    }

    public static void LJ(C1243540iM9 c1243540iM9, String str) throws JSONException {
        c1243540iM9.LIZLLL.put(c1243540iM9.LIZIZ, System.currentTimeMillis() - c1243540iM9.LIZJ);
        JSONObject jSONObject = c1243540iM9.LIZLLL;
        jSONObject.put("hook_type", str);
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(new ALambdaS858S0100000_27(jSONObject, 126));
    }

    public static void LIZJ(int i, String str, boolean z) throws JSONException {
        int i2;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        jSONObject.put("succeed", i2);
        jSONObject.put("retry_count", i);
        jSONObject.put(PushMessageHelper.ERROR_MESSAGE, str);
        TMDataCollector.INSTANCE.reportAppLog("timon_setting_fetcher", jSONObject, false, null);
    }
}
