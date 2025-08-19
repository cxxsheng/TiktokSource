package com.bytedance.locallife.aweme.groupon.bizmodule.diamond.refresh.mob;

import X.C1002310c54;
import X.C972830bJW;
import X.C989620bkb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class RefreshMonitor {
    public static final C972830bJW<RefreshMonitor> LIZIZ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(44));
    public final NearbyPageType LIZ;

    public RefreshMonitor(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
    }

    public final void LIZJ(String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("logid", str);
        jSONObject.put("trigger_source", "0");
        jSONObject.put("page_type", this.LIZ.getServerCode());
        C1002310c54.LIZLLL("nearby_diamond_async_expose_retry", jSONObject);
    }

    public final void LJ(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (str == null) {
            str = "";
        }
        jSONObject.put("logid", str);
        jSONObject.put("trigger_source", "0");
        jSONObject.put("page_type", this.LIZ.getServerCode());
        C1002310c54.LIZLLL("nearby_diamond_async_expose_retry_request", jSONObject);
    }

    public static void LIZ(C989620bkb data, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(data, "data");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg_id", data.LJFF());
        jSONObject.put("action", data.LIZIZ());
        jSONObject.put("type", data.LJIIIIZZ());
        jSONObject.put("force_refresh", data.LJ());
        jSONObject.put("data", data.toString());
        jSONObject.put("code", i);
        C1002310c54.LIZLLL("client_refresh_diamond_msg_result", jSONObject);
    }

    public static void LJFF(RefreshMonitor refreshMonitor, String str) {
        JSONObject jSONObject = new JSONObject();
        if (str == null) {
            str = "";
        }
        jSONObject.put("logid", str);
        jSONObject.put("show", ProfileManager.VERSION);
        jSONObject.put("page_type", refreshMonitor.LIZ.getServerCode());
        jSONObject.put("scene_type", "");
        C1002310c54.LIZLLL("nearby_diamond_async_expose_card_show_status", jSONObject);
    }

    public final void LIZIZ(String str, boolean z) {
        String str2;
        JSONObject jSONObject = new JSONObject();
        if (str == null) {
            str = "";
        }
        jSONObject.put("logid", str);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        jSONObject.put("need_retry", str2);
        jSONObject.put("page_type", this.LIZ.getServerCode());
        C1002310c54.LIZLLL("nearby_diamond_async_expose_rcvd", jSONObject);
    }

    public static void LJII(C989620bkb data, int i, int i2) throws JSONException {
        Intrinsics.checkNotNullParameter(data, "data");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg_id", data.LJFF());
        jSONObject.put("action", data.LIZIZ());
        jSONObject.put("type", data.LJIIIIZZ());
        jSONObject.put("force_refresh", data.LJ());
        jSONObject.put("data", data.toString());
        jSONObject.put("code", i2);
        jSONObject.put("source", i);
        C1002310c54.LIZLLL("client_do_refresh_diamond_msg", jSONObject);
    }

    public final void LIZLLL(String str, String str2, String str3, boolean z) {
        String str4;
        JSONObject jSONObject = new JSONObject();
        if (str == null) {
            str = "";
        }
        jSONObject.put("newLogid", str);
        if (str2 == null) {
            str2 = "";
        }
        jSONObject.put("lastLogid", str2);
        if (z) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        jSONObject.put("trigger_source", str4);
        jSONObject.put("cancel_status", ProfileManager.VERSION);
        if (str3 == null) {
            str3 = "";
        }
        jSONObject.put("msg", str3);
        jSONObject.put("page_type", this.LIZ.getServerCode());
        C1002310c54.LIZLLL("nearby_diamond_async_expose_retry_cancel", jSONObject);
    }

    public final void LJI(C989620bkb data, int i, int i2, String msg) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg_id", data.LJFF());
        jSONObject.put("action", data.LIZIZ());
        jSONObject.put("type", data.LJIIIIZZ());
        jSONObject.put("force_refresh", data.LJ());
        jSONObject.put("data", data.toString());
        jSONObject.put("code", i2);
        jSONObject.put("source", i);
        jSONObject.put("msg", msg);
        C1002310c54.LIZLLL("client_receive_refresh_diamond_msg", jSONObject);
        Integer numLIZIZ = data.LIZIZ();
        if (numLIZIZ != null && numLIZIZ.intValue() == 3) {
            String strLJFF = data.LJFF();
            String strValueOf = String.valueOf(data.LJII());
            if (i2 == 100) {
                z = true;
            } else {
                z = false;
            }
            JSONObject jSONObject2 = new JSONObject();
            if (strLJFF == null) {
                strLJFF = "";
            }
            jSONObject2.put("logid", strLJFF);
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            jSONObject2.put("is_valid", str);
            jSONObject2.put("page_type", this.LIZ.getServerCode());
            jSONObject2.put("scene_type", strValueOf);
            C1002310c54.LIZLLL("nearby_diamond_async_card_update_msg", jSONObject2);
        }
    }
}
