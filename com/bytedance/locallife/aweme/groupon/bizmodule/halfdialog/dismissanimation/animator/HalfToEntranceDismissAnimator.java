package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.dismissanimation.animator;

import X.AbstractC1001750c4A;
import X.C0X2P;
import X.C1001780c4D;
import X.C1001870c4M;
import X.C1001920c4R;
import X.InterfaceC1001950c4U;
import X.InterfaceC983780bbB;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.dismissanimation.NearbyHalfAnimFullDialog;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.dismissanimation.animator.HalfToEntranceDismissAnimator;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS548S0200000_23;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public class HalfToEntranceDismissAnimator extends AbstractC1001750c4A {
    public void LJ(C1001870c4M viewWrapper) {
        boolean z;
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        View view = viewWrapper.LIZJ;
        View view2 = viewWrapper.LIZLLL;
        View view3 = viewWrapper.LIZ;
        View view4 = viewWrapper.LJFF;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr2);
        boolean z2 = false;
        int width = iArr[0] + (view.getWidth() / 2);
        int height = iArr[1] + (view.getHeight() / 2);
        if (!C1001920c4R.LIZ(width, height)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("targetX: ");
            if (width < 0) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append("   targetY: ");
            if (height < 0) {
                z2 = true;
            }
            sb.append(z2);
            LIZLLL(StringBuilderCache.release(sb));
            return;
        }
        int height2 = iArr2[1] + view2.getHeight();
        int[] iArr3 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view3, iArr3);
        int width2 = iArr3[0] + (view3.getWidth() / 2);
        int i = iArr3[1];
        view3.setPivotX(view3.getWidth() / 2.0f);
        view3.setPivotY(0.0f);
        AnimatorSet animatorSetLIZIZ = C0X2P.LIZIZ(1.0f, 0.08f, view3);
        float f = width - width2;
        float f2 = height2 - i;
        AnimatorSet animatorSetLIZJ = C0X2P.LIZJ(view3, new Pair(Float.valueOf(0.0f), Float.valueOf(f)), new Pair(Float.valueOf(0.0f), Float.valueOf(f2)));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.2f, 1.0f));
        animatorSet.setDuration(500L);
        animatorSet.playTogether(animatorSetLIZIZ, animatorSetLIZJ);
        AnimatorSet animatorSetLIZIZ2 = C0X2P.LIZIZ(0.08f, 0.0f, view3);
        AnimatorSet animatorSetLIZJ2 = C0X2P.LIZJ(view3, new Pair(Float.valueOf(f), Float.valueOf(f)), new Pair(Float.valueOf(f2), Float.valueOf(height - i)));
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(500L);
        animatorSet2.setInterpolator(new PathInterpolator(0.8f, 0.0f, 0.83f, 1.0f));
        animatorSet2.playTogether(animatorSetLIZIZ2, animatorSetLIZJ2);
        animatorSet2.setStartDelay(300L);
        List<Animator> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AnimatorSet[]{animatorSet, animatorSet2});
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playSequentially(listListOf);
        TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.0c4L
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                onAnimationEnd(animation);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                NearbyHalfAnimFullDialog nearbyHalfAnimFullDialog = this.a.g;
                if (nearbyHalfAnimFullDialog != null) {
                    nearbyHalfAnimFullDialog.setDialogClickable(true);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Unit unit;
                Intrinsics.checkNotNullParameter(animation, "animation");
                NearbyHalfAnimFullDialog nearbyHalfAnimFullDialog = this.a.g;
                if (nearbyHalfAnimFullDialog != null) {
                    nearbyHalfAnimFullDialog.setDialogClickable(false);
                }
                try {
                    NearbyHalfAnimFullDialog nearbyHalfAnimFullDialog2 = this.a.g;
                    if (nearbyHalfAnimFullDialog2 != null) {
                        nearbyHalfAnimFullDialog2.dismiss();
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.hal.dis17.ani.HalfToEntranceDismissAnimator$playAnim$1", "onAnimationEnd", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                HalfToEntranceDismissAnimator halfToEntranceDismissAnimator = this.a;
                halfToEntranceDismissAnimator.b.LIZ(halfToEntranceDismissAnimator, true);
            }
        });
        if (view4 != null) {
            view4.setVisibility(8);
        }
        animatorSet3.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HalfToEntranceDismissAnimator(InterfaceC983780bbB c2Context, InterfaceC1001950c4U animCallback, C1001780c4D animConfig) {
        super(c2Context, animCallback, animConfig);
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(animCallback, "animCallback");
        Intrinsics.checkNotNullParameter(animConfig, "animConfig");
    }

    @Override // X.AbstractC1001750c4A
    public final void LIZIZ(View targetView, View iConView, C1001780c4D animConfig) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(iConView, "iConView");
        Intrinsics.checkNotNullParameter(animConfig, "animConfig");
        View contentView = animConfig.LIZ.getContentView();
        View container = animConfig.LIZ.getContainer();
        View animView = this.d;
        if (animView == null) {
            animView = animConfig.LIZ.getAnimView();
        }
        DuxImageView duxImageView = this.e;
        if (animView == null) {
            LIZLLL("animContainerNull: true");
            return;
        }
        final C1001870c4M c1001870c4M = new C1001870c4M(animView, contentView, targetView, iConView, duxImageView, container);
        final View view = this.f;
        final ALambdaS548S0200000_23 aLambdaS548S0200000_23 = new ALambdaS548S0200000_23(this, c1001870c4M, 7);
        View view2 = c1001870c4M.LJFF;
        final View view3 = c1001870c4M.LIZIZ;
        final DuxImageView duxImageView2 = c1001870c4M.LJ;
        if (view2 != null && view3 != null && duxImageView2 != null) {
            TimonTransmit.android_view_View_post(view3, new Runnable() { // from class: X.0c4K
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view4;
                    try {
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view3, iArr);
                        int height = view3.getHeight() + iArr[1];
                        View view5 = view;
                        if (view5 != null) {
                            Object parent = c1001870c4M.LIZ.getParent();
                            Integer numValueOf = null;
                            if ((parent instanceof View) && (view4 = (View) parent) != null) {
                                numValueOf = Integer.valueOf(view4.getMeasuredHeight());
                            }
                            C996820bwD.LIZIZ(view5, C547560LSt.LIZIZ(C840900Ws1.LIZIZ(), numValueOf) - height);
                        }
                        ViewGroup.LayoutParams layoutParams = c1001870c4M.LIZ.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.height = view3.getHeight();
                        marginLayoutParams.width = view3.getWidth();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1001870c4M.LIZ, marginLayoutParams);
                        Bitmap bitmapLIZ = this.h;
                        if (bitmapLIZ == null) {
                            bitmapLIZ = C1001760c4B.LIZ(view3);
                        }
                        duxImageView2.setImageBitmap(bitmapLIZ);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.hal.dis17.ani.HalfToEntranceDismissAnimator$configAnimView$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        this.LIZLLL("oom");
                        if (th instanceof OutOfMemoryError) {
                            System.gc();
                            return;
                        }
                    }
                    View view6 = c1001870c4M.LIZ;
                    final Function0<Unit> function0 = aLambdaS548S0200000_23;
                    TimonTransmit.android_view_View_post(view6, new Runnable() { // from class: X.0JaP
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            function0.invoke();
                        }
                    });
                }
            });
        } else {
            aLambdaS548S0200000_23.invoke();
        }
    }
}
