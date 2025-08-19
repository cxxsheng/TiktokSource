package com.bytedance.locallife.host.tempo2.view;

import X.C0XNL;
import X.C1905690za8;
import X.C1906080zal;
import X.C1911960zkF;
import X.C1911980zkH;
import X.C1913900znN;
import X.C1914320zo3;
import X.C1916390zrO;
import X.C2226608hB;
import X.C305480BrT;
import X.C639130OvM;
import X.InterfaceC1912060zkP;
import X.InterfaceC207658167p;
import Y.AObserverS267S0100000_37;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.common.settings.DitoCommonSettings;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import defpackage.v2;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class PoiTempo2View extends DitoTempo2View implements JsEventSubscriber, InterfaceC1912060zkP {
    public final Map<String, Integer> C1;
    public int H0;
    public final boolean H1;
    public int L0;
    public final int L1;

    /* renamed from: O, reason: collision with root package name */
    public final String f8000O;
    public PoiDetail P;
    public final List<String> P0;
    public final int P1;
    public PoiBundle Q;
    public C1914320zo3 R;
    public C2226608hB S;
    public boolean T;
    public boolean U;
    public boolean V;
    public final HashSet<String> V0;
    public int W;
    public final AObserverS267S0100000_37 b1;
    public final AObserverS267S0100000_37 g1;
    public final AObserverS267S0100000_37 p1;
    public final AObserverS267S0100000_37 u1;
    public final AObserverS267S0100000_37 v1;
    public final AObserverS267S0100000_37 x1;
    public final Map<String, Long> y1;

    @Override // X.InterfaceC1912060zkP
    public String getName() {
        return C1911980zkH.LIZ(this);
    }

    @Override // com.bytedance.locallife.host.tempo2.view.DitoTempo2View, com.bytedance.locallife.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        getDataCenter().LJJJJZI(1, "poiHeadShowPics").removeObserver(this.b1);
        getDataCenter().LJJJJZI(1, "poi_detail_fmp_complete").removeObserver(this.g1);
        getDataCenter().LJJJJZI(1, "break_point_info").removeObserver(this.x1);
        Iterator<T> it = this.P0.iterator();
        while (it.hasNext()) {
            EventCenter.unregisterJsEventSubscriber((String) it.next(), this);
        }
        getDataCenter().LJIJJLI().removeObserver(this.u1);
        getDataCenter().LJJJJI().removeObserver(this.v1);
        getDitoViewModel().g.LJIJJLI().removeObserver(this.p1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.locallife.host.tempo2.view.DitoTempo2View
    public Map<String, Object> getTempoGlobalProps() {
        int iOptInt;
        JSONObject jSONObject = (JSONObject) getDataCenter().LJJJJZI(1, "break_point_info").getValue();
        if (jSONObject != null && (iOptInt = jSONObject.optInt("break_point_width", 0)) > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(super.getTempoGlobalProps());
            double dLIZLLL = C1906080zal.LIZLLL(Integer.valueOf(iOptInt));
            DuxWindowAdaptManager.INSTANCE.getClass();
            linkedHashMap.put("padAndFoldPercent", Integer.valueOf(MathKt__MathJVMKt.roundToInt((dLIZLLL / DuxWindowAdaptManager.LJI(null).getWidth()) * 100)));
            linkedHashMap.put("screenWidth", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(iOptInt))));
            linkedHashMap.put("contentWidth", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(iOptInt))));
            linkedHashMap.put("cubeScreenWidth", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(iOptInt))));
            return linkedHashMap;
        }
        return super.getTempoGlobalProps();
    }

    @Override // com.bytedance.locallife.host.tempo2.view.DitoTempo2View, com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() {
        PoiDetail poiDetail;
        PoiBundle poiBundle;
        C1914320zo3 c1914320zo3;
        C2226608hB c2226608hB;
        boolean z;
        super.onCreate();
        Object obj = getDitoViewModel().A.get("poi_detail");
        C1913900znN c1913900znN = null;
        if (obj instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj;
        } else {
            poiDetail = null;
        }
        this.P = poiDetail;
        Object obj2 = getDitoViewModel().A.get("poi_bundle");
        if (obj2 instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj2;
        } else {
            poiBundle = null;
        }
        this.Q = poiBundle;
        Object obj3 = getDitoViewModel().A.get("card_style");
        if (obj3 instanceof C1914320zo3) {
            c1914320zo3 = (C1914320zo3) obj3;
        } else {
            c1914320zo3 = null;
        }
        this.R = c1914320zo3;
        Object obj4 = getDitoViewModel().A.get("skin_style");
        if (obj4 instanceof C2226608hB) {
            c2226608hB = (C2226608hB) obj4;
        } else {
            c2226608hB = null;
        }
        this.S = c2226608hB;
        Object obj5 = getDitoViewModel().A.get("PoiDetailNewPageParams");
        if (obj5 instanceof C1913900znN) {
            c1913900znN = (C1913900znN) obj5;
        }
        if (c1913900znN != null && !c1913900znN.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        this.T = z;
        Iterator<T> it = this.P0.iterator();
        while (it.hasNext()) {
            EventCenter.registerJsEventSubscriber((String) it.next(), this);
        }
        getDataCenter().LJJJJZI(1, "poiHeadShowPics").observe(this, this.b1);
        getDataCenter().LJIJJLI().observe(this, this.u1);
        getDataCenter().LJJJJI().observe(this, this.v1);
        getDataCenter().LJIJJLI().observe(this, this.p1);
        getDataCenter().LJJJJZI(1, "poi_detail_fmp_complete").observe(this, this.g1);
        getDataCenter().LJJJJZI(1, "break_point_info").observe(this, this.x1);
    }

    @Override // com.bytedance.locallife.host.tempo2.view.DitoTempo2View
    public final Map<String, Object> LJJJJLI() throws JSONException {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        boolean zIsCollected;
        String str17;
        String str18;
        String str19;
        String str20;
        JSONObject jSONObject;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(MapsKt__MapsKt.emptyMap());
        InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
        PoiBundle poiBundle = this.Q;
        Map<String, Object> mapLIZ = null;
        String str21 = null;
        if (poiBundle != null) {
            str = poiBundle.cityCode;
        } else {
            str = null;
        }
        if (interfaceC207658167pLJIILL.LIZ(str)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        PoiBundle poiBundle2 = this.Q;
        String str22 = "";
        if (poiBundle2 == null || (str3 = poiBundle2.awemeid) == null) {
            str3 = "";
        }
        linkedHashMap.put("item_id", str3);
        linkedHashMap.put("enter_from", "poi_page");
        PoiBundle poiBundle3 = this.Q;
        if (poiBundle3 == null || (str4 = poiBundle3.enterId) == null) {
            str4 = "";
        }
        linkedHashMap.put("poi_enter_id", str4);
        PoiBundle poiBundle4 = this.Q;
        if (poiBundle4 == null || (str5 = poiBundle4.enterMethod) == null) {
            str5 = "";
        }
        linkedHashMap.put("poi_enter_method", str5);
        PoiBundle poiBundle5 = this.Q;
        if (poiBundle5 == null || (str6 = poiBundle5.from) == null) {
            str6 = "";
        }
        linkedHashMap.put("poi_enter_page", str6);
        PoiBundle poiBundle6 = this.Q;
        if (poiBundle6 == null || (str7 = poiBundle6.authorId) == null) {
            str7 = "";
        }
        linkedHashMap.put("author_id", str7);
        PoiBundle poiBundle7 = this.Q;
        if (poiBundle7 == null || (str8 = poiBundle7.poiId) == null) {
            str8 = "";
        }
        linkedHashMap.put("poi_id", str8);
        PoiBundle poiBundle8 = this.Q;
        if (poiBundle8 == null || (str9 = poiBundle8.backendType) == null) {
            str9 = "";
        }
        linkedHashMap.put("poi_backend_type", str9);
        linkedHashMap.put("poi_device_samecity", str2);
        linkedHashMap.put("force_theme", "");
        PoiBundle poiBundle9 = this.Q;
        if (poiBundle9 == null || (str10 = poiBundle9.previousPageExtra) == null) {
            str10 = "";
        }
        linkedHashMap.put("previous_page", str10);
        PoiBundle poiBundle10 = this.Q;
        if (poiBundle10 == null || (str11 = poiBundle10.cityCode) == null) {
            str11 = "";
        }
        linkedHashMap.put("city_info", str11);
        PoiBundle poiBundle11 = this.Q;
        if (poiBundle11 == null || (str12 = poiBundle11.enterSource) == null) {
            str12 = "";
        }
        linkedHashMap.put("enter_source", str12);
        PoiBundle poiBundle12 = this.Q;
        if (poiBundle12 == null || (str13 = poiBundle12.adCreativeId) == null) {
            str13 = "";
        }
        linkedHashMap.put("ad_creativeid", str13);
        PoiBundle poiBundle13 = this.Q;
        if (poiBundle13 == null || (str14 = poiBundle13.adGroupId) == null) {
            str14 = "";
        }
        linkedHashMap.put("ad_groupid", str14);
        PoiBundle poiBundle14 = this.Q;
        if (poiBundle14 == null || (str15 = poiBundle14.adLogExtra) == null) {
            str15 = "";
        }
        linkedHashMap.put("ad_logextra", str15);
        PoiBundle poiBundle15 = this.Q;
        if (poiBundle15 == null || (str16 = poiBundle15.poiName) == null) {
            str16 = "";
        }
        linkedHashMap.put("poi_name", str16);
        PoiDetail poiDetail = this.P;
        if (poiDetail != null) {
            zIsCollected = poiDetail.isCollected();
        } else {
            zIsCollected = false;
        }
        linkedHashMap.put("original_collected", Boolean.valueOf(zIsCollected));
        PoiBundle poiBundle16 = this.Q;
        if (poiBundle16 == null || (str17 = poiBundle16.serviceType) == null) {
            str17 = "";
        }
        linkedHashMap.put("service_type_bury", str17);
        linkedHashMap.put("preload", Boolean.FALSE);
        PoiBundle poiBundle17 = this.Q;
        if (poiBundle17 == null || (str18 = poiBundle17.lifeExtraInfo) == null) {
            str18 = "{}";
        }
        linkedHashMap.put("life_extra_info", str18);
        PoiBundle poiBundle18 = this.Q;
        if (poiBundle18 == null || (str19 = poiBundle18.fToken) == null) {
            str19 = "";
        }
        linkedHashMap.put("f_task_token", str19);
        PoiDetail poiDetail2 = this.P;
        if (poiDetail2 == null || (str20 = poiDetail2.lynxCommonData) == null) {
            str20 = "";
        }
        linkedHashMap.put("lynx_common_data", str20);
        linkedHashMap.put("font_scale", String.valueOf(HostServiceUtilsKt.LJIL().LIZJ()));
        String str23 = getDitoViewModel().z.get("dito_trace_session_id");
        if (str23 != null) {
            str22 = str23;
        }
        linkedHashMap.put("trace_session_id", str22);
        C2226608hB c2226608hB = this.S;
        if (c2226608hB != null) {
            C1905690za8 model = getModel();
            if (model != null) {
                str21 = model.LIZIZ.LIZIZ;
            }
            mapLIZ = c2226608hB.LIZ(str21);
        }
        if (mapLIZ != null && !mapLIZ.isEmpty() && mapLIZ != null) {
            linkedHashMap.put("poi_skin_style", mapLIZ);
        }
        Boolean bool = Boolean.TRUE;
        linkedHashMap.put("is_dito_container", bool);
        linkedHashMap.put("use_lepus_bridge", 1);
        linkedHashMap.put("use_native_module", 1);
        linkedHashMap.put("is_poi_detail_ng", Boolean.valueOf(this.T));
        C1914320zo3 c1914320zo3 = this.R;
        if (c1914320zo3 != null) {
            jSONObject = c1914320zo3.LIZ();
        } else {
            jSONObject = new JSONObject();
        }
        linkedHashMap.put("poi_detail_style", jSONObject);
        linkedHashMap.put("ui_efficient_opt", bool);
        return linkedHashMap;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJJIL(int i) {
        super.LJJJIL(i);
        if (getTempo2View() != null) {
            LJJJJZI("poi_lynx_card_scroll_rect");
            Long l = (Long) ((LinkedHashMap) this.y1).get("poi_lynx_card_scroll_rect");
            if (l != null) {
                l.longValue();
            }
        }
    }

    @Override // com.bytedance.locallife.host.tempo2.view.DitoTempo2View
    public final void LJJJJIZL(String originLynxUrl) {
        Intrinsics.checkNotNullParameter(originLynxUrl, "originLynxUrl");
        if (TextUtils.equals(Uri.parse(originLynxUrl).getQueryParameter("head_card"), "true")) {
            this.U = true;
        }
    }

    public final int LJJJJZI(String str) {
        Integer num = (Integer) ((LinkedHashMap) this.C1).get(str);
        if (num != null && num.intValue() > 0) {
            return num.intValue();
        }
        return 0;
    }

    public final void LJJJLIIL(boolean z) {
        this.V = z;
        TempoView tempo2View = getTempo2View();
        if (tempo2View != null) {
            tempo2View.LJIJI(new C639130OvM(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("direction", Integer.valueOf(!z ? 1 : 0))), "poi_page_direction", false, false));
        }
    }

    @Override // com.bytedance.locallife.host.tempo2.view.DitoTempo2View, com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.hos.tempo2.v.PoiTempo2View", "com_bytedance_locallife_host_tempo2_view_PoiTempo2View_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01dc  */
    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.host.tempo2.view.PoiTempo2View.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
    }

    @Override // X.InterfaceC1912060zkP
    public final boolean LJJIFFI(DitoViewModel viewModel, C1911960zkF ditoAction) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
        String str = ditoAction.LJFF;
        if (str != null) {
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("action_type", str), TuplesKt.to("action_params", ditoAction.LJII), TuplesKt.to("action_dito_params", ditoAction.LJI));
            TempoView tempo2View = getTempo2View();
            if (tempo2View != null) {
                tempo2View.LJIJI(new C639130OvM(mapMutableMapOf, str, false, false));
            }
            C1916390zrO c1916390zrO = C1916390zrO.LIZ;
            String str2 = this.f8000O;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("==>onJsbSubscribeAction handleAction callback:");
            sb.append(str);
            c1916390zrO.d(str2, StringBuilderCache.release(sb));
            return false;
        }
        C1916390zrO.LIZ.e(this.f8000O, "==>onJsbSubscribeAction handleAction callback no actionType");
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiTempo2View(Context context, AttributeSet attributeSet, int i) {
        Object baseContext;
        Activity activity;
        ContextWrapper contextWrapper;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f8000O = "PoiTempo2View";
        this.T = true;
        this.W = 3000;
        this.H0 = 5;
        this.L0 = 5;
        List<String> listSynchronizedList = Collections.synchronizedList(CollectionsKt__CollectionsKt.mutableListOf("dito_lynx_dispatch_action", "dito_lynx_invoke_event", "dito_lynx_subscribe_action", "dito_lynx_unsubscribe_action", "poi_lynx_dispatch_action", "poi_lynx_card_remove", "set_scroll_event_frequency", "bottom_key_action_bar_status_event", "poi_bottom_bar_service_button_info"));
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        this.P0 = listSynchronizedList;
        this.V0 = new HashSet<>();
        this.b1 = new AObserverS267S0100000_37(this, 102);
        this.g1 = new AObserverS267S0100000_37(this, 99);
        this.p1 = new AObserverS267S0100000_37(this, 98);
        this.u1 = new AObserverS267S0100000_37(this, 100);
        this.v1 = new AObserverS267S0100000_37(this, 101);
        this.x1 = new AObserverS267S0100000_37(this, 97);
        this.y1 = new LinkedHashMap();
        this.C1 = new LinkedHashMap();
        this.H1 = DitoCommonSettings.LIZ().getSendDitoBodyScrollDy();
        setMinimumHeight(1);
        this.L1 = C305480BrT.LIZIZ();
        Context context2 = getContext();
        if (!(context2 instanceof Activity) || (activity = (Activity) context2) == null) {
            Context context3 = getContext();
            if ((context3 instanceof ContextThemeWrapper) && (contextWrapper = (ContextWrapper) context3) != null) {
                baseContext = contextWrapper.getBaseContext();
            } else {
                baseContext = null;
            }
            activity = baseContext instanceof Activity ? (Activity) baseContext : null;
        }
        this.P1 = C305480BrT.LIZ(activity);
    }
}
