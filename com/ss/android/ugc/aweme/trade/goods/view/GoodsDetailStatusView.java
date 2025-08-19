package com.ss.android.ugc.aweme.trade.goods.view;

import X.C028L;
import X.C0XNL;
import X.C1180380giH;
import X.C16PI;
import X.C16PJ;
import X.C16RH;
import X.C16RM;
import X.C16RX;
import X.C1903140zW1;
import X.C1GFB;
import X.C2065607wJ;
import X.C2263108n4;
import X.C2283208qJ;
import X.C944903fw;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageStatusData;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.ui.PoiLoadingMode;
import com.ss.android.ugc.aweme.poi.ui.PoiSkinMode;
import com.ss.android.ugc.aweme.trade.goods.view.GoodsDetailStatusView;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class GoodsDetailStatusView extends BaseDitoView<C944903fw> {
    public C2263108n4 A;
    public IPoiLynxKitDelegate B;
    public final long C;
    public boolean D;
    public C16RM E;
    public boolean F;
    public boolean G;
    public final C16RH v;
    public final Function0<HashMap<String, String>> w;
    public Map<Integer, View> x;
    public View y;
    public View z;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJJL() {
        super.LJJJJJL();
        C2263108n4 c2263108n4 = this.A;
        if (c2263108n4 != null) {
            c2263108n4.LJI();
        }
        ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
        Cube.LJIIL(this.B);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        C2263108n4 c2263108n4 = this.A;
        if (c2263108n4 != null) {
            c2263108n4.LJI();
        }
        C16RM c16rm = this.E;
        if (c16rm != null) {
            this.v.Se().LIZLLL(c16rm);
        }
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.B;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.destroy();
        }
    }

    public final Object getRawData() throws JSONException {
        JSONObject jSONObject;
        Object obj = getDitoViewModel().z.get("response_info_for_error_view");
        if (!(obj instanceof C1903140zW1)) {
            obj = null;
        }
        if (obj == null) {
            obj = "";
        }
        try {
            jSONObject = FastJSONObject.anyToJSONObject(GsonUtil.getGson(), obj);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.goo18", "grad", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        jSONObject.put("is_net_available", NetworkUtils.isNetworkAvailable(getContext()));
        return jSONObject;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        DitoPageStatusData ditoPageStatusDataLIZJ;
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TextView textView2;
        super.LJJJJI();
        C944903fw model = getModel();
        if (model != null && (ditoPageStatusDataLIZJ = model.LIZJ()) != null) {
            String emptyTitle = ditoPageStatusDataLIZJ.getEmptyTitle();
            if (emptyTitle != null && emptyTitle.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t0f)) != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.tv_title)) != null) {
                textView2.setText(ditoPageStatusDataLIZJ.getEmptyTitle());
            }
            String emptySubTitle = ditoPageStatusDataLIZJ.getEmptySubTitle();
            if (emptySubTitle != null && emptySubTitle.length() > 0 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t0f)) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.tv_desc)) != null) {
                textView.setText(ditoPageStatusDataLIZJ.getEmptySubTitle());
            }
        }
    }

    private final DmtStatusView.Builder getDefaultPageStatusViewBuilder() {
        PoiLoadingMode poiLoadingMode;
        final Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context) { // from class: X.08R2
            @Override // android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.GoodsDetailStatusView$getDefaultPageStatusViewBuilder$errorViewContainer$1", "com_ss_android_ugc_aweme_trade_goods_view_GoodsDetailStatusView$getDefaultPageStatusViewBuilder$errorViewContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.view.View
            public final void onVisibilityChanged(View changedView, int i) {
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                super.onVisibilityChanged(changedView, i);
                if (i == 0) {
                    GoodsDetailStatusView goodsDetailStatusView = this.a;
                    if (!goodsDetailStatusView.G || goodsDetailStatusView.F) {
                        View view = goodsDetailStatusView.y;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("errorView");
                            view = null;
                        }
                        view.setVisibility(i);
                    }
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        linearLayout.setGravity(80);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        ViewStub viewStub = new ViewStub(getContext());
        viewStub.setLayoutResource(R.layout.__res_0x7f0d2907);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub, new FrameLayout.LayoutParams(-1, -1));
        viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: com.ss.android.ugc.aweme.trade.goods.view.GoodsDetailStatusView$getDefaultPageStatusViewBuilder$1$1
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub2, View view) {
                String strLJJIII;
                String[] strArr = C16PJ.LIZ;
                IPoiLynxKitDelegate iPoiLynxKitDelegate = null;
                C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
                if (c16pi == null || (strLJJIII = c16pi.LJJIII()) == null) {
                    strLJJIII = C16PJ.LJ;
                }
                List<String> list = C028L.LIZ;
                String str = this.LIZ.getDitoViewModel().y.get("dito_trace_session_id");
                if (str == null) {
                    str = "";
                }
                String strLIZ = C028L.LIZ(strLJJIII, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("trace_session_id", str)), null, 12);
                if (strLIZ != null) {
                    strLJJIII = strLIZ;
                }
                C1GFB c1gfb = C1GFB.LIZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                c1gfb.getClass();
                CubeInternalSchemaModel cubeInternalSchemaModelLIZLLL = C1GFB.LIZLLL(jCurrentTimeMillis, strLJJIII);
                cubeInternalSchemaModelLIZLLL.getSchema();
                GoodsDetailStatusView goodsDetailStatusView = this.LIZ;
                IPoiLynxKitDelegate iPoiLynxKitDelegateR40 = goodsDetailStatusView.v.R40(cubeInternalSchemaModelLIZLLL, new ALambdaS926S0100000_42(goodsDetailStatusView, 525));
                if (iPoiLynxKitDelegateR40 != null) {
                    GoodsDetailStatusView goodsDetailStatusView2 = this.LIZ;
                    iPoiLynxKitDelegateR40.load(cubeInternalSchemaModelLIZLLL, new ALambdaS926S0100000_42(goodsDetailStatusView2, 526));
                    View viewRealView = iPoiLynxKitDelegateR40.realView();
                    if ((viewRealView == null || viewRealView.getParent() == null) && (view instanceof ViewGroup)) {
                        ((ViewGroup) view).addView(iPoiLynxKitDelegateR40.realView());
                    }
                    goodsDetailStatusView2.LJJJJI();
                    iPoiLynxKitDelegate = iPoiLynxKitDelegateR40;
                }
                goodsDetailStatusView.B = iPoiLynxKitDelegate;
            }
        });
        this.y = viewStub;
        linearLayout.addView(viewStub);
        final Context context2 = getContext();
        LinearLayout linearLayout2 = new LinearLayout(context2) { // from class: X.08R0
            @Override // android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.GoodsDetailStatusView$getDefaultPageStatusViewBuilder$emptyViewContainer$1", "com_ss_android_ugc_aweme_trade_goods_view_GoodsDetailStatusView$getDefaultPageStatusViewBuilder$emptyViewContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.view.View
            public final void onVisibilityChanged(View changedView, int i) {
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                super.onVisibilityChanged(changedView, i);
                if (i == 0) {
                    View view = this.a.z;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("emptyView");
                        view = null;
                    }
                    view.setVisibility(i);
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new FrameLayout.LayoutParams(-1, -1));
        linearLayout2.setGravity(80);
        linearLayout2.setOrientation(1);
        linearLayout2.setVisibility(8);
        final ViewStub viewStub2 = new ViewStub(getContext());
        viewStub2.setLayoutResource(R.layout.__res_0x7f0d28e3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub2, new FrameLayout.LayoutParams(-1, -1));
        viewStub2.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: X.08Ze
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub3, View view) {
                boolean zAreEqual;
                DitoPageStatusData ditoPageStatusDataLIZJ;
                DitoPageStatusData ditoPageStatusDataLIZJ2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73), new ACListenerS42S0100000_4(this.LIZ, 580));
                C944903fw model = this.LIZ.getModel();
                if (model != null && (ditoPageStatusDataLIZJ2 = model.LIZJ()) != null) {
                    zAreEqual = Intrinsics.areEqual(ditoPageStatusDataLIZJ2.getForceNight(), Boolean.TRUE);
                } else {
                    zAreEqual = false;
                }
                if (zAreEqual) {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_empty);
                    Context context3 = viewStub2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(C12ZW.LIZLLL(context3, R.drawable.__res_0x7f0840bf));
                }
                C944903fw model2 = this.LIZ.getModel();
                if (model2 != null && (ditoPageStatusDataLIZJ = model2.LIZJ()) != null && Intrinsics.areEqual(ditoPageStatusDataLIZJ.getForceNight(), Boolean.FALSE)) {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"));
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_empty);
                    Context context4 = viewStub2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(C12ZW.LIZJ(context4, R.drawable.__res_0x7f0840bf));
                }
                view.setId(R.id.t0f);
                SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.trade.goods.view.GoodsDetailStatusView$getDefaultPageStatusViewBuilder$2$1.onInflate()");
                this.LIZ.LJJJJI();
            }
        });
        this.z = viewStub2;
        linearLayout2.addView(viewStub2);
        HashMap<String, String> mapInvoke = this.w.invoke();
        if (C2065607wJ.LIZ(mapInvoke)) {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            if (C2065607wJ.LIZ(mapInvoke)) {
                poiLoadingMode = PoiLoadingMode.LOCAL_LIFE_FULL_SCREEN;
            } else {
                poiLoadingMode = PoiLoadingMode.FORCE_DOUBLE_BALL;
            }
            this.A = new C2263108n4(context3, poiLoadingMode, PoiSkinMode.FORCE_WHITE);
            DmtStatusView.Builder builder = new DmtStatusView.Builder(getContext());
            builder.LJIIIZ(this.A);
            builder.setEmptyView(linearLayout2);
            builder.setErrorView(linearLayout);
            return builder;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setEmptyView(linearLayout2);
        builderCreateDefaultBuilder.setErrorView(linearLayout);
        return builderCreateDefaultBuilder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [X.16RM, X.16RX] */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() throws Throwable {
        View viewLIZ;
        super.onCreate();
        C1180380giH c1180380giHIh = this.v.ih();
        if (c1180380giHIh != null) {
            try {
                viewLIZ = c1180380giHIh.LIZ(R.layout.__res_0x7f0d2906);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.goo18", "oc", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
            if (viewLIZ == null) {
                viewLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2906, this, false);
            }
        } else {
            viewLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2906, this, false);
        }
        addView(viewLIZ);
        ViewGroup.LayoutParams layoutParams = LJJJJZI(R.id.uje).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        if (this.v.X2().c > 0) {
            layoutParams2.topMargin = this.v.X2().c / 2;
        }
        ((DmtStatusView) LJJJJZI(R.id.uje)).setBuilder(getDefaultPageStatusViewBuilder());
        this.G = Intrinsics.areEqual(((LinkedHashMap) this.v.z4().e).get("use_cache_dito_page"), Boolean.TRUE);
        getDataCenter().LJJLJLI().observe(this, new C2283208qJ(new ALambdaS926S0100000_42(this, 527)));
        if (this.E == null && this.G) {
            ?? r1 = new C16RX() { // from class: X.16RM
                @Override // X.C16RX
                public final void LIZ(boolean z, boolean z2) {
                    GoodsDetailStatusView goodsDetailStatusView = this.LIZ;
                    if (!goodsDetailStatusView.D) {
                        goodsDetailStatusView.D = true;
                        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ.C;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("first card render finish!, duration:");
                        sb.append(jCurrentTimeMillis);
                        sb.append(", hasPreloaded:");
                        sb.append(z);
                        sb.append(", defaultViewRender: ");
                        sb.append(z2);
                        ALog.d("GDSV", StringBuilderCache.release(sb));
                        DitoExtUtilsKt.LJIILJJIL(this.LIZ.getDitoViewModel(), 0L, new ALambdaS873S0100000_42(this.LIZ, 607));
                    }
                }
            };
            this.E = r1;
            this.v.Se().LIZIZ(r1);
        }
    }

    public final View LJJJJZI(int i) {
        if (this.x == null) {
            this.x = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.x).get(Integer.valueOf(R.id.uje));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uje);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.x.put(Integer.valueOf(R.id.uje), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.goo18", "com_ss_android_ugc_aweme_trade_goods_view_GoodsDetailStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodsDetailStatusView(Context context, C16RH fragment, Function0 getMobData) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(getMobData, "getMobData");
        this.v = fragment;
        this.w = getMobData;
        this.x = new LinkedHashMap();
        this.C = System.currentTimeMillis();
    }
}
