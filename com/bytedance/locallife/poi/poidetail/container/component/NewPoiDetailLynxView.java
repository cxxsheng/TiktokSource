package com.bytedance.locallife.poi.poidetail.container.component;

import X.C0XNL;
import X.C1019560cWt;
import X.C1276160jCl;
import X.C1539820q41;
import X.C1878450ysC;
import X.C1905980zab;
import X.C1906080zal;
import X.C1909630zgU;
import X.C1913900znN;
import X.C1914320zo3;
import X.C1915200zpT;
import X.C1915230zpW;
import X.C1915600zq7;
import X.C1GFA;
import Y.AObjectS174S0100000_37;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XKeyIterator;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView;
import com.bytedance.locallife.dito.common.model.LynxDitoModel;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.poi.experiment.PreloadCacheDataExperiment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class NewPoiDetailLynxView extends PoiBaseLynxView {
    public int C2;
    public boolean G2;
    public final AObjectS174S0100000_37 H2;
    public final AObjectS174S0100000_37 P2;
    public final AObjectS174S0100000_37 T2;
    public final AObjectS174S0100000_37 V2;
    public final AObjectS174S0100000_37 o3;
    public boolean p2;
    public boolean u2;
    public int v2;
    public int x2;
    public boolean y2;

    @Override // com.bytedance.locallife.poi.poidetail.container.component.PoiBaseLynxView
    public final List<String> LJLLL() {
        return CollectionsKt__CollectionsJVMKt.listOf("set_scroll_event_frequency");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    @Override // com.bytedance.locallife.poi.poidetail.container.component.PoiBaseLynxView, com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() {
        String str;
        DitoViewModel ditoViewModel = getDitoViewModel();
        ?? model = getModel();
        if (model != 0) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        C1019560cWt.LIZ(ditoViewModel, str, new ALambdaS921S0100000_37(this, 276));
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.component.PoiBaseLynxView
    public final CubeConfig LJLLJ() {
        Activity activityLJJLL = LJJLL();
        String str = null;
        if (activityLJJLL == null) {
            return null;
        }
        PoiBundle poiBundle = getPoiBundle();
        if (poiBundle != null) {
            str = poiBundle.sessionId;
        }
        return C1915200zpT.LIZ(activityLJJLL, str, C1909630zgU.LIZIZ());
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.component.PoiBaseLynxView, com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        if (LJJJJZI("bottom_key_action_bar")) {
            LJLIL("bottom_key_action_bar_status_event", this);
        }
        if (LJJJJZI("hotel_bottom_bar")) {
            LJLIL("poi_bottom_bar_service_button_info", this);
        }
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.component.PoiBaseLynxView
    public final Map<String, Object> LJLLLL() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("pageQueryItems", getDitoViewModel().B);
        linkedHashMap.put("imageSimpleCache", 1);
        C1915600zq7 c1915600zq7LIZLLL = C1915230zpW.LIZLLL(getDitoViewModel().d);
        if (c1915600zq7LIZLLL != null && c1915600zq7LIZLLL.LIZJ()) {
            linkedHashMap.put("preloadImgToMem", 1);
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.component.PoiBaseLynxView
    public final Map<String, Object> LJLLLLLL() throws JSONException {
        JSONObject jSONObject;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_poi_detail_ng", Boolean.valueOf(this.p2));
        linkedHashMap.put("ui_efficient_opt", Boolean.TRUE);
        C1914320zo3 cardStyle = getCardStyle();
        if (cardStyle != null) {
            jSONObject = cardStyle.LIZ();
        } else {
            jSONObject = new JSONObject();
        }
        linkedHashMap.put("poi_detail_style", jSONObject);
        return linkedHashMap;
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.component.PoiBaseLynxView, com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() {
        boolean z;
        C1913900znN c1913900znN;
        super.onCreate();
        Object obj = getDitoViewModel().A.get("PoiDetailNewPageParams");
        if ((obj instanceof C1913900znN) && (c1913900znN = (C1913900znN) obj) != null && !c1913900znN.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        this.p2 = z;
        if (LJJJJZI("bottom_key_action_bar")) {
            LJJLJLI("bottom_key_action_bar_status_event", this);
        }
        if (LJJJJZI("hotel_bottom_bar")) {
            LJJLJLI("poi_bottom_bar_service_button_info", this);
        }
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJJI() {
        super.LJJJI();
        getDataCenter().LJJJJI().removeObserver(this.P2);
        getDataCenter().LJIJJLI().removeObserver(this.H2);
        getDataCenter().LJJJJZI(1, "poiHeadShowPics").removeObserver(this.T2);
        getDataCenter().LJJJJZI(1, "ugc_comment_intent_action").removeObserver(this.V2);
        getDataCenter().LJJJJZI(1, "break_point_info").removeObserver(this.o3);
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.component.PoiBaseLynxView
    public final void LJLLILLLL() {
        getDataCenter().LJJJJZI(1, "poiHeadShowPics").observe(this, this.T2);
        getDataCenter().LJJJJZI(1, "ugc_comment_intent_action").observe(this, this.V2);
        getDataCenter().LJJJJZI(1, "break_point_info").observe(this, this.o3);
        getDataCenter().LJJJJI().observe(this, this.P2);
        getDataCenter().LJIJJLI().observe(this, this.H2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.locallife.poi.poidetail.container.component.PoiBaseLynxView
    public final void LJLJI() {
        String strLJIIJ;
        CubeInternalSchemaModel cubeInternalSchemaModelLJJJJLL = AbsDitoBaseLynxView.LJJJJLL(this);
        C1GFA.LIZ.getClass();
        String cardKey = C1GFA.LJI(cubeInternalSchemaModelLJJJJLL);
        if (cardKey != null && cardKey.length() != 0) {
            Intrinsics.checkNotNullParameter(cardKey, "cardKey");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lynx_data_cache_");
            sb.append(cardKey);
            String strRelease = StringBuilderCache.release(sb);
            if (!HostServiceUtilsKt.LJJJJZ().getBoolean("poi_repo", strRelease, false)) {
                HostServiceUtilsKt.LJJJJZ().LIZIZ("poi_repo", strRelease, true);
            } else if (((Number) PreloadCacheDataExperiment.LIZ.getValue()).intValue() != 0) {
                return;
            }
            String schema = cubeInternalSchemaModelLJJJJLL.getSchema();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LynxDitoModel lynxDitoModel = (LynxDitoModel) getModel();
            if (lynxDitoModel == null || (strLJIIJ = lynxDitoModel.LJIIJ()) == null) {
                strLJIIJ = "";
            }
            linkedHashMap.put("raw_data", strLJIIJ);
            C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
            Cube.LIZ(schema, linkedHashMap, 1, 5);
            Cube.LIZ(schema, linkedHashMap, 0, 20);
        }
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.component.PoiBaseLynxView
    public final void LJLJJI(String originLynxUrl) {
        Intrinsics.checkNotNullParameter(originLynxUrl, "originLynxUrl");
        if (TextUtils.equals(Uri.parse(originLynxUrl).getQueryParameter("head_card"), "true")) {
            this.u2 = true;
        }
    }

    public final void LJZL(boolean z) throws JSONException {
        this.y2 = z;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("direction", !z ? 1 : 0);
        LJLZ("poi_page_direction", jSONObject);
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.component.PoiBaseLynxView, com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.poi.con.com3.NewPoiDetailLynxView", "com_bytedance_locallife_poi_poidetail_container_component_NewPoiDetailLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.locallife.poi.poidetail.container.component.PoiBaseLynxView, com.bytedance.locallife.cube.api.i.ICubeListener
    public final void beforeUpdateProps(Map<String, Object> globalProps) {
        int iOptInt;
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        JSONObject jSONObject = (JSONObject) getDataCenter().LJJJJZI(1, "break_point_info").getValue();
        if (jSONObject != null && (iOptInt = jSONObject.optInt("break_point_width", 0)) > 0) {
            int iLIZLLL = C1906080zal.LIZLLL(Integer.valueOf(iOptInt));
            globalProps.put("screenWidth", Integer.valueOf(iLIZLLL));
            globalProps.put("contentWidth", Integer.valueOf(iLIZLLL));
            globalProps.put("cubeScreenWidth", Integer.valueOf(iLIZLLL));
            DuxWindowAdaptManager.INSTANCE.getClass();
            globalProps.put("padAndFoldPercent", Integer.valueOf(MathKt__MathJVMKt.roundToInt((iLIZLLL / DuxWindowAdaptManager.LJI(null).getWidth()) * 100)));
            IPoiLynxKitDelegate iPoiLynxKitDelegateLJJJLL = LJJJLL();
            if (iPoiLynxKitDelegateLJJJLL != null) {
                iPoiLynxKitDelegateLJJJLL.updateScreenMetrics(iOptInt, C1539820q41.LIZ());
            }
        }
    }

    @Subscribe
    public final void onGoodsDialogEvent(C1905980zab event) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ) {
            LJJLIIIJILLIZJL();
            return;
        }
        LJJIJ();
        if (!this.u2 || this.G2) {
            return;
        }
        String str2 = event.LIZ;
        PoiBundle poiBundle = getPoiBundle();
        if (poiBundle != null) {
            str = poiBundle.poiId;
        } else {
            str = null;
        }
        if (!TextUtils.equals(str2, str)) {
            return;
        }
        this.G2 = true;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "project");
        String str3 = getDitoViewModel().z.get("dito_trace_session_id");
        if (str3 == null) {
            str3 = "";
        }
        jSONObject.put("trace_session_id", str3);
        LJLZ("doIntentAction", jSONObject);
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.component.PoiBaseLynxView
    public final void LJLJL(Js2NativeEvent event) throws JSONException {
        int iOptInt;
        String strOptString;
        int iOptInt2;
        XReadableArray xReadableArrayOptArray;
        Intrinsics.checkNotNullParameter(event, "event");
        String eventName = event.getEventName();
        int iHashCode = eventName.hashCode();
        int iOptInt3 = 0;
        if (iHashCode != -1909583442) {
            if (iHashCode != 299192578) {
                if (iHashCode == 1350109030 && eventName.equals("poi_bottom_bar_service_button_info")) {
                    JSONObject jSONObject = new JSONObject();
                    XReadableMap params = event.getParams();
                    if (params != null) {
                        XKeyIterator xKeyIteratorKeyIterator = params.keyIterator();
                        while (xKeyIteratorKeyIterator.hasNextKey()) {
                            String strNextKey = xKeyIteratorKeyIterator.nextKey();
                            jSONObject.put(strNextKey, XCollectionsKt.optString(params, strNextKey, ""));
                        }
                    }
                    getDataCenter().LJJJJZI(1, "poi_bottom_bar_service_button_info").setValue(jSONObject);
                    return;
                }
                return;
            }
            if (eventName.equals("set_scroll_event_frequency")) {
                XReadableMap params2 = event.getParams();
                if (params2 == null || (strOptString = XCollectionsKt.optString(params2, "containerID", "")) == null) {
                    strOptString = "";
                }
                if (!TextUtils.isEmpty(getContainerID()) && StringsKt__StringsJVMKt.equals$default(getContainerID(), strOptString, false, 2, null)) {
                    XReadableMap params3 = event.getParams();
                    if (params3 != null) {
                        iOptInt2 = XCollectionsKt.optInt(params3, "timeInternal", 0);
                    } else {
                        iOptInt2 = 0;
                    }
                    XReadableMap params4 = event.getParams();
                    if (params4 != null && (xReadableArrayOptArray = XCollectionsKt.optArray(params4, "eventNames", null)) != null && xReadableArrayOptArray.size() > 0) {
                        int size = xReadableArrayOptArray.size();
                        while (iOptInt3 < size) {
                            String string = xReadableArrayOptArray.getString(iOptInt3);
                            if (!TextUtils.isEmpty(string)) {
                                getScrollEventTimeIntervalMap().put(string, Integer.valueOf(iOptInt2));
                            }
                            iOptInt3++;
                        }
                        return;
                    }
                    getScrollEventTimeIntervalMap().put("poi_d_event_scroll", Integer.valueOf(iOptInt2));
                    return;
                }
                return;
            }
            return;
        }
        if (eventName.equals("bottom_key_action_bar_status_event")) {
            XReadableMap params5 = event.getParams();
            if (params5 != null) {
                iOptInt = XCollectionsKt.optInt(params5, "height", 0);
            } else {
                iOptInt = 0;
            }
            XReadableMap params6 = event.getParams();
            if (params6 != null) {
                iOptInt3 = XCollectionsKt.optInt(params6, "status", 0);
            }
            MutableLiveData mutableLiveDataLJJJJZI = getDataCenter().LJJJJZI(1, "bottom_dito_view_status_changed");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("key_height_bottom_view", Float.valueOf(C1878450ysC.LIZ(getContext(), iOptInt)));
            jSONObject2.put("key_status_bottom_view", iOptInt3);
            mutableLiveDataLJJJJZI.setValue(jSONObject2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewPoiDetailLynxView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.p2 = true;
        this.v2 = 5;
        this.x2 = 5;
        this.C2 = 3000;
        this.H2 = new AObjectS174S0100000_37(this, 39);
        this.P2 = new AObjectS174S0100000_37(this, 40);
        this.T2 = new AObjectS174S0100000_37(this, 41);
        this.V2 = new AObjectS174S0100000_37(this, 42);
        this.o3 = new AObjectS174S0100000_37(this, 38);
    }
}
