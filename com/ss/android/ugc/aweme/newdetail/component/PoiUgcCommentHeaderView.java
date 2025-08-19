package com.ss.android.ugc.aweme.newdetail.component;

import X.C0XNL;
import X.C1002310c54;
import X.C167H;
import X.C1899260zPl;
import X.C1909080zfb;
import X.C1909400zg7;
import X.C1909420zg9;
import X.C1909610zgS;
import X.C1918340zuX;
import X.C2226408h9;
import X.C2320308wI;
import X.C510390JtC;
import Y.AObjectS174S0100000_37;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.uikit.flowlayout.FlowLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedHead;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcImpression;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import com.ss.android.ugc.aweme.poi.ugc.ui.PoiUgcImpressionItemView;
import com.ss.android.ugc.aweme.poi.ugc.util.PoiUgcCommentMobHelper;
import com.ss.android.ugc.aweme.poi.ui.detail.PoiUgcCommentTagLayout;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class PoiUgcCommentHeaderView extends BaseDitoView<C1909080zfb> {
    public PoiDetail A;
    public C1909420zg9 B;
    public C2226408h9 C;
    public PoiUgcFeedHead D;
    public String E;
    public boolean F;
    public boolean G;
    public int H;
    public final int I;

    /* renamed from: J, reason: collision with root package name */
    public final int f11430J;
    public int K;
    public boolean L;
    public final AObjectS174S0100000_37 M;
    public int N;
    public LinearLayout v;
    public C1909400zg7 w;
    public PoiUgcCommentTagLayout x;
    public C1899260zPl y;
    public PoiBundle z;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJJL() {
        super.LJJJJJL();
    }

    public final int getLastShowHeight() {
        return this.N;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        C1899260zPl c1899260zPl = this.y;
        if (c1899260zPl != null) {
            c1899260zPl.LJIIIIZZ();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onPause() throws JSONException {
        super.onPause();
        MutableLiveData mutableLiveDataLJJJJZ = getDataCenter().LJJJJZ(1, "live_data_comment_header");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("show_height", 0);
        mutableLiveDataLJJJJZ.setValue(jSONObject);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJZ() {
        PoiUgcImpressionItemView poiUgcImpressionItemView;
        PoiUgcImpression impression;
        super.LJJJJZ();
        if (!this.G) {
            PoiUgcCommentTagLayout poiUgcCommentTagLayout = this.x;
            if (poiUgcCommentTagLayout != null) {
                if (!poiUgcCommentTagLayout.s) {
                    FlowLayout flowLayout = poiUgcCommentTagLayout.c;
                    if (flowLayout != null) {
                        int childCount = flowLayout.getChildCount();
                        for (int i = 0; i < childCount; i++) {
                            FlowLayout flowLayout2 = poiUgcCommentTagLayout.c;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                            if (flowLayout2 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(flowLayout2, i);
                            }
                            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof PoiUgcImpressionItemView) && (poiUgcImpressionItemView = (PoiUgcImpressionItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null && (impression = poiUgcImpressionItemView.getImpression()) != null) {
                                poiUgcCommentTagLayout.LIZIZ("show_poi_impression_content", impression, "");
                            }
                        }
                    }
                    poiUgcCommentTagLayout.s = true;
                }
                poiUgcCommentTagLayout.LJ();
                LinearLayout linearLayout = poiUgcCommentTagLayout.f;
                if (linearLayout != null && linearLayout.getVisibility() == 0) {
                    poiUgcCommentTagLayout.LIZJ("show_poi_comment_more");
                }
            }
            this.G = true;
        }
        if (Intrinsics.areEqual(getDitoViewModel().z.get("has_user_scroll"), Boolean.TRUE) && !this.F) {
            LJJJLL("show_poi_comment_module", "");
            this.F = true;
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        PoiBundle poiBundle;
        PoiDetail poiDetail;
        C1909420zg9 c1909420zg9;
        C2226408h9 c2226408h9;
        super.onCreate();
        Object obj = getDitoViewModel().z.get("poi_bundle");
        LinearLayout linearLayout = null;
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.z = poiBundle;
        Object obj2 = getDitoViewModel().z.get("poi_detail");
        if (obj2 instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj2;
        } else {
            poiDetail = null;
        }
        this.A = poiDetail;
        Object obj3 = getDitoViewModel().z.get("card_style");
        if (obj3 instanceof C1909420zg9) {
            c1909420zg9 = (C1909420zg9) obj3;
        } else {
            c1909420zg9 = null;
        }
        this.B = c1909420zg9;
        Object obj4 = getDitoViewModel().z.get("skin_style");
        if (obj4 instanceof C2226408h9) {
            c2226408h9 = (C2226408h9) obj4;
        } else {
            c2226408h9 = null;
        }
        this.C = c2226408h9;
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.v = linearLayout2;
        linearLayout2.setOrientation(1);
        LinearLayout linearLayout3 = this.v;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
        } else {
            linearLayout = linearLayout3;
        }
        addView(linearLayout);
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver, new ViewTreeObserver.OnDrawListener() { // from class: X.0zc1
                @Override // android.view.ViewTreeObserver.OnDrawListener
                public final void onDraw() throws JSONException {
                    Rect rect = new Rect();
                    this.a.getGlobalVisibleRect(rect);
                    if (rect.top == 0 && rect.bottom == this.a.getHeight()) {
                        return;
                    }
                    MutableLiveData mutableLiveDataLJJJJZ = this.a.getDataCenter().LJJJJZ(1, "live_data_comment_header");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("show_height", rect.bottom - rect.top);
                    mutableLiveDataLJJJJZ.setValue(jSONObject);
                }
            });
        }
        getDataCenter().LJJJJZ(1, "on_select_ugc_tag").observe(this, new C510390JtC(new ALambdaS921S0100000_37(this, 397)));
        getDataCenter().LJJJJZ(1, "event_update_ugc_tag").observe(this, new C510390JtC(new ALambdaS921S0100000_37(this, 398)));
        getDataCenter().LJJJJZ(1, "top_ugc_recommend_view").observe(this, new C510390JtC(new ALambdaS921S0100000_37(this, 399)));
        getDataCenter().LJJJJZ(1, "poi_ugc_cache_key").observe(this, new C510390JtC(new ALambdaS921S0100000_37(this, 400)));
        getDataCenter().LJJJJZ(1, "bottom_dito_view_status_changed").observe(this, this.M);
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0768  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x076c  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0773  */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI() {
        /*
            Method dump skipped, instructions count: 1918
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.PoiUgcCommentHeaderView.LJJJJI():void");
    }

    public final void setLastShowHeight(int i) {
        this.N = i;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJL(int i) throws JSONException {
        super.LJJJJL(i);
        this.N = i;
        LJJJJZI(i);
        MutableLiveData mutableLiveDataLJJJJZ = getDataCenter().LJJJJZ(1, "live_data_comment_header");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("show_height", i);
        mutableLiveDataLJJJJZ.setValue(jSONObject);
    }

    public final void LJJJLZIJ(int i) throws JSONException {
        if (i == -1) {
            return;
        }
        PoiUgcCommentTagLayout poiUgcCommentTagLayout = this.x;
        if (poiUgcCommentTagLayout != null) {
            poiUgcCommentTagLayout.LJIIIZ(i);
        }
        MutableLiveData mutableLiveDataLJJJJZ = getDataCenter().LJJJJZ(1, "on_select_ugc_tag");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data", i);
        mutableLiveDataLJJJJZ.setValue(jSONObject);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.poi53", "com_ss_android_ugc_aweme_newdetail_component_PoiUgcCommentHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJJJZI(int i) {
        C1899260zPl c1899260zPl;
        C1899260zPl c1899260zPl2;
        C1899260zPl c1899260zPl3;
        C1899260zPl c1899260zPl4;
        int iLJ;
        int i2;
        int i3 = this.f11430J + this.I;
        C1899260zPl c1899260zPl5 = this.y;
        if (c1899260zPl5 != null) {
            int height = c1899260zPl5.getHeight();
            C1899260zPl c1899260zPl6 = this.y;
            if (c1899260zPl6 != null) {
                int bottom = c1899260zPl6.getBottom();
                C1899260zPl c1899260zPl7 = this.y;
                if (c1899260zPl7 != null) {
                    int top = c1899260zPl7.getTop();
                    int height2 = getHeight() - bottom;
                    Rect rect = new Rect();
                    getGlobalVisibleRect(rect);
                    if (i < 0) {
                        i = rect.height();
                        int[] iArr = new int[2];
                        C1899260zPl c1899260zPl8 = this.y;
                        if (c1899260zPl8 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c1899260zPl8, iArr);
                        }
                        int i4 = iArr[1];
                        if (i4 + i < 0 || i4 > i3) {
                            return;
                        }
                    }
                    if (rect.top < this.f11430J / 2) {
                        PoiBundle poiBundle = this.z;
                        if (poiBundle != null && poiBundle.ugcSceneType == UgcSceneType.POI.getValue() && (i2 = rect.top) < (iLJ = C1918340zuX.LJ(getContext()))) {
                            i -= iLJ - i2;
                        }
                        if (i > height2 && i < height2 + height && (c1899260zPl4 = this.y) != null) {
                            c1899260zPl4.LJII();
                        }
                        if (i >= height2 + height) {
                            C1899260zPl c1899260zPl9 = this.y;
                            if (c1899260zPl9 != null) {
                                c1899260zPl9.LJII();
                            }
                            if (Intrinsics.areEqual(getDitoViewModel().z.get("has_user_scroll"), Boolean.TRUE) && (c1899260zPl3 = this.y) != null) {
                                c1899260zPl3.LJI();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    PoiBundle poiBundle2 = this.z;
                    if (poiBundle2 != null && poiBundle2.ugcSceneType == UgcSceneType.POI.getValue()) {
                        int i5 = rect.bottom;
                        int i6 = this.H;
                        if (i5 > i3 - i6) {
                            i -= i6 - (i3 - i5);
                        }
                    }
                    if (i > top && i < top + height && (c1899260zPl2 = this.y) != null) {
                        c1899260zPl2.LJII();
                    }
                    if (i < top + height) {
                        return;
                    }
                    C1899260zPl c1899260zPl10 = this.y;
                    if (c1899260zPl10 != null) {
                        c1899260zPl10.LJII();
                    }
                    if (!Intrinsics.areEqual(getDitoViewModel().z.get("has_user_scroll"), Boolean.TRUE) || (c1899260zPl = this.y) == null) {
                        return;
                    }
                    c1899260zPl.LJI();
                }
            }
        }
    }

    public final void LJJJLL(String str, String str2) {
        int effectiveTagRatesCount;
        int validCount;
        String str3;
        String str4;
        HashMap map;
        String str5;
        JSONObject jSONObjectLJ;
        String strOptString;
        String mobParams;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        PoiUgcFeedHead poiUgcFeedHead = this.D;
        int impressionsShowCount = 0;
        if (poiUgcFeedHead != null) {
            effectiveTagRatesCount = poiUgcFeedHead.getEffectiveTagRatesCount();
        } else {
            effectiveTagRatesCount = 0;
        }
        eventMapBuilderNewBuilder.appendParam("comment_count", effectiveTagRatesCount);
        PoiUgcFeedHead poiUgcFeedHead2 = this.D;
        if (poiUgcFeedHead2 != null) {
            validCount = poiUgcFeedHead2.getValidCount();
        } else {
            validCount = 0;
        }
        eventMapBuilderNewBuilder.appendParam("valid_comment_cnt", validCount);
        PoiBundle poiBundle = this.z;
        HashMap<String, String> map2 = null;
        if (poiBundle != null) {
            str3 = poiBundle.poiId;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str3);
        PoiBundle poiBundle2 = this.z;
        if (poiBundle2 != null) {
            str4 = poiBundle2.awemeid;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("from_group_id", str4);
        PoiUgcCommentTagLayout poiUgcCommentTagLayout = this.x;
        if (poiUgcCommentTagLayout != null) {
            impressionsShowCount = poiUgcCommentTagLayout.getImpressionsShowCount();
        }
        eventMapBuilderNewBuilder.appendParam("impression_cnt", impressionsShowCount);
        PoiBundle poiBundle3 = this.z;
        if (poiBundle3 != null) {
            map2 = poiBundle3.ugcMobParams;
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map2);
        String str6 = "";
        if (!Intrinsics.areEqual(str2, "")) {
            eventMapBuilderNewBuilder.appendParam("click_method", str2);
        }
        try {
            PoiUgcFeedHead poiUgcFeedHead3 = this.D;
            if (poiUgcFeedHead3 == null || (mobParams = poiUgcFeedHead3.getMobParams()) == null) {
                mobParams = "";
            }
            Map<String, Object> map3 = JsonExtKt.toMap(new JSONObject(mobParams));
            if (!(map3 instanceof HashMap) || (map = (HashMap) map3) == null) {
                map = new HashMap();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.poi53", "mcom1mod2", "java/lang/Exception", ProfileManager.VERSION);
            map = new HashMap();
        }
        for (Map.Entry entry : map.entrySet()) {
            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
        }
        PoiBundle poiBundle4 = this.z;
        if (poiBundle4 != null && (str5 = poiBundle4.sessionId) != null && (jSONObjectLJ = C167H.LJ(str5)) != null && (strOptString = jSONObjectLJ.optString("has_delivery")) != null) {
            str6 = strOptString;
        }
        eventMapBuilderNewBuilder.appendParam("has_delivery", str6);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(str, mapBuilder);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiUgcCommentHeaderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.E = "";
        this.I = ScreenUtils.getStatusBarHeight();
        this.f11430J = UIUtils.getScreenHeight(C2320308wI.LIZ(this));
        this.M = new AObjectS174S0100000_37(this, 69);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJZ(boolean r18, com.ss.android.ugc.aweme.poi.model.feed.PoiUgcTag r19, com.ss.android.ugc.aweme.poi.model.feed.PoiUgcImpression r20) {
        /*
            Method dump skipped, instructions count: 593
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.PoiUgcCommentHeaderView.LJJJZ(boolean, com.ss.android.ugc.aweme.poi.model.feed.PoiUgcTag, com.ss.android.ugc.aweme.poi.model.feed.PoiUgcImpression):void");
    }

    public static void LJJJLIIL(PoiUgcCommentHeaderView poiUgcCommentHeaderView, Integer num, Integer num2, Integer num3, Long l, String str, int i) {
        int i2;
        PoiStruct poiStruct;
        String cityCode;
        PoiStruct poiStruct2;
        String str2 = str;
        Long l2 = l;
        Integer num4 = num3;
        Integer num5 = num2;
        Integer num6 = num;
        String addressStr = null;
        if ((i & 1) != 0) {
            num6 = null;
        }
        if ((i & 2) != 0) {
            num5 = null;
        }
        if ((i & 4) != 0) {
            num4 = null;
        }
        if ((i & 8) != 0) {
            l2 = null;
        }
        if ((i & 16) != 0) {
            str2 = null;
        }
        String str3 = poiUgcCommentHeaderView.getDitoViewModel().y.get("dito_trace_session_id");
        if (str3 == null) {
            str3 = "";
        }
        PoiBundle poiBundle = poiUgcCommentHeaderView.z;
        if (poiBundle != null) {
            poiBundle.sessionId = str3;
            PoiDetail poiDetail = poiUgcCommentHeaderView.A;
            if (poiDetail != null && (poiStruct2 = poiDetail.poiStruct) != null) {
                cityCode = poiStruct2.getCityCode();
            } else {
                cityCode = null;
            }
            poiBundle.cityCode = cityCode;
        }
        PoiBundle poiBundle2 = poiUgcCommentHeaderView.z;
        if (poiBundle2 != null) {
            PoiDetail poiDetail2 = poiUgcCommentHeaderView.A;
            if (poiDetail2 != null && (poiStruct = poiDetail2.poiStruct) != null) {
                addressStr = poiStruct.getAddressStr();
            }
            poiBundle2.addressStr = addressStr;
        }
        PoiBundle poiBundle3 = poiUgcCommentHeaderView.z;
        if (poiBundle3 != null) {
            PoiDetail poiDetail3 = poiUgcCommentHeaderView.A;
            if (poiDetail3 != null) {
                i2 = poiDetail3.displayStyle;
            } else {
                i2 = 0;
            }
            poiBundle3.displayStyle = i2;
            poiBundle3.commentTileCnt = PoiUgcCommentMobHelper.LIZ(poiUgcCommentHeaderView.getDitoViewModel(), poiUgcCommentHeaderView.A);
        }
        PoiBundle poiBundle4 = poiUgcCommentHeaderView.z;
        if (poiBundle4 != null) {
            poiBundle4.scrollCount = 0;
        }
        Context context = poiUgcCommentHeaderView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1909610zgS.LIZ(context, poiUgcCommentHeaderView.z, null, num6, num5, num4, l2, str2, 4);
        poiUgcCommentHeaderView.getDataCenter().LJJJJZ(1, "ugc_comment_intent_action").setValue(new JSONObject());
    }
}
