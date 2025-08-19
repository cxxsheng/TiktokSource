package com.bytedance.locallife.host.tempo.view;

import X.C02A7;
import X.C0XNL;
import X.C1913900znN;
import X.C1914320zo3;
import X.C2226608hB;
import X.C506930Jnc;
import X.InterfaceC207658167p;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.tempo.api.ILoaderDelegate;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import defpackage.v2;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class PoiTempoView extends DitoTempoView<JsonObject> {
    public PoiDetail L;
    public PoiBundle M;
    public C1914320zo3 N;

    /* renamed from: O, reason: collision with root package name */
    public C2226608hB f7998O;
    public boolean P;

    public final PoiBundle getPoiBundle() {
        return this.M;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.locallife.host.tempo.view.DitoTempoView
    public final void LJJJJJL() {
        ILoaderDelegate delegate;
        Map<String, ? extends Object> mapEmptyMap;
        Map<String, ? extends Object> mapEmptyMap2;
        ILoaderDelegate delegate2 = getDelegate();
        if (delegate2 != null && !delegate2.LIZJ()) {
            ILoaderDelegate delegate3 = getDelegate();
            if (delegate3 != null) {
                JSONObject jSONObject = (JSONObject) getDataCenter().LJJJJZI(1, "poi_lifecycle_event").getValue();
                if (jSONObject != null) {
                    mapEmptyMap2 = C02A7.LJ(jSONObject);
                } else {
                    mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
                }
                delegate3.LJFF("poi_lifecycle_event", mapEmptyMap2);
            }
            ILoaderDelegate delegate4 = getDelegate();
            if (delegate4 != null) {
                JSONObject jSONObject2 = (JSONObject) getDataCenter().LJJJJZI(1, "poi_detail_ng_page_state_change").getValue();
                if (jSONObject2 != null) {
                    mapEmptyMap = C02A7.LJ(jSONObject2);
                } else {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                delegate4.LJFF("poi_detail_ng_page_state_change", mapEmptyMap);
            }
            JSONObject jSONObject3 = (JSONObject) getDataCenter().LJJJJZI(1, "poi_ugc_bottom_bar_show").getValue();
            if (jSONObject3 != null && (delegate = getDelegate()) != null) {
                delegate.LJFF("poi_ugc_bottom_bar_show", C02A7.LJ(jSONObject3));
            }
        }
    }

    @Override // com.bytedance.locallife.host.tempo.view.DitoTempoView, com.bytedance.locallife.dito.core.BaseDitoView
    public void onCreate() throws JSONException {
        PoiDetail poiDetail;
        PoiBundle poiBundle;
        C1914320zo3 c1914320zo3;
        C2226608hB c2226608hB;
        super.onCreate();
        Object obj = getDitoViewModel().A.get("poi_detail");
        C1913900znN c1913900znN = null;
        if (obj instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj;
        } else {
            poiDetail = null;
        }
        this.L = poiDetail;
        Object obj2 = getDitoViewModel().A.get("poi_bundle");
        if (obj2 instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj2;
        } else {
            poiBundle = null;
        }
        this.M = poiBundle;
        Object obj3 = getDitoViewModel().A.get("card_style");
        if (obj3 instanceof C1914320zo3) {
            c1914320zo3 = (C1914320zo3) obj3;
        } else {
            c1914320zo3 = null;
        }
        this.N = c1914320zo3;
        Object obj4 = getDitoViewModel().A.get("skin_style");
        if (obj4 instanceof C2226608hB) {
            c2226608hB = (C2226608hB) obj4;
        } else {
            c2226608hB = null;
        }
        this.f7998O = c2226608hB;
        Object obj5 = getDitoViewModel().A.get("PoiDetailNewPageParams");
        if (obj5 instanceof C1913900znN) {
            c1913900znN = (C1913900znN) obj5;
        }
        boolean z = false;
        if (c1913900znN != null && !c1913900znN.LIZ()) {
            z = true;
        }
        this.P = z;
        getDataCenter().LJJJJZI(1, "poi_lifecycle_event").observe(this, new C506930Jnc(new ALambdaS921S0100000_37(this, 254)));
        getDataCenter().LJJJJZI(1, "poi_detail_ng_page_state_change").observe(this, new C506930Jnc(new ALambdaS921S0100000_37(this, 255)));
        getDataCenter().LJJJJZI(1, "poi_ugc_bottom_bar_show").observe(this, new C506930Jnc(new ALambdaS921S0100000_37(this, 256)));
    }

    public final void setPoiBundle(PoiBundle poiBundle) {
        this.M = poiBundle;
    }

    public /* synthetic */ PoiTempoView(Context context) {
        this(context, null, 0);
    }

    @Override // com.bytedance.locallife.host.tempo.view.DitoTempoView, com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.hos.tem1.v.PoiTempoView", "com_bytedance_locallife_host_tempo_view_PoiTempoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.locallife.host.tempo.view.DitoTempoView
    public final void LJJJJIZL(Map<String, Object> extraDataMap) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        String str;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        Object obj15;
        Object obj16;
        Object objEmptyMap;
        Object obj17;
        Object obj18;
        Object obj19;
        Intrinsics.checkNotNullParameter(extraDataMap, "extraDataMap");
        PoiBundle poiBundle = this.M;
        Object obj20 = "";
        if (poiBundle == null || (obj = poiBundle.awemeid) == null) {
            obj = "";
        }
        extraDataMap.put("item_id", obj);
        extraDataMap.put("enter_from", "poi_page");
        PoiBundle poiBundle2 = this.M;
        if (poiBundle2 == null || (obj2 = poiBundle2.enterId) == null) {
            obj2 = "";
        }
        extraDataMap.put("poi_enter_id", obj2);
        PoiBundle poiBundle3 = this.M;
        if (poiBundle3 == null || (obj3 = poiBundle3.enterMethod) == null) {
            obj3 = "";
        }
        extraDataMap.put("poi_enter_method", obj3);
        PoiBundle poiBundle4 = this.M;
        if (poiBundle4 == null || (obj4 = poiBundle4.from) == null) {
            obj4 = "";
        }
        extraDataMap.put("poi_enter_page", obj4);
        PoiBundle poiBundle5 = this.M;
        if (poiBundle5 == null || (obj5 = poiBundle5.authorId) == null) {
            obj5 = "";
        }
        extraDataMap.put("author_id", obj5);
        PoiBundle poiBundle6 = this.M;
        if (poiBundle6 == null || (obj6 = poiBundle6.poiId) == null) {
            obj6 = "";
        }
        extraDataMap.put("poi_id", obj6);
        PoiBundle poiBundle7 = this.M;
        if (poiBundle7 == null || (obj7 = poiBundle7.backendType) == null) {
            obj7 = "";
        }
        extraDataMap.put("poi_backend_type", obj7);
        InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
        PoiBundle poiBundle8 = this.M;
        Map<String, Object> mapLIZ = null;
        String str2 = null;
        if (poiBundle8 != null) {
            str = poiBundle8.cityCode;
        } else {
            str = null;
        }
        if (interfaceC207658167pLJIILL.LIZ(str)) {
            obj8 = ProfileManager.VERSION;
        } else {
            obj8 = "0";
        }
        extraDataMap.put("poi_device_samecity", obj8);
        extraDataMap.put("force_theme", "");
        PoiBundle poiBundle9 = this.M;
        if (poiBundle9 == null || (obj9 = poiBundle9.previousPageExtra) == null) {
            obj9 = "";
        }
        extraDataMap.put("previous_page", obj9);
        PoiBundle poiBundle10 = this.M;
        if (poiBundle10 == null || (obj10 = poiBundle10.cityCode) == null) {
            obj10 = "";
        }
        extraDataMap.put("city_info", obj10);
        PoiBundle poiBundle11 = this.M;
        if (poiBundle11 == null || (obj11 = poiBundle11.enterSource) == null) {
            obj11 = "";
        }
        extraDataMap.put("enter_source", obj11);
        PoiBundle poiBundle12 = this.M;
        if (poiBundle12 == null || (obj12 = poiBundle12.adCreativeId) == null) {
            obj12 = "";
        }
        extraDataMap.put("ad_creativeid", obj12);
        PoiBundle poiBundle13 = this.M;
        if (poiBundle13 == null || (obj13 = poiBundle13.adGroupId) == null) {
            obj13 = "";
        }
        extraDataMap.put("ad_groupid", obj13);
        PoiBundle poiBundle14 = this.M;
        if (poiBundle14 == null || (obj14 = poiBundle14.adLogExtra) == null) {
            obj14 = "";
        }
        extraDataMap.put("ad_logextra", obj14);
        PoiBundle poiBundle15 = this.M;
        if (poiBundle15 == null || (obj15 = poiBundle15.serviceType) == null) {
            obj15 = "";
        }
        extraDataMap.put("service_type_bury", obj15);
        PoiBundle poiBundle16 = this.M;
        if (poiBundle16 == null || (obj16 = poiBundle16.fToken) == null) {
            obj16 = "";
        }
        extraDataMap.put("f_task_token", obj16);
        Object obj21 = getDitoViewModel().z.get("dito_trace_session_id");
        if (obj21 == null) {
            obj21 = "";
        }
        extraDataMap.put("trace_session_id", obj21);
        Object obj22 = Boolean.TRUE;
        extraDataMap.put("is_dito_container", obj22);
        C1914320zo3 c1914320zo3 = this.N;
        if (c1914320zo3 != null) {
            objEmptyMap = C02A7.LJ(c1914320zo3.LIZ());
        } else {
            objEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        extraDataMap.put("poi_detail_style", objEmptyMap);
        C2226608hB c2226608hB = this.f7998O;
        if (c2226608hB != null) {
            DitoTempoModel<T> model = getModel();
            if (model != null) {
                str2 = model.LIZIZ.LIZIZ;
            }
            mapLIZ = c2226608hB.LIZ(str2);
        }
        boolean zIsCollected = false;
        if (mapLIZ != null && (!mapLIZ.isEmpty())) {
            extraDataMap.put("poi_skin_style", mapLIZ);
        }
        extraDataMap.put("ui_efficient_opt", obj22);
        PoiBundle poiBundle17 = this.M;
        if (poiBundle17 == null || (obj17 = poiBundle17.lifeExtraInfo) == null) {
            obj17 = "{}";
        }
        extraDataMap.put("life_extra_info", obj17);
        extraDataMap.put("is_poi_detail_ng", Boolean.valueOf(this.P));
        DitoTempoModel<T> model2 = getModel();
        if (model2 != null && (obj19 = model2.LIZIZ.LIZIZ) != null) {
            extraDataMap.put("node_tag", obj19);
        }
        PoiBundle poiBundle18 = this.M;
        if (poiBundle18 != null && (obj18 = poiBundle18.poiName) != null) {
            obj20 = obj18;
        }
        extraDataMap.put("poi_name", obj20);
        PoiDetail poiDetail = this.L;
        if (poiDetail != null) {
            zIsCollected = poiDetail.isCollected();
        }
        extraDataMap.put("original_collected", Boolean.valueOf(zIsCollected));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiTempoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.P = true;
    }
}
