package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C0ME3;
import X.C1687660tuT;
import X.C1702050uHg;
import X.C1B74;
import X.C1B75;
import X.C1B8J;
import X.C1BG0;
import X.C2203041B3z;
import X.C2203461B5p;
import X.C547260LRp;
import X.InterfaceC1231840i3H;
import X.InterfaceC2203121B4h;
import X.RunnableC909603aF;
import Y.ACListenerS63S0100000_26;
import Y.ATListenerS650S0100000_46;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.RefreshRecallExp;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.AutoRefreshRecallComponent;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class AutoRefreshRecallComponent extends C1B8J implements InterfaceC1231840i3H {
    public View c;
    public ImageView d;
    public View e;
    public long f;
    public boolean g;
    public boolean h;
    public List<? extends Aweme> j;
    public RunnableC909603aF k;
    public PullType b = PullType.FIRST_REQUEST;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(325));

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
    }

    public final void LJJIIJZLJL() {
        RunnableC909603aF runnableC909603aF = this.k;
        if (runnableC909603aF != null) {
            View view = this.c;
            if (view != null) {
                TimonTransmit.android_view_View_removeCallbacks(view, runnableC909603aF);
            }
            this.k = null;
        }
        this.j = null;
        this.f = 0L;
        View view2 = this.c;
        if (view2 != null) {
            ViewExtensionsKt.makeGone(view2);
        }
        View view3 = this.e;
        if (view3 != null) {
            ViewExtensionsKt.makeGone(view3);
        }
    }

    @Override // X.C1B8J
    public final void LJIJ() {
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C2203041B3z.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 620));
        C0ME3 c0me3LJIILIIL2 = LJIILIIL();
        c0me3LJIILIIL2.WE0(Reflection.getOrCreateKotlinClass(C547260LRp.class), c0me3LJIILIIL2.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 621));
        LJIILIIL().y31().LJIIIZ(new ALambdaS930S0100000_46(this, 622));
        C0ME3 c0me3LJIILIIL3 = LJIILIIL();
        c0me3LJIILIIL3.WE0(Reflection.getOrCreateKotlinClass(C1B74.class), c0me3LJIILIIL3.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 623));
        C0ME3 c0me3LJIILIIL4 = LJIILIIL();
        c0me3LJIILIIL4.WE0(Reflection.getOrCreateKotlinClass(C1B75.class), c0me3LJIILIIL4.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 624));
        C0ME3 c0me3LJIILIIL5 = LJIILIIL();
        c0me3LJIILIIL5.WE0(Reflection.getOrCreateKotlinClass(C2203461B5p.class), c0me3LJIILIIL5.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 625));
        C0ME3 c0me3LJIILIIL6 = LJIILIIL();
        c0me3LJIILIIL6.WE0(Reflection.getOrCreateKotlinClass(C1687660tuT.class), c0me3LJIILIIL6.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS917S0100000_33(this, 471));
    }

    public final void LJJIIZI() {
        boolean z;
        String str;
        View view = this.e;
        if (view != null && view.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (this.g) {
                return;
            }
            if (this.f > 0 && System.currentTimeMillis() - this.f < 1000) {
                return;
            } else {
                LJJIIJZLJL();
            }
        }
        if (!this.h || !this.g) {
            return;
        }
        InterfaceC2203121B4h dataContext = LJIILIIL().getDataContext();
        if (!(dataContext instanceof Collection) || !dataContext.isEmpty()) {
            for (Aweme aweme : dataContext) {
                ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
                if (chanFeedVideoStruct != null) {
                    str = chanFeedVideoStruct.type;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, ProfileManager.VERSION) || Intrinsics.areEqual(C1702050uHg.LIZIZ(aweme), ProfileManager.VERSION)) {
                    return;
                }
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mediumvideo_refresh_recall_btn_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.AutoRefreshRecallComponent", "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.AutoRefreshRecallComponent", "mobShowEvent", "()V", "0");
        this.f = System.currentTimeMillis();
        final View view2 = this.c;
        if (view2 != null) {
            TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.03aE
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r5v0, types: [X.03aF, java.lang.Runnable] */
                @Override // java.lang.Runnable
                public final void run() {
                    long jLIZIZ;
                    final AutoRefreshRecallComponent autoRefreshRecallComponent = this.a;
                    ?? r5 = new Runnable() { // from class: X.03aF
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            autoRefreshRecallComponent.LJJIIJZLJL();
                        }
                    };
                    autoRefreshRecallComponent.k = r5;
                    View view3 = view2;
                    C03UR c03urLIZ = RefreshRecallExp.LIZ();
                    if (c03urLIZ != null) {
                        jLIZIZ = c03urLIZ.LIZIZ();
                    } else {
                        jLIZIZ = 6;
                    }
                    TimonTransmit.android_view_View_postDelayed(view3, r5, jLIZIZ * 1000);
                    AutoRefreshRecallComponent autoRefreshRecallComponent2 = this.a;
                    final View view4 = view2;
                    autoRefreshRecallComponent2.getClass();
                    AnimatorSet animatorSet = new AnimatorSet();
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(-MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0.0f);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view4, 205));
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1(view4, 204));
                    animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                    animatorSet.setDuration(400L);
                    TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.03aG
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            ViewExtensionsKt.LJIIIIZZ(view4);
                        }
                    });
                    animatorSet.setInterpolator(new PathInterpolator(0.1f, 1.0f, 0.2f, 1.0f));
                    animatorSet.start();
                }
            }, 1000L);
            this.g = false;
            View view3 = this.e;
            if (view3 != null) {
                ViewExtensionsKt.LJIIIIZZ(view3);
            }
        }
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
        BuildersKt__Builders_commonKt.launch$default(LJIILIIL().LLJIJIL(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AutoRefreshRecallComponent$handlePauseP$1(num, this, null), 2, null);
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) throws Throwable {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(view, "view");
        SmartRefreshLayout smartRefreshLayout = LJIILIIL().getViewContext().LIZIZ;
        ViewParent parent = null;
        if (smartRefreshLayout != null) {
            parent = smartRefreshLayout.getParent();
        }
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2610, viewGroup, false);
            this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ppx);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.k4__res_0x7f0a4b54);
            this.d = imageView;
            if (imageView != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imageView, new View.OnTouchListener() { // from class: X.1B5q
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        return true;
                    }
                });
            }
            View view2 = this.c;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS63S0100000_26(this, 26));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.law);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    C1BG0.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._03l_res_0x7f0ab021);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ATListenerS650S0100000_46(this, 12));
            }
            this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
    }
}
