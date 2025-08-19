package com.ss.android.ugc.aweme.ml.video.panel;

import X.C0XIL;
import X.C0XIM;
import X.C0XIN;
import X.C0XIR;
import X.C0XNK;
import X.C1227850hwq;
import X.C1688940twX;
import X.C1697090u9g;
import X.C1I11;
import X.C788130Up6;
import X.C850490XHw;
import X.InterfaceC1297170jke;
import X.InterfaceC714370RtQ;
import Y.ACListenerS16S0200000_2;
import Y.AObserverS236S0100000_2;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.ml.video.panel.model.EpisodePanelEnterParams;
import com.ss.android.ugc.aweme.ml.video.panel.uimodule.EpisodePanelRootModule;
import com.ss.android.ugc.aweme.ml.video.panel.uimodule.EpisodePanelRootModuleV2;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS243S0300000_20;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes14.dex */
public final class BottomEpisodePanelV2 extends ISwitchEpisodeParentPanel implements InterfaceC714370RtQ {
    public C1688940twX h;
    public ViewPagerBottomSheetBehavior<ConstraintLayout> j;
    public VideoItemParams k;
    public Observer<C1I11> l;
    public final QUIManager g = new QUIManager();

    /* renamed from: m, reason: collision with root package name */
    public final C0XIL f11352m = new InterfaceC1297170jke() { // from class: X.0XIL
        @Override // X.InterfaceC1297170jke
        public final void onChange(C1I11 windowSizeUpdate) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            FragmentManager supportFragmentManager;
            Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
            if (Intrinsics.areEqual((Object) null, windowSizeUpdate)) {
                return;
            }
            if (this.LIZ.isHidden()) {
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
                    C850490XHw.LJIIJJI(supportFragmentManager, this.LIZ);
                    return;
                }
                return;
            }
            int i = (int) (windowSizeUpdate.LIZIZ.LIZLLL * 0.7f);
            ViewPagerBottomSheetBehavior<ConstraintLayout> viewPagerBottomSheetBehavior = this.LIZ.j;
            if (viewPagerBottomSheetBehavior != null) {
                viewPagerBottomSheetBehavior.setPeekHeight(i);
            }
            View view = this.LIZ.getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ehu)) != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = i;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.ml.video.panel.ISwitchEpisodeParentPanel, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<C1I11> observer = this.l;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJJ(observer);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        C0XIN c0xin;
        ValueAnimator valueAnimator;
        this.g.unbind(EpisodePanelRootModule.class);
        C1688940twX c1688940twX = this.h;
        if (c1688940twX != null && (valueAnimator = c1688940twX.g) != null) {
            valueAnimator.cancel();
        }
        super.onDestroyView();
        KeyEventDispatcher.Component activity = getActivity();
        if ((activity instanceof C0XIN) && (c0xin = (C0XIN) activity) != null) {
            c0xin.unRegisterActivityOnKeyDownListener(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.panel.ISwitchEpisodeParentPanel, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        C0XIN c0xin;
        super.onCreate(bundle);
        KeyEventDispatcher.Component activity = getActivity();
        if ((activity instanceof C0XIN) && (c0xin = (C0XIN) activity) != null) {
            c0xin.registerActivityOnKeyDownListener(this);
        }
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            C1227850hwq c1227850hwq = new C1227850hwq(this);
            c1227850hwq.LIZIZ = 2;
            C0XIL c0xil = this.f11352m;
            duxWindowAdaptManager.getClass();
            this.l = DuxWindowAdaptManager.LJ(c1227850hwq, false, c0xil);
        }
    }

    public final void zV(Function0 finish, FragmentManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(finish, "finish");
        C1688940twX c1688940twX = this.h;
        if (c1688940twX != null) {
            c1688940twX.LIZJ(new ALambdaS243S0300000_20(finish, (Function0<Unit>) manager, (FragmentManager) this, (BottomEpisodePanelV2) 16), false);
        }
        C850490XHw.LIZJ(manager, this);
    }

    @Override // X.InterfaceC714370RtQ
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        boolean z;
        String string;
        FragmentActivity activity;
        if (i == 4 && (activity = getActivity()) != null && isVisible()) {
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            xV(supportFragmentManager, "back");
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        Intrinsics.checkNotNull(boolValueOf, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = boolValueOf.booleanValue();
        if (zBooleanValue) {
            C0XNK c0xnk = C0XNK.LJII;
            String[] strArr = new String[2];
            strArr[0] = String.valueOf(i);
            if (keyEvent != null) {
                string = keyEvent.toString();
            } else {
                string = null;
            }
            strArr[1] = string;
            c0xnk.LJIILIIL("onKeyDown", false, strArr);
        }
        return zBooleanValue;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        EpisodePanelEnterParams episodePanelEnterParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9__res_0x7f0a9185);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 810));
        QLiveData<String> qLiveData = getVm().g;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        qLiveData.observe(viewLifecycleOwner, new AObserverS236S0100000_2(this, 37));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ehu);
        Intrinsics.checkNotNullExpressionValue(requireContext(), "requireContext(...)");
        int height = (int) (C850490XHw.LJIIL(r1).getHeight() * 0.7f);
        ViewPagerBottomSheetBehavior<ConstraintLayout> viewPagerBottomSheetBehaviorFrom = ViewPagerBottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        viewPagerBottomSheetBehaviorFrom.setHideable(true);
        viewPagerBottomSheetBehaviorFrom.setPeekHeight(height);
        ViewPager viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g.rootView(), R.id.viewpager);
        viewPager.addOnPageChangeListener(new C0XIR(viewPager, viewPagerBottomSheetBehaviorFrom));
        viewPagerBottomSheetBehaviorFrom.LJFF(this.h);
        this.j = viewPagerBottomSheetBehaviorFrom;
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
        layoutParams.height = height;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams);
        Bundle arguments = getArguments();
        if (arguments != null && (episodePanelEnterParams = (EpisodePanelEnterParams) arguments.getParcelable("enter_params")) != null) {
            this.g.bind(EpisodePanelRootModuleV2.class, episodePanelEnterParams);
            ViewPagerBottomSheetBehavior<ConstraintLayout> viewPagerBottomSheetBehavior = this.j;
            if (viewPagerBottomSheetBehavior != null) {
                viewPagerBottomSheetBehavior.setState(4);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void xV(FragmentManager manager, String str) {
        C0XIM c0xim;
        String eventType;
        String str2;
        Intrinsics.checkNotNullParameter(manager, "manager");
        Aweme aweme = getVm().b;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof LifecycleOwner) && !currentActivity.isFinishing() && aweme != null) {
            C788130Up6.LIZ.getClass();
            c0xim = (C0XIM) C788130Up6.LJFF(C0XIM.class, (LifecycleOwner) currentActivity);
            if (c0xim != null) {
                c0xim.pauseVideo();
            }
        } else {
            c0xim = null;
        }
        C1688940twX c1688940twX = this.h;
        if (c1688940twX != null) {
            c1688940twX.LIZJ(new ALambdaS493S0200000_20(aweme, c0xim, 66), false);
        }
        getVm().b = null;
        C850490XHw.LIZJ(manager, this);
        VideoItemParams videoItemParams = this.k;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        String str3 = "";
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
        Map<String, String> extra = uV();
        Intrinsics.checkNotNullParameter(extra, "extra");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_method", str2);
        eventMapBuilder.appendParam("duration", jCurrentTimeMillis);
        eventMapBuilder.appendParam(extra);
        C1697090u9g.LJIILJJIL(eventType, "selection_panel_cancel", eventMapBuilder.builder(), aweme, null);
        if (str != null) {
            str3 = str;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - this.c;
        Map<String, String> extra2 = uV();
        Intrinsics.checkNotNullParameter(extra2, "extra");
        EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
        eventMapBuilder2.appendParam("enter_method", str3);
        eventMapBuilder2.appendParam("duration", jCurrentTimeMillis2);
        eventMapBuilder2.appendParam(extra2);
        eventMapBuilder2.appendParam("enter_from", "selection_play");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_time", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.ml.video.panel.mob.LvpMobHelper", "com.ss.android.ugc.aweme.ml.video.panel.mob.LvpMobHelper", "selectPanelStayTime", "(Ljava/lang/String;JLjava/util/Map;)V", "0");
        this.k = null;
        this.d = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        QUIManager qUIManager = this.g;
        EpisodePanelRootModuleV2 episodePanelRootModuleV2 = new EpisodePanelRootModuleV2();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init(episodePanelRootModuleV2, contextRequireContext, this);
        return this.g.rootView();
    }
}
