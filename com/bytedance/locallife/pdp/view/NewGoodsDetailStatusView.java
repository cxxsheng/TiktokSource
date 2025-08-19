package com.bytedance.locallife.pdp.view;

import X.C028M;
import X.C02A8;
import X.C0XNL;
import X.C1276160jCl;
import X.C16PI;
import X.C16PK;
import X.C16RG;
import X.C16RJ;
import X.C16RK;
import X.C16RN;
import X.C16RV;
import X.C1828860xaD;
import X.C1876207Gj;
import X.C1903130zW0;
import X.C1908790zf8;
import X.C1GFA;
import X.C2065507wI;
import X.C2177808Yj;
import X.C433800Gsx;
import X.InterfaceC1912620zlJ;
import X.InterfaceC1914290zo0;
import X.InterfaceC1916910zsE;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS6S2200000_4;
import Y.AObjectS179S0100000_42;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.dito.common.data.DitoPageStatusData;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.pdp.view.NewGoodsDetailStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class NewGoodsDetailStatusView extends BaseDitoView<C1908790zf8> implements Handler.Callback {
    public static final /* synthetic */ int U = 0;
    public final SkeletonViewType A;
    public final HideLoadingViewType B;
    public final InterfaceC1916910zsE C;
    public View D;
    public View E;
    public View F;
    public C1876207Gj G;
    public long H;
    public final boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f8031J;
    public final C16RJ K;
    public Runnable L;
    public boolean M;
    public IPoiLynxKitDelegate N;

    /* renamed from: O, reason: collision with root package name */
    public IPoiLynxKitDelegate f8032O;
    public long P;
    public final AtomicInteger Q;
    public final AtomicBoolean R;
    public final TransmitHandler S;
    public final AObjectS179S0100000_42 T;
    public final C16RG v;
    public final C16RN w;
    public final DitoPageStatusData x;
    public final Function0<HashMap<String, String>> y;
    public final int z;

    /* loaded from: classes13.dex */
    public enum HideLoadingViewType {
        LYNX_REND_FINISH,
        LYNX_SEND_BROADCAST
    }

    /* loaded from: classes13.dex */
    public enum SkeletonViewType {
        NONE,
        LYNX,
        NATIVE
    }

    static {
        new C2177808Yj();
    }

    public final Runnable getDismissCallback() {
        return this.L;
    }

    public final boolean getDismissed() {
        return this.M;
    }

    public final SkeletonViewType getSkeletonViewType() {
        return this.A;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJJI() {
        C1876207Gj c1876207Gj;
        super.LJJJI();
        if (!this.I && (c1876207Gj = this.G) != null) {
            c1876207Gj.LIZ();
        }
        C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
        Cube.LJIIJJI(this.N);
        Cube.LJIIJJI(this.f8032O);
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onDestroy() {
        C1876207Gj c1876207Gj;
        super.onDestroy();
        if (!this.I && (c1876207Gj = this.G) != null) {
            c1876207Gj.LIZ();
        }
        this.w.LIZJ(this.K);
        C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
        Cube.LJIIJJI(this.N);
        Cube.LJIIJJI(this.f8032O);
        QmiHandler.removeCallbacksAndMessages2(this.S, null);
    }

    private final View getSkeletonView() {
        final Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context) { // from class: X.043L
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
                        CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.NewGoodsDetailStatusView$getSkeletonView$skeletonViewContainer$1", "com_bytedance_locallife_pdp_view_NewGoodsDetailStatusView$getSkeletonView$skeletonViewContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.view.View
            public final void onVisibilityChanged(View changedView, int i) {
                View view;
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                super.onVisibilityChanged(changedView, i);
                if (i == 0 && (view = this.a.F) != null) {
                    view.setVisibility(i);
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        linearLayout.setGravity(80);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(0);
        ViewStub viewStub = new ViewStub(getContext());
        viewStub.setLayoutResource(R.layout.__res_0x7f0d2d27);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub, new FrameLayout.LayoutParams(-1, -1));
        viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: com.bytedance.locallife.pdp.view.NewGoodsDetailStatusView$getSkeletonView$1$1
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub2, View view) {
                String strLJJJZ;
                C16PI c16pi = C16PK.LIZ;
                if (c16pi == null || (strLJJJZ = c16pi.LJJJZ()) == null) {
                    strLJJJZ = "aweme://lynxview?channel=groupon_lynx_detail_components&bundle=skeleton%2Ftemplate.js&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fgroupon_lynx_detail_components%2Fskeleton%2Ftemplate.js";
                }
                List<String> list = C028M.LIZ;
                String str = this.LIZ.getDitoViewModel().z.get("dito_trace_session_id");
                if (str == null) {
                    str = "";
                }
                String strLIZ = C028M.LIZ(strLJJJZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("trace_session_id", str)));
                if (strLIZ != null) {
                    strLJJJZ = strLIZ;
                }
                C1GFA c1gfa = C1GFA.LIZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                c1gfa.getClass();
                CubeInternalSchemaModel cubeInternalSchemaModelLIZLLL = C1GFA.LIZLLL(jCurrentTimeMillis, strLJJJZ);
                cubeInternalSchemaModelLIZLLL.getSchema();
                NewGoodsDetailStatusView newGoodsDetailStatusView = this.LIZ;
                IPoiLynxKitDelegate iPoiLynxKitDelegatePO = newGoodsDetailStatusView.v.PO(cubeInternalSchemaModelLIZLLL, new ALambdaS926S0100000_42(newGoodsDetailStatusView, 144));
                if (iPoiLynxKitDelegatePO != null) {
                    NewGoodsDetailStatusView newGoodsDetailStatusView2 = this.LIZ;
                    iPoiLynxKitDelegatePO.load(cubeInternalSchemaModelLIZLLL, new ALambdaS921S0100000_37(newGoodsDetailStatusView2, 263));
                    View viewRealView = iPoiLynxKitDelegatePO.realView();
                    if ((viewRealView == null || viewRealView.getParent() == null) && (view instanceof ViewGroup)) {
                        ((ViewGroup) view).addView(iPoiLynxKitDelegatePO.realView());
                    }
                    newGoodsDetailStatusView2.LJJIL();
                } else {
                    iPoiLynxKitDelegatePO = null;
                }
                newGoodsDetailStatusView.f8032O = iPoiLynxKitDelegatePO;
            }
        });
        this.F = viewStub;
        linearLayout.addView(viewStub);
        return linearLayout;
    }

    private final View getSkeletonViewNative() {
        final Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context) { // from class: X.043M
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
                        CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.NewGoodsDetailStatusView$getSkeletonViewNative$skeletonViewContainer$1", "com_bytedance_locallife_pdp_view_NewGoodsDetailStatusView$getSkeletonViewNative$skeletonViewContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.view.View
            public final void onVisibilityChanged(View changedView, int i) {
                View view;
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                super.onVisibilityChanged(changedView, i);
                if (i == 0 && (view = this.a.F) != null) {
                    view.setVisibility(i);
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        linearLayout.setGravity(80);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(0);
        ViewStub viewStub = new ViewStub(getContext());
        viewStub.setLayoutResource(R.layout.__res_0x7f0d2d28);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub, new FrameLayout.LayoutParams(-1, -1));
        viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: X.096J
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub2, View view) {
                final String str;
                Object obj;
                String str2;
                String str3;
                Map<String, String> map = this.LIZ.C.getInfo().g1;
                String str4 = null;
                if (map != null) {
                    str = (String) ((LinkedHashMap) map).get("skeleton_head_img_url");
                } else {
                    str = null;
                }
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t2d);
                if (imageView != null) {
                    imageView.getLayoutParams().height = (int) (C305480BrT.LIZJ() * 0.72533333f);
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str);
                    lightenImageRequestBuilderLoad.intoImageView(imageView);
                    lightenImageRequestBuilderLoad.display();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t2e);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height = C305480BrT.LIZIZ();
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t2c);
                if (textView != null) {
                    final NewGoodsDetailStatusView newGoodsDetailStatusView = this.LIZ;
                    Map<String, String> map2 = newGoodsDetailStatusView.C.getInfo().g1;
                    if (map2 != null) {
                        obj = ((LinkedHashMap) map2).get("gd_enable_route_to_confirm");
                    } else {
                        obj = null;
                    }
                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    if (Intrinsics.areEqual(obj, ProfileManager.VERSION)) {
                        Map<String, String> map3 = newGoodsDetailStatusView.C.getInfo().g1;
                        if (map3 != null) {
                            str2 = (String) ((LinkedHashMap) map3).get("product_id");
                        } else {
                            str2 = null;
                        }
                        Map<String, String> map4 = newGoodsDetailStatusView.C.getInfo().g1;
                        if (map4 != null) {
                            str3 = (String) ((LinkedHashMap) map4).get("activity_id");
                        } else {
                            str3 = null;
                        }
                        if (str2 == null) {
                            str2 = str3;
                        }
                        Map<String, String> map5 = newGoodsDetailStatusView.C.getInfo().g1;
                        if (map5 != null) {
                            str4 = (String) ((LinkedHashMap) map5).get("gd_pre_shelf_id");
                        }
                        if (C1912220zkf.LJIIIZ(str2) && C1912220zkf.LJIIIZ(str4)) {
                            booleanRef.element = true;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS6S2200000_4(new Ref.BooleanRef(), str2, str4, newGoodsDetailStatusView, 1));
                            textView.setText("立即购买");
                            textView.setAlpha(1.0f);
                        }
                    }
                    if (!booleanRef.element) {
                        textView.setText("");
                        textView.setAlpha(0.5f);
                    }
                    ThreadPoolHelper.getDefaultExecutor().submit(new Runnable() { // from class: X.096L
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Object obj2;
                            boolean zLJIIIIZZ = Lighten.LIZ().LJIIIIZZ(Uri.parse(str));
                            InterfaceC1916910zsE interfaceC1916910zsE = newGoodsDetailStatusView.C;
                            Pair[] pairArr = new Pair[2];
                            String str5 = ProfileManager.VERSION;
                            if (!zLJIIIIZZ) {
                                obj2 = "0";
                            } else {
                                obj2 = ProfileManager.VERSION;
                            }
                            pairArr[0] = TuplesKt.to("hit_image_cache", obj2);
                            if (!booleanRef.element) {
                                str5 = "0";
                            }
                            pairArr[1] = TuplesKt.to("show_confirm_btn", str5);
                            C2177808Yj.LIZ(interfaceC1916910zsE, "gd_skeleton_setup", MapsKt__MapsKt.mapOf(pairArr));
                        }
                    });
                }
                this.LIZ.LJJIL();
            }
        });
        this.F = viewStub;
        linearLayout.addView(viewStub);
        return linearLayout;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() {
        TextView textView;
        TextView textView2;
        super.LJJIL();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uje);
        DitoPageStatusData ditoPageStatusData = this.x;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t0f);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            String emptyTitle = ditoPageStatusData.getEmptyTitle();
            if (emptyTitle != null && emptyTitle.length() > 0 && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.tv_title)) != null) {
                textView2.setText(ditoPageStatusData.getEmptyTitle());
            }
            String emptySubTitle = ditoPageStatusData.getEmptySubTitle();
            if (emptySubTitle != null && emptySubTitle.length() > 0 && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.tv_desc)) != null) {
                textView.setText(ditoPageStatusData.getEmptySubTitle());
            }
        }
    }

    public final void LJJJJIZL() {
        this.R.set(true);
        QmiHandler.removeMessages2(this.S, 123);
        this.w.LIZJ(this.K);
        if (this.A == SkeletonViewType.NATIVE) {
            this.S.postDelayed(new Runnable() { // from class: X.08Yl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJJJJ();
                    C2177808Yj.LIZ(this.a.C, "gd_skeleton_remove", MapsKt__MapsKt.emptyMap());
                }
            }, 20L);
        } else if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            LJJJJJ();
        } else {
            this.S.post(new Runnable() { // from class: X.08dq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJJJJ();
                }
            });
        }
    }

    public final void LJJJJJ() {
        ViewGroup viewGroup;
        if (this.Q.get() != 2 && this.Q.get() != 3) {
            DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uje);
            if (dmtStatusView != null) {
                dmtStatusView.reset();
            }
            setVisibility(8);
            IPoiLynxKitDelegate iPoiLynxKitDelegate = this.f8032O;
            if (iPoiLynxKitDelegate != null) {
                iPoiLynxKitDelegate.sendEvent("skeleton_view_dismiss", new JSONObject());
            }
        }
        if (this.Q.get() == 1) {
            try {
                ViewParent parent = getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.new28", "trdodisloaactbsta", "java/lang/Exception", ProfileManager.VERSION);
                HostServiceUtilsKt.LIZ().LIZIZ(e);
            }
        }
        Runnable runnable = this.L;
        if (runnable != null) {
            runnable.run();
        }
        this.M = true;
    }

    public final Object getRawData() {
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
            CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.new28", "grad", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("is_net_available", C433800Gsx.LIZ(getContext()));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.pd.v.new28", "grad", "java/lang/Exception", ProfileManager.VERSION);
            InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
            if (interfaceC1912620zlJLJIIIIZZ != null) {
                interfaceC1912620zlJLJIIIIZZ.e("NewGDSV", "exception when judge network state", e2);
            }
        }
        Intrinsics.checkNotNullExpressionValue(jSONObject, "try {\n            FastJS…\n            }\n\n        }");
        return jSONObject;
    }

    private final DmtStatusView.Builder getDefaultPageStatusViewBuilder() {
        final Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context) { // from class: X.0BOt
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
                        CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.NewGoodsDetailStatusView$getDefaultPageStatusViewBuilder$errorViewContainer$1", "com_bytedance_locallife_pdp_view_NewGoodsDetailStatusView$getDefaultPageStatusViewBuilder$errorViewContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.view.View
            public final void onVisibilityChanged(View changedView, int i) {
                View view;
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                if (this.a.Q.get() != 2) {
                    return;
                }
                super.onVisibilityChanged(changedView, i);
                if (i == 0 && (view = this.a.D) != null) {
                    view.setVisibility(i);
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
        viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: com.bytedance.locallife.pdp.view.NewGoodsDetailStatusView$getDefaultPageStatusViewBuilder$1$1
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
                NewGoodsDetailStatusView newGoodsDetailStatusView = this.LIZ;
                IPoiLynxKitDelegate iPoiLynxKitDelegatePO = newGoodsDetailStatusView.v.PO(cubeInternalSchemaModelLIZLLL, new ALambdaS926S0100000_42(newGoodsDetailStatusView, 143));
                if (iPoiLynxKitDelegatePO != null) {
                    NewGoodsDetailStatusView newGoodsDetailStatusView2 = this.LIZ;
                    iPoiLynxKitDelegatePO.load(cubeInternalSchemaModelLIZLLL, new ALambdaS921S0100000_37(newGoodsDetailStatusView2, 262));
                    View viewRealView = iPoiLynxKitDelegatePO.realView();
                    if ((viewRealView == null || viewRealView.getParent() == null) && (view instanceof ViewGroup)) {
                        ((ViewGroup) view).addView(iPoiLynxKitDelegatePO.realView());
                    }
                    newGoodsDetailStatusView2.LJJIL();
                } else {
                    iPoiLynxKitDelegatePO = null;
                }
                newGoodsDetailStatusView.N = iPoiLynxKitDelegatePO;
            }
        });
        this.D = viewStub;
        linearLayout.addView(viewStub);
        final Context context2 = getContext();
        LinearLayout linearLayout2 = new LinearLayout(context2) { // from class: X.043K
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
                        CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.NewGoodsDetailStatusView$getDefaultPageStatusViewBuilder$emptyViewContainer$1", "com_bytedance_locallife_pdp_view_NewGoodsDetailStatusView$getDefaultPageStatusViewBuilder$emptyViewContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.view.View
            public final void onVisibilityChanged(View changedView, int i) {
                View view;
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                super.onVisibilityChanged(changedView, i);
                if (i == 0 && (view = this.a.E) != null) {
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
        viewStub2.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: X.08Zh
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub3, View view) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73), new ACListenerS42S0100000_4(this.LIZ, 104));
                if (Intrinsics.areEqual(this.LIZ.x.getForceNight(), Boolean.TRUE)) {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_empty);
                    InterfaceC2180308Zi interfaceC2180308ZiLJ = HostServiceUtilsKt.LJ();
                    Context context3 = viewStub2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "context");
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(interfaceC2180308ZiLJ.LIZ(context3));
                }
                if (Intrinsics.areEqual(this.LIZ.x.getForceNight(), Boolean.FALSE)) {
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
                SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.locallife.pdp.view.NewGoodsDetailStatusView$getDefaultPageStatusViewBuilder$2$1.onInflate()");
                this.LIZ.LJJIL();
            }
        });
        this.E = viewStub2;
        linearLayout2.addView(viewStub2);
        SkeletonViewType skeletonViewType = this.A;
        if (skeletonViewType == SkeletonViewType.LYNX) {
            DmtStatusView.Builder builder = new DmtStatusView.Builder(getContext());
            builder.LJIIIZ(getSkeletonView());
            builder.setEmptyView(linearLayout2);
            builder.setErrorView(linearLayout);
            return builder;
        }
        if (skeletonViewType == SkeletonViewType.NATIVE) {
            DmtStatusView.Builder builder2 = new DmtStatusView.Builder(getContext());
            builder2.LJIIIZ(getSkeletonViewNative());
            builder2.setEmptyView(linearLayout2);
            builder2.setErrorView(linearLayout);
            return builder2;
        }
        HashMap<String, String> mapInvoke = this.y.invoke();
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "context");
        this.G = new C1876207Gj(context3);
        if (C2065507wI.LIZ(mapInvoke)) {
            DmtStatusView.Builder builder3 = new DmtStatusView.Builder(getContext());
            builder3.LJIIIZ(this.G);
            builder3.setEmptyView(linearLayout2);
            builder3.setErrorView(linearLayout);
            return builder3;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setEmptyView(linearLayout2);
        builderCreateDefaultBuilder.setErrorView(linearLayout);
        return builderCreateDefaultBuilder;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() throws Throwable {
        View viewLIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FrameLayout.LayoutParams layoutParams;
        super.onCreate();
        InterfaceC1914290zo0 interfaceC1914290zo0Ih = this.v.ih();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (interfaceC1914290zo0Ih != null) {
            try {
                viewLIZ = interfaceC1914290zo0Ih.LIZ(R.layout.__res_0x7f0d2d26);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.new28", "oc", "java/lang/Exception", ProfileManager.VERSION);
                HostServiceUtilsKt.LIZ().LIZIZ(e);
            }
            if (viewLIZ == null) {
                viewLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2d26, this, false);
            }
        } else {
            viewLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2d26, this, false);
        }
        addView(viewLIZ);
        if (this.v.X2().d > 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uje);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            }
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.height = this.v.X2().d;
            }
        }
        if (this.z > 0 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uje)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setOutlineProvider(new C1828860xaD(this.z));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClipToOutline(true);
        }
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uje);
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(getDefaultPageStatusViewBuilder());
        }
        this.w.LIZLLL(this.K);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uje);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060167));
        }
        getDataCenter().LJJLL().observe(this, this.T);
    }

    public final void setDismissCallback(Runnable runnable) {
        this.L = runnable;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message msg) {
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg.what == 123) {
                InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
                if (interfaceC1912620zlJLJIIIIZZ != null) {
                    interfaceC1912620zlJLJIIIIZZ.w("NewGDSV", "in timeout logic,reset status_view now");
                }
                LJJJJIZL();
            }
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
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
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.new28", "com_bytedance_locallife_pdp_view_NewGoodsDetailStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.16RJ] */
    public NewGoodsDetailStatusView(Context context, C16RG fragment, C16RK renderStateManager, DitoPageStatusData statusData, Function0 getMobData, int i, SkeletonViewType skeletonViewType, HideLoadingViewType hideLoadingViewType, InterfaceC1916910zsE bizContext) {
        boolean z;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(renderStateManager, "renderStateManager");
        Intrinsics.checkNotNullParameter(statusData, "statusData");
        Intrinsics.checkNotNullParameter(getMobData, "getMobData");
        Intrinsics.checkNotNullParameter(skeletonViewType, "skeletonViewType");
        Intrinsics.checkNotNullParameter(hideLoadingViewType, "hideLoadingViewType");
        Intrinsics.checkNotNullParameter(bizContext, "bizContext");
        this.v = fragment;
        this.w = renderStateManager;
        this.x = statusData;
        this.y = getMobData;
        this.z = i;
        this.A = skeletonViewType;
        this.B = hideLoadingViewType;
        this.C = bizContext;
        if (skeletonViewType != SkeletonViewType.NONE) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        this.K = new C16RV() { // from class: X.16RJ
            @Override // X.C16RV
            public final void LIZ(boolean z2, boolean z3) {
                int iIntValue;
                Integer numLJJIIJZLJL;
                this.LIZ.H = System.currentTimeMillis();
                NewGoodsDetailStatusView newGoodsDetailStatusView = this.LIZ;
                if (newGoodsDetailStatusView.B == NewGoodsDetailStatusView.HideLoadingViewType.LYNX_REND_FINISH || newGoodsDetailStatusView.f8031J) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ.P;
                    InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
                    if (interfaceC1912620zlJLJIIIIZZ != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("first card render finish!, duration:");
                        sb.append(jCurrentTimeMillis);
                        sb.append(", hasPreloaded:");
                        sb.append(z2);
                        sb.append(", defaultViewRender: ");
                        sb.append(z3);
                        interfaceC1912620zlJLJIIIIZZ.d("NewGDSV", StringBuilderCache.release(sb));
                    }
                    final NewGoodsDetailStatusView newGoodsDetailStatusView2 = this.LIZ;
                    TransmitHandler transmitHandler = newGoodsDetailStatusView2.S;
                    Runnable runnable = new Runnable() { // from class: X.16RP
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            newGoodsDetailStatusView2.LJJJJIZL();
                        }
                    };
                    C16PI c16pi = C16PK.LIZ;
                    if (c16pi != null && (numLJJIIJZLJL = c16pi.LJJIIJZLJL()) != null) {
                        iIntValue = numLJJIIJZLJL.intValue();
                    } else {
                        iIntValue = 40;
                    }
                    transmitHandler.postDelayed(runnable, iIntValue);
                }
            }
        };
        this.P = System.currentTimeMillis();
        this.Q = new AtomicInteger(0);
        this.R = new AtomicBoolean(false);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(transmitHandler, "NewGoodsDetailStatusView_<init>_handler");
        this.S = transmitHandler;
        this.T = new AObjectS179S0100000_42(this, 60);
    }
}
