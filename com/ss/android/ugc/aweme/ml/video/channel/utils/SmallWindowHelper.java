package com.ss.android.ugc.aweme.ml.video.channel.utils;

import Y.AUListenerS189S0100000_1;
import Y.AUListenerS193S0100000_6;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS91S0201000_46;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class SmallWindowHelper {
    public static int LIZ;
    public static int LIZIZ;
    public static float LIZJ = UtilityKotlinExtentionsKt.getDp(8);
    public static boolean LIZLLL;

    public static void LIZ(final View view) {
        int height;
        final int iComputeVerticalScrollOffset;
        if (LIZLLL && view != null) {
            final RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cyz);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n9y);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
            } else {
                height = LIZ;
            }
            boolean z = false;
            if (recyclerView != null) {
                iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
            } else {
                iComputeVerticalScrollOffset = 0;
            }
            final int i = (((int) LIZJ) + height) - iComputeVerticalScrollOffset;
            final ALambdaS91S0201000_46 aLambdaS91S0201000_46 = new ALambdaS91S0201000_46(view, recyclerView, height, 6);
            if (i > 0) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt((int) LIZJ, 0);
                valueAnimatorOfInt.setDuration(30L);
                valueAnimatorOfInt.addUpdateListener(new AUListenerS193S0100000_6(recyclerView, 12));
                valueAnimatorOfInt.start();
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.045c
                    public DelegateAnimatorListener _d_p;
                    public final /* synthetic */ Animator.AnimatorListener a;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator p0) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        this.a.onAnimationCancel(p0);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator p0) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        this.a.onAnimationRepeat(p0);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator p0) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        this.a.onAnimationStart(p0);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        layoutParams.height = view.getHeight() + iComputeVerticalScrollOffset;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                        recyclerView.scrollBy(0, -iComputeVerticalScrollOffset);
                        final View view2 = view;
                        final int i2 = i;
                        final Function1<Boolean, Unit> function1 = aLambdaS91S0201000_46;
                        TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.03Zn
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int height2 = view2.getHeight();
                                ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(height2, height2 + i2);
                                View view3 = view2;
                                final Function1<Boolean, Unit> function12 = function1;
                                valueAnimatorOfInt2.setDuration(300L);
                                valueAnimatorOfInt2.addUpdateListener(new AUListenerS189S0100000_1(view3, 206));
                                Intrinsics.checkNotNull(valueAnimatorOfInt2);
                                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt2, new Animator.AnimatorListener() { // from class: X.03Zo
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animator) {
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator animator) {
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animator) {
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animator) {
                                        function12.invoke(Boolean.FALSE);
                                    }
                                });
                                valueAnimatorOfInt2.start();
                            }
                        });
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(Animator.AnimatorListener.class.getClassLoader(), new Class[]{Animator.AnimatorListener.class}, C2203701B6n.a);
                        if (objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance != null) {
                            this.a = (Animator.AnimatorListener) objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type android.animation.Animator.AnimatorListener");
                    }
                });
            } else {
                aLambdaS91S0201000_46.invoke(Boolean.TRUE);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("normalizeListHeight: ");
            sb.append(false);
            sb.append(' ');
            if (recyclerView == null) {
                z = true;
            }
            sb.append(z);
            sb.append(' ');
            sb.append(height);
            StringBuilderCache.release(sb);
        }
    }
}
