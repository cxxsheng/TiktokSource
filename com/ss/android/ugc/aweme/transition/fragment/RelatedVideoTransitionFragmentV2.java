package com.ss.android.ugc.aweme.transition.fragment;

import X.C0G0D;
import X.C0XIT;
import X.C1261570ipE;
import X.C1690690tzM;
import X.C1DW1;
import X.C1DW2;
import X.C300640Bjf;
import X.C818860VxZ;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.AccelerateInterpolator;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RelatedVideoEnterParams;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.model.router.MediumVideoRelatedParams;
import com.ss.android.ugc.aweme.model.router.RelatedVideoEnterPlayerParams;
import com.ss.android.ugc.aweme.model.router.RelatedVideoPlaySharedInfo;
import com.ss.android.ugc.aweme.model.router.SurfaceShareConfig;
import com.ss.android.ugc.aweme.transition.fragment.RelatedVideoTransitionFragmentV2;
import com.ss.android.ugc.aweme.transition.fragment.RelatedVideoTransitionFragmentV2$showAnim$1;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.ugc.aweme.FakeHorizontalStruct;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes37.dex */
public final class RelatedVideoTransitionFragmentV2 extends AbsRelatedVideoTransitionFragment {
    public static final Lazy<HandlerThread> j = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(680));
    public static final Lazy<Handler> k = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(273));
    public volatile AsyncDialog g;
    public volatile boolean h;

    @Override // com.ss.android.ugc.aweme.transition.fragment.AbsRelatedVideoTransitionFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/transition/fragment/RelatedVideoTransitionFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.transition.fragment.AbsRelatedVideoTransitionFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "RelatedVideoTransitionFragmentV2";
    }

    /* loaded from: classes44.dex */
    public final class AsyncDialog extends Dialog {
        public final /* synthetic */ RelatedVideoTransitionFragmentV2 this$0;
        public TransitionVideoView transVideoView;

        public void com_ss_android_ugc_aweme_transition_fragment_RelatedVideoTransitionFragmentV2$AsyncDialog__hide$___twin___() {
            super.hide();
        }

        public void com_ss_android_ugc_aweme_transition_fragment_RelatedVideoTransitionFragmentV2$AsyncDialog__onStart$___twin___() {
            INVOKESPECIAL_com_ss_android_ugc_aweme_transition_fragment_RelatedVideoTransitionFragmentV2$AsyncDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        }

        public void com_ss_android_ugc_aweme_transition_fragment_RelatedVideoTransitionFragmentV2$AsyncDialog__onStop$___twin___() {
            super.onStop();
        }

        @Override // android.app.Dialog
        public void hide() {
            com_ss_android_ugc_aweme_transition_fragment_RelatedVideoTransitionFragmentV2$AsyncDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
        }

        @Override // android.app.Dialog
        public void onStart() {
            com_ss_android_ugc_aweme_transition_fragment_RelatedVideoTransitionFragmentV2$AsyncDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
        }

        @Override // android.app.Dialog
        public void onStop() {
            com_ss_android_ugc_aweme_transition_fragment_RelatedVideoTransitionFragmentV2$AsyncDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
            super.onBackPressed();
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS872S0100000_41(this.this$0, 214));
        }

        public static void INVOKESPECIAL_com_ss_android_ugc_aweme_transition_fragment_RelatedVideoTransitionFragmentV2$AsyncDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callStartDialog(dialog);
            }
            super.onStart();
        }

        public static void com_ss_android_ugc_aweme_transition_fragment_RelatedVideoTransitionFragmentV2$AsyncDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(AsyncDialog asyncDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(asyncDialog, false);
            }
            asyncDialog.com_ss_android_ugc_aweme_transition_fragment_RelatedVideoTransitionFragmentV2$AsyncDialog__hide$___twin___();
        }

        public static void com_ss_android_ugc_aweme_transition_fragment_RelatedVideoTransitionFragmentV2$AsyncDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(AsyncDialog asyncDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(asyncDialog, true);
            }
            asyncDialog.com_ss_android_ugc_aweme_transition_fragment_RelatedVideoTransitionFragmentV2$AsyncDialog__onStart$___twin___();
        }

        public static void com_ss_android_ugc_aweme_transition_fragment_RelatedVideoTransitionFragmentV2$AsyncDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(AsyncDialog asyncDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(asyncDialog, false);
            }
            asyncDialog.com_ss_android_ugc_aweme_transition_fragment_RelatedVideoTransitionFragmentV2$AsyncDialog__onStop$___twin___();
        }

        @Override // android.app.Dialog
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            setContentView(R.layout.__res_0x7f0d2c6e);
            Window window = getWindow();
            if (window != null) {
                window.setLayout(-1, -1);
            }
            final TransitionVideoView transitionVideoView = (TransitionVideoView) findViewById(R.id._05a_res_0x7f0ab066);
            this.transVideoView = transitionVideoView;
            if (transitionVideoView != null) {
                RelatedVideoTransitionFragmentV2 relatedVideoTransitionFragmentV2 = this.this$0;
                SurfaceShareConfig surfaceShareConfig = relatedVideoTransitionFragmentV2.c;
                final RelatedVideoEnterPlayerParams relatedVideoEnterPlayerParams = relatedVideoTransitionFragmentV2.d;
                String str = relatedVideoTransitionFragmentV2.e;
                if (surfaceShareConfig != null) {
                    try {
                        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
                        if (awemeById != null) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(transitionVideoView, R.id.video_view);
                            transitionVideoView.b = (KeepSurfaceTextureView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            final KeepSurfaceTextureView keepSurfaceTextureView = (KeepSurfaceTextureView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(transitionVideoView, R.id._4ko_res_0x7f0ac657);
                            transitionVideoView.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                            Intrinsics.checkNotNull(keepSurfaceTextureView);
                            transitionVideoView.LIZ(keepSurfaceTextureView, surfaceShareConfig, false, awemeById);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                            transitionVideoView.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, surfaceShareConfig, true, awemeById);
                            RelatedVideoEnterPlayerParams.Companion.getClass();
                            IPlayerManager iPlayerManagerLIZJ = RelatedVideoEnterPlayerParams.sharedPlayer;
                            if (iPlayerManagerLIZJ == null) {
                                iPlayerManagerLIZJ = C1690690tzM.LIZJ();
                            }
                            transitionVideoView.a = iPlayerManagerLIZJ;
                            keepSurfaceTextureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0uEU
                                @Override // android.view.TextureView.SurfaceTextureListener
                                public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                                    Intrinsics.checkNotNullParameter(surface, "surface");
                                    return true;
                                }

                                @Override // android.view.TextureView.SurfaceTextureListener
                                public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
                                    Intrinsics.checkNotNullParameter(surface, "surface");
                                }

                                @Override // android.view.TextureView.SurfaceTextureListener
                                public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                                    Intrinsics.checkNotNullParameter(surface, "surface");
                                }

                                @Override // android.view.TextureView.SurfaceTextureListener
                                public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                                    RelatedVideoPlaySharedInfo playInfo;
                                    IPlayerManager iPlayerManager;
                                    Intrinsics.checkNotNullParameter(surface, "surface");
                                    IPlayerManager iPlayerManager2 = transitionVideoView.a;
                                    if (iPlayerManager2 != null) {
                                        iPlayerManager2.setSurface(keepSurfaceTextureView.getSurface());
                                    }
                                    IPlayerManager iPlayerManager3 = transitionVideoView.a;
                                    if (iPlayerManager3 != null) {
                                        iPlayerManager3.resumePlay();
                                    }
                                    IPlayerManager iPlayerManager4 = transitionVideoView.a;
                                    if (iPlayerManager4 != null) {
                                        iPlayerManager4.LLFII();
                                    }
                                    RelatedVideoEnterPlayerParams relatedVideoEnterPlayerParams2 = relatedVideoEnterPlayerParams;
                                    if (relatedVideoEnterPlayerParams2 != null && (playInfo = relatedVideoEnterPlayerParams2.getPlayInfo()) != null && Intrinsics.areEqual(playInfo.isPaused(), Boolean.TRUE) && (iPlayerManager = transitionVideoView.a) != null) {
                                        iPlayerManager.LJIIIZ();
                                    }
                                }
                            });
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra53.fra.tra54", "ocv", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(e);
                    }
                }
            }
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [X.07mn] */
        public final void performEnterTransition(Function0<Unit> callback) {
            Aweme awemeById;
            KeepSurfaceTextureView keepSurfaceTextureView;
            View view;
            boolean zAreEqual;
            int iLJIIIIZZ;
            double dLJ;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(callback, "callback");
            TransitionVideoView transitionVideoView = this.transVideoView;
            if (transitionVideoView != null) {
                RelatedVideoTransitionFragmentV2 relatedVideoTransitionFragmentV2 = this.this$0;
                SurfaceShareConfig surfaceShareConfig = relatedVideoTransitionFragmentV2.c;
                String str = relatedVideoTransitionFragmentV2.e;
                final ALambdaS573S0200000_48 aLambdaS573S0200000_48 = new ALambdaS573S0200000_48(this, (AsyncDialog) callback, (Function0<Unit>) 96);
                if (surfaceShareConfig != null) {
                    Context context = transitionVideoView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    FragmentActivity fragmentActivityLIZ = C300640Bjf.LIZ(context);
                    if (fragmentActivityLIZ != null && (awemeById = AwemeService.LJIJI().getAwemeById(str)) != null && (keepSurfaceTextureView = transitionVideoView.b) != null && (view = transitionVideoView.c) != null) {
                        final ?? r3 = new Animator.AnimatorListener() { // from class: X.07mn
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                aLambdaS573S0200000_48.invoke();
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                aLambdaS573S0200000_48.invoke();
                            }
                        };
                        keepSurfaceTextureView.setPivotX(0.0f);
                        keepSurfaceTextureView.setPivotY(0.0f);
                        view.setPivotX(0.0f);
                        view.setPivotY(0.0f);
                        AnimatorSet animatorSet = new AnimatorSet();
                        if (C1DW1.LJIIJ(awemeById) || C1DW1.LJIIIZ(awemeById)) {
                            C1DW2.LIZIZ(animatorSet, view, fragmentActivityLIZ, awemeById, keepSurfaceTextureView);
                        } else {
                            keepSurfaceTextureView.getGlobalVisibleRect(new Rect());
                            Intent intent = fragmentActivityLIZ.getIntent();
                            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
                            RelatedVideoEnterParams relatedVideoEnterParamsLIZ = C0XIT.LIZ(intent);
                            if (relatedVideoEnterParamsLIZ != null) {
                                MediumVideoRelatedParams mediumVideoRelatedParamsLJI = relatedVideoEnterParamsLIZ.LJI();
                                if (mediumVideoRelatedParamsLJI != null) {
                                    boolValueOf = Boolean.valueOf(mediumVideoRelatedParamsLJI.LIZIZ());
                                } else {
                                    boolValueOf = null;
                                }
                                zAreEqual = Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
                            } else {
                                zAreEqual = false;
                            }
                            if (zAreEqual) {
                                iLJIIIIZZ = (int) C1DW1.LJI(fragmentActivityLIZ, awemeById);
                            } else if (C1DW1.LJIIIZ(awemeById)) {
                                int iLIZLLL = C1DW1.LIZLLL(fragmentActivityLIZ, awemeById);
                                FakeHorizontalStruct fakeHorizontalStruct = awemeById.fakeHorizontalInfo;
                                if (fakeHorizontalStruct != null) {
                                    dLJ = C0G0D.LJ(Double.valueOf(fakeHorizontalStruct.bottom)) - C0G0D.LJ(Double.valueOf(fakeHorizontalStruct.top));
                                } else {
                                    dLJ = 1.0d;
                                }
                                iLJIIIIZZ = (int) (iLIZLLL / dLJ);
                            } else {
                                iLJIIIIZZ = C1DW1.LJIIIIZZ(fragmentActivityLIZ, awemeById);
                            }
                            float f = iLJIIIIZZ;
                            float fLJIIJJI = C1DW1.LJIIJJI(awemeById) * f;
                            float fLIZ = C1DW2.LIZ(f / keepSurfaceTextureView.getMeasuredHeight());
                            float fLIZ2 = C1DW2.LIZ(fLJIIJJI / keepSurfaceTextureView.getMeasuredWidth());
                            AhaUtil.Companion.getClass();
                            float screenWidth = (UIUtils.getScreenWidth(fragmentActivityLIZ) / 2) - (fLJIIJJI / 2);
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(ObjectAnimator.ofFloat(keepSurfaceTextureView, "scaleX", keepSurfaceTextureView.getScaleX(), fLIZ2));
                            arrayList.add(ObjectAnimator.ofFloat(keepSurfaceTextureView, "scaleY", keepSurfaceTextureView.getScaleY(), fLIZ));
                            arrayList.add(ObjectAnimator.ofFloat(keepSurfaceTextureView, "translationX", keepSurfaceTextureView.getTranslationX(), screenWidth));
                            arrayList.add(ObjectAnimator.ofFloat(keepSurfaceTextureView, "translationY", keepSurfaceTextureView.getTranslationY(), 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(view, "scaleY", 1.0f, fLIZ));
                            arrayList.add(ObjectAnimator.ofFloat(view, "translationY", 0.0f, 0.0f));
                            animatorSet.playTogether(arrayList);
                        }
                        animatorSet.setInterpolator(new AccelerateInterpolator());
                        TimonTransmit.android_animation_Animator_addListener(animatorSet.setDuration(surfaceShareConfig.getEnterAnimDuration()), new Animator.AnimatorListener() { // from class: X.0ZRX
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                r3.onAnimationCancel(animation);
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                r3.onAnimationEnd(animation);
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                r3.onAnimationRepeat(animation);
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                r3.onAnimationStart(animation);
                            }
                        });
                        animatorSet.start();
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AsyncDialog(RelatedVideoTransitionFragmentV2 relatedVideoTransitionFragmentV2, Context context) {
            super(context, R.style.__res_0x7f120741);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = relatedVideoTransitionFragmentV2;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        k.getValue().post(new Runnable() { // from class: X.14SS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Unit unit;
                try {
                    RelatedVideoTransitionFragmentV2.AsyncDialog asyncDialog = this.a.g;
                    if (asyncDialog != null) {
                        asyncDialog.dismiss();
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra53.fra.RelatedVideoTransitionFragmentV2$onDestroy$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                this.a.g = null;
                QmiHandler.removeCallbacksAndMessages2(RelatedVideoTransitionFragmentV2.k.getValue(), null);
            }
        });
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        final View view = new View(getContext());
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(this.e);
        if (this.c != null && awemeById != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.14SV
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                        if (viewTreeObserver2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                        }
                        this.h = true;
                        RelatedVideoTransitionFragmentV2 relatedVideoTransitionFragmentV2 = this;
                        if (relatedVideoTransitionFragmentV2.h) {
                            RelatedVideoTransitionFragmentV2.k.getValue().post(new RelatedVideoTransitionFragmentV2$showAnim$1(relatedVideoTransitionFragmentV2));
                        }
                        OnPreDrawLancet.cancelCount = 0;
                        return true;
                    }
                });
            }
            k.getValue().post(new Runnable() { // from class: X.14ST
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Context context = this.a.getContext();
                    if (context == null) {
                        return;
                    }
                    RelatedVideoTransitionFragmentV2 relatedVideoTransitionFragmentV2 = this.a;
                    try {
                        relatedVideoTransitionFragmentV2.g = new RelatedVideoTransitionFragmentV2.AsyncDialog(relatedVideoTransitionFragmentV2, context);
                        RelatedVideoTransitionFragmentV2.AsyncDialog asyncDialog = relatedVideoTransitionFragmentV2.g;
                        Intrinsics.checkNotNull(asyncDialog);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(asyncDialog);
                        if (relatedVideoTransitionFragmentV2.h) {
                            RelatedVideoTransitionFragmentV2.k.getValue().post(new RelatedVideoTransitionFragmentV2$showAnim$1(relatedVideoTransitionFragmentV2));
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra53.fra.RelatedVideoTransitionFragmentV2$onCreateView$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            });
        }
        return view;
    }
}
