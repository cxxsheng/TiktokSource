package com.ss.android.ugc.aweme.tools.infini.cover;

import X.C0U2P;
import X.C1077650e2a;
import X.C1376050lns;
import X.C2233401CMt;
import X.C2233411CMu;
import X.C556170Lkq;
import X.C762020To5;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS31S0200000_18;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.property.CoverDiagnosisFullEnable;
import com.ss.android.ugc.aweme.property.VideoCoverEditUsePixelTemplateAB;
import com.ss.android.ugc.aweme.setting.CoverDiagnoseExperience;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import com.ss.android.ugc.aweme.setting.CoverToolsExperienceOpt;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.views.FeelTouchConstraintLayout;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS431S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes11.dex */
public final class CoverEditOperateScene extends UIScene<C0U2P, C762020To5> {
    public View a;
    public View b;
    public View c;
    public DuxImageView d;
    public DmtTextView e;
    public View f;
    public View g;
    public View h;
    public View i;
    public View j;
    public View k;

    @Override // com.bytedance.als.ui.UIScene, com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        if (CoverDiagnosisFullEnable.LIZ()) {
            DuxImageView duxImageView = null;
            C2233401CMt c2233401CMt = new C2233401CMt(new C2233411CMu(0L, null, 118));
            DuxImageView duxImageView2 = this.d;
            if (duxImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverReDiagnose");
            } else {
                duxImageView = duxImageView2;
            }
            c2233401CMt.LIZ(CollectionsKt__CollectionsJVMKt.listOf(duxImageView), AFLambdaS431S0000000_18.get$arr$(9));
            c2233401CMt.LIZJ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v125, types: [T, java.lang.Integer] */
    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        AppCompatTextView appCompatTextView;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d92, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.u_6_res_0x7f0a8bd1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DmtTextView dmtTextView = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 1134));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.pf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.fb1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        FeelTouchConstraintLayout feelTouchConstraintLayout = (FeelTouchConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (feelTouchConstraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
            feelTouchConstraintLayout = null;
        }
        feelTouchConstraintLayout.setOnScrollListener(new ALambdaS902S0100000_18(this, 488));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.anp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        CoverFusionExperiment coverFusionExperiment = CoverFusionExperiment.INSTANCE;
        if (coverFusionExperiment.coverEditEnable()) {
            View view = this.b;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("back");
                view = null;
            }
            view.setBackgroundResource(R.drawable.__res_0x7f080ad9);
            View view2 = this.b;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("back");
                view2 = null;
            }
            C1376050lns.LIZIZ((int) C556170Lkq.LIZIZ(8), view2);
            View view3 = this.b;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("back");
                view3 = null;
            }
            if ((view3 instanceof DmtTextView) && (appCompatTextView = (AppCompatTextView) view3) != null) {
                appCompatTextView.setText("取消");
                appCompatTextView.setTextSize(1, 13.0f);
            }
            View view4 = this.b;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("back");
                view4 = null;
            }
            view4.setMinimumWidth((int) C556170Lkq.LIZIZ(64));
            View view5 = this.b;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("back");
                view5 = null;
            }
            view5.setMinimumHeight((int) C556170Lkq.LIZIZ(28));
        }
        View view6 = this.b;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("back");
            view6 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new ACListenerS16S0200000_2(view6, this, 1135));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.e_2_res_0x7f0a26b3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, this, 1136));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.e_6_res_0x7f0a26b7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.d = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        if (coverFusionExperiment.coverEditEnable()) {
            DuxImageView duxImageView = this.d;
            if (duxImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverReDiagnose");
                duxImageView = null;
            }
            duxImageView.setImageResource(R.drawable.__res_0x7f0816c2);
        }
        DuxImageView duxImageView2 = this.d;
        if (duxImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverReDiagnose");
            duxImageView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView2, new ACListenerS16S0200000_2(duxImageView2, this, 1137));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ugj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        DmtTextView dmtTextView2 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.e = dmtTextView2;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewRatioView");
            dmtTextView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS31S0200000_18(dmtTextView2, this, 6));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.wtm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, this, 1138));
        if (getUiActions().LJIIIIZZ.invoke().booleanValue()) {
            if (VideoCoverEditUsePixelTemplateAB.LIZ()) {
                View view7 = this.a;
                if (view7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("save");
                    view7 = null;
                }
                view7.setVisibility(8);
                View view8 = this.f;
                if (view8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("saveNew");
                    view8 = null;
                }
                view8.setVisibility(0);
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = 0;
                }
                callScope.getCallResult();
            }
            boolean z = getUiStates().getState().LIZJ;
            if ((CoverDiagnoseExperience.INSTANCE.enable() == 1 && z) || (CoverDiagnosisFullEnable.LIZ() && !z)) {
                View view9 = this.c;
                if (view9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("coverGuide");
                    view9 = null;
                }
                view9.setVisibility(8);
                DuxImageView duxImageView3 = this.d;
                if (duxImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("coverReDiagnose");
                    duxImageView3 = null;
                }
                duxImageView3.setVisibility(0);
                C1077650e2a.LIZ.getClass();
                if (((int) (LargeFontModeService.LIZ().getCurrentFontScale() * 100)) > 100) {
                    DuxImageView duxImageView4 = this.d;
                    if (duxImageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("coverReDiagnose");
                        duxImageView4 = null;
                    }
                    if ((duxImageView4 instanceof ImageView) && duxImageView4 != null) {
                        duxImageView4.setImageResource(R.drawable.__res_0x7f0816c1);
                    }
                }
            } else if (CoverToolsExperienceOpt.INSTANCE.enable()) {
                View view10 = this.c;
                if (view10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("coverGuide");
                    view10 = null;
                }
                view10.setVisibility(0);
                DuxImageView duxImageView5 = this.d;
                if (duxImageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("coverReDiagnose");
                    duxImageView5 = null;
                }
                duxImageView5.setVisibility(8);
            } else {
                View view11 = this.c;
                if (view11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("coverGuide");
                    view11 = null;
                }
                view11.setVisibility(8);
                DuxImageView duxImageView6 = this.d;
                if (duxImageView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("coverReDiagnose");
                    duxImageView6 = null;
                }
                duxImageView6.setVisibility(8);
            }
            if (CoverDiagnosisFullEnable.LIZ()) {
                ThreadExtensionKt.postOnUIThread(0L, new ALambdaS849S0100000_18(this, 472));
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.u8m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, this, 1139));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.dar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, this, 1140));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._3se_res_0x7f0ac145);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, this, 1142));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.vtt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, this, 1133));
        if (getUiStates().getState().LIZ) {
            View view12 = this.h;
            if (view12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("change");
                view12 = null;
            }
            view12.setVisibility(0);
        } else {
            View view13 = this.h;
            if (view13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("change");
                view13 = null;
            }
            view13.setVisibility(8);
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateScene$initView$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0U2P) obj).LIZIZ);
            }
        }, null, new ALambdaS902S0100000_18(this, 484), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateScene$initView$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0U2P) obj).LIZLLL);
            }
        }, null, new ALambdaS902S0100000_18(this, 485), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateScene$initView$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0U2P) obj).LJI);
            }
        }, null, new ALambdaS902S0100000_18(this, 486), 2, null);
        if (getUiStates().getState().LJ) {
            View view14 = this.i;
            if (view14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("undo");
                view14 = null;
            }
            ViewExtensionKt.LJI(view14);
        } else {
            View view15 = this.i;
            if (view15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("undo");
                view15 = null;
            }
            ViewExtensionKt.LJFF(view15);
        }
        if (getUiStates().getState().LJII) {
            View view16 = this.j;
            if (view16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("redo");
                view16 = null;
            }
            ViewExtensionKt.LJI(view16);
            View view17 = this.k;
            if (view17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("redoDivider");
                view17 = null;
            }
            ViewExtensionKt.LJI(view17);
        } else {
            View view18 = this.j;
            if (view18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("redo");
                view18 = null;
            }
            ViewExtensionKt.LJFF(view18);
            View view19 = this.k;
            if (view19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("redoDivider");
                view19 = null;
            }
            ViewExtensionKt.LJFF(view19);
        }
        if (getUiStates().getState().LJIIIIZZ) {
            DmtTextView dmtTextView3 = this.e;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewRatioView");
            } else {
                dmtTextView = dmtTextView3;
            }
            ViewExtensionKt.LJI(dmtTextView);
        } else {
            DmtTextView dmtTextView4 = this.e;
            if (dmtTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewRatioView");
            } else {
                dmtTextView = dmtTextView4;
            }
            ViewExtensionKt.LJFF(dmtTextView);
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateScene$initView$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0U2P) obj).LJIIIZ);
            }
        }, null, new ALambdaS902S0100000_18(this, 487), 2, null);
        return viewGroup;
    }
}
