package com.ss.android.ugc.aweme.feed.ui.lastreadview;

import X.AbstractC21647719h2;
import X.C03CA;
import X.C1024430cek;
import X.C14HE;
import X.C19914612pB;
import X.C20192513su;
import X.C20212613w9;
import X.C2255108lm;
import X.C782140UfR;
import X.C920003bv;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.group.FollowFeedGroupManager;
import com.ss.android.ugc.aweme.feed.util.FollowFeedIndicatorReporter;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class FollowFeedLastReadViewDelegate {
    public static final C20192513su LJIILIIL = new Object() { // from class: X.13su
    };
    public final View LIZ;
    public final AbstractC21647719h2 LIZIZ;
    public boolean LIZJ;
    public C1024430cek LIZLLL;
    public C1024430cek LJ;
    public boolean LJFF;
    public final ViewStub LJI;
    public DmtTextView LJII;
    public DmtTextView LJIIIIZZ;
    public DmtTextView LJIIIZ;
    public LinearLayout LJIIJ;
    public FrameLayout LJIIJJI;
    public final Lazy LJIIL;

    public final void LIZ() {
        FragmentActivity fragmentActivity;
        this.LIZJ = false;
        Context context = this.LIZ.getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            MutableLiveData<Boolean> mutableLiveData = C2255108lm.LIZ(fragmentActivity).f;
            Boolean bool = Boolean.FALSE;
            mutableLiveData.setValue(bool);
            C782140UfR.LIZ(fragmentActivity).k.setValue(bool);
        }
        ((View) this.LJIIL.getValue()).setVisibility(8);
        EventBusWrapper.post(new C20212613w9(false));
    }

    public final void LIZIZ(boolean z) {
        FragmentActivity fragmentActivity;
        if (!this.LIZJ) {
            return;
        }
        CleanModeService cleanModeService = CleanModeService.INSTANCE;
        Context context = this.LIZ.getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        CleanModeCommand cleanModeCommand = new CleanModeCommand(false, "FollowLastReadView");
        cleanModeCommand.LJFF = false;
        cleanModeCommand.LIZ();
        cleanModeCommand.LIZLLL();
        cleanModeCommand.LIZJ();
        cleanModeService.toggleCleanMode(fragmentActivity, "homepage_follow", cleanModeCommand);
        if (z) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.LJIIL.getValue(), "alpha", 1.0f, 0.0f).setDuration(300L);
            Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
            TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.13w8
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LIZ();
                }
            });
            duration.start();
            return;
        }
        LIZ();
    }

    public static void LIZJ(FollowFeedLastReadViewDelegate followFeedLastReadViewDelegate) {
        FragmentActivity fragmentActivity;
        int i;
        String strLJ;
        String strLJFF;
        if (!followFeedLastReadViewDelegate.LIZJ && !followFeedLastReadViewDelegate.LJFF) {
            followFeedLastReadViewDelegate.LJFF = true;
            followFeedLastReadViewDelegate.LIZJ = true;
            C1024430cek c1024430cek = followFeedLastReadViewDelegate.LIZLLL;
            Context context = followFeedLastReadViewDelegate.LIZ.getContext();
            ViewGroup.LayoutParams layoutParams = null;
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
                if (fragmentActivity != null) {
                    MutableLiveData<Boolean> mutableLiveData = C2255108lm.LIZ(fragmentActivity).f;
                    Boolean bool = Boolean.TRUE;
                    mutableLiveData.setValue(bool);
                    C782140UfR.LIZ(fragmentActivity).k.setValue(bool);
                }
            } else {
                fragmentActivity = null;
            }
            ((View) followFeedLastReadViewDelegate.LJIIL.getValue()).setVisibility(0);
            C19914612pB.LIZIZ();
            C03CA.LIZ("show_return_guide", TuplesKt.to("enter_from", "homepage_follow"));
            CleanModeService cleanModeService = CleanModeService.INSTANCE;
            CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "FollowLastReadView");
            cleanModeCommand.LJFF = false;
            cleanModeCommand.LIZ();
            cleanModeCommand.LIZLLL();
            cleanModeCommand.LIZJ();
            cleanModeService.toggleCleanMode(fragmentActivity, "homepage_follow", cleanModeCommand);
            if (c1024430cek != null && (strLJFF = c1024430cek.LJFF()) != null && strLJFF.length() > 0) {
                followFeedLastReadViewDelegate.LJII.setText(strLJFF);
            } else {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("guide_local_text_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.util.FollowMobHelper", "com.ss.android.ugc.aweme.feed.util.FollowMobHelper", "mobLastViewLocalTextShow", "()V", ProfileManager.VERSION);
                DmtTextView dmtTextView = followFeedLastReadViewDelegate.LJII;
                User curUser = AccountProxyService.userService().getCurUser();
                if (curUser != null && curUser.getFollowingCount() >= 200) {
                    i = 7;
                } else {
                    i = 14;
                }
                String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1131c0, Integer.valueOf(i));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                dmtTextView.setText(string);
            }
            if (FollowFeedGroupManager.LIZLLL()) {
                if (c1024430cek != null && (strLJ = c1024430cek.LJ()) != null && strLJ.length() > 0) {
                    DmtTextView dmtTextView2 = followFeedLastReadViewDelegate.LJIIIIZZ;
                    if (dmtTextView2 != null) {
                        dmtTextView2.setText(strLJ);
                    }
                } else {
                    DmtTextView dmtTextView3 = followFeedLastReadViewDelegate.LJIIIIZZ;
                    if (dmtTextView3 != null) {
                        dmtTextView3.setText(R.string.__res_0x7f1131ba);
                    }
                }
            } else {
                DmtTextView dmtTextView4 = followFeedLastReadViewDelegate.LJIIIIZZ;
                if (dmtTextView4 != null) {
                    dmtTextView4.setText(R.string.__res_0x7f1131b8);
                }
            }
            DmtTextView dmtTextView5 = followFeedLastReadViewDelegate.LJIIIZ;
            if (dmtTextView5 != null) {
                dmtTextView5.setText(R.string.__res_0x7f11b6f5);
            }
            LinearLayout linearLayout = followFeedLastReadViewDelegate.LJIIJ;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            FrameLayout frameLayout = followFeedLastReadViewDelegate.LJIIJJI;
            if (frameLayout != null) {
                layoutParams = frameLayout.getLayoutParams();
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(0, 0, 0, UnitUtils.dp2px(32.0d));
            FrameLayout frameLayout2 = followFeedLastReadViewDelegate.LJIIJJI;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, marginLayoutParams);
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(followFeedLastReadViewDelegate.LJIIL.getValue(), "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(300L);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0lHy
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }
            });
            objectAnimatorOfFloat.start();
            EventBusWrapper.post(new C20212613w9(true));
            FollowFeedIndicatorReporter.LIZ(1);
        }
    }

    public FollowFeedLastReadViewDelegate(View view, AbstractC21647719h2 stateManager) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(stateManager, "stateManager");
        this.LIZ = view;
        this.LIZIZ = stateManager;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_n_res_0x7f0aa509);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJI = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_g_res_0x7f0a5f33);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJII = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.ss.android.ugc.aweme.feed.ui.lastreadview.FollowFeedLastReadViewDelegate$followPageCoverView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                this.this$0.LJI.setLayoutResource(R.layout.__res_0x7f0d11cb);
                View viewInflate = this.this$0.LJI.inflate();
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                FollowFeedLastReadViewDelegate followFeedLastReadViewDelegate = this.this$0;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.n_f_res_0x7f0a5f32);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                followFeedLastReadViewDelegate.LJII = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                this.this$0.LJIIIIZZ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.n9__res_0x7f0a5f2c);
                this.this$0.LJIIIZ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.gmg);
                this.this$0.LJIIJ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._4kn_res_0x7f0ac656);
                this.this$0.LJIIJJI = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.n_a_res_0x7f0a5f2d);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.n_e_res_0x7f0a5f31);
                final FollowFeedLastReadViewDelegate followFeedLastReadViewDelegate2 = this.this$0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new View.OnClickListener() { // from class: X.055g
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, ViewOnClickListenerC13377055g.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC13377055g viewOnClickListenerC13377055g, View view2) {
                        String simpleName;
                        followFeedLastReadViewDelegate2.LIZIZ(true);
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("viewed_toast_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.lastreadview.FollowFeedLastReadViewDelegate", "com.ss.android.ugc.aweme.feed.ui.lastreadview.FollowFeedLastReadViewDelegate$followPageCoverView$2$1", "com_ss_android_ugc_aweme_feed_ui_lastreadview_FollowFeedLastReadViewDelegate$followPageCoverView$2$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC13377055g.toString());
                                sb.append(',');
                                if (view2 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.lastreadview.FollowFeedLastReadViewDelegate$followPageCoverView$2$1", "com_ss_android_ugc_aweme_feed_ui_lastreadview_FollowFeedLastReadViewDelegate$followPageCoverView$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.n_a_res_0x7f0a5f2d);
                final FollowFeedLastReadViewDelegate followFeedLastReadViewDelegate3 = this.this$0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new View.OnClickListener() { // from class: X.13wA
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, ViewOnClickListenerC20212713wA.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC20212713wA viewOnClickListenerC20212713wA, View view2) {
                        FragmentActivity fragmentActivity;
                        viewOnClickListenerC20212713wA.getClass();
                        String simpleName = null;
                        if (FollowFeedGroupManager.LIZLLL()) {
                            if (AnonymousClass1415.LIZ()) {
                                Context context = followFeedLastReadViewDelegate3.LIZ.getContext();
                                if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                                    C0M1D.LIZ(fragmentActivity).GW("HOME", new TabRouteConfig("last_read_back_layout", "click_button", "FollowFeedLastReadViewDelegate_last_read_back_layout_click", 0));
                                }
                            }
                            followFeedLastReadViewDelegate3.LIZIZ.f4538t.setValue(new C20212813wB());
                        } else {
                            FollowFeedGroupManager.LJ();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
                            eventMapBuilderNewBuilder.appendParam("position", "to_homepage_hot");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("viewed_toast_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.lastreadview.FollowFeedLastReadViewDelegate", "com.ss.android.ugc.aweme.feed.ui.lastreadview.FollowFeedLastReadViewDelegate$followPageCoverView$2$2", "com_ss_android_ugc_aweme_feed_ui_lastreadview_FollowFeedLastReadViewDelegate$followPageCoverView$2$2__onClick$___twin___", "(Landroid/view/View;)V", "0");
                        }
                        C03CA.LIZ("click_return_guide", TuplesKt.to("enter_from", "homepage_follow"));
                        followFeedLastReadViewDelegate3.LIZIZ(true);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC20212713wA.toString());
                                sb.append(',');
                                if (view2 != null) {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.lastreadview.FollowFeedLastReadViewDelegate$followPageCoverView$2$2", "com_ss_android_ugc_aweme_feed_ui_lastreadview_FollowFeedLastReadViewDelegate$followPageCoverView$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.n_b_res_0x7f0a5f2e)).setVisibility(8);
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.n_c_res_0x7f0a5f2f)).setVisibility(0);
                LinearLayout linearLayout = this.this$0.LJIIJ;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                int i = C14HE.LJIIL;
                C14HE c14he = C920003bv.LIZ;
                Context context = this.this$0.LIZ.getContext();
                c14he.getClass();
                int iLJFF = C14HE.LJFF(context);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.n_d_res_0x7f0a5f30);
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.bottomMargin = iLJFF;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, layoutParams2);
                viewInflate.setVisibility(8);
                return viewInflate;
            }
        });
    }
}
