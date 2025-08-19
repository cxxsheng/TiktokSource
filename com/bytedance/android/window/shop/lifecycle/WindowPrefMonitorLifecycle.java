package com.bytedance.android.window.shop.lifecycle;

import X.C0E5M;
import X.C0NP7;
import X.C337620D5h;
import X.C358020Du1;
import X.C358040Du3;
import X.C358930DvU;
import X.C358940DvV;
import X.C358950DvW;
import X.C358960DvX;
import X.C609660Nov;
import X.C610750Nqg;
import X.InterfaceC338530D8u;
import X.InterfaceC609570Nom;
import android.content.Context;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.window.base.common.headlive.WindowV3LiveRoomVO;
import com.bytedance.android.ec.window.base.setting.WindowSettingKeys;
import com.bytedance.android.ec.window.base.utils.taskmanager.ECWindowTaskManager;
import com.bytedance.android.ec.window.base.utils.taskmanager.WindowExecutorType;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider;
import com.bytedance.android.window.shop.repository.dto.WindowHeaderResponseDTO;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.android.window.shop.widget.WindowTypeSeparatedAdapter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class WindowPrefMonitorLifecycle implements InterfaceC609570Nom {
    public final String LIZ;
    public C358940DvV LIZIZ;
    public C358930DvU LIZJ;

    @Override // X.InterfaceC609570Nom
    public final void LJIILIIL() {
        this.LIZIZ.LIZ = System.currentTimeMillis();
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIILLIIL() {
        this.LIZIZ.LJII = System.currentTimeMillis();
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIJ() {
        this.LIZIZ.LJIIL = System.currentTimeMillis();
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIJJ() {
        this.LIZIZ.LIZLLL = System.currentTimeMillis();
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIJJLI() {
        this.LIZIZ.LJIIIIZZ = System.currentTimeMillis();
    }

    @Override // X.InterfaceC609570Nom
    public final void LIZJ() {
        C358940DvV c358940DvV = this.LIZIZ;
        if (c358940DvV.LJFF != -1) {
            return;
        }
        c358940DvV.LJFF = System.currentTimeMillis();
    }

    @Override // X.InterfaceC609570Nom
    public final void LIZLLL() {
        C358940DvV c358940DvV = this.LIZIZ;
        if (c358940DvV.LJIIJ != -1) {
            return;
        }
        c358940DvV.LJIIJ = System.currentTimeMillis();
    }

    @Override // X.InterfaceC609570Nom
    public final void LJII() {
        C358940DvV c358940DvV = this.LIZIZ;
        if (c358940DvV.LJIIJJI != -1) {
            return;
        }
        c358940DvV.LJIIJJI = System.currentTimeMillis();
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIILJJIL(long j) {
        this.LIZIZ.LJIILLIIL = j;
    }

    @Override // X.InterfaceC609570Nom
    public final void LJ(ECWindowParam storeParam) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        this.LIZIZ.LIZIZ = System.currentTimeMillis();
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIIZILJ(ECWindowParam windowParam) {
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
        this.LIZIZ.LJIIIZ = System.currentTimeMillis();
    }

    public WindowPrefMonitorLifecycle(String entranceClassName) {
        Intrinsics.checkNotNullParameter(entranceClassName, "entranceClassName");
        this.LIZ = entranceClassName;
        this.LIZIZ = new C358940DvV();
        this.LIZJ = new C358930DvU(new ConcurrentHashMap());
    }

    @Override // X.InterfaceC609570Nom
    public final void LIZIZ(C0NP7 response) {
        String str;
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZIZ.LJ = System.currentTimeMillis();
        C358930DvU c358930DvU = this.LIZJ;
        C609660Nov c609660Nov = response.LIZJ;
        WindowV3LiveRoomVO windowV3LiveRoomVO = null;
        if (c609660Nov != null) {
            windowV3LiveRoomVO = c609660Nov.LJFF;
        }
        String str2 = ProfileManager.VERSION;
        if (windowV3LiveRoomVO == null) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c358930DvU.LIZ("flag_has_header_live", str);
        C358930DvU c358930DvU2 = this.LIZJ;
        C609660Nov c609660Nov2 = response.LIZJ;
        if (c609660Nov2 == null || c609660Nov2.LJI == null || c609660Nov2 == null || c609660Nov2.LJII == null) {
            str2 = "0";
        }
        c358930DvU2.LIZ("flag_use_custom_background", str2);
    }

    @Override // X.InterfaceC609570Nom
    public final void LJI(WindowTabInfoProvider response) {
        String strLIZJ;
        Object next;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(response, "response");
        C358940DvV c358940DvV = this.LIZIZ;
        if (c358940DvV.LJI != -1) {
            return;
        }
        c358940DvV.LJI = System.currentTimeMillis();
        Iterator<T> it = response.categories().iterator();
        while (true) {
            strLIZJ = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C610750Nqg) next).LIZIZ(), response.getTargetSelectCategoryId())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C610750Nqg c610750Nqg = (C610750Nqg) next;
        C358930DvU c358930DvU = this.LIZJ;
        if (c610750Nqg != null) {
            strLIZJ = c610750Nqg.LIZJ();
        }
        String str = "";
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        c358930DvU.LIZ("category_name", strLIZJ);
        C358930DvU c358930DvU2 = this.LIZJ;
        if (c610750Nqg != null && (strLIZIZ = c610750Nqg.LIZIZ()) != null) {
            str = strLIZIZ;
        }
        c358930DvU2.LIZ("category_id", str);
    }

    @Override // X.InterfaceC609570Nom
    public final InterfaceC609570Nom LJIIJJI(boolean z) {
        long j;
        WindowPrefMonitorLifecycle windowPrefMonitorLifecycle = new WindowPrefMonitorLifecycle(this.LIZ);
        C358940DvV c358940DvV = this.LIZIZ;
        c358940DvV.getClass();
        C358940DvV c358940DvV2 = new C358940DvV();
        c358940DvV2.LIZ = c358940DvV.LIZ;
        c358940DvV2.LIZIZ = c358940DvV.LIZIZ;
        c358940DvV2.LIZJ = c358940DvV.LIZJ;
        c358940DvV2.LIZLLL = c358940DvV.LIZLLL;
        c358940DvV2.LJ = c358940DvV.LJ;
        long j2 = -1;
        if (z) {
            j = c358940DvV.LJFF;
        } else {
            j = -1;
        }
        c358940DvV2.LJFF = j;
        if (z) {
            j2 = c358940DvV.LJI;
        }
        c358940DvV2.LJI = j2;
        c358940DvV2.LJII = c358940DvV.LJII;
        c358940DvV2.LJIIIIZZ = c358940DvV.LJIIIIZZ;
        c358940DvV2.LJIIIZ = c358940DvV.LJIIIZ;
        c358940DvV2.LJIJ = c358940DvV.LJIJ;
        windowPrefMonitorLifecycle.LIZIZ = c358940DvV2;
        C358930DvU c358930DvU = this.LIZJ;
        c358930DvU.getClass();
        windowPrefMonitorLifecycle.LIZJ = new C358930DvU(new ConcurrentHashMap(c358930DvU.LIZ));
        return windowPrefMonitorLifecycle;
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIJI(Context context, ECWindowParam windowParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
        Intrinsics.checkNotNullExpressionValue(UUID.randomUUID().toString(), "toString(...)");
        System.currentTimeMillis();
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIIJ(ECWindowParam windowParam, WindowHeaderResponseDTO response) {
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
        Intrinsics.checkNotNullParameter(response, "response");
        Lazy<ECWindowTaskManager> lazy = ECWindowTaskManager.LIZ;
        ECWindowTaskManager eCWindowTaskManagerLIZ = C358950DvW.LIZ();
        ALambdaS281S0300000_7 aLambdaS281S0300000_7 = new ALambdaS281S0300000_7(response, this, windowParam, 75);
        eCWindowTaskManagerLIZ.getClass();
        C358960DvX.LIZ.LIZ(WindowExecutorType.COMPUTE, aLambdaS281S0300000_7);
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIIIZ(Context context, ECWindowParam windowParam) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
        C358930DvU.LIZJ(this.LIZJ, "ec_perf_page_start_window", windowParam, null, null, 28);
        this.LIZIZ.LIZJ = System.currentTimeMillis();
        this.LIZJ.LIZ("sec_author_id", windowParam.getSecAuthorId());
        this.LIZJ.LIZ("entrance_location", windowParam.getEntranceLocation());
        this.LIZJ.LIZ("entrance_class_name", this.LIZ);
        C358930DvU c358930DvU = this.LIZJ;
        if (windowParam.isCroppedStyle()) {
            str = "split";
        } else {
            str = "full";
        }
        c358930DvU.LIZ("modal", str);
        C358930DvU c358930DvU2 = this.LIZJ;
        String lynx_window_preload_card_url = WindowSettingKeys.getLYNX_WINDOW_PRELOAD_CARD_URL();
        if (lynx_window_preload_card_url != null && lynx_window_preload_card_url.length() != 0) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        c358930DvU2.LIZ("flex_use_preload", str2);
        WindowLayoutType targetLayoutType = windowParam.getTargetLayoutType();
        if (targetLayoutType != null) {
            this.LIZJ.LIZ("goods_tab_layout", String.valueOf(Integer.valueOf(targetLayoutType.getType()).intValue()));
        }
        this.LIZJ.LIZ("select_category", String.valueOf(windowParam.getTargetCategory()));
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIIL(int i, Integer num, WindowTypeSeparatedAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    @Override // X.InterfaceC609570Nom
    public final void LJFF(ECWindowParam windowParam, WindowTabInfoProvider response, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
        Intrinsics.checkNotNullParameter(response, "response");
        Lazy<ECWindowTaskManager> lazy = ECWindowTaskManager.LIZ;
        ECWindowTaskManager eCWindowTaskManagerLIZ = C358950DvW.LIZ();
        ALambdaS281S0300000_7 aLambdaS281S0300000_7 = new ALambdaS281S0300000_7(response, this, windowParam, 76);
        eCWindowTaskManagerLIZ.getClass();
        C358960DvX.LIZ.LIZ(WindowExecutorType.COMPUTE, aLambdaS281S0300000_7);
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIILL(ECWindowParam windowParam, JSONObject jSONObject, JSONObject jSONObject2) {
        Object objValueOf;
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
        C358940DvV c358940DvV = this.LIZIZ;
        Object obj = null;
        if (jSONObject2 == null) {
            objValueOf = null;
        } else {
            try {
                objValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject2, "t_page_show"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.wi.sho1.lif.win2", "grea1pagssta8", "java/lang/Throwable", ProfileManager.VERSION);
                objValueOf = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objValueOf);
            }
        }
        Result.m1866constructorimpl(objValueOf);
        if (!Result.m1872isFailureimpl(objValueOf)) {
            obj = objValueOf;
        }
        Long l = (Long) obj;
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        c358940DvV.LJIILIIL = jCurrentTimeMillis;
    }

    public static void LJIL(WindowPrefMonitorLifecycle windowPrefMonitorLifecycle, C358040Du3 c358040Du3, ECWindowParam eCWindowParam) throws JSONException {
        C358930DvU c358930DvU = windowPrefMonitorLifecycle.LIZJ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("window_bhv_session_id", eCWindowParam.getWindowSessionId());
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, c358040Du3.LIZJ.LIZ);
        jSONObject.put("method", c358040Du3.LIZJ.LIZIZ);
        jSONObject.put("code", c358040Du3.LIZJ.LIZJ);
        jSONObject.put("socket_reused", c358040Du3.LIZJ.LJFF);
        jSONObject.put("connection_info", c358040Du3.LIZJ.LJI);
        jSONObject.put("net_thread_priority", c358040Du3.LIZJ.LJII);
        jSONObject.put("ttnet_version", c358040Du3.LIZJ.LJIIIIZZ);
        jSONObject.put("priority_level", c358040Du3.LIZJ.LJIIIZ);
        jSONObject.put("request_compress_type", c358040Du3.LIZJ.LJIIJ);
        jSONObject.put("response_compress_type", c358040Du3.LIZJ.LJIIJJI);
        jSONObject.put("effective_net_type", c358040Du3.LIZJ.LJIILIIL);
        jSONObject.put("real_net_type", c358040Du3.LIZJ.LJIILLIIL);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("window_bhv_session_id", eCWindowParam.getWindowSessionId());
            jSONObject2.put("before_stream", c358040Du3.LIZ.LIZ);
            jSONObject2.put("body_recv", c358040Du3.LIZ.LIZIZ);
            jSONObject2.put("connect_delay", c358040Du3.LIZ.LIZJ);
            jSONObject2.put("create_stream", c358040Du3.LIZ.LIZLLL);
            jSONObject2.put("dispatch", c358040Du3.LIZ.LJ);
            jSONObject2.put("dns", c358040Du3.LIZ.LJFF);
            jSONObject2.put("edge", c358040Du3.LIZ.LJI);
            jSONObject2.put("header_recv", c358040Du3.LIZ.LJII);
            jSONObject2.put("inner", c358040Du3.LIZ.LJIIIIZZ);
            jSONObject2.put("origin", c358040Du3.LIZ.LJIIIZ);
            jSONObject2.put("proxy", c358040Du3.LIZ.LJIIJ);
            jSONObject2.put("rtt", c358040Du3.LIZ.LJIIJJI);
            jSONObject2.put("security_callback", c358040Du3.LIZ.LJIIL);
            jSONObject2.put("send", c358040Du3.LIZ.LJIILIIL);
            jSONObject2.put("ssl", c358040Du3.LIZ.LJIILJJIL);
            jSONObject2.put("tcp", c358040Du3.LIZ.LJIILL);
            jSONObject2.put("ttfb", c358040Du3.LIZ.LJIILLIIL);
            jSONObject2.put("pre_request_duration", c358040Du3.LIZ.LJIJ);
            jSONObject2.put("net_total_duration", c358040Du3.LIZ.LJIJI);
            jSONObject2.put("after_request_duration", c358040Du3.LIZ.LJIJJ);
            jSONObject2.put("response_serializer_duration", c358040Du3.LIZ.LJIJJLI);
            jSONObject2.put("start_time", c358040Du3.LIZIZ.LIZ);
            jSONObject2.put("create_stream_start", c358040Du3.LIZIZ.LIZIZ);
            jSONObject2.put("create_stream_finish", c358040Du3.LIZIZ.LIZJ);
            jSONObject2.put("request_sent_time", c358040Du3.LIZIZ.LIZLLL);
            jSONObject2.put("response_recv_time", c358040Du3.LIZIZ.LJ);
            jSONObject2.put("end_time", c358040Du3.LIZIZ.LJFF);
            jSONObject2.put("ec_net_request_start", c358040Du3.LIZIZ.LJI);
            jSONObject2.put("ec_net_request_end", c358040Du3.LIZIZ.LJII);
            jSONObject2.put("app_level_request_start", c358040Du3.LIZIZ.LJIIIIZZ);
            jSONObject2.put("before_all_interceptors", c358040Du3.LIZIZ.LJIIIZ);
            jSONObject2.put("received_bytes", c358040Du3.LIZJ.LIZLLL);
            jSONObject2.put("sent_bytes", c358040Du3.LIZJ.LJ);
            jSONObject2.put("downlink_throughput", c358040Du3.LIZJ.LJIIL);
            jSONObject2.put("http_rtt", c358040Du3.LIZJ.LJIILJJIL);
            Result.m1866constructorimpl(jSONObject2.put("tcp_rtt", c358040Du3.LIZJ.LJIILL));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.wi.sho1.lif.win2", "rnet1per2e", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C358930DvU.LIZJ(c358930DvU, "ec_perf_duration_window_net", eCWindowParam, jSONObject, jSONObject2, 16);
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIIIIZZ(ECWindowParam windowParam, long j, JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
        this.LIZIZ.LJIILJJIL = j;
    }

    @Override // X.InterfaceC609570Nom
    public final void LIZ(ECWindowParam windowParam, long j, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = jSONObject;
        JSONObject jSONObject4 = jSONObject2;
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
        this.LIZIZ.LJIILL = j;
        C358930DvU c358930DvU = this.LIZJ;
        if (jSONObject4 == null) {
            jSONObject4 = new JSONObject();
        }
        jSONObject4.put("window_bhv_session_id", windowParam.getWindowSessionId());
        jSONObject4.put("t_page_route_start", this.LIZIZ.LIZ);
        jSONObject4.put("t_page_init_start", this.LIZIZ.LIZIZ);
        jSONObject4.put("t_page_init_end", this.LIZIZ.LIZJ);
        jSONObject4.put("t_request_header_start", this.LIZIZ.LIZLLL);
        jSONObject4.put("t_request_header_end", this.LIZIZ.LJ);
        jSONObject4.put("t_request_tab_start", this.LIZIZ.LJFF);
        jSONObject4.put("t_request_tab_end", this.LIZIZ.LJI);
        jSONObject4.put("t_render_header_start", this.LIZIZ.LJII);
        jSONObject4.put("t_render_header_end", this.LIZIZ.LJIIIIZZ);
        jSONObject4.put("t_render_live_end", this.LIZIZ.LJIIIZ);
        jSONObject4.put("t_render_tab_start", this.LIZIZ.LJIIJ);
        jSONObject4.put("t_tab_container_start", this.LIZIZ.LJIIJJI);
        jSONObject4.put("t_tab_container_ready", this.LIZIZ.LJIIL);
        jSONObject4.put("t_page_show", this.LIZIZ.LJIILIIL);
        jSONObject4.put("t_page_show_new", this.LIZIZ.LJIILJJIL);
        jSONObject4.put("t_page_show_with_lynx", this.LIZIZ.LJIILL);
        jSONObject4.put("t_page_show_with_lynx_ssr", this.LIZIZ.LJIILLIIL);
        C358020Du1 c358020Du1 = this.LIZIZ.LJIJ;
        if (c358020Du1 != null) {
            try {
                jSONObject4.put("net_header_start_time", c358020Du1.LIZ);
                jSONObject4.put("net_header_create_stream_start", c358020Du1.LIZIZ);
                jSONObject4.put("net_header_create_stream_finish", c358020Du1.LIZJ);
                jSONObject4.put("net_header_request_sent_time", c358020Du1.LIZLLL);
                jSONObject4.put("net_header_response_recv_time", c358020Du1.LJ);
                jSONObject4.put("net_header_end_time", c358020Du1.LJFF);
                jSONObject4.put("net_header_ec_net_request_start", c358020Du1.LJI);
                Result.m1866constructorimpl(jSONObject4.put("net_header_ec_net_request_end", c358020Du1.LJII));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.wi.sho1.lif.win2", "apnet1hea", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        C358020Du1 c358020Du12 = this.LIZIZ.LJIIZILJ;
        if (c358020Du12 != null) {
            try {
                jSONObject4.put("net_tab_start_time", c358020Du12.LIZ);
                jSONObject4.put("net_tab_create_stream_start", c358020Du12.LIZIZ);
                jSONObject4.put("net_tab_create_stream_finish", c358020Du12.LIZJ);
                jSONObject4.put("net_tab_request_sent_time", c358020Du12.LIZLLL);
                jSONObject4.put("net_tab_response_recv_time", c358020Du12.LJ);
                jSONObject4.put("net_tab_end_time", c358020Du12.LJFF);
                jSONObject4.put("net_tab_ec_net_request_start", c358020Du12.LJI);
                Result.m1866constructorimpl(jSONObject4.put("net_tab_ec_net_request_end", c358020Du12.LJII));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.wi.sho1.lif.win2", "apnet1tab", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (eCAppInfoService.isLocalTest() || eCAppInfoService.isDebug()) {
            C358940DvV c358940DvV = this.LIZIZ;
            jSONObject4.put("debug_router_duration", c358940DvV.LIZIZ - c358940DvV.LIZ);
            C358940DvV c358940DvV2 = this.LIZIZ;
            jSONObject4.put("debug_page_init_duration", c358940DvV2.LIZJ - c358940DvV2.LIZIZ);
            C358940DvV c358940DvV3 = this.LIZIZ;
            jSONObject4.put("debug_header_duration", c358940DvV3.LJ - c358940DvV3.LIZLLL);
            C358940DvV c358940DvV4 = this.LIZIZ;
            jSONObject4.put("debug_tab_duration", c358940DvV4.LJI - c358940DvV4.LJFF);
            C358940DvV c358940DvV5 = this.LIZIZ;
            jSONObject4.put("debug_tab_render_duration", c358940DvV5.LJIILIIL - c358940DvV5.LJIIJ);
            C358940DvV c358940DvV6 = this.LIZIZ;
            jSONObject4.put("debug_tab_render_duration_lynx", c358940DvV6.LJIILL - c358940DvV6.LJIIJ);
            C358940DvV c358940DvV7 = this.LIZIZ;
            jSONObject4.put("debug_render_header_duration", c358940DvV7.LJIIIIZZ - c358940DvV7.LJII);
            C358940DvV c358940DvV8 = this.LIZIZ;
            jSONObject4.put("debug_render_live_duration", c358940DvV8.LJIIIZ - c358940DvV8.LJIIIIZZ);
            C358940DvV c358940DvV9 = this.LIZIZ;
            jSONObject4.put("debug_block_header_duration", c358940DvV9.LJII - c358940DvV9.LJ);
            C358940DvV c358940DvV10 = this.LIZIZ;
            jSONObject4.put("debug_block_tab_duration", c358940DvV10.LJIIJ - c358940DvV10.LJI);
            C358940DvV c358940DvV11 = this.LIZIZ;
            jSONObject4.put("debug_tab_init_duration", c358940DvV11.LJIIL - c358940DvV11.LJIIJJI);
            C358940DvV c358940DvV12 = this.LIZIZ;
            jSONObject4.put("debug_render_tab_duration", c358940DvV12.LJIILIIL - c358940DvV12.LJIIL);
            C358940DvV c358940DvV13 = this.LIZIZ;
            jSONObject4.put("debug_total_duration", c358940DvV13.LJIILIIL - c358940DvV13.LIZ);
            C358940DvV c358940DvV14 = this.LIZIZ;
            jSONObject4.put("debug_total_duration_new", c358940DvV14.LJIILJJIL - c358940DvV14.LIZ);
            C358940DvV c358940DvV15 = this.LIZIZ;
            jSONObject4.put("debug_total_duration_lynx", c358940DvV15.LJIILL - c358940DvV15.LIZ);
            C358940DvV c358940DvV16 = this.LIZIZ;
            jSONObject4.put("debug_total_render_duration", c358940DvV16.LJIILIIL - c358940DvV16.LJIIJ);
            C358940DvV c358940DvV17 = this.LIZIZ;
            jSONObject4.put("debug_total_render_duration_new", c358940DvV17.LJIILJJIL - c358940DvV17.LJIIJ);
            C358940DvV c358940DvV18 = this.LIZIZ;
            jSONObject4.put("debug_total_render_duration_lynx", c358940DvV18.LJIILL - c358940DvV18.LJIIJ);
        }
        c358930DvU.getClass();
        if (jSONObject3 == null) {
            jSONObject3 = new JSONObject();
        }
        c358930DvU.LIZIZ(jSONObject3);
        C0E5M c0e5m = C0E5M.LIZ;
        InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(c0e5m.create("ec_perf_duration_window"));
        if (interfaceC338530D8u != null) {
            Iterator<String> itKeys = jSONObject4.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next);
                interfaceC338530D8u.LIZIZ(jSONObject4.get(next).toString(), next);
            }
            Iterator<String> itKeys2 = jSONObject3.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                Intrinsics.checkNotNull(next2);
                interfaceC338530D8u.LIZIZ(jSONObject3.get(next2).toString(), next2);
            }
            interfaceC338530D8u.LIZJ(C337620D5h.LJIJJLI(-1L, jSONObject4.get("t_page_route_start").toString()), "initial");
            interfaceC338530D8u.LIZJ(C337620D5h.LJIJJLI(-1L, jSONObject4.get("t_request_header_start").toString()), "request_start");
            interfaceC338530D8u.LIZJ(C337620D5h.LJIJJLI(-1L, jSONObject4.get("t_request_tab_end").toString()), "request_end");
            interfaceC338530D8u.LIZJ(C337620D5h.LJIJJLI(-1L, jSONObject4.get("t_render_tab_start").toString()), "render_start");
            interfaceC338530D8u.LIZJ(C337620D5h.LJIJJLI(-1L, jSONObject4.get("t_page_show").toString()), "render_end");
            interfaceC338530D8u.report();
        }
    }
}
