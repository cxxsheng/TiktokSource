package com.bytedance.locallife.poi.view.mall.view;

import X.C028N;
import X.C09FK;
import X.C0H86;
import X.C0XNL;
import X.C1015280cPz;
import X.C1111104Gc;
import X.C1878450ysC;
import X.C1909230zfq;
import X.C1911500zjV;
import X.C1913900znN;
import X.C1918330zuW;
import X.C20744915zo;
import X.C20794416Ip;
import X.C20794616Ir;
import X.C977070bQM;
import X.InterfaceC1493080oqd;
import Y.AObjectS144S0100000_4;
import Y.AObjectS179S0100000_42;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.baseview.DitoStickLayout;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.interact.AbstractInteractBehavior;
import com.bytedance.locallife.poi.experiment.PoiBigFontExperiment;
import com.bytedance.locallife.poi.view.mall.filter.PoiMallFilterPanelView;
import com.bytedance.locallife.poi.view.mall.model.MallFilterModel;
import com.bytedance.locallife.poi.view.mall.model.MallFilterStruct;
import com.bytedance.locallife.poi.view.mall.model.SelectorLevel;
import com.bytedance.locallife.poi.view.mall.model.SelectorType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiMallFilterDitoView extends BaseDitoView<C977070bQM> implements View.OnClickListener {
    public int A;
    public int B;
    public int C;
    public SelectorType D;
    public final int E;
    public final int F;
    public C20794416Ip G;
    public boolean H;
    public final AObjectS179S0100000_42 H0;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f8064J;
    public DuxTextView K;
    public LinearLayout L;
    public final AObjectS179S0100000_42 L0;
    public LinearLayout M;
    public LinearLayout N;

    /* renamed from: O, reason: collision with root package name */
    public LinearLayout f8065O;
    public AppCompatImageView P;
    public final Lazy P0;
    public AppCompatImageView Q;
    public AppCompatImageView R;
    public DuxTextView S;
    public DuxTextView T;
    public PoiBundle U;
    public final AObjectS144S0100000_4 V;
    public final Lazy V0;
    public final Lazy W;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public final int z;

    private final PoiMallFilterPanelView getFilter() {
        return (PoiMallFilterPanelView) this.W.getValue();
    }

    private final ValueAnimator getHideAnimation() {
        Object value = this.V0.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-hideAnimation>(...)");
        return (ValueAnimator) value;
    }

    public final ValueAnimator getShowAnimation() {
        Object value = this.P0.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-showAnimation>(...)");
        return (ValueAnimator) value;
    }

    public final void LJJJLZIJ() {
        if (this.x) {
            getShowAnimation().cancel();
        }
        if (this.w && !this.y) {
            getHideAnimation().start();
        }
    }

    public final void LJJJZ() {
        if (this.y) {
            getHideAnimation().cancel();
        }
        if (!this.w && !this.x) {
            getShowAnimation().start();
        }
    }

    public final C1913900znN getPageParams() {
        Object obj;
        DitoViewModel ditoViewModel;
        ConcurrentHashMap<String, Object> concurrentHashMap;
        C977070bQM model = getModel();
        if (model != null && (ditoViewModel = model.LIZ) != null && (concurrentHashMap = ditoViewModel.A) != null) {
            obj = concurrentHashMap.get("PoiDetailNewPageParams");
        } else {
            obj = null;
        }
        if (!(obj instanceof C1913900znN)) {
            return null;
        }
        return (C1913900znN) obj;
    }

    public final String LJJJJIZL() {
        String strLIZ;
        StringBuilder sb = StringBuilderCache.get();
        String deviceId = HostServiceUtilsKt.LJJII().getDeviceId();
        if (deviceId == null) {
            deviceId = "";
        }
        sb.append(deviceId);
        sb.append(System.currentTimeMillis());
        try {
            strLIZ = C0H86.LIZ(StringBuilderCache.release(sb).getBytes());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ut.md51", "hexdig2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            strLIZ = null;
        }
        Intrinsics.checkNotNullExpressionValue(strLIZ, "hexDigest((getLifeHostAp…stem.currentTimeMillis())");
        return strLIZ;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onDestroy() {
        C1913900znN pageParams = getPageParams();
        if (pageParams == null || !pageParams.LIZ()) {
            getDataCenter().LJJJJ().removeObserver(this.H0);
            getDataCenter().LJJJJI().removeObserver(this.L0);
        }
        getDataCenter().LJZI().removeObserver(this.V);
        super.onDestroy();
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (getFilter().isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(getFilter());
        }
        if (this.x) {
            getShowAnimation().cancel();
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = this.z;
            }
            this.w = true;
        }
        if (this.y) {
            getHideAnimation().cancel();
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = 0;
            }
            LinearLayout linearLayout = this.L;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("poi_mall_filter_layout");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
            this.w = false;
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onResume() {
        super.onResume();
        if (!this.f8064J) {
            LinearLayout linearLayout = this.L;
            LinearLayout linearLayout2 = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("poi_mall_filter_layout");
                linearLayout = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new View.OnClickListener() { // from class: X.04fY
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1197304fY.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1197304fY viewOnClickListenerC1197304fY, View view) {
                    String simpleName;
                    viewOnClickListenerC1197304fY.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1197304fY.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.p.v.ma.v.PoiMallFilterDitoView$initObserver$1", "com_bytedance_locallife_poi_view_mall_view_PoiMallFilterDitoView$initObserver$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            LinearLayout linearLayout3 = this.M;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mall_filter_floor_container");
                linearLayout3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, this);
            LinearLayout linearLayout4 = this.N;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mall_filter_category_container");
                linearLayout4 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout4, this);
            LinearLayout linearLayout5 = this.f8065O;
            if (linearLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mall_filter_sort_container");
            } else {
                linearLayout2 = linearLayout5;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, this);
            getDataCenter().LJZI().observe(this, this.V);
            C1913900znN pageParams = getPageParams();
            if (pageParams == null || !pageParams.LIZ()) {
                getDataCenter().LJJJJ().observe(this, this.H0);
                getDataCenter().LJJJJI().observe(this, this.L0);
            }
            this.f8064J = true;
        }
    }

    public final void LJJL() {
        String str;
        String first;
        String first2;
        String first3;
        C20794416Ip c20794416Ip;
        Pair<String, String> pair;
        String first4;
        C20794416Ip c20794416Ip2;
        Pair<String, String> pair2;
        Pair<String, String> pair3;
        Pair<String, String> pair4;
        Pair<String, String> pair5;
        PoiBundle poiBundle = this.U;
        if (poiBundle != null) {
            HashMap<String, String> map = new HashMap<>();
            C20794416Ip c20794416Ip3 = this.G;
            String str2 = "";
            if (c20794416Ip3 == null || (str = c20794416Ip3.LJ) == null) {
                str = "";
            }
            map.put("life_mall_filter_session_id", str);
            C20794416Ip c20794416Ip4 = this.G;
            if (c20794416Ip4 == null || (pair5 = c20794416Ip4.LIZ) == null || (first = pair5.getFirst()) == null) {
                first = "";
            }
            map.put("region_type", first);
            C20794416Ip c20794416Ip5 = this.G;
            if (c20794416Ip5 == null || (pair4 = c20794416Ip5.LIZLLL) == null || (first2 = pair4.getFirst()) == null) {
                first2 = "";
            }
            map.put("rank_type", first2);
            C20794416Ip c20794416Ip6 = this.G;
            if (c20794416Ip6 != null && (pair3 = c20794416Ip6.LIZJ) != null) {
                first3 = pair3.getFirst();
            } else {
                first3 = null;
            }
            if (!C028N.LIZ(first3) ? !((c20794416Ip = this.G) == null || (pair = c20794416Ip.LIZIZ) == null || (first4 = pair.getFirst()) == null) : !((c20794416Ip2 = this.G) == null || (pair2 = c20794416Ip2.LIZJ) == null || (first4 = pair2.getFirst()) == null)) {
                str2 = first4;
            }
            map.put("hot_type", str2);
            InterfaceC1493080oqd interfaceC1493080oqdLJJJJL = HostServiceUtilsKt.LJJJJL();
            String str3 = poiBundle.sessionId;
            Intrinsics.checkNotNullExpressionValue(str3, "it.sessionId");
            interfaceC1493080oqdLJJJJL.LJI(str3, map, null);
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() throws Throwable {
        super.onCreate();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2d52, this, false);
        this.I = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2yt_res_0x7f0abbf2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.tv_poi_mall_filter_floor)");
        this.K = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t6i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.poi_mall_filter_layout)");
        this.L = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nc0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.iv_poi_mall_filter_floor)");
        this.R = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qf__res_0x7f0a6d55);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(R.id.mall_filter_floor_container)");
        this.M = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qf_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(R.id.mall_filter_category_container)");
        this.N = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qf__res_0x7f0a6d56);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(R.id.mall_filter_sort_container)");
        this.f8065O = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ncz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(R.id.iv_poi_mall_filter_category)");
        this.P = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nc1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(R.id.iv_poi_mall_filter_sort)");
        this.Q = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2ys_res_0x7f0abbf1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(R.id.tv_poi_mall_filter_category)");
        this.S = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2yu_res_0x7f0abbf3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(R.id.tv_poi_mall_filter_sort)");
        this.T = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() {
        int iIntValue;
        PoiBundle poiBundle;
        boolean z;
        Integer value;
        MallFilterModel mallFilterModelLIZJ;
        List<MallFilterStruct> optionList;
        boolean z2;
        boolean z3;
        boolean z4;
        String optionText;
        String optionValue;
        String str;
        MallFilterStruct mallFilterStruct;
        MallFilterStruct mallFilterStruct2;
        MallFilterStruct mallFilterStruct3;
        MallFilterStruct mallFilterStruct4;
        MallFilterStruct mallFilterStruct5;
        String str2;
        super.LJJIL();
        Integer value2 = getDataCenter().LJJJIL().getValue();
        if (value2 == null) {
            iIntValue = C1918330zuW.LIZ();
        } else {
            iIntValue = value2.intValue();
        }
        this.A = iIntValue;
        DuxTextView duxTextView = null;
        if (this.H) {
            Object obj = getDitoViewModel().A.get("poi_bundle");
            if (obj instanceof PoiBundle) {
                poiBundle = (PoiBundle) obj;
            } else {
                poiBundle = null;
            }
            this.U = poiBundle;
            C977070bQM model = getModel();
            if (model != null && (mallFilterModelLIZJ = model.LIZJ()) != null && (optionList = mallFilterModelLIZJ.getOptionList()) != null) {
                if (optionList.size() < 3) {
                    StringBuilder sb = new StringBuilder();
                    for (MallFilterStruct mallFilterStruct6 : optionList) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(mallFilterStruct6.getOptionText());
                        sb2.append(',');
                        sb.append(StringBuilderCache.release(sb2));
                    }
                    C1909230zfq c1909230zfq = new C1909230zfq();
                    PoiBundle poiBundle2 = this.U;
                    if (poiBundle2 != null) {
                        str2 = poiBundle2.poiId;
                    } else {
                        str2 = null;
                    }
                    c1909230zfq.LJ("poi_id", str2);
                    c1909230zfq.LIZ(optionList.size(), "list_size");
                    c1909230zfq.LJ("list_data", sb.toString());
                    Map<String, String> map = c1909230zfq.LIZ;
                    Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
                    C1015280cPz.LIZJ("poi_mall_filter_data_error", map);
                } else {
                    String optionText2 = optionList.get(0).getOptionText();
                    if (optionText2 != null && C028N.LIZ(optionText2)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        DuxTextView duxTextView2 = this.K;
                        if (duxTextView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_floor");
                            duxTextView2 = null;
                        }
                        duxTextView2.setText(optionList.get(0).getOptionText());
                        LinearLayout linearLayout = this.M;
                        if (linearLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mall_filter_floor_container");
                            linearLayout = null;
                        }
                        linearLayout.setVisibility(0);
                    } else {
                        LinearLayout linearLayout2 = this.M;
                        if (linearLayout2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mall_filter_floor_container");
                            linearLayout2 = null;
                        }
                        linearLayout2.setVisibility(8);
                    }
                    String optionText3 = optionList.get(1).getOptionText();
                    if (optionText3 != null && C028N.LIZ(optionText3)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        DuxTextView duxTextView3 = this.S;
                        if (duxTextView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_category");
                            duxTextView3 = null;
                        }
                        duxTextView3.setText(optionList.get(1).getOptionText());
                        LinearLayout linearLayout3 = this.N;
                        if (linearLayout3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mall_filter_category_container");
                            linearLayout3 = null;
                        }
                        linearLayout3.setVisibility(0);
                    } else {
                        LinearLayout linearLayout4 = this.N;
                        if (linearLayout4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mall_filter_category_container");
                            linearLayout4 = null;
                        }
                        linearLayout4.setVisibility(8);
                    }
                    String optionText4 = optionList.get(2).getOptionText();
                    if (optionText4 != null && C028N.LIZ(optionText4)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        DuxTextView duxTextView4 = this.T;
                        if (duxTextView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_sort");
                            duxTextView4 = null;
                        }
                        duxTextView4.setText(optionList.get(2).getOptionText());
                        LinearLayout linearLayout5 = this.f8065O;
                        if (linearLayout5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mall_filter_sort_container");
                            linearLayout5 = null;
                        }
                        linearLayout5.setVisibility(0);
                    } else {
                        LinearLayout linearLayout6 = this.f8065O;
                        if (linearLayout6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mall_filter_sort_container");
                            linearLayout6 = null;
                        }
                        linearLayout6.setVisibility(8);
                    }
                    Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082f68);
                    if (drawable != null) {
                        DrawableCompat.wrap(drawable);
                        Drawable drawableMutate = drawable.mutate();
                        Intrinsics.checkNotNullExpressionValue(drawableMutate, "wrap(it).mutate()");
                        DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
                        AppCompatImageView appCompatImageView = this.R;
                        if (appCompatImageView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("iv_poi_mall_filter_floor");
                            appCompatImageView = null;
                        }
                        appCompatImageView.setImageDrawable(drawableMutate);
                        AppCompatImageView appCompatImageView2 = this.P;
                        if (appCompatImageView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("iv_poi_mall_filter_category");
                            appCompatImageView2 = null;
                        }
                        appCompatImageView2.setImageDrawable(drawableMutate);
                        AppCompatImageView appCompatImageView3 = this.Q;
                        if (appCompatImageView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("iv_poi_mall_filter_sort");
                            appCompatImageView3 = null;
                        }
                        appCompatImageView3.setImageDrawable(drawableMutate);
                    }
                    if (PoiBigFontExperiment.LIZ()) {
                        AppCompatImageView appCompatImageView4 = this.Q;
                        if (appCompatImageView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("iv_poi_mall_filter_sort");
                            appCompatImageView4 = null;
                        }
                        C1111104Gc.LIZ(12, 12, appCompatImageView4);
                    }
                    List<MallFilterStruct> childOptions = optionList.get(0).getChildOptions();
                    if (childOptions != null && (mallFilterStruct5 = (MallFilterStruct) CollectionsKt___CollectionsKt.getOrNull(childOptions, 0)) != null) {
                        mallFilterStruct5.setSelected(true);
                    }
                    List<MallFilterStruct> childOptions2 = optionList.get(1).getChildOptions();
                    if (childOptions2 != null && (mallFilterStruct4 = (MallFilterStruct) CollectionsKt___CollectionsKt.getOrNull(childOptions2, 0)) != null) {
                        mallFilterStruct4.setSelected(true);
                    }
                    List<MallFilterStruct> childOptions3 = optionList.get(2).getChildOptions();
                    if (childOptions3 != null && (mallFilterStruct3 = (MallFilterStruct) CollectionsKt___CollectionsKt.getOrNull(childOptions3, 0)) != null) {
                        mallFilterStruct3.setSelected(true);
                    }
                    Pair pair = new Pair(optionList.get(0).getOptionText(), optionList.get(0).getOptionValue());
                    Pair pair2 = new Pair(optionList.get(1).getOptionText(), optionList.get(1).getOptionValue());
                    List<MallFilterStruct> childOptions4 = optionList.get(1).getChildOptions();
                    if (childOptions4 != null && (mallFilterStruct2 = childOptions4.get(0)) != null) {
                        optionText = mallFilterStruct2.getOptionText();
                    } else {
                        optionText = null;
                    }
                    List<MallFilterStruct> childOptions5 = optionList.get(1).getChildOptions();
                    if (childOptions5 != null && (mallFilterStruct = childOptions5.get(0)) != null) {
                        optionValue = mallFilterStruct.getOptionValue();
                    } else {
                        optionValue = null;
                    }
                    Pair pair3 = new Pair(optionText, optionValue);
                    Pair pair4 = new Pair(optionList.get(2).getOptionText(), optionList.get(2).getOptionValue());
                    String strLJJJJIZL = LJJJJIZL();
                    PoiBundle poiBundle3 = this.U;
                    if (poiBundle3 == null || (str = poiBundle3.enterId) == null) {
                        str = "";
                    }
                    this.G = new C20794416Ip(pair, pair2, pair3, pair4, strLJJJJIZL, str);
                    LJJL();
                }
            }
            C1913900znN pageParams = getPageParams();
            if (pageParams != null && pageParams.LIZ()) {
                z = true;
            } else {
                z = false;
            }
            if (!z && !this.w) {
                Integer value3 = getDataCenter().LJJJJI().getValue();
                if ((value3 != null && value3.intValue() == 6) || ((value = getDataCenter().LJJJJI().getValue()) != null && value.intValue() == 7)) {
                    LinearLayout linearLayout7 = this.L;
                    if (linearLayout7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("poi_mall_filter_layout");
                        linearLayout7 = null;
                    }
                    linearLayout7.setVisibility(0);
                    this.w = true;
                } else {
                    LinearLayout linearLayout8 = this.L;
                    if (linearLayout8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("poi_mall_filter_layout");
                        linearLayout8 = null;
                    }
                    linearLayout8.setVisibility(8);
                }
            } else {
                LinearLayout linearLayout9 = this.L;
                if (linearLayout9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("poi_mall_filter_layout");
                    linearLayout9 = null;
                }
                linearLayout9.setVisibility(0);
                this.w = true;
            }
        }
        DuxTextView duxTextView5 = this.K;
        if (duxTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_floor");
            duxTextView5 = null;
        }
        C09FK.LIZ(duxTextView5, 13.0f);
        DuxTextView duxTextView6 = this.S;
        if (duxTextView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_category");
            duxTextView6 = null;
        }
        C09FK.LIZ(duxTextView6, 13.0f);
        DuxTextView duxTextView7 = this.T;
        if (duxTextView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_sort");
        } else {
            duxTextView = duxTextView7;
        }
        C09FK.LIZ(duxTextView, 13.0f);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJJJLL(this, view);
        } else {
            OperateMonitor.onClick(view, PoiMallFilterDitoView.class.getName());
            LJJJJLL(this, view);
        }
    }

    public final void LJJJJZ(boolean z) {
        LinearLayout linearLayout = this.M;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mall_filter_floor_container");
            linearLayout = null;
        }
        linearLayout.setEnabled(z);
        LinearLayout linearLayout3 = this.N;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mall_filter_category_container");
            linearLayout3 = null;
        }
        linearLayout3.setEnabled(z);
        LinearLayout linearLayout4 = this.f8065O;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mall_filter_sort_container");
        } else {
            linearLayout2 = linearLayout4;
        }
        linearLayout2.setEnabled(z);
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.v.ma.v.PoiMallFilterDitoView", "com_bytedance_locallife_poi_view_mall_view_PoiMallFilterDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJJJL(SelectorType selectorType) {
        View view;
        MallFilterModel mallFilterModelLIZJ;
        List<MallFilterStruct> optionList;
        if (this.D == selectorType) {
            return;
        }
        int[] iArr = C20794616Ir.LIZ;
        if (iArr[selectorType.ordinal()] == 1) {
            int i = iArr[this.D.ordinal()];
            AppCompatImageView appCompatImageView = null;
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        AppCompatImageView appCompatImageView2 = this.Q;
                        if (appCompatImageView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("iv_poi_mall_filter_sort");
                        } else {
                            appCompatImageView = appCompatImageView2;
                        }
                        LJJJJJL(this, appCompatImageView);
                    }
                } else {
                    AppCompatImageView appCompatImageView3 = this.P;
                    if (appCompatImageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("iv_poi_mall_filter_category");
                    } else {
                        appCompatImageView = appCompatImageView3;
                    }
                    LJJJJJL(this, appCompatImageView);
                }
            } else {
                AppCompatImageView appCompatImageView4 = this.R;
                if (appCompatImageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("iv_poi_mall_filter_floor");
                } else {
                    appCompatImageView = appCompatImageView4;
                }
                LJJJJJL(this, appCompatImageView);
            }
            SelectorType selectorType2 = SelectorType.NONE;
            this.D = selectorType2;
            LJJJJLI(selectorType2);
            if (getFilter().isShowing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(getFilter());
                return;
            }
            return;
        }
        C977070bQM model = getModel();
        if (model != null && (mallFilterModelLIZJ = model.LIZJ()) != null && (optionList = mallFilterModelLIZJ.getOptionList()) != null) {
            int i2 = iArr[selectorType.ordinal()];
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        getFilter().LIZJ(SelectorType.SORT, optionList.get(2), 0);
                    }
                } else {
                    getFilter().LIZJ(SelectorType.CATEGORY, optionList.get(1), 1);
                }
            } else {
                getFilter().LIZJ(SelectorType.FLOOR, optionList.get(0), 0);
            }
        }
        this.D = selectorType;
        LJJJJLI(selectorType);
        if (getFilter().isShowing() || (view = this.I) == null) {
            return;
        }
        PoiMallFilterPanelView filter = getFilter();
        filter.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(filter, view);
        filter.LIZIZ(true);
    }

    public final void LJJJJLI(SelectorType selectorType) {
        int i = C20794616Ir.LIZ[selectorType.ordinal()];
        DuxTextView duxTextView = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        AppCompatImageView appCompatImageView = this.R;
                        if (appCompatImageView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("iv_poi_mall_filter_floor");
                            appCompatImageView = null;
                        }
                        AppCompatImageView appCompatImageView2 = this.P;
                        if (appCompatImageView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("iv_poi_mall_filter_category");
                            appCompatImageView2 = null;
                        }
                        AppCompatImageView appCompatImageView3 = this.Q;
                        if (appCompatImageView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("iv_poi_mall_filter_sort");
                            appCompatImageView3 = null;
                        }
                        LJJJJJ(appCompatImageView, 0.0f, appCompatImageView2, 0.0f, appCompatImageView3, 180.0f);
                        DuxTextView duxTextView2 = this.T;
                        if (duxTextView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_sort");
                            duxTextView2 = null;
                        }
                        duxTextView2.setTextColor(this.F);
                        DuxTextView duxTextView3 = this.K;
                        if (duxTextView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_floor");
                            duxTextView3 = null;
                        }
                        LJJJLL(duxTextView3, SelectorType.FLOOR);
                        DuxTextView duxTextView4 = this.S;
                        if (duxTextView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_category");
                        } else {
                            duxTextView = duxTextView4;
                        }
                        LJJJLL(duxTextView, SelectorType.CATEGORY);
                        return;
                    }
                    return;
                }
                AppCompatImageView appCompatImageView4 = this.R;
                if (appCompatImageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("iv_poi_mall_filter_floor");
                    appCompatImageView4 = null;
                }
                AppCompatImageView appCompatImageView5 = this.P;
                if (appCompatImageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("iv_poi_mall_filter_category");
                    appCompatImageView5 = null;
                }
                AppCompatImageView appCompatImageView6 = this.Q;
                if (appCompatImageView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("iv_poi_mall_filter_sort");
                    appCompatImageView6 = null;
                }
                LJJJJJ(appCompatImageView4, 0.0f, appCompatImageView5, 180.0f, appCompatImageView6, 0.0f);
                DuxTextView duxTextView5 = this.S;
                if (duxTextView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_category");
                    duxTextView5 = null;
                }
                duxTextView5.setTextColor(this.F);
                DuxTextView duxTextView6 = this.K;
                if (duxTextView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_floor");
                    duxTextView6 = null;
                }
                LJJJLL(duxTextView6, SelectorType.FLOOR);
                DuxTextView duxTextView7 = this.T;
                if (duxTextView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_sort");
                } else {
                    duxTextView = duxTextView7;
                }
                LJJJLL(duxTextView, SelectorType.SORT);
                return;
            }
            AppCompatImageView appCompatImageView7 = this.R;
            if (appCompatImageView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iv_poi_mall_filter_floor");
                appCompatImageView7 = null;
            }
            AppCompatImageView appCompatImageView8 = this.P;
            if (appCompatImageView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iv_poi_mall_filter_category");
                appCompatImageView8 = null;
            }
            AppCompatImageView appCompatImageView9 = this.Q;
            if (appCompatImageView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iv_poi_mall_filter_sort");
                appCompatImageView9 = null;
            }
            LJJJJJ(appCompatImageView7, 180.0f, appCompatImageView8, 0.0f, appCompatImageView9, 0.0f);
            DuxTextView duxTextView8 = this.K;
            if (duxTextView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_floor");
                duxTextView8 = null;
            }
            duxTextView8.setTextColor(this.F);
            DuxTextView duxTextView9 = this.S;
            if (duxTextView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_category");
                duxTextView9 = null;
            }
            LJJJLL(duxTextView9, SelectorType.CATEGORY);
            DuxTextView duxTextView10 = this.T;
            if (duxTextView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_sort");
            } else {
                duxTextView = duxTextView10;
            }
            LJJJLL(duxTextView, SelectorType.SORT);
            return;
        }
        AppCompatImageView appCompatImageView10 = this.R;
        if (appCompatImageView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_poi_mall_filter_floor");
            appCompatImageView10 = null;
        }
        AppCompatImageView appCompatImageView11 = this.P;
        if (appCompatImageView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_poi_mall_filter_category");
            appCompatImageView11 = null;
        }
        AppCompatImageView appCompatImageView12 = this.Q;
        if (appCompatImageView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_poi_mall_filter_sort");
            appCompatImageView12 = null;
        }
        LJJJJJ(appCompatImageView10, 0.0f, appCompatImageView11, 0.0f, appCompatImageView12, 0.0f);
        DuxTextView duxTextView11 = this.K;
        if (duxTextView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_floor");
            duxTextView11 = null;
        }
        LJJJLL(duxTextView11, SelectorType.FLOOR);
        DuxTextView duxTextView12 = this.S;
        if (duxTextView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_category");
            duxTextView12 = null;
        }
        LJJJLL(duxTextView12, SelectorType.CATEGORY);
        DuxTextView duxTextView13 = this.T;
        if (duxTextView13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_sort");
        } else {
            duxTextView = duxTextView13;
        }
        LJJJLL(duxTextView, SelectorType.SORT);
    }

    public static void LJJJJJL(PoiMallFilterDitoView poiMallFilterDitoView, AppCompatImageView appCompatImageView) {
        poiMallFilterDitoView.getClass();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(appCompatImageView, "rotation", appCompatImageView.getRotation(), 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.start();
    }

    public final void LJJJLL(DuxTextView view, SelectorType type) {
        MallFilterModel mallFilterModelLIZJ;
        List<MallFilterStruct> optionList;
        int value;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(type, "type");
        C977070bQM model = getModel();
        if (model == null || (mallFilterModelLIZJ = model.LIZJ()) == null || (optionList = mallFilterModelLIZJ.getOptionList()) == null || (value = type.getValue()) >= optionList.size()) {
            return;
        }
        if (Intrinsics.areEqual(view.getText(), optionList.get(value).getOptionText())) {
            view.setTextColor(this.E);
        } else {
            view.setTextColor(this.F);
        }
    }

    public static void LJJJJLL(PoiMallFilterDitoView poiMallFilterDitoView, View view) {
        String str;
        DitoStickLayout ditoStickLayoutDW;
        String simpleName = null;
        if (view == null) {
            poiMallFilterDitoView.getClass();
        } else {
            C977070bQM model = poiMallFilterDitoView.getModel();
            if (model != null && (str = model.LIZIZ.LIZIZ) != null && ((ditoStickLayoutDW = poiMallFilterDitoView.getDitoViewModel().a.dW()) == null || !ditoStickLayoutDW.a.containsKey(str))) {
                AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = poiMallFilterDitoView.getDitoViewModel().a.gW();
                if (abstractInteractBehaviorGW != null) {
                    abstractInteractBehaviorGW.LJIIIZ();
                }
                poiMallFilterDitoView.getDataCenter().LJLIL().setValue(new C1911500zjV(poiMallFilterDitoView.getModel(), 0, true, 0.0f, 0, false, false, false, null, 506));
            }
            int id = view.getId();
            if (id == R.id.qf__res_0x7f0a6d55) {
                DuxTextView duxTextView = poiMallFilterDitoView.K;
                if (duxTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_floor");
                    duxTextView = null;
                }
                String string = duxTextView.getText().toString();
                SelectorType selectorType = SelectorType.FLOOR;
                poiMallFilterDitoView.LJJJLIIL(string, selectorType, SelectorLevel.HEAD_TYPE);
                if (selectorType == poiMallFilterDitoView.D) {
                    poiMallFilterDitoView.LJJJJL(SelectorType.NONE);
                } else {
                    poiMallFilterDitoView.LJJJJL(selectorType);
                }
            } else if (id == R.id.qf_) {
                DuxTextView duxTextView2 = poiMallFilterDitoView.S;
                if (duxTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_category");
                    duxTextView2 = null;
                }
                String string2 = duxTextView2.getText().toString();
                SelectorType selectorType2 = SelectorType.CATEGORY;
                poiMallFilterDitoView.LJJJLIIL(string2, selectorType2, SelectorLevel.HEAD_TYPE);
                if (selectorType2 == poiMallFilterDitoView.D) {
                    poiMallFilterDitoView.LJJJJL(SelectorType.NONE);
                } else {
                    poiMallFilterDitoView.LJJJJL(selectorType2);
                }
            } else if (id == R.id.qf__res_0x7f0a6d56) {
                DuxTextView duxTextView3 = poiMallFilterDitoView.T;
                if (duxTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_sort");
                    duxTextView3 = null;
                }
                poiMallFilterDitoView.LJJJLIIL(duxTextView3.getText().toString(), SelectorType.FLOOR, SelectorLevel.HEAD_TYPE);
                SelectorType selectorType3 = SelectorType.SORT;
                if (selectorType3 == poiMallFilterDitoView.D) {
                    poiMallFilterDitoView.LJJJJL(SelectorType.NONE);
                } else {
                    poiMallFilterDitoView.LJJJJL(selectorType3);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(poiMallFilterDitoView.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.p.v.ma.v.PoiMallFilterDitoView", "com_bytedance_locallife_poi_view_mall_view_PoiMallFilterDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiMallFilterDitoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = 3000;
        this.z = (int) C1878450ysC.LIZ(context, 40.0f);
        this.A = C1918330zuW.LIZ();
        this.B = 5;
        this.C = 5;
        this.D = SelectorType.NONE;
        this.E = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060245);
        this.F = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060242);
        this.H = true;
        this.V = new AObjectS144S0100000_4(this, 21);
        this.W = LazyKt__LazyJVMKt.lazy(new ALambdaS567S0200000_42(context, this, 14));
        this.H0 = new AObjectS179S0100000_42(this, 69);
        this.L0 = new AObjectS179S0100000_42(this, 70);
        this.P0 = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 97));
        this.V0 = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 96));
    }

    public final void LJJJLIIL(String str, SelectorType tabType, SelectorLevel filterLevel) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        PoiBundle poiBundle = this.U;
        C20794416Ip c20794416Ip = this.G;
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(filterLevel, "filterLevel");
        C1909230zfq c1909230zfq = new C1909230zfq();
        c1909230zfq.LJ("enter_from", "life_mall_channel");
        String str9 = null;
        if (poiBundle != null) {
            str2 = poiBundle.cityCode;
        } else {
            str2 = null;
        }
        c1909230zfq.LJ("channel_city", str2);
        if (c20794416Ip != null) {
            str3 = c20794416Ip.LJFF;
        } else {
            str3 = null;
        }
        c1909230zfq.LJ("life_mall_session_id", str3);
        if (c20794416Ip != null) {
            str4 = c20794416Ip.LJ;
        } else {
            str4 = null;
        }
        c1909230zfq.LJ("life_mall_filter_session_id", str4);
        c1909230zfq.LIZ(tabType.getValue() + 1, "tab_type");
        c1909230zfq.LJ("filter_type", filterLevel.getLevel());
        c1909230zfq.LJ("filter_text", str);
        c1909230zfq.LJ("previous_enter_from", "shangchang_poi_page");
        c1909230zfq.LJ("previous_enter_method", "bottom_list");
        c1909230zfq.LJ("frontend_typecode_l1", "000000");
        c1909230zfq.LJ("to_filter_text", "全部");
        if (poiBundle != null) {
            str5 = poiBundle.enterId;
        } else {
            str5 = null;
        }
        c1909230zfq.LJ("previous_page_poi_enter_id", str5);
        if (poiBundle != null) {
            str6 = poiBundle.poiId;
        } else {
            str6 = null;
        }
        c1909230zfq.LJ("previous_page_poi_id", str6);
        if (poiBundle != null) {
            str7 = poiBundle.backendType;
        } else {
            str7 = null;
        }
        c1909230zfq.LJ("previous_page_poi_backend_type", str7);
        c1909230zfq.LJ("previous_page_poi_device_samecity", C20744915zo.LIZ(poiBundle));
        if (poiBundle != null) {
            str8 = poiBundle.awemeid;
        } else {
            str8 = null;
        }
        c1909230zfq.LJ("group_id", str8);
        if (poiBundle != null) {
            str9 = poiBundle.authorId;
        }
        c1909230zfq.LJ("author_id", str9);
        Map<String, String> map = c1909230zfq.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
        C1015280cPz.LIZJ("life_mall_channel_tab_click", map);
    }

    public final void LJJJJZI(PoiBundle poiBundle, C20794416Ip c20794416Ip, String str, String str2) {
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        if (c20794416Ip != null) {
            String strLJJJJIZL = LJJJJIZL();
            Intrinsics.checkNotNullParameter(strLJJJJIZL, "<set-?>");
            c20794416Ip.LJ = strLJJJJIZL;
        }
        LJJL();
        C1909230zfq c1909230zfq = new C1909230zfq();
        c1909230zfq.LJ("enter_from", "life_mall_channel");
        String str10 = null;
        if (poiBundle != null) {
            str3 = poiBundle.cityCode;
        } else {
            str3 = null;
        }
        c1909230zfq.LJ("channel_city", str3);
        if (c20794416Ip != null) {
            str4 = c20794416Ip.LJFF;
        } else {
            str4 = null;
        }
        c1909230zfq.LJ("life_mall_session_id", str4);
        if (c20794416Ip != null) {
            str5 = c20794416Ip.LJ;
        } else {
            str5 = null;
        }
        c1909230zfq.LJ("life_mall_filter_session_id", str5);
        c1909230zfq.LJ("previous_enter_from", "shangchang_poi_page");
        c1909230zfq.LJ("previous_enter_method", "bottom_list");
        c1909230zfq.LJ("frontend_typecode_l1", "000000");
        c1909230zfq.LJ("to_filter_text", "全部");
        c1909230zfq.LJ("change_from_filter_text", str);
        c1909230zfq.LJ("change_to_filter_text", str2);
        if (poiBundle != null) {
            str6 = poiBundle.enterId;
        } else {
            str6 = null;
        }
        c1909230zfq.LJ("previous_page_poi_enter_id", str6);
        if (poiBundle != null) {
            str7 = poiBundle.poiId;
        } else {
            str7 = null;
        }
        c1909230zfq.LJ("previous_page_poi_id", str7);
        if (poiBundle != null) {
            str8 = poiBundle.backendType;
        } else {
            str8 = null;
        }
        c1909230zfq.LJ("previous_page_poi_backend_type", str8);
        c1909230zfq.LJ("previous_page_poi_device_samecity", C20744915zo.LIZ(poiBundle));
        if (poiBundle != null) {
            str9 = poiBundle.awemeid;
        } else {
            str9 = null;
        }
        c1909230zfq.LJ("group_id", str9);
        if (poiBundle != null) {
            str10 = poiBundle.authorId;
        }
        c1909230zfq.LJ("author_id", str10);
        Map<String, String> map = c1909230zfq.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
        C1015280cPz.LIZJ("life_mall_channel_tab_change", map);
    }

    public final void LJJJJJ(View view, float f, View view2, float f2, View view3, float f3) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotation", view.getRotation(), f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "rotation", view2.getRotation(), f2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view3, "rotation", view3.getRotation(), f3);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(200L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.start();
    }
}
