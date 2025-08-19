package com.ss.android.ugc.aweme.commerce.sdk.videodetail.anim;

import X.AnonymousClass1463;
import X.C0DOK;
import X.C14HE;
import X.C1894460zI1;
import X.C202623149y;
import X.C490510J5i;
import X.C881470YbG;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentManager;
import androidx.transition.AutoTransition;
import androidx.transition.Transition;
import androidx.transition.TransitionManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.fresco.IECHostFrescoService;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class ECMallProductDetailFeedAnimExtension extends DetailFeedAnimExtension<FeedParam> {
    public static final C202623149y Companion = new Object() { // from class: X.149y
    };

    @Override // com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension
    public boolean customExitingAnim() {
        C881470YbG.LIZ = "";
        C881470YbG.LIZIZ = 0;
        C881470YbG.LIZJ = 0;
        C881470YbG.LIZLLL = 0;
        C881470YbG.LJ = 0;
        C881470YbG.LJFF = 150L;
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension
    public boolean customEnteringAnim() throws Throwable {
        final AnonymousClass1463 anonymousClass1463;
        final FrameLayout frameLayoutU1;
        final int i;
        FrameLayout.LayoutParams layoutParams;
        KeyEventDispatcher.Component activity = getActivity();
        if (activity instanceof AnonymousClass1463) {
            anonymousClass1463 = (AnonymousClass1463) activity;
        } else {
            anonymousClass1463 = null;
        }
        if (anonymousClass1463 == null || (frameLayoutU1 = anonymousClass1463.u1()) == null) {
            return false;
        }
        int i2 = C881470YbG.LIZLLL;
        int i3 = C881470YbG.LJ;
        if (i2 <= 0 || i3 <= 0) {
            return false;
        }
        frameLayoutU1.setVisibility(0);
        TimonTransmit.android_view_View_postDelayed(frameLayoutU1, new Runnable() { // from class: X.07lZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (frameLayoutU1.getVisibility() == 0) {
                    frameLayoutU1.setVisibility(8);
                }
            }
        }, 3500L);
        getActivity().overridePendingTransition(0, 0);
        getActivity().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        C490510J5i.LIZIZ(getActivity(), null);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getActivity()), R.layout.__res_0x7f0d07b7, frameLayoutU1, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new View.OnClickListener() { // from class: X.04gC
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1201304gC.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1201304gC viewOnClickListenerC1201304gC, View view) {
                String simpleName;
                viewOnClickListenerC1201304gC.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1201304gC.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.vid20.ani2.ECMallProductDetailFeedAnimExtension$customEnteringAnim$2$1", "com_ss_android_ugc_aweme_commerce_sdk_videodetail_anim_ECMallProductDetailFeedAnimExtension$customEnteringAnim$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        final FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tci);
        C14HE.LIZ(frameLayout, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tcj), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tch), getActivity(), null);
        final SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tcg);
        if (simpleDraweeView != null) {
            simpleDraweeView.setTranslationX(C881470YbG.LIZIZ);
            simpleDraweeView.setTranslationY(C881470YbG.LIZJ - C14HE.LJIIJJI());
            ViewGroup.LayoutParams layoutParams2 = simpleDraweeView.getLayoutParams();
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.width = C881470YbG.LIZLLL;
                layoutParams.height = C881470YbG.LJ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams);
            }
            IECHostFrescoService iECHostFrescoServiceLIZ = C0DOK.LIZ(C1894460zI1.LIZ);
            ECUrlModel eCUrlModel = new ECUrlModel();
            eCUrlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(C881470YbG.LIZ));
            eCUrlModel.setWidth(C881470YbG.LIZLLL);
            eCUrlModel.setHeight(C881470YbG.LJ);
            iECHostFrescoServiceLIZ.bindImage(simpleDraweeView, eCUrlModel);
        } else {
            simpleDraweeView = null;
        }
        final int screenWidth = ScreenUtils.getScreenWidth(getActivity());
        try {
            i = (i3 * screenWidth) / i2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.vid20.ani2.ecm28", "cusent9ani1", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            i = 0;
        }
        ViewTreeObserver viewTreeObserver = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.149w
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    ViewTreeObserver viewTreeObserver2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getViewTreeObserver();
                    if (viewTreeObserver2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                    }
                    this.performEnterTransition(frameLayout, simpleDraweeView, screenWidth, i, anonymousClass1463);
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
        }
        return true;
    }

    private final int getTopMargin(int i) throws Resources.NotFoundException {
        int screenHeight = ScreenUtils.getScreenHeight(getActivity());
        return ((((screenHeight - C14HE.LJIIJJI()) - ScreenUtils.getNavigationBarHeight()) - C14HE.LJIJ) - i) / 2;
    }

    public final void animationFinish(AnonymousClass1463 anonymousClass1463) {
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (!supportFragmentManager.isStateSaved()) {
            anonymousClass1463.LLLLIILL(getDetailFeedContext().LJJIL());
            C490510J5i.LIZ(getActivity());
        } else {
            getActivity().finish();
        }
    }

    public final void performEnterTransition(final FrameLayout frameLayout, SimpleDraweeView simpleDraweeView, int i, int i2, final AnonymousClass1463 anonymousClass1463) {
        FrameLayout.LayoutParams layoutParams;
        long j = C881470YbG.LJFF;
        if (simpleDraweeView != null && frameLayout != null && i2 != 0 && i != 0) {
            AutoTransition autoTransition = new AutoTransition();
            autoTransition.setDuration(j);
            autoTransition.addTarget((View) simpleDraweeView);
            autoTransition.addListener(new Transition.TransitionListener() { // from class: X.149x
                @Override // androidx.transition.Transition.TransitionListener
                public final void onTransitionPause(Transition transition) {
                    Intrinsics.checkNotNullParameter(transition, "transition");
                }

                @Override // androidx.transition.Transition.TransitionListener
                public final void onTransitionResume(Transition transition) {
                    Intrinsics.checkNotNullParameter(transition, "transition");
                }

                @Override // androidx.transition.Transition.TransitionListener
                public final void onTransitionStart(Transition transition) {
                    Intrinsics.checkNotNullParameter(transition, "transition");
                }

                @Override // androidx.transition.Transition.TransitionListener
                public final void onTransitionCancel(Transition transition) {
                    Intrinsics.checkNotNullParameter(transition, "transition");
                    this.a.animationFinish(anonymousClass1463);
                }

                @Override // androidx.transition.Transition.TransitionListener
                public final void onTransitionEnd(Transition transition) {
                    Intrinsics.checkNotNullParameter(transition, "transition");
                    this.a.animationFinish(anonymousClass1463);
                    frameLayout.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                }
            });
            TransitionManager.beginDelayedTransition(frameLayout, autoTransition);
            ViewGroup.LayoutParams layoutParams2 = simpleDraweeView.getLayoutParams();
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.width = i;
                layoutParams.height = i2;
                layoutParams.topMargin = getTopMargin(i2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams);
            }
            simpleDraweeView.animate().translationX(0.0f).translationY(0.0f).setDuration(j);
        }
    }
}
