package com.ss.android.ugc.aweme.newdetail.widget.lynx;

import X.C0XNL;
import X.C14HE;
import X.C160M;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.newdetail.widget.SimpleLynxView;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class PoiSimpleLynxView extends SimpleLynxView {
    public boolean f;
    public final int g;
    public PoiBundle h;
    public PoiDetail i;
    public BaseDitoView<?> j;
    public DitoViewModel k;
    public final Map<String, Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, Long> f11441m;
    public int n;
    public int o;
    public boolean p;
    public int q;

    public final void LJ() {
        ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
        Cube.LJIIL(this.a);
        EventCenter.unregisterJsEventSubscriber("poi_header_content_change", getJsEventSubscriber());
        EventCenter.unregisterJsEventSubscriber("poi_header_content_muted_change_lynx", getJsEventSubscriber());
        EventCenter.unregisterJsEventSubscriber("set_scroll_event_frequency", getJsEventSubscriber());
        EventCenter.unregisterJsEventSubscriber("add_no_action_view", getJsEventSubscriber());
    }

    @Override // com.ss.android.ugc.aweme.newdetail.widget.SimpleLynxView
    public Map<String, Object> getLynxParams() {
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
        PoiBundle poiBundle = this.h;
        if (poiBundle != null) {
            str = poiBundle.cityCode;
        } else {
            str = null;
        }
        if (C160M.LIZJ(str)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(super.getLynxParams());
        PoiBundle poiBundle2 = this.h;
        String str15 = "";
        if (poiBundle2 == null || (str3 = poiBundle2.enterId) == null) {
            str3 = "";
        }
        linkedHashMap.put("poi_bundle_key", str3);
        PoiBundle poiBundle3 = this.h;
        if (poiBundle3 == null || (str4 = poiBundle3.awemeid) == null) {
            str4 = "";
        }
        linkedHashMap.put("item_id", str4);
        linkedHashMap.put("enter_from", "poi_page");
        PoiBundle poiBundle4 = this.h;
        if (poiBundle4 == null || (str5 = poiBundle4.enterId) == null) {
            str5 = "";
        }
        linkedHashMap.put("poi_enter_id", str5);
        PoiBundle poiBundle5 = this.h;
        if (poiBundle5 == null || (str6 = poiBundle5.enterMethod) == null) {
            str6 = "";
        }
        linkedHashMap.put("poi_enter_method", str6);
        PoiBundle poiBundle6 = this.h;
        if (poiBundle6 == null || (str7 = poiBundle6.from) == null) {
            str7 = "";
        }
        linkedHashMap.put("poi_enter_page", str7);
        PoiBundle poiBundle7 = this.h;
        if (poiBundle7 == null || (str8 = poiBundle7.authorId) == null) {
            str8 = "";
        }
        linkedHashMap.put("author_id", str8);
        PoiBundle poiBundle8 = this.h;
        if (poiBundle8 == null || (str9 = poiBundle8.poiId) == null) {
            str9 = "";
        }
        linkedHashMap.put("poi_id", str9);
        PoiBundle poiBundle9 = this.h;
        if (poiBundle9 == null || (str10 = poiBundle9.backendType) == null) {
            str10 = "";
        }
        linkedHashMap.put("poi_backend_type", str10);
        linkedHashMap.put("poi_device_samecity", str2);
        PoiBundle poiBundle10 = this.h;
        if (poiBundle10 == null || (str11 = poiBundle10.cityCode) == null) {
            str11 = "";
        }
        linkedHashMap.put("city_info", str11);
        PoiBundle poiBundle11 = this.h;
        if (poiBundle11 == null || (str12 = poiBundle11.lifeExtraInfo) == null) {
            str12 = "{}";
        }
        linkedHashMap.put("life_extra_info", str12);
        linkedHashMap.put("is_poi_detail_ng", Boolean.valueOf(this.f));
        PoiBundle poiBundle12 = this.h;
        if (poiBundle12 != null && (str14 = poiBundle12.enterId) != null) {
            str15 = str14;
        }
        linkedHashMap.put("trace_session_id", str15);
        PoiDetail poiDetail = this.i;
        if (poiDetail != null && (str13 = poiDetail.lynxCommonData) != null) {
            linkedHashMap.put("lynx_common_data", str13);
        }
        return linkedHashMap;
    }

    public final int LIZLLL(String str) {
        Integer num = (Integer) ((LinkedHashMap) this.l).get(str);
        if (num != null && num.intValue() > 0) {
            return num.intValue();
        }
        return 0;
    }

    public final void LJII(boolean z) throws JSONException {
        this.p = z;
        IPoiLynxKitDelegate delegate = getDelegate();
        if (delegate != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("direction", !z ? 1 : 0);
            delegate.sendEvent("poi_page_direction", jSONObject);
        }
    }

    public final void LJI(int i) {
        IPoiLynxKitDelegate delegate;
        this.o = i;
        if (i == 4 || i == 6) {
            this.n = i;
        }
        if (this.f && LIZLLL("poi_page_scroll_state") > 0 && (delegate = getDelegate()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("state", i);
            delegate.sendEvent("poi_page_scroll_state", jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.newdetail.widget.SimpleLynxView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.w.ly.PoiSimpleLynxView", "com_ss_android_ugc_aweme_newdetail_widget_lynx_PoiSimpleLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a2  */
    @Override // com.ss.android.ugc.aweme.newdetail.widget.SimpleLynxView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "lynxUrl"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0zpU r4 = X.C1915210zpU.LIZLLL
            r4.getClass()
            java.lang.Boolean r2 = X.C1915210zpU.LIZLLL(r6)
            r3 = 0
            if (r2 != 0) goto L44
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r0 = r5.k
            if (r0 == 0) goto La6
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoDataCenter r0 = r0.g
            if (r0 == 0) goto La6
            X.0zib r0 = r0.LJJIII()
            if (r0 == 0) goto La6
            java.lang.Object r0 = r0.getValue()
            X.0zgs r0 = (X.C1909870zgs) r0
            if (r0 == 0) goto La6
            java.lang.String r1 = r0.LIZ
        L29:
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r0 = r5.k
            if (r0 == 0) goto La4
            java.lang.String r0 = com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt.LJ(r0)
        L31:
            java.lang.Object r0 = r4.LIZIZ(r1, r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto La2
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto La2
        L40:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
        L44:
            com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate r0 = r5.getDelegate()
            if (r0 == 0) goto L61
            com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext r0 = r0.getCubeContext()
            if (r0 == 0) goto L61
            com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig r0 = r0.LJIJI
            if (r0 == 0) goto L61
            com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig r1 = r0.getLynxLoadConfig()
            if (r1 == 0) goto L61
            boolean r0 = r2.booleanValue()
            r1.setEnablePreFetchImage(r0)
        L61:
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r0 = r5.k
            if (r0 == 0) goto L7d
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r1 = r0.A
            if (r1 == 0) goto L7d
            com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate r2 = r5.getDelegate()
            if (r2 == 0) goto L7d
            java.lang.String r0 = "pageQueryItems"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r0)
            r0 = 2
            com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate.DefaultImpls.updateGlobalProps$default(r2, r1, r3, r0, r3)
        L7d:
            java.lang.String r1 = "poi_header_content_change"
            com.bytedance.ies.xbridge.event.JsEventSubscriber r0 = r5.getJsEventSubscriber()
            com.bytedance.ies.xbridge.event.EventCenter.registerJsEventSubscriber(r1, r0)
            java.lang.String r1 = "poi_header_content_muted_change_lynx"
            com.bytedance.ies.xbridge.event.JsEventSubscriber r0 = r5.getJsEventSubscriber()
            com.bytedance.ies.xbridge.event.EventCenter.registerJsEventSubscriber(r1, r0)
            java.lang.String r1 = "set_scroll_event_frequency"
            com.bytedance.ies.xbridge.event.JsEventSubscriber r0 = r5.getJsEventSubscriber()
            com.bytedance.ies.xbridge.event.EventCenter.registerJsEventSubscriber(r1, r0)
            java.lang.String r1 = "add_no_action_view"
            com.bytedance.ies.xbridge.event.JsEventSubscriber r0 = r5.getJsEventSubscriber()
            com.bytedance.ies.xbridge.event.EventCenter.registerJsEventSubscriber(r1, r0)
            return
        La2:
            r1 = 0
            goto L40
        La4:
            r0 = r3
            goto L31
        La6:
            r1 = r3
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.widget.lynx.PoiSimpleLynxView.LIZJ(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(X.C1909810zgm r11) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.widget.lynx.PoiSimpleLynxView.LJFF(X.0zgm):void");
    }

    @Override // com.ss.android.ugc.aweme.newdetail.widget.SimpleLynxView
    public final void LIZIZ(Js2NativeEvent jsEvent) throws JSONException {
        String str;
        DitoViewModel ditoViewModel;
        DitoDataCenter ditoDataCenter;
        CubeContext cubeContext;
        String strOptString;
        String str2;
        DitoViewModel ditoViewModel2;
        DitoDataCenter ditoDataCenter2;
        String strOptString2;
        Integer numValueOf;
        CubeContext cubeContext2;
        String strOptString3;
        String strOptString4;
        String str3;
        String strOptString5;
        View viewRealView;
        DitoDataCenter ditoDataCenter3;
        LynxView lynxView;
        CubeContext cubeContext3;
        String str4;
        int iOptInt;
        XReadableArray xReadableArrayOptArray;
        CubeContext cubeContext4;
        String strOptString6;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        String str5 = "";
        String strOptString7 = null;
        viewFindViewByIdSelector = null;
        View viewFindViewByIdSelector = null;
        String strOptString8 = null;
        if (Intrinsics.areEqual(jsEvent.getEventName(), "set_scroll_event_frequency")) {
            XReadableMap params = jsEvent.getParams();
            if (params != null && (strOptString6 = XCollectionsKt.optString(params, "containerID", "")) != null) {
                str5 = strOptString6;
            }
            IPoiLynxKitDelegate delegate = getDelegate();
            if (delegate != null && (cubeContext4 = delegate.getCubeContext()) != null) {
                str4 = cubeContext4.LJIILL;
            } else {
                str4 = null;
            }
            if (!TextUtils.isEmpty(str4) && StringsKt__StringsJVMKt.equals$default(str4, str5, false, 2, null)) {
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null) {
                    iOptInt = XCollectionsKt.optInt(params2, "timeInternal", 0);
                } else {
                    iOptInt = 0;
                }
                XReadableMap params3 = jsEvent.getParams();
                if (params3 != null && (xReadableArrayOptArray = XCollectionsKt.optArray(params3, "eventNames", null)) != null && xReadableArrayOptArray.size() > 0) {
                    int size = xReadableArrayOptArray.size();
                    for (int i = 0; i < size; i++) {
                        String string = xReadableArrayOptArray.getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            this.l.put(string, Integer.valueOf(iOptInt));
                        }
                    }
                    return;
                }
                this.l.put("poi_d_event_scroll", Integer.valueOf(iOptInt));
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(jsEvent.getEventName(), "add_no_action_view")) {
            XReadableMap params4 = jsEvent.getParams();
            if (params4 == null || (strOptString4 = XCollectionsKt.optString(params4, "containerID", "")) == null) {
                strOptString4 = "";
            }
            IPoiLynxKitDelegate delegate2 = getDelegate();
            if (delegate2 != null && (cubeContext3 = delegate2.getCubeContext()) != null) {
                str3 = cubeContext3.LJIILL;
            } else {
                str3 = null;
            }
            if (!TextUtils.isEmpty(str3) && StringsKt__StringsJVMKt.equals$default(str3, strOptString4, false, 2, null)) {
                XReadableMap params5 = jsEvent.getParams();
                if (params5 != null) {
                    strOptString5 = XCollectionsKt.optString(params5, "viewID", "");
                } else {
                    strOptString5 = null;
                }
                IPoiLynxKitDelegate delegate3 = getDelegate();
                if (delegate3 != null) {
                    viewRealView = delegate3.realView();
                } else {
                    viewRealView = null;
                }
                if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
                    viewFindViewByIdSelector = lynxView.findViewByIdSelector(strOptString5);
                }
                Rect rect = new Rect();
                if (viewFindViewByIdSelector != null) {
                    viewFindViewByIdSelector.getGlobalVisibleRect(rect);
                }
                DitoViewModel ditoViewModel3 = this.k;
                if (ditoViewModel3 != null && (ditoDataCenter3 = ditoViewModel3.g) != null) {
                    MutableLiveData mutableLiveDataLJJJJZ = ditoDataCenter3.LJJJJZ(1, "header_back_predraw");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("top", rect.top);
                    jSONObject.put("bottom", rect.bottom);
                    jSONObject.put("left", rect.left);
                    jSONObject.put("right", rect.right);
                    mutableLiveDataLJJJJZ.setValue(jSONObject);
                    return;
                }
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(jsEvent.getEventName(), "poi_header_content_change")) {
            XReadableMap params6 = jsEvent.getParams();
            if (params6 != null && (strOptString3 = XCollectionsKt.optString(params6, "containerID", "")) != null) {
                str5 = strOptString3;
            }
            IPoiLynxKitDelegate delegate4 = getDelegate();
            if (delegate4 != null && (cubeContext2 = delegate4.getCubeContext()) != null) {
                str2 = cubeContext2.LJIILL;
            } else {
                str2 = null;
            }
            if (!TextUtils.isEmpty(str2) && StringsKt__StringsJVMKt.equals$default(str2, str5, false, 2, null) && (ditoViewModel2 = this.k) != null && (ditoDataCenter2 = ditoViewModel2.g) != null) {
                MutableLiveData mutableLiveDataLJJJJZ2 = ditoDataCenter2.LJJJJZ(1, "poi_header_content_change");
                JSONObject jSONObject2 = new JSONObject();
                XReadableMap params7 = jsEvent.getParams();
                if (params7 != null) {
                    strOptString2 = XCollectionsKt.optString(params7, "tab_id", "");
                } else {
                    strOptString2 = null;
                }
                jSONObject2.put("tab_id", strOptString2);
                XReadableMap params8 = jsEvent.getParams();
                if (params8 != null) {
                    numValueOf = Integer.valueOf(XCollectionsKt.optInt(params8, "inner_index", 0));
                } else {
                    numValueOf = null;
                }
                jSONObject2.put("inner_index", numValueOf);
                XReadableMap params9 = jsEvent.getParams();
                if (params9 != null) {
                    strOptString8 = XCollectionsKt.optString(params9, "action", "");
                }
                jSONObject2.put("action", strOptString8);
                mutableLiveDataLJJJJZ2.setValue(jSONObject2);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(jsEvent.getEventName(), "poi_header_content_muted_change_lynx")) {
            XReadableMap params10 = jsEvent.getParams();
            if (params10 != null && (strOptString = XCollectionsKt.optString(params10, "containerID", "")) != null) {
                str5 = strOptString;
            }
            IPoiLynxKitDelegate delegate5 = getDelegate();
            if (delegate5 != null && (cubeContext = delegate5.getCubeContext()) != null) {
                str = cubeContext.LJIILL;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str) && StringsKt__StringsJVMKt.equals$default(str, str5, false, 2, null) && (ditoViewModel = this.k) != null && (ditoDataCenter = ditoViewModel.g) != null) {
                MutableLiveData mutableLiveDataLJJJJZ3 = ditoDataCenter.LJJJJZ(1, "poi_header_content_muted_change");
                JSONObject jSONObject3 = new JSONObject();
                XReadableMap params11 = jsEvent.getParams();
                if (params11 != null) {
                    strOptString7 = XCollectionsKt.optString(params11, "muted_status", "");
                }
                jSONObject3.put("muted", strOptString7);
                mutableLiveDataLJJJJZ3.setValue(jSONObject3);
            }
        }
    }

    public final void LJIIIIZZ(boolean z, BaseDitoView ditoView) {
        PoiBundle poiBundle;
        Intrinsics.checkNotNullParameter(ditoView, "ditoView");
        this.j = ditoView;
        this.f = z;
        DitoViewModel ditoViewModel = ditoView.getDitoViewModel();
        this.k = ditoViewModel;
        if (ditoViewModel != null) {
            Object obj = ditoViewModel.z.get("poi_bundle");
            PoiDetail poiDetail = null;
            if (obj instanceof PoiBundle) {
                poiBundle = (PoiBundle) obj;
            } else {
                poiBundle = null;
            }
            this.h = poiBundle;
            Object obj2 = ditoViewModel.z.get("poi_detail");
            if (obj2 instanceof PoiDetail) {
                poiDetail = (PoiDetail) obj2;
            }
            this.i = poiDetail;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiSimpleLynxView(Context context, AttributeSet attrs) {
        Activity activity;
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.f = true;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.l = linkedHashMap;
        this.f11441m = new LinkedHashMap();
        this.n = 5;
        this.o = 5;
        this.q = 3000;
        Context context2 = getContext();
        if (context2 instanceof Activity) {
            activity = (Activity) context2;
        } else {
            activity = null;
        }
        this.g = C14HE.LJIIZILJ(activity);
        linkedHashMap.put("poi_d_event_scroll", 16);
    }
}
