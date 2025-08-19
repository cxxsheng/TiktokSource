package com.ss.android.ugc.aweme.lvideo.theater.newui.presenter;

import X.C09HI;
import X.C09HY;
import X.C1220130hkO;
import X.C955803hh;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS40S0100000_2;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.exp.LVTheaterLargeFontAdaptationExp;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.theater.TheaterPageConfig;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TheaterTitlePresenter extends QFragmentPresenter {
    public final HashMap<Integer, Integer> a;
    public View b;
    public DuxTextView c;
    public View d;
    public View e;
    public ConstraintLayout f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;

    public final C09HI LLJJL() {
        return (C09HI) this.h.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheaterTitlePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = new HashMap<>();
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 563));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 565));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 564));
    }

    public final void LLJL(int i) {
        int iIntValue;
        Drawable background;
        Drawable background2;
        Drawable background3;
        Integer num = this.a.get(Integer.valueOf(i));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 100;
        }
        View view = this.b;
        if (view != null && (background3 = view.getBackground()) != null) {
            background3.setColorFilter(iIntValue, PorterDuff.Mode.SRC_IN);
        }
        View view2 = this.d;
        if (view2 != null && (background2 = view2.getBackground()) != null) {
            background2.setColorFilter(iIntValue, PorterDuff.Mode.SRC_IN);
        }
        View view3 = this.e;
        if (view3 != null && (background = view3.getBackground()) != null) {
            background.setColorFilter(iIntValue, PorterDuff.Mode.SRC_IN);
        }
        DuxTextView duxTextView = this.c;
        if (duxTextView != null) {
            duxTextView.setTextColor(iIntValue);
        }
    }

    /* JADX WARN: Type inference failed for: r0v50, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        View viewViewNullable;
        Serializable serializable;
        boolean showBackBtn;
        boolean inTopTab;
        ConstraintLayout constraintLayout;
        View viewViewNullable2 = getQuery().find(R.id.sy__res_0x7f0a7ceb).viewNullable();
        if (viewViewNullable2 == null || (viewViewNullable = getQuery().find(R.id.syj).viewNullable()) == null) {
            return;
        }
        this.b = viewViewNullable;
        DuxTextView duxTextView = (DuxTextView) getQuery().find(R.id.sza).viewNullable();
        if (duxTextView == null) {
            return;
        }
        this.c = duxTextView;
        View viewViewNullable3 = getQuery().find(R.id.sy3).viewNullable();
        if (viewViewNullable3 == null) {
            return;
        }
        this.d = viewViewNullable3;
        View viewViewNullable4 = getQuery().find(R.id.sy4).viewNullable();
        if (viewViewNullable4 == null) {
            return;
        }
        this.e = viewViewNullable4;
        ConstraintLayout constraintLayout2 = (ConstraintLayout) getQuery().find(R.id.szc).viewNullable();
        if (constraintLayout2 == null) {
            return;
        }
        this.f = constraintLayout2;
        int iLIZIZ = C1220130hkO.LIZIZ(getQContext().context());
        ViewGroup.LayoutParams layoutParams = viewViewNullable2.getLayoutParams();
        layoutParams.height = iLIZIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewViewNullable2, layoutParams);
        if (LVTheaterLargeFontAdaptationExp.LIZ()) {
            View view = this.b;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = DuxUnitExtensionKt.LJ(24);
                    layoutParams2.height = DuxUnitExtensionKt.LJ(24);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            DuxTextView duxTextView2 = this.c;
            if (duxTextView2 != null) {
                duxTextView2.setTextSize(2, 17.0f);
            }
            View view2 = this.d;
            if (view2 != null) {
                ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.width = DuxUnitExtensionKt.LJ(24);
                    layoutParams3.height = DuxUnitExtensionKt.LJ(24);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams3);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            View view3 = this.e;
            if (view3 != null) {
                ViewGroup.LayoutParams layoutParams4 = view3.getLayoutParams();
                if (layoutParams4 != null) {
                    layoutParams4.width = DuxUnitExtensionKt.LJ(24);
                    layoutParams4.height = DuxUnitExtensionKt.LJ(24);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams4);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
        }
        Bundle arguments = getFragment().getArguments();
        TheaterPageConfig theaterPageConfig = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("theater_page_config");
        } else {
            serializable = null;
        }
        if (serializable instanceof TheaterPageConfig) {
            theaterPageConfig = (TheaterPageConfig) serializable;
        }
        boolean showTitle = true;
        if (theaterPageConfig != null) {
            showBackBtn = theaterPageConfig.getShowBackBtn();
            showTitle = theaterPageConfig.getShowTitle();
        } else {
            showBackBtn = true;
        }
        int i = 0;
        if (theaterPageConfig != null) {
            inTopTab = theaterPageConfig.getInTopTab();
        } else {
            inTopTab = false;
        }
        DuxTextView duxTextView3 = this.c;
        if (duxTextView3 != null) {
            if (!showTitle) {
                i = 8;
            }
            duxTextView3.setVisibility(i);
        }
        if (!showBackBtn) {
            View view4 = this.b;
            if (view4 != null) {
                ViewExtensionsKt.makeGone(view4);
            }
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this.f);
            constraintSet.clear(R.id.sy4, 6);
            constraintSet.connect(R.id.sy4, 6, 0, 6, UtilityKotlinExtentionsKt.getDpInt(16));
            constraintSet.clear(R.id.sy3, 7);
            constraintSet.connect(R.id.sy3, 7, 0, 7, 0);
            constraintSet.applyTo(this.f);
        }
        if (inTopTab && (constraintLayout = this.f) != null) {
            UtilityKotlinExtentionsKt.setVisibilityGone(constraintLayout);
        }
        View view5 = getView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS40S0100000_2(view5, 3097));
        View view6 = this.b;
        if (view6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new ACListenerS18S0200000_4(view6, this, 252));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable2, new ACListenerS18S0200000_4(viewViewNullable2, this, 253));
        TrackUtils.LJIIIIZZ(LLJJL().g, LLJJL().h);
        View view7 = this.d;
        if (view7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view7, new ACListenerS18S0200000_4(view7, this, 254));
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            DuxTextView duxTextView4 = this.c;
            if (duxTextView4 != null) {
                duxTextView4.setText("放映厅");
            }
            ((C09HY) this.g.getValue()).h.observe(getQContext().lifecycleOwner(), new C955803hh(new ALambdaS888S0100000_4(this, 559)));
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        View view8 = this.e;
        if (view8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view8, new ACListenerS18S0200000_4(view8, this, 255));
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LLJJL().g);
        eventMapBuilderNewBuilder.appendParam("previous_page", LLJJL().h);
        eventMapBuilderNewBuilder.appendParam("module", "back_search_my");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("screenroom_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterTitlePresenter", "com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterTitlePresenter", "onBind", "(Lcom/ss/android/ugc/aweme/kiwi/model/QModel;)V", "0");
        ((C09HY) this.g.getValue()).h.observe(getQContext().lifecycleOwner(), new C955803hh(new ALambdaS888S0100000_4(this, 560)));
    }
}
