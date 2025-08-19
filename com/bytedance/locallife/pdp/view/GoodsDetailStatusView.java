package com.bytedance.locallife.pdp.view;

import X.C028M;
import X.C02A8;
import X.C0XNL;
import X.C1276160jCl;
import X.C16PI;
import X.C16PK;
import X.C16RG;
import X.C16RL;
import X.C16RV;
import X.C1876207Gj;
import X.C1903130zW0;
import X.C1908790zf8;
import X.C1GFA;
import X.C2065507wI;
import X.C433800Gsx;
import X.InterfaceC1914290zo0;
import Y.ACListenerS42S0100000_4;
import Y.AObserverS271S0100000_42;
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
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.dito.common.data.DitoPageStatusData;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.pdp.view.GoodsDetailStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class GoodsDetailStatusView extends BaseDitoView<C1908790zf8> {
    public C1876207Gj A;
    public IPoiLynxKitDelegate B;
    public final long C;
    public boolean D;
    public C16RL E;
    public boolean F;
    public boolean G;
    public final C16RG v;
    public final Function0<HashMap<String, String>> w;
    public View x;
    public View y;
    public DmtStatusView z;

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJJI() {
        super.LJJJI();
        C1876207Gj c1876207Gj = this.A;
        if (c1876207Gj != null) {
            c1876207Gj.LIZ();
        }
        C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
        Cube.LJIIJJI(this.B);
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        C1876207Gj c1876207Gj = this.A;
        if (c1876207Gj != null) {
            c1876207Gj.LIZ();
        }
        C16RL c16rl = this.E;
        if (c16rl != null) {
            this.v.Se().LIZJ(c16rl);
        }
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.B;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.destroy();
        }
    }

    public final Object getRawData() throws JSONException {
        JSONObject jSONObject;
        Object obj = getDitoViewModel().A.get("response_info_for_error_view");
        if (!(obj instanceof C1903130zW0)) {
            obj = null;
        }
        if (obj == null) {
            obj = "";
        }
        try {
            jSONObject = FastJSONObject.anyToJSONObject(C02A8.LIZIZ(), obj);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.goo18", "grad", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        jSONObject.put("is_net_available", C433800Gsx.LIZ(getContext()));
        return jSONObject;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() {
        DitoPageStatusData ditoPageStatusDataLIZJ;
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TextView textView2;
        super.LJJIL();
        C1908790zf8 model = getModel();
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
        final Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context) { // from class: X.08R1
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
                        CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.GoodsDetailStatusView$getDefaultPageStatusViewBuilder$errorViewContainer$1", "com_bytedance_locallife_pdp_view_GoodsDetailStatusView$getDefaultPageStatusViewBuilder$errorViewContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
                        View view = goodsDetailStatusView.x;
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
        viewStub.setLayoutResource(R.layout.__res_0x7f0d2d25);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub, new FrameLayout.LayoutParams(-1, -1));
        viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: com.bytedance.locallife.pdp.view.GoodsDetailStatusView$getDefaultPageStatusViewBuilder$1$1
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub2, View view) {
                String strLJJIII;
                C16PI c16pi = C16PK.LIZ;
                if (c16pi == null || (strLJJIII = c16pi.LJJIII()) == null) {
                    strLJJIII = C16PK.LJ;
                }
                List<String> list = C028M.LIZ;
                String str = this.LIZ.getDitoViewModel().z.get("dito_trace_session_id");
                if (str == null) {
                    str = "";
                }
                String strLIZ = C028M.LIZ(strLJJIII, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("trace_session_id", str)));
                if (strLIZ != null) {
                    strLJJIII = strLIZ;
                }
                C1GFA c1gfa = C1GFA.LIZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                c1gfa.getClass();
                CubeInternalSchemaModel cubeInternalSchemaModelLIZLLL = C1GFA.LIZLLL(jCurrentTimeMillis, strLJJIII);
                cubeInternalSchemaModelLIZLLL.getSchema();
                GoodsDetailStatusView goodsDetailStatusView = this.LIZ;
                IPoiLynxKitDelegate iPoiLynxKitDelegatePO = goodsDetailStatusView.v.PO(cubeInternalSchemaModelLIZLLL, new ALambdaS926S0100000_42(goodsDetailStatusView, 135));
                if (iPoiLynxKitDelegatePO != null) {
                    GoodsDetailStatusView goodsDetailStatusView2 = this.LIZ;
                    iPoiLynxKitDelegatePO.load(cubeInternalSchemaModelLIZLLL, new ALambdaS926S0100000_42(goodsDetailStatusView2, 136));
                    View viewRealView = iPoiLynxKitDelegatePO.realView();
                    if ((viewRealView == null || viewRealView.getParent() == null) && (view instanceof ViewGroup)) {
                        ((ViewGroup) view).addView(iPoiLynxKitDelegatePO.realView());
                    }
                    goodsDetailStatusView2.LJJIL();
                } else {
                    iPoiLynxKitDelegatePO = null;
                }
                goodsDetailStatusView.B = iPoiLynxKitDelegatePO;
            }
        });
        this.x = viewStub;
        linearLayout.addView(viewStub);
        final Context context2 = getContext();
        LinearLayout linearLayout2 = new LinearLayout(context2) { // from class: X.08Qz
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
                        CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.GoodsDetailStatusView$getDefaultPageStatusViewBuilder$emptyViewContainer$1", "com_bytedance_locallife_pdp_view_GoodsDetailStatusView$getDefaultPageStatusViewBuilder$emptyViewContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
                    View view = this.a.y;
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
        viewStub2.setLayoutResource(R.layout.__res_0x7f0d2d1f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub2, new FrameLayout.LayoutParams(-1, -1));
        viewStub2.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: X.08Zg
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub3, View view) {
                boolean zAreEqual;
                DitoPageStatusData ditoPageStatusDataLIZJ;
                DitoPageStatusData ditoPageStatusDataLIZJ2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73), new ACListenerS42S0100000_4(this.LIZ, 102));
                C1908790zf8 model = this.LIZ.getModel();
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
                    InterfaceC2180308Zi interfaceC2180308ZiLJ = HostServiceUtilsKt.LJ();
                    Context context3 = viewStub2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "context");
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(interfaceC2180308ZiLJ.LIZ(context3));
                }
                C1908790zf8 model2 = this.LIZ.getModel();
                if (model2 != null && (ditoPageStatusDataLIZJ = model2.LIZJ()) != null && Intrinsics.areEqual(ditoPageStatusDataLIZJ.getForceNight(), Boolean.FALSE)) {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"));
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_empty);
                    InterfaceC2180308Zi interfaceC2180308ZiLJ2 = HostServiceUtilsKt.LJ();
                    Context context4 = viewStub2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "context");
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(interfaceC2180308ZiLJ2.LIZIZ(context4));
                }
                view.setId(R.id.t0f);
                SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.locallife.pdp.view.GoodsDetailStatusView$getDefaultPageStatusViewBuilder$2$1.onInflate()");
                this.LIZ.LJJIL();
            }
        });
        this.y = viewStub2;
        linearLayout2.addView(viewStub2);
        if (C2065507wI.LIZ(this.w.invoke())) {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "context");
            this.A = new C1876207Gj(context3);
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
    /* JADX WARN: Type inference failed for: r1v11, types: [X.16RL, X.16RV] */
    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() throws Throwable {
        View viewLIZ;
        super.onCreate();
        InterfaceC1914290zo0 interfaceC1914290zo0Ih = this.v.ih();
        DmtStatusView dmtStatusView = null;
        if (interfaceC1914290zo0Ih != null) {
            try {
                viewLIZ = interfaceC1914290zo0Ih.LIZ(R.layout.__res_0x7f0d2d24);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.goo18", "oc", "java/lang/Exception", ProfileManager.VERSION);
                HostServiceUtilsKt.LIZ().LIZIZ(e);
            }
            if (viewLIZ == null) {
                viewLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2d24, this, false);
            }
        } else {
            viewLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2d24, this, false);
        }
        addView(viewLIZ);
        Intrinsics.checkNotNull(viewLIZ, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
        DmtStatusView dmtStatusView2 = (DmtStatusView) viewLIZ;
        this.z = dmtStatusView2;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status_view");
            dmtStatusView2 = null;
        }
        ViewGroup.LayoutParams layoutParams = dmtStatusView2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        if (this.v.X2().c > 0) {
            layoutParams2.topMargin = this.v.X2().c / 2;
        }
        DmtStatusView dmtStatusView3 = this.z;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status_view");
        } else {
            dmtStatusView = dmtStatusView3;
        }
        dmtStatusView.setBuilder(getDefaultPageStatusViewBuilder());
        this.G = Intrinsics.areEqual(((LinkedHashMap) this.v.z4().e).get("use_cache_dito_page"), Boolean.TRUE);
        getDataCenter().LJJLL().observe(this, new AObserverS271S0100000_42(this, 17));
        if (this.E == null && this.G) {
            ?? r1 = new C16RV() { // from class: X.16RL
                @Override // X.C16RV
                public final void LIZ(boolean z, boolean z2) {
                    GoodsDetailStatusView goodsDetailStatusView = this.LIZ;
                    if (!goodsDetailStatusView.D) {
                        goodsDetailStatusView.D = true;
                        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ.C;
                        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
                        if (interfaceC1912620zlJLJIIIIZZ != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("first card render finish!, duration:");
                            sb.append(jCurrentTimeMillis);
                            sb.append(", hasPreloaded:");
                            sb.append(z);
                            sb.append(", defaultViewRender: ");
                            sb.append(z2);
                            interfaceC1912620zlJLJIIIIZZ.d("GDSV", StringBuilderCache.release(sb));
                        }
                        C1912220zkf.LJIILJJIL(this.LIZ.getDitoViewModel(), 0L, new ALambdaS873S0100000_42(this.LIZ, 112));
                    }
                }
            };
            this.E = r1;
            this.v.Se().LIZLLL(r1);
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.goo18", "com_bytedance_locallife_pdp_view_GoodsDetailStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodsDetailStatusView(Context context, C16RG fragment, Function0 getMobData) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(getMobData, "getMobData");
        this.v = fragment;
        this.w = getMobData;
        this.C = System.currentTimeMillis();
    }
}
