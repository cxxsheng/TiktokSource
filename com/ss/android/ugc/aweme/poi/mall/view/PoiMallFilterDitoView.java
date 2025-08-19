package com.ss.android.ugc.aweme.poi.mall.view;

import X.AnonymousClass0979;
import X.C041T;
import X.C0XNL;
import X.C1002310c54;
import X.C1111104Gc;
import X.C1111404Gf;
import X.C1489590ol0;
import X.C167H;
import X.C1911490zjU;
import X.C1913900znN;
import X.C1918340zuX;
import X.C20794516Iq;
import X.C20794816It;
import X.C977090bQO;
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
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.baseview.DitoStickLayout;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.mall.filter.PoiMallFilterPanelView;
import com.ss.android.ugc.aweme.poi.mall.model.MallFilterModel;
import com.ss.android.ugc.aweme.poi.mall.model.MallFilterStruct;
import com.ss.android.ugc.aweme.poi.mall.model.SelectorLevel;
import com.ss.android.ugc.aweme.poi.mall.model.SelectorType;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiMallFilterDitoView extends BaseDitoView<C977090bQO> implements View.OnClickListener {
    public final int A;
    public int B;
    public int C;
    public int D;
    public SelectorType E;
    public final int F;
    public final int G;
    public C20794516Iq H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public View f11698J;
    public boolean K;
    public PoiBundle L;
    public final AObjectS144S0100000_4 M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final AObjectS179S0100000_42 f11699O;
    public final AObjectS179S0100000_42 P;
    public final Lazy Q;
    public final Lazy R;
    public Map<Integer, View> v;
    public int w;
    public boolean x;
    public boolean y;
    public boolean z;

    private final PoiMallFilterPanelView getFilter() {
        return (PoiMallFilterPanelView) this.N.getValue();
    }

    private final ValueAnimator getHideAnimation() {
        Object value = this.R.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ValueAnimator) value;
    }

    public final ValueAnimator getShowAnimation() {
        Object value = this.Q.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ValueAnimator) value;
    }

    public final void LJJLIIIJJIZ() {
        if (this.y) {
            getShowAnimation().cancel();
        }
        if (this.x && !this.z) {
            getHideAnimation().start();
        }
    }

    public final void LJJLIIIJLJLI() {
        if (this.z) {
            getHideAnimation().cancel();
        }
        if (!this.x && !this.y) {
            getShowAnimation().start();
        }
    }

    public final C1913900znN getPageParams() {
        Object obj;
        DitoViewModel ditoViewModel;
        ConcurrentHashMap<String, Object> concurrentHashMap;
        C977090bQO model = getModel();
        if (model != null && (ditoViewModel = model.LIZ) != null && (concurrentHashMap = ditoViewModel.z) != null) {
            obj = concurrentHashMap.get("PoiDetailNewPageParams");
        } else {
            obj = null;
        }
        if (!(obj instanceof C1913900znN)) {
            return null;
        }
        return (C1913900znN) obj;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() throws Throwable {
        super.onCreate();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2981, this, false);
        this.f11698J = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public final String LJJJLIIL() {
        StringBuilder sb = StringBuilderCache.get();
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "";
        }
        sb.append(strTryGetDeviceId);
        sb.append(System.currentTimeMillis());
        String strHexDigest = Md5Utils.hexDigest(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(strHexDigest, "hexDigest(...)");
        return strHexDigest;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        C1913900znN pageParams = getPageParams();
        if (pageParams == null || !pageParams.LIZ()) {
            getDataCenter().LJJJIL().removeObserver(this.f11699O);
            getDataCenter().LJJJJ().removeObserver(this.P);
        }
        getDataCenter().LJZ().removeObserver(this.M);
        super.onDestroy();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (getFilter().isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(getFilter());
        }
        if (this.y) {
            getShowAnimation().cancel();
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = this.A;
            }
            this.x = true;
        }
        if (this.z) {
            getHideAnimation().cancel();
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = 0;
            }
            LJJJJZI(R.id.t6i).setVisibility(8);
            this.x = false;
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onResume() {
        super.onResume();
        if (!this.K) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJJJZI(R.id.t6i), new View.OnClickListener() { // from class: X.04ha
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1209904ha.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1209904ha viewOnClickListenerC1209904ha, View view) {
                    String simpleName;
                    viewOnClickListenerC1209904ha.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1209904ha.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ma.v.PoiMallFilterDitoView$initObserver$1", "com_ss_android_ugc_aweme_poi_mall_view_PoiMallFilterDitoView$initObserver$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJJJZI(R.id.qf__res_0x7f0a6d55), this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJJJZI(R.id.qf_), this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJJJZI(R.id.qf__res_0x7f0a6d56), this);
            getDataCenter().LJZ().observe(this, this.M);
            C1913900znN pageParams = getPageParams();
            if (pageParams == null || !pageParams.LIZ()) {
                getDataCenter().LJJJIL().observe(this, this.f11699O);
                getDataCenter().LJJJJ().observe(this, this.P);
            }
            this.K = true;
        }
    }

    public final void LJJLIIIJLLLLLLLZ() {
        String str;
        String first;
        String first2;
        String first3;
        C20794516Iq c20794516Iq;
        Pair<String, String> pair;
        String first4;
        C20794516Iq c20794516Iq2;
        Pair<String, String> pair2;
        Pair<String, String> pair3;
        Pair<String, String> pair4;
        Pair<String, String> pair5;
        PoiBundle poiBundle = this.L;
        if (poiBundle != null) {
            HashMap map = new HashMap();
            C20794516Iq c20794516Iq3 = this.H;
            String str2 = "";
            if (c20794516Iq3 == null || (str = c20794516Iq3.LJ) == null) {
                str = "";
            }
            map.put("life_mall_filter_session_id", str);
            C20794516Iq c20794516Iq4 = this.H;
            if (c20794516Iq4 == null || (pair5 = c20794516Iq4.LIZ) == null || (first = pair5.getFirst()) == null) {
                first = "";
            }
            map.put("region_type", first);
            C20794516Iq c20794516Iq5 = this.H;
            if (c20794516Iq5 == null || (pair4 = c20794516Iq5.LIZLLL) == null || (first2 = pair4.getFirst()) == null) {
                first2 = "";
            }
            map.put("rank_type", first2);
            C20794516Iq c20794516Iq6 = this.H;
            if (c20794516Iq6 != null && (pair3 = c20794516Iq6.LIZJ) != null) {
                first3 = pair3.getFirst();
            } else {
                first3 = null;
            }
            if (!C041T.LIZ(first3) ? !((c20794516Iq = this.H) == null || (pair = c20794516Iq.LIZIZ) == null || (first4 = pair.getFirst()) == null) : !((c20794516Iq2 = this.H) == null || (pair2 = c20794516Iq2.LIZJ) == null || (first4 = pair2.getFirst()) == null)) {
                str2 = first4;
            }
            map.put("hot_type", str2);
            String sessionId = poiBundle.sessionId;
            Intrinsics.checkNotNullExpressionValue(sessionId, "sessionId");
            C167H.LJII(sessionId, map);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        int iLIZ;
        PoiBundle poiBundle;
        boolean z;
        Integer value;
        MallFilterModel mallFilterModelLIZJ;
        List<MallFilterStruct> optionList;
        boolean z2;
        boolean z3;
        boolean z4;
        String optionText;
        String str;
        MallFilterStruct mallFilterStruct;
        MallFilterStruct mallFilterStruct2;
        MallFilterStruct mallFilterStruct3;
        MallFilterStruct mallFilterStruct4;
        MallFilterStruct mallFilterStruct5;
        super.LJJJJI();
        Integer value2 = getDataCenter().LJJJI().getValue();
        if (value2 != null) {
            iLIZ = value2.intValue();
        } else {
            iLIZ = C1918340zuX.LIZ();
        }
        this.B = iLIZ;
        if (this.I) {
            Object obj = getDitoViewModel().z.get("poi_bundle");
            String optionValue = null;
            if (obj instanceof PoiBundle) {
                poiBundle = (PoiBundle) obj;
            } else {
                poiBundle = null;
            }
            this.L = poiBundle;
            C977090bQO model = getModel();
            if (model != null && (mallFilterModelLIZJ = model.LIZJ()) != null && (optionList = mallFilterModelLIZJ.getOptionList()) != null) {
                if (optionList.size() < 3) {
                    StringBuilder sb = new StringBuilder();
                    for (MallFilterStruct mallFilterStruct6 : optionList) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(mallFilterStruct6.getOptionText());
                        sb2.append(',');
                        sb.append(StringBuilderCache.release(sb2));
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    PoiBundle poiBundle2 = this.L;
                    if (poiBundle2 != null) {
                        optionValue = poiBundle2.poiId;
                    }
                    eventMapBuilderNewBuilder.appendParam("poi_id", optionValue);
                    eventMapBuilderNewBuilder.appendParam("list_size", optionList.size());
                    eventMapBuilderNewBuilder.appendParam("list_data", sb.toString());
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    C1002310c54.LIZJ("poi_mall_filter_data_error", mapBuilder);
                } else {
                    String optionText2 = optionList.get(0).getOptionText();
                    if (optionText2 != null && C041T.LIZ(optionText2)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        ((TextView) LJJJJZI(R.id._2yt_res_0x7f0abbf2)).setText(optionList.get(0).getOptionText());
                        LJJJJZI(R.id.qf__res_0x7f0a6d55).setVisibility(0);
                    } else {
                        LJJJJZI(R.id.qf__res_0x7f0a6d55).setVisibility(8);
                    }
                    String optionText3 = optionList.get(1).getOptionText();
                    if (optionText3 != null && C041T.LIZ(optionText3)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        ((TextView) LJJJJZI(R.id._2ys_res_0x7f0abbf1)).setText(optionList.get(1).getOptionText());
                        LJJJJZI(R.id.qf_).setVisibility(0);
                    } else {
                        LJJJJZI(R.id.qf_).setVisibility(8);
                    }
                    String optionText4 = optionList.get(2).getOptionText();
                    if (optionText4 != null && C041T.LIZ(optionText4)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        ((TextView) LJJJJZI(R.id._2yu_res_0x7f0abbf3)).setText(optionList.get(2).getOptionText());
                        LJJJJZI(R.id.qf__res_0x7f0a6d56).setVisibility(0);
                    } else {
                        LJJJJZI(R.id.qf__res_0x7f0a6d56).setVisibility(8);
                    }
                    Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082f68);
                    if (drawable != null) {
                        DrawableCompat.wrap(drawable);
                        Drawable drawableMutate = drawable.mutate();
                        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                        DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
                        ((AppCompatImageView) LJJJJZI(R.id.nc0)).setImageDrawable(drawableMutate);
                        ((AppCompatImageView) LJJJJZI(R.id.ncz)).setImageDrawable(drawableMutate);
                        ((AppCompatImageView) LJJJJZI(R.id.nc1)).setImageDrawable(drawableMutate);
                    }
                    if (AnonymousClass0979.LIZ()) {
                        C1111104Gc.LIZ(12, 12, LJJJJZI(R.id.nc1));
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
                    }
                    Pair pair3 = new Pair(optionText, optionValue);
                    Pair pair4 = new Pair(optionList.get(2).getOptionText(), optionList.get(2).getOptionValue());
                    String strLJJJLIIL = LJJJLIIL();
                    PoiBundle poiBundle3 = this.L;
                    if (poiBundle3 == null || (str = poiBundle3.enterId) == null) {
                        str = "";
                    }
                    this.H = new C20794516Iq(pair, pair2, pair3, pair4, strLJJJLIIL, str);
                    LJJLIIIJLLLLLLLZ();
                }
            }
            C1913900znN pageParams = getPageParams();
            if (pageParams != null && pageParams.LIZ()) {
                z = true;
            } else {
                z = false;
            }
            if (!z && !this.x) {
                Integer value3 = getDataCenter().LJJJJ().getValue();
                if ((value3 != null && value3.intValue() == 6) || ((value = getDataCenter().LJJJJ().getValue()) != null && value.intValue() == 7)) {
                    LJJJJZI(R.id.t6i).setVisibility(0);
                    this.x = true;
                } else {
                    LJJJJZI(R.id.t6i).setVisibility(8);
                }
            } else {
                LJJJJZI(R.id.t6i).setVisibility(0);
                this.x = true;
            }
        }
        C1111404Gf.LIZ((TextView) LJJJJZI(R.id._2yt_res_0x7f0abbf2), 13.0f);
        C1111404Gf.LIZ((TextView) LJJJJZI(R.id._2ys_res_0x7f0abbf1), 13.0f);
        C1111404Gf.LIZ((TextView) LJJJJZI(R.id._2yu_res_0x7f0abbf3), 13.0f);
    }

    public final void LJJLIIIIJ(boolean z) {
        LJJJJZI(R.id.qf__res_0x7f0a6d55).setEnabled(z);
        LJJJJZI(R.id.qf_).setEnabled(z);
        LJJJJZI(R.id.qf__res_0x7f0a6d56).setEnabled(z);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJLI(this, view);
        } else {
            OperateMonitor.onClick(view, PoiMallFilterDitoView.class.getName());
            LJJLI(this, view);
        }
    }

    public final View LJJJJZI(int i) {
        if (this.v == null) {
            this.v = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.v.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.v.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ma.v.PoiMallFilterDitoView", "com_ss_android_ugc_aweme_poi_mall_view_PoiMallFilterDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJJZ(SelectorType selectorType) {
        View view;
        MallFilterModel mallFilterModelLIZJ;
        List<MallFilterStruct> optionList;
        if (this.E == selectorType) {
            return;
        }
        int[] iArr = C20794816It.LIZ;
        if (iArr[selectorType.ordinal()] == 1) {
            int i = iArr[this.E.ordinal()];
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        LJJJLZIJ(this, LJJJJZI(R.id.nc1));
                    }
                } else {
                    LJJJLZIJ(this, LJJJJZI(R.id.ncz));
                }
            } else {
                LJJJLZIJ(this, LJJJJZI(R.id.nc0));
            }
            SelectorType selectorType2 = SelectorType.NONE;
            this.E = selectorType2;
            LJJL(selectorType2);
            if (getFilter().isShowing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(getFilter());
                return;
            }
            return;
        }
        C977090bQO model = getModel();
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
        this.E = selectorType;
        LJJL(selectorType);
        if (getFilter().isShowing() || (view = this.f11698J) == null) {
            return;
        }
        PoiMallFilterPanelView filter = getFilter();
        filter.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(filter, view);
        filter.LIZIZ(true);
    }

    public final void LJJL(SelectorType selectorType) {
        int i = C20794816It.LIZ[selectorType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        LJJJLL(LJJJJZI(R.id.nc0), 0.0f, LJJJJZI(R.id.ncz), 0.0f, LJJJJZI(R.id.nc1), 180.0f);
                        ((TextView) LJJJJZI(R.id._2yu_res_0x7f0abbf3)).setTextColor(this.G);
                        LJJLIIIJJI((DmtTextView) LJJJJZI(R.id._2yt_res_0x7f0abbf2), SelectorType.FLOOR);
                        LJJLIIIJJI((DmtTextView) LJJJJZI(R.id._2ys_res_0x7f0abbf1), SelectorType.CATEGORY);
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                LJJJLL(LJJJJZI(R.id.nc0), 0.0f, LJJJJZI(R.id.ncz), 180.0f, LJJJJZI(R.id.nc1), 0.0f);
                ((TextView) LJJJJZI(R.id._2ys_res_0x7f0abbf1)).setTextColor(this.G);
                LJJLIIIJJI((DmtTextView) LJJJJZI(R.id._2yt_res_0x7f0abbf2), SelectorType.FLOOR);
                LJJLIIIJJI((DmtTextView) LJJJJZI(R.id._2yu_res_0x7f0abbf3), SelectorType.SORT);
                return;
            }
            LJJJLL(LJJJJZI(R.id.nc0), 180.0f, LJJJJZI(R.id.ncz), 0.0f, LJJJJZI(R.id.nc1), 0.0f);
            ((TextView) LJJJJZI(R.id._2yt_res_0x7f0abbf2)).setTextColor(this.G);
            LJJLIIIJJI((DmtTextView) LJJJJZI(R.id._2ys_res_0x7f0abbf1), SelectorType.CATEGORY);
            LJJLIIIJJI((DmtTextView) LJJJJZI(R.id._2yu_res_0x7f0abbf3), SelectorType.SORT);
            return;
        }
        LJJJLL(LJJJJZI(R.id.nc0), 0.0f, LJJJJZI(R.id.ncz), 0.0f, LJJJJZI(R.id.nc1), 0.0f);
        LJJLIIIJJI((DmtTextView) LJJJJZI(R.id._2yt_res_0x7f0abbf2), SelectorType.FLOOR);
        LJJLIIIJJI((DmtTextView) LJJJJZI(R.id._2ys_res_0x7f0abbf1), SelectorType.CATEGORY);
        LJJLIIIJJI((DmtTextView) LJJJJZI(R.id._2yu_res_0x7f0abbf3), SelectorType.SORT);
    }

    public static void LJJJLZIJ(PoiMallFilterDitoView poiMallFilterDitoView, View view) {
        poiMallFilterDitoView.getClass();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotation", view.getRotation(), 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.start();
    }

    public final void LJJLIIIJJI(DmtTextView view, SelectorType type) {
        MallFilterModel mallFilterModelLIZJ;
        List<MallFilterStruct> optionList;
        int value;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(type, "type");
        C977090bQO model = getModel();
        if (model == null || (mallFilterModelLIZJ = model.LIZJ()) == null || (optionList = mallFilterModelLIZJ.getOptionList()) == null || (value = type.getValue()) >= optionList.size()) {
            return;
        }
        if (Intrinsics.areEqual(view.getText(), optionList.get(value).getOptionText())) {
            view.setTextColor(this.F);
        } else {
            view.setTextColor(this.G);
        }
    }

    public static void LJJLI(PoiMallFilterDitoView poiMallFilterDitoView, View view) {
        String str;
        DitoStickLayout ditoStickLayoutAW;
        String simpleName = null;
        if (view == null) {
            poiMallFilterDitoView.getClass();
        } else {
            C977090bQO model = poiMallFilterDitoView.getModel();
            if (model != null && (str = model.LIZIZ.LIZIZ) != null && ((ditoStickLayoutAW = poiMallFilterDitoView.getDitoViewModel().a.aW()) == null || !ditoStickLayoutAW.a.containsKey(str))) {
                AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW = poiMallFilterDitoView.getDitoViewModel().a.dW();
                if (abstractInteractBehaviorDW != null) {
                    abstractInteractBehaviorDW.LJIIIZ();
                }
                poiMallFilterDitoView.getDataCenter().LJLIIL().setValue(new C1911490zjU(poiMallFilterDitoView.getModel(), 0, true, 0.0f, 0, false, false, false, null, 506));
            }
            int id = view.getId();
            if (id == R.id.qf__res_0x7f0a6d55) {
                String string = ((DmtTextView) poiMallFilterDitoView.LJJJJZI(R.id._2yt_res_0x7f0abbf2)).getText().toString();
                SelectorType selectorType = SelectorType.FLOOR;
                poiMallFilterDitoView.LJJLIIIJILLIZJL(string, selectorType, SelectorLevel.HEAD_TYPE);
                if (selectorType == poiMallFilterDitoView.E) {
                    poiMallFilterDitoView.LJJJZ(SelectorType.NONE);
                } else {
                    poiMallFilterDitoView.LJJJZ(selectorType);
                }
            } else if (id == R.id.qf_) {
                String string2 = ((DmtTextView) poiMallFilterDitoView.LJJJJZI(R.id._2ys_res_0x7f0abbf1)).getText().toString();
                SelectorType selectorType2 = SelectorType.CATEGORY;
                poiMallFilterDitoView.LJJLIIIJILLIZJL(string2, selectorType2, SelectorLevel.HEAD_TYPE);
                if (selectorType2 == poiMallFilterDitoView.E) {
                    poiMallFilterDitoView.LJJJZ(SelectorType.NONE);
                } else {
                    poiMallFilterDitoView.LJJJZ(selectorType2);
                }
            } else if (id == R.id.qf__res_0x7f0a6d56) {
                poiMallFilterDitoView.LJJLIIIJILLIZJL(((DmtTextView) poiMallFilterDitoView.LJJJJZI(R.id._2yu_res_0x7f0abbf3)).getText().toString(), SelectorType.FLOOR, SelectorLevel.HEAD_TYPE);
                SelectorType selectorType3 = SelectorType.SORT;
                if (selectorType3 == poiMallFilterDitoView.E) {
                    poiMallFilterDitoView.LJJJZ(SelectorType.NONE);
                } else {
                    poiMallFilterDitoView.LJJJZ(selectorType3);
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ma.v.PoiMallFilterDitoView", "com_ss_android_ugc_aweme_poi_mall_view_PoiMallFilterDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiMallFilterDitoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = new LinkedHashMap();
        this.w = 3000;
        this.A = (int) UIUtils.dip2Px(40.0f);
        this.B = C1918340zuX.LIZ();
        this.C = 5;
        this.D = 5;
        this.E = SelectorType.NONE;
        this.F = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060245);
        this.G = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060242);
        this.I = true;
        this.M = new AObjectS144S0100000_4(this, 256);
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS567S0200000_42(context, this, 41));
        this.f11699O = new AObjectS179S0100000_42(this, 132);
        this.P = new AObjectS179S0100000_42(this, 133);
        this.Q = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 628));
        this.R = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 627));
    }

    public final void LJJLIIIJILLIZJL(String str, SelectorType tabType, SelectorLevel filterLevel) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        PoiBundle poiBundle = this.L;
        C20794516Iq c20794516Iq = this.H;
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(filterLevel, "filterLevel");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "life_mall_channel");
        String str9 = null;
        if (poiBundle != null) {
            str2 = poiBundle.cityCode;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("channel_city", str2);
        if (c20794516Iq != null) {
            str3 = c20794516Iq.LJFF;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("life_mall_session_id", str3);
        if (c20794516Iq != null) {
            str4 = c20794516Iq.LJ;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("life_mall_filter_session_id", str4);
        eventMapBuilderNewBuilder.appendParam("tab_type", tabType.getValue() + 1);
        eventMapBuilderNewBuilder.appendParam("filter_type", filterLevel.getLevel());
        eventMapBuilderNewBuilder.appendParam("filter_text", str);
        eventMapBuilderNewBuilder.appendParam("previous_enter_from", "shangchang_poi_page");
        eventMapBuilderNewBuilder.appendParam("previous_enter_method", "bottom_list");
        eventMapBuilderNewBuilder.appendParam("frontend_typecode_l1", "000000");
        eventMapBuilderNewBuilder.appendParam("to_filter_text", "全部");
        if (poiBundle != null) {
            str5 = poiBundle.enterId;
        } else {
            str5 = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_page_poi_enter_id", str5);
        if (poiBundle != null) {
            str6 = poiBundle.poiId;
        } else {
            str6 = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_page_poi_id", str6);
        if (poiBundle != null) {
            str7 = poiBundle.backendType;
        } else {
            str7 = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_page_poi_backend_type", str7);
        eventMapBuilderNewBuilder.appendParam("previous_page_poi_device_samecity", C1489590ol0.LIZ(poiBundle));
        if (poiBundle != null) {
            str8 = poiBundle.awemeid;
        } else {
            str8 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str8);
        if (poiBundle != null) {
            str9 = poiBundle.authorId;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str9);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("life_mall_channel_tab_click", mapBuilder);
    }

    public final void LJJLIIIJ(PoiBundle poiBundle, C20794516Iq c20794516Iq, String str, String str2) {
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        if (c20794516Iq != null) {
            String strLJJJLIIL = LJJJLIIL();
            Intrinsics.checkNotNullParameter(strLJJJLIIL, "<set-?>");
            c20794516Iq.LJ = strLJJJLIIL;
        }
        LJJLIIIJLLLLLLLZ();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "life_mall_channel");
        String str10 = null;
        if (poiBundle != null) {
            str3 = poiBundle.cityCode;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("channel_city", str3);
        if (c20794516Iq != null) {
            str4 = c20794516Iq.LJFF;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("life_mall_session_id", str4);
        if (c20794516Iq != null) {
            str5 = c20794516Iq.LJ;
        } else {
            str5 = null;
        }
        eventMapBuilderNewBuilder.appendParam("life_mall_filter_session_id", str5);
        eventMapBuilderNewBuilder.appendParam("previous_enter_from", "shangchang_poi_page");
        eventMapBuilderNewBuilder.appendParam("previous_enter_method", "bottom_list");
        eventMapBuilderNewBuilder.appendParam("frontend_typecode_l1", "000000");
        eventMapBuilderNewBuilder.appendParam("to_filter_text", "全部");
        eventMapBuilderNewBuilder.appendParam("change_from_filter_text", str);
        eventMapBuilderNewBuilder.appendParam("change_to_filter_text", str2);
        if (poiBundle != null) {
            str6 = poiBundle.enterId;
        } else {
            str6 = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_page_poi_enter_id", str6);
        if (poiBundle != null) {
            str7 = poiBundle.poiId;
        } else {
            str7 = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_page_poi_id", str7);
        if (poiBundle != null) {
            str8 = poiBundle.backendType;
        } else {
            str8 = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_page_poi_backend_type", str8);
        eventMapBuilderNewBuilder.appendParam("previous_page_poi_device_samecity", C1489590ol0.LIZ(poiBundle));
        if (poiBundle != null) {
            str9 = poiBundle.awemeid;
        } else {
            str9 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str9);
        if (poiBundle != null) {
            str10 = poiBundle.authorId;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str10);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("life_mall_channel_tab_change", mapBuilder);
    }

    public final void LJJJLL(View view, float f, View view2, float f2, View view3, float f3) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotation", view.getRotation(), f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "rotation", view2.getRotation(), f2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view3, "rotation", view3.getRotation(), f3);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(200L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.start();
    }
}
