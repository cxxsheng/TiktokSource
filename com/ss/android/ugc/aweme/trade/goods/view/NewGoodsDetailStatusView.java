package com.ss.android.ugc.aweme.trade.goods.view;

import X.C028L;
import X.C08JZ;
import X.C0XNL;
import X.C1180380giH;
import X.C16PI;
import X.C16PJ;
import X.C16RF;
import X.C16RH;
import X.C16RI;
import X.C16RO;
import X.C16RX;
import X.C1903140zW1;
import X.C1GFB;
import X.C2065607wJ;
import X.C2177908Yk;
import X.C2263108n4;
import X.C714640Rtr;
import X.C817760Vvn;
import X.C944903fw;
import X.InterfaceC1918100zu9;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS6S2200000_4;
import Y.AObjectS179S0100000_42;
import android.app.Activity;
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
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageStatusData;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.ui.PoiLoadingMode;
import com.ss.android.ugc.aweme.poi.ui.PoiSkinMode;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.trade.goods.view.NewGoodsDetailStatusView;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.GsonUtil;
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
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class NewGoodsDetailStatusView extends BaseDitoView<C944903fw> implements Handler.Callback {
    public static final /* synthetic */ int V = 0;
    public final SkeletonViewType A;
    public final HideLoadingViewType B;
    public final InterfaceC1918100zu9 C;
    public Map<Integer, View> D;
    public View E;
    public View F;
    public View G;
    public C2263108n4 H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public final boolean f13647J;
    public boolean K;
    public final C16RI L;
    public Runnable M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public IPoiLynxKitDelegate f13648O;
    public IPoiLynxKitDelegate P;
    public long Q;
    public final AtomicInteger R;
    public final AtomicBoolean S;
    public final TransmitHandler T;
    public final AObjectS179S0100000_42 U;
    public final C16RH v;
    public final C16RO w;
    public final DitoPageStatusData x;
    public final Function0<HashMap<String, String>> y;
    public final int z;

    static {
        new C2177908Yk();
    }

    public final Runnable getDismissCallback() {
        return this.M;
    }

    public final boolean getDismissed() {
        return this.N;
    }

    public final SkeletonViewType getSkeletonViewType() {
        return this.A;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class HideLoadingViewType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ HideLoadingViewType[] $VALUES;
        public static final HideLoadingViewType LYNX_REND_FINISH;
        public static final HideLoadingViewType LYNX_SEND_BROADCAST;

        public static EnumEntries<HideLoadingViewType> getEntries() {
            return $ENTRIES;
        }

        public static HideLoadingViewType[] values() {
            return (HideLoadingViewType[]) $VALUES.clone();
        }

        static {
            HideLoadingViewType hideLoadingViewType = new HideLoadingViewType("LYNX_REND_FINISH", 0);
            LYNX_REND_FINISH = hideLoadingViewType;
            HideLoadingViewType hideLoadingViewType2 = new HideLoadingViewType("LYNX_SEND_BROADCAST", 1);
            LYNX_SEND_BROADCAST = hideLoadingViewType2;
            HideLoadingViewType[] hideLoadingViewTypeArr = {hideLoadingViewType, hideLoadingViewType2};
            $VALUES = hideLoadingViewTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(hideLoadingViewTypeArr);
        }

        public static HideLoadingViewType valueOf(String str) {
            return (HideLoadingViewType) Enum.valueOf(HideLoadingViewType.class, str);
        }

        public HideLoadingViewType(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class SkeletonViewType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SkeletonViewType[] $VALUES;
        public static final SkeletonViewType LYNX;
        public static final SkeletonViewType NATIVE;
        public static final SkeletonViewType NONE;

        public static EnumEntries<SkeletonViewType> getEntries() {
            return $ENTRIES;
        }

        public static SkeletonViewType[] values() {
            return (SkeletonViewType[]) $VALUES.clone();
        }

        static {
            SkeletonViewType skeletonViewType = new SkeletonViewType("NONE", 0);
            NONE = skeletonViewType;
            SkeletonViewType skeletonViewType2 = new SkeletonViewType("LYNX", 1);
            LYNX = skeletonViewType2;
            SkeletonViewType skeletonViewType3 = new SkeletonViewType("NATIVE", 2);
            NATIVE = skeletonViewType3;
            SkeletonViewType[] skeletonViewTypeArr = {skeletonViewType, skeletonViewType2, skeletonViewType3};
            $VALUES = skeletonViewTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(skeletonViewTypeArr);
        }

        public static SkeletonViewType valueOf(String str) {
            return (SkeletonViewType) Enum.valueOf(SkeletonViewType.class, str);
        }

        public SkeletonViewType(String str, int i) {
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJJL() {
        C2263108n4 c2263108n4;
        super.LJJJJJL();
        if (!this.f13647J && (c2263108n4 = this.H) != null) {
            c2263108n4.LJI();
        }
        ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
        Cube.LJIIL(this.f13648O);
        Cube.LJIIL(this.P);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Activity activity;
        Window window;
        super.onAttachedToWindow();
        if (this.A == SkeletonViewType.NATIVE) {
            Context context = getContext();
            if ((context instanceof Activity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null) {
                C714640Rtr.LIZ(window);
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        C2263108n4 c2263108n4;
        super.onDestroy();
        if (!this.f13647J && (c2263108n4 = this.H) != null) {
            c2263108n4.LJI();
        }
        this.w.LIZLLL(this.L);
        ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
        Cube.LJIIL(this.f13648O);
        Cube.LJIIL(this.P);
        QmiHandler.removeCallbacksAndMessages2(this.T, null);
    }

    private final View getSkeletonView() {
        final Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context) { // from class: X.043S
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.NewGoodsDetailStatusView$getSkeletonView$skeletonViewContainer$1", "com_ss_android_ugc_aweme_trade_goods_view_NewGoodsDetailStatusView$getSkeletonView$skeletonViewContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
                if (i == 0 && (view = this.a.G) != null) {
                    view.setVisibility(i);
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        linearLayout.setGravity(80);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(0);
        ViewStub viewStub = new ViewStub(getContext());
        viewStub.setLayoutResource(R.layout.__res_0x7f0d2909);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub, new FrameLayout.LayoutParams(-1, -1));
        viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: com.ss.android.ugc.aweme.trade.goods.view.NewGoodsDetailStatusView$getSkeletonView$1$1
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub2, View view) {
                String strLJJJZ;
                String[] strArr = C16PJ.LIZ;
                IPoiLynxKitDelegate iPoiLynxKitDelegate = null;
                C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
                if (c16pi == null || (strLJJJZ = c16pi.LJJJZ()) == null) {
                    strLJJJZ = "aweme://lynxview?channel=groupon_lynx_detail_components&bundle=skeleton%2Ftemplate.js&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fgroupon_lynx_detail_components%2Fskeleton%2Ftemplate.js";
                }
                List<String> list = C028L.LIZ;
                String str = this.LIZ.getDitoViewModel().y.get("dito_trace_session_id");
                if (str == null) {
                    str = "";
                }
                String strLIZ = C028L.LIZ(strLJJJZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("trace_session_id", str)), null, 12);
                if (strLIZ != null) {
                    strLJJJZ = strLIZ;
                }
                C1GFB c1gfb = C1GFB.LIZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                c1gfb.getClass();
                CubeInternalSchemaModel cubeInternalSchemaModelLIZLLL = C1GFB.LIZLLL(jCurrentTimeMillis, strLJJJZ);
                cubeInternalSchemaModelLIZLLL.getSchema();
                NewGoodsDetailStatusView newGoodsDetailStatusView = this.LIZ;
                IPoiLynxKitDelegate iPoiLynxKitDelegateR40 = newGoodsDetailStatusView.v.R40(cubeInternalSchemaModelLIZLLL, new ALambdaS926S0100000_42(newGoodsDetailStatusView, 545));
                if (iPoiLynxKitDelegateR40 != null) {
                    NewGoodsDetailStatusView newGoodsDetailStatusView2 = this.LIZ;
                    iPoiLynxKitDelegateR40.load(cubeInternalSchemaModelLIZLLL, new ALambdaS926S0100000_42(newGoodsDetailStatusView2, 546));
                    View viewRealView = iPoiLynxKitDelegateR40.realView();
                    if ((viewRealView == null || viewRealView.getParent() == null) && (view instanceof ViewGroup)) {
                        ((ViewGroup) view).addView(iPoiLynxKitDelegateR40.realView());
                    }
                    newGoodsDetailStatusView2.LJJJJI();
                    iPoiLynxKitDelegate = iPoiLynxKitDelegateR40;
                }
                newGoodsDetailStatusView.P = iPoiLynxKitDelegate;
            }
        });
        this.G = viewStub;
        linearLayout.addView(viewStub);
        return linearLayout;
    }

    private final View getSkeletonViewNative() {
        final Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context) { // from class: X.043T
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.NewGoodsDetailStatusView$getSkeletonViewNative$skeletonViewContainer$1", "com_ss_android_ugc_aweme_trade_goods_view_NewGoodsDetailStatusView$getSkeletonViewNative$skeletonViewContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
                if (i == 0 && (view = this.a.G) != null) {
                    view.setVisibility(i);
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        linearLayout.setGravity(80);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(0);
        ViewStub viewStub = new ViewStub(getContext());
        viewStub.setLayoutResource(R.layout.__res_0x7f0d290a);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub, new FrameLayout.LayoutParams(-1, -1));
        viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: X.096K
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub2, View view) {
                final String str;
                Object obj;
                String str2;
                String str3;
                Map<String, String> map = this.LIZ.C.getInfo().b1;
                String str4 = null;
                if (map != null) {
                    str = (String) ((LinkedHashMap) map).get("skeleton_head_img_url");
                } else {
                    str = null;
                }
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t2d);
                if (imageView != null) {
                    imageView.getLayoutParams().height = (int) (C840850Wrw.LIZJ() * 0.72533333f);
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str);
                    lightenImageRequestBuilderLoad.intoImageView(imageView);
                    lightenImageRequestBuilderLoad.display();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t2e);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height = C840850Wrw.LIZIZ();
                }
                DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t2c);
                if (dmtTextView != null) {
                    final NewGoodsDetailStatusView newGoodsDetailStatusView = this.LIZ;
                    Map<String, String> map2 = newGoodsDetailStatusView.C.getInfo().b1;
                    if (map2 != null) {
                        obj = ((LinkedHashMap) map2).get("gd_enable_route_to_confirm");
                    } else {
                        obj = null;
                    }
                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    if (Intrinsics.areEqual(obj, ProfileManager.VERSION)) {
                        Map<String, String> map3 = newGoodsDetailStatusView.C.getInfo().b1;
                        if (map3 != null) {
                            str2 = (String) ((LinkedHashMap) map3).get("product_id");
                        } else {
                            str2 = null;
                        }
                        Map<String, String> map4 = newGoodsDetailStatusView.C.getInfo().b1;
                        if (map4 != null) {
                            str3 = (String) ((LinkedHashMap) map4).get("activity_id");
                        } else {
                            str3 = null;
                        }
                        if (str2 == null) {
                            str2 = str3;
                        }
                        Map<String, String> map5 = newGoodsDetailStatusView.C.getInfo().b1;
                        if (map5 != null) {
                            str4 = (String) ((LinkedHashMap) map5).get("gd_pre_shelf_id");
                        }
                        if (C041T.LIZ(str2) && C041T.LIZ(str4)) {
                            booleanRef.element = true;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS6S2200000_4(new Ref.BooleanRef(), str2, str4, newGoodsDetailStatusView, 4));
                            dmtTextView.setText("立即购买");
                            dmtTextView.setAlpha(1.0f);
                        }
                    }
                    if (!booleanRef.element) {
                        dmtTextView.setText("");
                        dmtTextView.setAlpha(0.5f);
                    }
                    ThreadPoolHelper.getDefaultExecutor().submit(new Runnable() { // from class: X.096M
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Object obj2;
                            boolean zLJIIIIZZ = Lighten.LIZ().LJIIIIZZ(Uri.parse(str));
                            InterfaceC1918100zu9 interfaceC1918100zu9 = newGoodsDetailStatusView.C;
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
                            C2177908Yk.LIZ(interfaceC1918100zu9, "gd_skeleton_setup", MapsKt__MapsKt.mapOf(pairArr));
                        }
                    });
                }
                this.LIZ.LJJJJI();
            }
        });
        this.G = viewStub;
        linearLayout.addView(viewStub);
        return linearLayout;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        TextView textView;
        TextView textView2;
        super.LJJJJI();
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

    public final void LJJJLIIL() {
        this.S.set(true);
        QmiHandler.removeMessages2(this.T, 123);
        this.w.LIZLLL(this.L);
        if (this.A == SkeletonViewType.NATIVE) {
            this.T.postDelayed(new Runnable() { // from class: X.08Ym
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJJLL();
                    C2177908Yk.LIZ(this.a.C, "gd_skeleton_remove", MapsKt__MapsKt.emptyMap());
                }
            }, 20L);
        } else if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            LJJJLL();
        } else {
            this.T.post(new Runnable() { // from class: X.08du
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJJLL();
                }
            });
        }
    }

    public final void LJJJLL() {
        ViewGroup viewGroup;
        if (this.R.get() != 2 && this.R.get() != 3) {
            DmtStatusView dmtStatusView = (DmtStatusView) LJJJJZI(R.id.uje);
            if (dmtStatusView != null) {
                dmtStatusView.reset();
            }
            setVisibility(8);
            IPoiLynxKitDelegate iPoiLynxKitDelegate = this.P;
            if (iPoiLynxKitDelegate != null) {
                iPoiLynxKitDelegate.sendEvent("skeleton_view_dismiss", new JSONObject());
            }
        }
        if (this.R.get() == 1) {
            try {
                ViewParent parent = getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.new28", "trdodisloaactbsta", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        }
        Runnable runnable = this.M;
        if (runnable != null) {
            runnable.run();
        }
        this.N = true;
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.new28", "grad", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("is_net_available", NetworkUtils.isNetworkAvailable(getContext()));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.tra16.goo.v.new28", "grad", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("NewGDSV", "exception when judge network state", e2);
        }
        Intrinsics.checkNotNullExpressionValue(jSONObject, "apply(...)");
        return jSONObject;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() throws Throwable {
        View viewLIZ;
        View viewLJJJJZI;
        FrameLayout.LayoutParams layoutParams;
        super.onCreate();
        C1180380giH c1180380giHIh = this.v.ih();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (c1180380giHIh != null) {
            try {
                viewLIZ = c1180380giHIh.LIZ(R.layout.__res_0x7f0d2908);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.new28", "oc", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
            if (viewLIZ == null) {
                viewLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2908, this, false);
            }
        } else {
            viewLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2908, this, false);
        }
        addView(viewLIZ);
        if (this.v.X2().d > 0) {
            View viewLJJJJZI2 = LJJJJZI(R.id.uje);
            if (viewLJJJJZI2 != null) {
                layoutParams2 = viewLJJJJZI2.getLayoutParams();
            }
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.height = this.v.X2().d;
            }
        }
        if (this.z > 0 && (viewLJJJJZI = LJJJJZI(R.id.uje)) != null) {
            viewLJJJJZI.setOutlineProvider(new C08JZ(this.z));
            viewLJJJJZI.setClipToOutline(true);
        }
        DmtStatusView dmtStatusView = (DmtStatusView) LJJJJZI(R.id.uje);
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(getDefaultPageStatusViewBuilder());
        }
        this.w.LIZIZ(this.L);
        View viewLJJJJZI3 = LJJJJZI(R.id.uje);
        if (viewLJJJJZI3 != null) {
            viewLJJJJZI3.setBackgroundColor(C817760Vvn.LIZIZ(R.color.__res_0x7f060167));
        }
        getDataCenter().LJJLJLI().observe(this, this.U);
    }

    private final DmtStatusView.Builder getDefaultPageStatusViewBuilder() {
        PoiLoadingMode poiLoadingMode;
        final Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context) { // from class: X.0BOu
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.NewGoodsDetailStatusView$getDefaultPageStatusViewBuilder$errorViewContainer$1", "com_ss_android_ugc_aweme_trade_goods_view_NewGoodsDetailStatusView$getDefaultPageStatusViewBuilder$errorViewContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.view.View
            public final void onVisibilityChanged(View changedView, int i) {
                View view;
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                if (this.a.R.get() != 2) {
                    return;
                }
                super.onVisibilityChanged(changedView, i);
                if (i == 0 && (view = this.a.E) != null) {
                    view.setVisibility(i);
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
        viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: com.ss.android.ugc.aweme.trade.goods.view.NewGoodsDetailStatusView$getDefaultPageStatusViewBuilder$1$1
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
                NewGoodsDetailStatusView newGoodsDetailStatusView = this.LIZ;
                IPoiLynxKitDelegate iPoiLynxKitDelegateR40 = newGoodsDetailStatusView.v.R40(cubeInternalSchemaModelLIZLLL, new ALambdaS926S0100000_42(newGoodsDetailStatusView, 543));
                if (iPoiLynxKitDelegateR40 != null) {
                    NewGoodsDetailStatusView newGoodsDetailStatusView2 = this.LIZ;
                    iPoiLynxKitDelegateR40.load(cubeInternalSchemaModelLIZLLL, new ALambdaS926S0100000_42(newGoodsDetailStatusView2, 544));
                    View viewRealView = iPoiLynxKitDelegateR40.realView();
                    if ((viewRealView == null || viewRealView.getParent() == null) && (view instanceof ViewGroup)) {
                        ((ViewGroup) view).addView(iPoiLynxKitDelegateR40.realView());
                    }
                    newGoodsDetailStatusView2.LJJJJI();
                    iPoiLynxKitDelegate = iPoiLynxKitDelegateR40;
                }
                newGoodsDetailStatusView.f13648O = iPoiLynxKitDelegate;
            }
        });
        this.E = viewStub;
        linearLayout.addView(viewStub);
        final Context context2 = getContext();
        LinearLayout linearLayout2 = new LinearLayout(context2) { // from class: X.043R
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.NewGoodsDetailStatusView$getDefaultPageStatusViewBuilder$emptyViewContainer$1", "com_ss_android_ugc_aweme_trade_goods_view_NewGoodsDetailStatusView$getDefaultPageStatusViewBuilder$emptyViewContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new FrameLayout.LayoutParams(-1, -1));
        linearLayout2.setGravity(80);
        linearLayout2.setOrientation(1);
        linearLayout2.setVisibility(8);
        final ViewStub viewStub2 = new ViewStub(getContext());
        viewStub2.setLayoutResource(R.layout.__res_0x7f0d28e3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub2, new FrameLayout.LayoutParams(-1, -1));
        viewStub2.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: X.08Zf
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub3, View view) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73), new ACListenerS42S0100000_4(this.LIZ, 582));
                if (Intrinsics.areEqual(this.LIZ.x.getForceNight(), Boolean.TRUE)) {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_empty);
                    Context context3 = viewStub2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(C12ZW.LIZLLL(context3, R.drawable.__res_0x7f0840bf));
                }
                if (Intrinsics.areEqual(this.LIZ.x.getForceNight(), Boolean.FALSE)) {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"));
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_empty);
                    Context context4 = viewStub2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(C12ZW.LIZJ(context4, R.drawable.__res_0x7f0840bf));
                }
                view.setId(R.id.t0f);
                SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.trade.goods.view.NewGoodsDetailStatusView$getDefaultPageStatusViewBuilder$2$1.onInflate()");
                this.LIZ.LJJJJI();
            }
        });
        this.F = viewStub2;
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
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        if (C2065607wJ.LIZ(mapInvoke)) {
            poiLoadingMode = PoiLoadingMode.LOCAL_LIFE_FULL_SCREEN;
        } else {
            poiLoadingMode = PoiLoadingMode.FORCE_DOUBLE_BALL;
        }
        this.H = new C2263108n4(context3, poiLoadingMode, PoiSkinMode.FORCE_WHITE);
        if (C2065607wJ.LIZ(mapInvoke)) {
            DmtStatusView.Builder builder3 = new DmtStatusView.Builder(getContext());
            builder3.LJIIIZ(this.H);
            builder3.setEmptyView(linearLayout2);
            builder3.setErrorView(linearLayout);
            return builder3;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setEmptyView(linearLayout2);
        builderCreateDefaultBuilder.setErrorView(linearLayout);
        return builderCreateDefaultBuilder;
    }

    public final void setDismissCallback(Runnable runnable) {
        this.M = runnable;
    }

    public final View LJJJJZI(int i) {
        if (this.D == null) {
            this.D = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.D).get(Integer.valueOf(R.id.uje));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uje);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.D.put(Integer.valueOf(R.id.uje), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message msg) {
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg.what == 123) {
                ALog.w("NewGDSV", "in timeout logic,reset status_view now");
                LJJJLIIL();
            }
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.new28", "com_ss_android_ugc_aweme_trade_goods_view_NewGoodsDetailStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.16RI] */
    public NewGoodsDetailStatusView(Context context, C16RH fragment, C16RF renderStateManager, DitoPageStatusData statusData, Function0 getMobData, int i, SkeletonViewType skeletonViewType, HideLoadingViewType hideLoadingViewType, InterfaceC1918100zu9 bizContext) {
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
        this.D = new LinkedHashMap();
        if (skeletonViewType != SkeletonViewType.NONE) {
            z = true;
        } else {
            z = false;
        }
        this.f13647J = z;
        this.L = new C16RX() { // from class: X.16RI
            @Override // X.C16RX
            public final void LIZ(boolean z2, boolean z3) {
                int iIntValue;
                Integer numLJJIIJZLJL;
                this.LIZ.I = System.currentTimeMillis();
                NewGoodsDetailStatusView newGoodsDetailStatusView = this.LIZ;
                if (newGoodsDetailStatusView.B == NewGoodsDetailStatusView.HideLoadingViewType.LYNX_REND_FINISH || newGoodsDetailStatusView.K) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ.Q;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("first card render finish!, duration:");
                    sb.append(jCurrentTimeMillis);
                    sb.append(", hasPreloaded:");
                    sb.append(z2);
                    sb.append(", defaultViewRender: ");
                    sb.append(z3);
                    ALog.d("NewGDSV", StringBuilderCache.release(sb));
                    final NewGoodsDetailStatusView newGoodsDetailStatusView2 = this.LIZ;
                    TransmitHandler transmitHandler = newGoodsDetailStatusView2.T;
                    Runnable runnable = new Runnable() { // from class: X.16RQ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            newGoodsDetailStatusView2.LJJJLIIL();
                        }
                    };
                    String[] strArr = C16PJ.LIZ;
                    C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
                    if (c16pi != null && (numLJJIIJZLJL = c16pi.LJJIIJZLJL()) != null) {
                        iIntValue = numLJJIIJZLJL.intValue();
                    } else {
                        iIntValue = 40;
                    }
                    transmitHandler.postDelayed(runnable, iIntValue);
                }
            }
        };
        this.Q = System.currentTimeMillis();
        this.R = new AtomicInteger(0);
        this.S = new AtomicBoolean(false);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(transmitHandler, "NewGoodsDetailStatusView_<init>_handler");
        this.T = transmitHandler;
        this.U = new AObjectS179S0100000_42(this, 152);
    }
}
