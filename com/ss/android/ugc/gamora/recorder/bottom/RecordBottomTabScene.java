package com.ss.android.ugc.gamora.recorder.bottom;

import X.AbstractC687270Qqo;
import X.C0QLV;
import X.C687160Qqd;
import X.C687690QrU;
import X.C689040Qtf;
import X.C694510R5y;
import X.C701330RWe;
import Y.AObjectS14S2000000_16;
import Y.AObjectS24S1000000_16;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.ToolsPreloadConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.lifeservice.PoiTabMobHelper;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordPageEnableAndInflater;
import com.ss.android.ugc.aweme.shortvideo.widget.TabHost;
import com.ss.android.ugc.tools.view.widget.StyleEdgeTransparentView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordBottomTabScene extends AbstractC687270Qqo {
    public final ShortVideoContext a;
    public final BottomTabManager b;
    public final C689040Qtf<Pair<Boolean, Boolean>> c;
    public final C694510R5y<Triple<String, Boolean, View>> d;
    public final C694510R5y<Triple<Boolean, String, String>> e;
    public final Lazy f;
    public TabHost g;
    public final Lazy h;
    public final Lazy i;

    public final LinearLayout LLJJL() {
        return (LinearLayout) this.f.getValue();
    }

    public final StyleEdgeTransparentView LLJLIL() {
        return (StyleEdgeTransparentView) this.h.getValue();
    }

    public final Object LLJJJIL() {
        TabHost tabHost = this.g;
        TabHost tabHost2 = null;
        if (tabHost == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost = null;
        }
        TabHost tabHost3 = this.g;
        if (tabHost3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
        } else {
            tabHost2 = tabHost3;
        }
        return tabHost.LIZ(tabHost2.getCurrentIndex());
    }

    public final void LLJLLL() {
        ViewGroup.LayoutParams layoutParams = LLJLIL().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        float fDip2Px = UIUtils.dip2Px(requireActivity(), 16.0f);
        int i = marginLayoutParams.leftMargin;
        if (i > 0) {
            if (marginLayoutParams.rightMargin > 0) {
                StyleEdgeTransparentView styleEdgeTransparentViewLLJLIL = LLJLIL();
                styleEdgeTransparentViewLLJLIL.b = styleEdgeTransparentViewLLJLIL.g | styleEdgeTransparentViewLLJLIL.f;
                styleEdgeTransparentViewLLJLIL.invalidate();
                LLJLIL().setDrawSize(fDip2Px);
                return;
            }
        } else if (i == 0) {
            StyleEdgeTransparentView styleEdgeTransparentViewLLJLIL2 = LLJLIL();
            styleEdgeTransparentViewLLJLIL2.b = styleEdgeTransparentViewLLJLIL2.f;
            styleEdgeTransparentViewLLJLIL2.invalidate();
            LLJLIL().setDrawSize(fDip2Px);
            return;
        }
        if (marginLayoutParams.rightMargin == 0) {
            StyleEdgeTransparentView styleEdgeTransparentViewLLJLIL3 = LLJLIL();
            styleEdgeTransparentViewLLJLIL3.b = styleEdgeTransparentViewLLJLIL3.g;
            styleEdgeTransparentViewLLJLIL3.invalidate();
            LLJLIL().setDrawSize(fDip2Px);
            return;
        }
        LLJLIL().setDrawSize(0.0f);
    }

    public final void LLLFF(Animation animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        TabHost tabHost = this.g;
        TabHost tabHost2 = null;
        if (tabHost == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost = null;
        }
        tabHost.clearAnimation();
        TabHost tabHost3 = this.g;
        if (tabHost3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
        } else {
            tabHost2 = tabHost3;
        }
        tabHost2.startAnimation(animation);
    }

    @Override // X.AbstractC687270Qqo
    public final int LLJJIJIIJIL(Object tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        TabHost tabHost = this.g;
        if (tabHost == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost = null;
        }
        int tabCount = tabHost.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabHost tabHost2 = this.g;
            if (tabHost2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabHost");
                tabHost2 = null;
            }
            if (Intrinsics.areEqual(tag, tabHost2.LIZ(i))) {
                return i;
            }
        }
        return -1;
    }

    public final void LLJZIJLIL(Integer num) {
        int iIntValue;
        ViewGroup.LayoutParams layoutParams = LLJLIL().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        marginLayoutParams.rightMargin = iIntValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LLJLIL(), marginLayoutParams);
        LLJLLL();
    }

    public final void LLL(Integer num) {
        int iIntValue;
        ViewGroup.LayoutParams layoutParams = LLJLIL().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int iIntValue2 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        marginLayoutParams.leftMargin = iIntValue;
        TabHost tabHost = this.g;
        if (tabHost == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost = null;
        }
        if (num != null) {
            iIntValue2 = num.intValue();
        }
        tabHost.setStartMargin(iIntValue2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LLJLIL(), marginLayoutParams);
        LLJLLL();
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.b_f_res_0x7f0a12fe);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        TabHost tabHost = (TabHost) viewRequireViewById;
        this.g = tabHost;
        TabHost tabHost2 = null;
        if (tabHost == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost = null;
        }
        tabHost.setAccessibilityTraversalAfter(R.id.vqr);
        TabHost tabHost3 = this.g;
        if (tabHost3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost3 = null;
        }
        boolean z = true;
        tabHost3.setScrollFlyingOptimize(true);
        BottomTabManager bottomTabManager = this.b;
        ShortVideoContext shortVideoContext = this.a;
        TabHost tabHost4 = this.g;
        if (tabHost4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
        } else {
            tabHost2 = tabHost4;
        }
        bottomTabManager.LJI(shortVideoContext, tabHost2);
        if (!RecordComponentsPerfExperiment.LIZ() || C701330RWe.LJJJJI(this.a)) {
            PoiTabMobHelper.LIZ(this.a);
        }
        C689040Qtf<Pair<Boolean, Boolean>> c689040Qtf = this.c;
        if (c689040Qtf != null) {
            c689040Qtf.observe(this, new AObjectS286S0100000_16(this, 627));
        }
        this.d.observe(this, new AObjectS286S0100000_16(this, 628));
        this.e.observe(this, new AObjectS286S0100000_16(this, 629));
        AICreationModel aICreationModelLJI = C701330RWe.LJI(this.a);
        if (aICreationModelLJI == null || !aICreationModelLJI.isAICreationProp()) {
            z = false;
        }
        if (z && C701330RWe.LJJJLL(this.a)) {
            LLJJL().setVisibility(8);
        }
        ((ImageView) this.i.getValue()).setVisibility(8);
    }

    @Override // X.AbstractC687270Qqo
    public final void LLJJIJIL(int i, boolean z) {
        TabHost tabHost = this.g;
        if (tabHost == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost = null;
        }
        tabHost.LJFF(i, 0, z, false);
    }

    public final void LLJJJ(String str, Function1<? super C687160Qqd, Unit> function1) {
        if (LLJJL().getChildCount() <= 0) {
            return;
        }
        int childCount = LLJJL().getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(LLJJL(), i);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C687160Qqd) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && Intrinsics.areEqual(str, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag())) {
                function1.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                return;
            }
        }
    }

    public final void LLJLLIL(String str, boolean z) {
        boolean z2;
        if (TextUtils.isEmpty(str) || LLJJL().getChildCount() <= 0) {
            return;
        }
        int childCount = LLJJL().getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(LLJJL(), i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C687160Qqd)) {
                C687160Qqd c687160Qqd = (C687160Qqd) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                if (Intrinsics.areEqual(str, c687160Qqd.getTag())) {
                    if (z) {
                        if (c687160Qqd.b.getVisibility() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            CreativeMonitorExperiment.LJII("shoot_live_tab_alert_click", new AObjectS14S2000000_16("prop", this.a.getEditReportModel().getShootWay(), 0));
                        } else {
                            CreativeMonitorExperiment.LJII("shoot_live_tab_alert_click", new AObjectS14S2000000_16("normal_type", this.a.getEditReportModel().getShootWay(), 0));
                        }
                    }
                    c687160Qqd.D1();
                }
            } else {
                return;
            }
        }
    }

    public final void XX0(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || LLJJL().getChildCount() <= 0) {
            return;
        }
        int childCount = LLJJL().getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(LLJJL(), i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C687160Qqd)) {
                C687160Qqd c687160Qqd = (C687160Qqd) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                if (Intrinsics.areEqual(str, c687160Qqd.getTag())) {
                    c687160Qqd.L1(str2);
                    if (z) {
                        CreativeMonitorExperiment.LJII("shoot_live_tab_alert_show", new AObjectS24S1000000_16(this.a.getEditReportModel().getShootWay(), 0));
                    }
                }
            } else {
                return;
            }
        }
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (ToolsPreloadConfig.LIZIZ(false, false) && C687690QrU.LIZJ()) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            return C687690QrU.LIZIZ(R.layout.__res_0x7f0d443b, activityRequireActivity);
        }
        if ((requireActivity() instanceof C0QLV) && (RecordPageEnableAndInflater.LIZIZ() || RecordPageEnableAndInflater.LIZ())) {
            ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
            Intrinsics.checkNotNull(componentCallbacks2RequireActivity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ainflate.AsyncInflaterOwner");
            return ((C0QLV) componentCallbacks2RequireActivity).getInflater().LIZ(R.layout.__res_0x7f0d443b);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d443b, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public RecordBottomTabScene(ShortVideoContext shortVideoContext, BottomTabManager bottomTabManager, C689040Qtf<Pair<Boolean, Boolean>> c689040Qtf, C694510R5y<Triple<String, Boolean, View>> showOrHideTabTopLeftViewEvent, C694510R5y<Triple<Boolean, String, String>> showOrHideTabTagEvent) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(bottomTabManager, "bottomTabManager");
        Intrinsics.checkNotNullParameter(showOrHideTabTopLeftViewEvent, "showOrHideTabTopLeftViewEvent");
        Intrinsics.checkNotNullParameter(showOrHideTabTagEvent, "showOrHideTabTagEvent");
        this.a = shortVideoContext;
        this.b = bottomTabManager;
        this.c = c689040Qtf;
        this.d = showOrHideTabTopLeftViewEvent;
        this.e = showOrHideTabTagEvent;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1186));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1187));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1185));
    }
}
