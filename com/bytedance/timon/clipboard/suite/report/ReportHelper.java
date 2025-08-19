package com.bytedance.timon.clipboard.suite.report;

import X.C1244690iO0;
import X.C1244760iO7;
import X.C386301Vi;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scene.Scene;
import com.bytedance.timon.clipboard.suite.TimonClipboardSuite;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.google.gson.Gson;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class ReportHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C1244690iO0 c1244690iO0) {
        c1244690iO0.LIZIZ.LJIILLIIL(System.currentTimeMillis() - c1244690iO0.LIZLLL);
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(new ALambdaS858S0100000_27(c1244690iO0, 85));
    }

    public static JSONObject LIZ(Cert cert, C1244690iO0 c1244690iO0, Function2 function2) throws JSONException {
        String strCertToken;
        String str;
        String strCertToken2;
        Map<String, Object> mapCustomInfo;
        String str2;
        boolean z;
        boolean z2;
        String str3;
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clipboard");
        JSONObject jSONObject2 = new JSONObject();
        if (cert != null) {
            strCertToken = cert.certToken();
        } else {
            strCertToken = null;
        }
        jSONObject2.put("cert_token", strCertToken);
        jSONObject2.put("source", "api_control_fuse");
        jSONObject2.put("api_id", c1244690iO0.LJIIJJI);
        jSONObject2.put("permission_type", "Clipboard");
        jSONObject2.put("data_types", jSONArray);
        jSONObject2.put("is_pair_not_close", false);
        jSONObject2.put("is_pair_delay_close", false);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("enter_background_duration", c1244690iO0.LJIILJJIL);
        jSONObject3.put("cold_launch_duration", c1244690iO0.LJIILL);
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put("PRIMARY_CLIP_READ_Collection");
        JSONArray jSONArray3 = new JSONArray();
        if (c1244690iO0.LIZIZ.LIZ() != 0) {
            JSONObject jSONObject4 = new JSONObject();
            if (c1244690iO0.LIZIZ.LIZ() == -6011) {
                C1244760iO7 c1244760iO7 = c1244690iO0.LJIILLIIL;
                if (c1244760iO7 != null) {
                    str3 = c1244760iO7.LIZIZ;
                } else {
                    str3 = null;
                }
                jSONObject4.put("key", str3);
            } else {
                jSONObject4.put("key", C386301Vi.LIZ.get(Integer.valueOf(c1244690iO0.LIZIZ.LIZ())));
            }
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("action", "fuse");
            jSONObject4.put("config", jSONObject5);
            jSONArray3.put(jSONObject4);
        } else if (Intrinsics.areEqual(c1244690iO0.LIZIZ.LIZLLL(), ProfileManager.VERSION)) {
            JSONObject jSONObject6 = new JSONObject();
            if (c1244690iO0.LJIILIIL) {
                str = "pasteboard_repeat_read";
            } else {
                str = "pasteboard_repeat_write";
            }
            jSONObject6.put("key", str);
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("action", "cache");
            jSONObject6.put("config", jSONObject7);
            jSONArray3.put(jSONObject6);
        }
        JSONObject jSONObject8 = new JSONObject();
        jSONObject8.put(Scene.SCENE_SERVICE, "fuse");
        jSONObject8.put("code", 0);
        jSONObject8.put("strategies", jSONArray2);
        jSONObject8.put("hit_rules", jSONArray3);
        Pair pair = new Pair(jSONObject8, jSONArray3);
        Object first = pair.getFirst();
        Object second = pair.getSecond();
        jSONObject.put("output", first);
        jSONObject.put("input", jSONObject2);
        jSONObject.put("used_state_params", jSONObject3);
        Pair pair2 = new Pair(jSONObject, second);
        Object first2 = pair2.getFirst();
        JSONArray jSONArray4 = (JSONArray) pair2.getSecond();
        HashMap map = new HashMap();
        if (cert != null) {
            strCertToken2 = cert.certToken();
        } else {
            strCertToken2 = null;
        }
        map.put("cert_token", strCertToken2);
        map.put("entry_token", "clipboard_suite");
        if (cert != null) {
            mapCustomInfo = cert.customInfo();
        } else {
            mapCustomInfo = null;
        }
        map.put("customInfo", mapCustomInfo);
        if (TMEnv.LJIILJJIL) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("enable_pipeline", str2);
        JSONObject jSONObject9 = new JSONObject();
        jSONObject9.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, c1244690iO0.LJI);
        jSONObject9.put("method_name", c1244690iO0.LJIIIZ);
        jSONObject9.put("api_id", c1244690iO0.LJIIJJI);
        if (jSONArray4.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        jSONObject9.put("is_valid", z);
        if (c1244690iO0.LIZIZ.LIZ() == 0 && !Intrinsics.areEqual(c1244690iO0.LIZIZ.LIZLLL(), ProfileManager.VERSION)) {
            z2 = false;
        } else {
            z2 = true;
        }
        jSONObject9.put("is_downgrade", z2);
        jSONObject9.put("page_info", new JSONArray(GsonProtectorUtils.toJson(new Gson(), c1244690iO0.LJIIL)));
        jSONObject9.put("event_thread", c1244690iO0.LJ);
        jSONObject9.put("event_process", c1244690iO0.LJFF);
        String str4 = (String) function2.invoke(c1244690iO0.LJI, c1244690iO0.LJIIIZ);
        if (str4 != null && str4.length() != 0) {
            jSONObject9.put("full_stack", str4);
        } else {
            jSONObject9.put("stack", c1244690iO0.LIZ.getValue());
        }
        TimonClipboardSuite.LJIIL.getClass();
        Map<String, String> mapInvoke = TimonClipboardSuite.LJIIJJI.invoke();
        if (mapInvoke != null) {
            for (Map.Entry<String, String> entry : mapInvoke.entrySet()) {
                jSONObject9.put(entry.getKey(), entry.getValue());
            }
        }
        jSONObject9.put("permission_status", -1);
        jSONObject9.put("permission_type", "[]");
        jSONObject9.put("strategies", new JSONArray().put(first2));
        jSONObject9.put("bpea_info", new JSONObject(GsonProtectorUtils.toJson(new Gson(), map)));
        jSONObject9.put("strategy_md5", "clipboard_suit_strategy");
        JSONObject jSONObject10 = new JSONObject();
        jSONObject10.put("event_type", "privacy_api_call");
        jSONObject10.put("id", c1244690iO0.LJII);
        jSONObject10.put("client_invoke_time", c1244690iO0.LJIIIIZZ);
        jSONObject10.put("privacy_api_call_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject9));
        jSONObject10.put("privacy_api_call_id", c1244690iO0.LJIIJJI);
        return jSONObject10;
    }
}
