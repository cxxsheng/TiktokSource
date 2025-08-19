package com.ss.android.ugc.aweme.openplatform.auth;

import X.C0LI7;
import X.C0LIA;
import X.C1GL0;
import X.C2334621GKb;
import X.C2334661GKf;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response;
import com.ss.android.ugc.aweme.openplatform.manager.MetricManager;
import com.ss.android.ugc.aweme.openplatform.manager.StageType;
import com.ss.android.ugc.aweme.openplatform.model.AuthorizationRequest;
import com.ss.android.ugc.aweme.openplatform.viewmodel.BaseAuthViewModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class AuthMetric implements C1GL0 {
    public final BaseAuthViewModel LIZ;
    public final Lazy LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public Integer LJIIJ;
    public int LJIIJJI;

    public final MetricManager LIZIZ() {
        return (MetricManager) this.LIZIZ.getValue();
    }

    public AuthMetric(BaseAuthViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 234));
        this.LJIIIIZZ = "";
    }

    public static void LIZJ(AuthMetric authMetric, String stage, Map map) {
        StageType type = StageType.Normal;
        authMetric.getClass();
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(stage, "notify") && authMetric.LIZLLL == 0) {
            authMetric.LIZLLL = System.currentTimeMillis();
        }
        if (Intrinsics.areEqual(stage, "request_passport_auth_start") && authMetric.LJ == 0) {
            authMetric.LJ = System.currentTimeMillis();
        }
        if (map != null) {
            String str = (String) map.get("client_name");
            if (str != null && str.length() > 0) {
                authMetric.LJIIIIZZ = str;
            }
            Integer num = (Integer) map.get("is_skip_all");
            if (num != null) {
                authMetric.LJIIJ = num;
            }
            String str2 = (String) map.get("auth_info_all");
            if (str2 != null && str2.length() > 0) {
                authMetric.LJIIIZ = str2;
            }
            Integer num2 = (Integer) map.get("is_local_pkg");
            if (num2 != null) {
                authMetric.LJIIJJI = num2.intValue();
            }
            try {
                authMetric.LIZIZ().LJI().getHasMap().putAll(map);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.aut.AuthMetric", "mobLynxStage", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        MetricManager metricManagerLIZIZ = authMetric.LIZIZ();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("is_lynx", ProfileManager.VERSION);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.aut.AuthMetric", "mobLynxStage", "java/lang/Exception", ProfileManager.VERSION);
        }
        metricManagerLIZIZ.getClass();
        metricManagerLIZIZ.LIZJ(stage, type, jSONObject);
    }

    @Override // X.C1GL0
    public final void LIZ(String stage, EventJsonBuilder paramsBuilder, JSONObject jSONObject) throws JSONException, NumberFormatException {
        String str;
        String strLJ;
        int iIntValue;
        C0LI7 c0li7;
        C2334661GKf c2334661GKfLJJLIIIJLJLI;
        C2334621GKb c2334621GKbLIZJ;
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(paramsBuilder, "paramsBuilder");
        paramsBuilder.addValuePair("open_lynx_auth_duration", Long.valueOf(this.LJII - this.LIZJ));
        boolean zGl1 = this.LIZ.gl1();
        String str2 = ProfileManager.VERSION;
        if (!zGl1) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        paramsBuilder.addValuePair("is_lynx_auth", str);
        if (!this.LIZ.cl1().LJIILL()) {
            str2 = "0";
        }
        paramsBuilder.addValuePair("is_force_native", str2);
        AuthInfoV4Response value = this.LIZ.i.getValue();
        if (value == null || (c2334661GKfLJJLIIIJLJLI = value.LJJLIIIJLJLI()) == null || (c2334621GKbLIZJ = c2334661GKfLJJLIIIJLJLI.LIZJ()) == null || (strLJ = c2334621GKbLIZJ.LJ()) == null) {
            strLJ = this.LJIIIIZZ;
        }
        paramsBuilder.addValuePair("client_name", strLJ);
        String strJoinToString$default = this.LJIIIZ;
        if (strJoinToString$default == null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(this.LIZ.Zk1(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        paramsBuilder.addValuePair("auth_info_all", strJoinToString$default);
        Integer num = this.LJIIJ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = Integer.parseInt(this.LIZ.Yk1());
        }
        paramsBuilder.addValuePair("is_skip_all", Integer.valueOf(iIntValue));
        paramsBuilder.addValuePair("is_local_pkg", Integer.valueOf(this.LJIIJJI));
        long j = this.LIZLLL;
        if (j > 0) {
            paramsBuilder.addValuePair("open_sdk_auth_duration", Long.valueOf(j - this.LIZJ));
            paramsBuilder.addValuePair("open_sdk_auth_in_app_duration", Long.valueOf(this.LIZLLL - this.LIZ.cl1().LJIILIIL()));
        }
        long j2 = this.LJFF;
        if (j2 > 0) {
            long j3 = this.LJ;
            if (j3 > 0) {
                paramsBuilder.addValuePair("open_sdk_auth_completion", Long.valueOf(j2 - j3));
            }
        }
        paramsBuilder.addValuePair("total_ui_duration", Long.valueOf(this.LJI));
        paramsBuilder.addValuePair("total_login_duration", LIZIZ().LJII("login"));
        if (LIZIZ().LJIIIIZZ().containsKey("show_lynx_auth_page") && LIZIZ().LJIIIIZZ().containsKey("load_lynx_page")) {
            paramsBuilder.addValuePair("show_lynx_page_duration", LIZIZ().LJFF("show_lynx_auth_page", "load_lynx_page"));
        }
        if (LIZIZ().LJIIIIZZ().containsKey("load_lynx_page") && LIZIZ().LJIIIIZZ().containsKey("lynx_container_load_start")) {
            paramsBuilder.addValuePair("lynx_ready_duration", LIZIZ().LJFF("load_lynx_page", "lynx_container_load_start"));
        }
        if (LIZIZ().LJIIIIZZ().containsKey("lynx_container_load_start") && LIZIZ().LJIIIIZZ().containsKey("lynx_container_load_success")) {
            paramsBuilder.addValuePair("load_lynx_success_duration", LIZIZ().LJFF("lynx_container_load_start", "lynx_container_load_success"));
        }
        paramsBuilder.addValuePair("request_authInfo_duration", LIZIZ().LJII("request_authInfo"));
        paramsBuilder.addValuePair("request_passport_auth_duration", LIZIZ().LJII("request_passport_auth"));
        paramsBuilder.addValuePair("request_scan_qrcode_duration", LIZIZ().LJII("request_scan_qrcode"));
        paramsBuilder.addValuePair("request_confirm_qrcode_duration", LIZIZ().LJII("request_confirm_qrcode"));
        AuthorizationRequest authorizationRequestLJIIJ = this.LIZ.cl1().LJIIJ();
        if (authorizationRequestLJIIJ != null && (c0li7 = authorizationRequestLJIIJ.LJ) != null) {
            c0li7.LIZIZ(new C0LIA(stage, System.currentTimeMillis()), jSONObject);
        }
    }
}
