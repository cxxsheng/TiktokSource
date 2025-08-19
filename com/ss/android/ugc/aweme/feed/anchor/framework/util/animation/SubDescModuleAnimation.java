package com.ss.android.ugc.aweme.feed.anchor.framework.util.animation;

import X.AbstractC21640019fn;
import X.C21640219fp;
import X.C21641119fy;
import X.C21641219fz;
import Y.AUListenerS0S0202000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorAnimationOpt;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.TemplateAnchorLineHeightAdapt;
import com.ss.android.ugc.aweme.feed.anchor.framework.util.animation.SubDescModuleAnimation;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.AnchorTextStyle;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class SubDescModuleAnimation extends AbstractC21640019fn {
    public final ModuleTypeEnum LJ = ModuleTypeEnum.SubDesc;
    public final long LJFF = 320;
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS342S0000000_44.get$arr$(484));

    @Override // X.AbstractC21640019fn
    public final long LIZIZ() {
        return this.LJFF;
    }

    @Override // X.AbstractC21640019fn
    public final ModuleTypeEnum LIZJ() {
        return this.LJ;
    }

    @Override // X.AbstractC21640019fn
    public final void LIZLLL(View view, View... views) {
        View view2;
        Intrinsics.checkNotNullParameter(views, "views");
        C21641119fy c21641119fy = this.LIZ;
        if (c21641119fy != null && c21641119fy.LIZIZ && c21641119fy.LIZJ != StrategyTypeEnum.NUll) {
            if (views.length == 0) {
                view2 = null;
            } else {
                view2 = views[0];
            }
            if (view != null && view2 != null) {
                C21640219fp.LIZJ(8, view);
                C21640219fp.LIZJ(8, view2);
                C21641219fz.LIZ("SubDescModule subDescView gone");
            }
        }
    }

    @Override // X.AbstractC21640019fn
    public final void LJ(final View view, final View view2, long j, final View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        if (views.length < 2) {
            return;
        }
        final View view3 = views[1];
        if (view != null && view2 != null && view3 != null) {
            this.LIZIZ = new Runnable() { // from class: X.19fl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TextView textView;
                    TextView textView2;
                    CharSequence text;
                    int iLIZIZ;
                    int iLIZ;
                    View view4 = view3;
                    CharSequence text2 = null;
                    final TextView textView3 = null;
                    text2 = null;
                    if ((view4 instanceof TextView) && (textView2 = (TextView) view4) != null && (text = textView2.getText()) != null && !StringsKt__StringsKt.isBlank(text)) {
                        if (view3.getVisibility() == 0) {
                            C21641219fz.LJ("SubDescModule subDescText.isVisible return");
                            return;
                        }
                        final SubDescModuleAnimation subDescModuleAnimation = this;
                        final View rootView = view;
                        final View childModuleView = view2;
                        View[] viewArr = views;
                        View[] views2 = (View[]) Arrays.copyOf(viewArr, viewArr.length);
                        subDescModuleAnimation.getClass();
                        Intrinsics.checkNotNullParameter(rootView, "rootView");
                        Intrinsics.checkNotNullParameter(childModuleView, "childModuleView");
                        Intrinsics.checkNotNullParameter(views2, "views");
                        View view5 = views2[0];
                        View view6 = views2[1];
                        if (view6 instanceof TextView) {
                            textView3 = (TextView) view6;
                        }
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        if (valueAnimatorOfFloat != null) {
                            valueAnimatorOfFloat.setDuration(320L);
                            valueAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.0f, 0.4f, 0.2f, 1.0f));
                        }
                        if (view5 != null) {
                            iLIZIZ = view5.getMeasuredHeight();
                        } else {
                            AnchorTextStyle anchorTextStyle = C21640119fo.LIZ;
                            iLIZIZ = C21640119fo.LIZIZ((InterfaceC987230bgk) subDescModuleAnimation.LJI.getValue());
                        }
                        Lazy lazy = TemplateAnchorLineHeightAdapt.LIZ;
                        int dpInt = iLIZIZ + (UtilityKotlinExtentionsKt.getDpInt(TemplateAnchorLineHeightAdapt.LIZ((InterfaceC987230bgk) subDescModuleAnimation.LJI.getValue())) * 2);
                        if (textView3 != null) {
                            iLIZ = (int) textView3.getTextSize();
                        } else {
                            AnchorTextStyle anchorTextStyle2 = C21640119fo.LIZ;
                            iLIZ = C21640119fo.LIZ((InterfaceC987230bgk) subDescModuleAnimation.LJI.getValue());
                        }
                        int dpInt2 = UtilityKotlinExtentionsKt.getDpInt(4) + UtilityKotlinExtentionsKt.getDpInt(TemplateAnchorLineHeightAdapt.LIZIZ((InterfaceC987230bgk) subDescModuleAnimation.LJI.getValue())) + iLIZ;
                        if (valueAnimatorOfFloat != null) {
                            valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0202000_1(dpInt, childModuleView, dpInt2, rootView, 4));
                            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.19fv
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
                                    C21640219fp.LIZJ(0, childModuleView);
                                    TextView textView4 = textView3;
                                    if (textView4 != null) {
                                        C21640219fp.LIZJ(0, textView4);
                                    }
                                    subDescModuleAnimation.LJIIIIZZ(animation);
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    if (((Boolean) FeedAnchorAnimationOpt.LIZ.getValue()).booleanValue()) {
                                        rootView.getLayoutParams().height = -2;
                                    }
                                    subDescModuleAnimation.LJII(animation);
                                }
                            });
                        }
                        Intrinsics.checkNotNull(valueAnimatorOfFloat);
                        subDescModuleAnimation.LIZJ = valueAnimatorOfFloat;
                        Animator animator = this.LIZJ;
                        if (animator != null) {
                            animator.start();
                            return;
                        }
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SubDescModule ");
                    View view7 = view3;
                    if ((view7 instanceof TextView) && (textView = (TextView) view7) != null) {
                        text2 = textView.getText();
                    }
                    sb.append((Object) text2);
                    C21641219fz.LJ(StringBuilderCache.release(sb));
                }
            };
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SubDescModule start delay ");
            sb.append(j);
            sb.append(" @");
            sb.append(this.LIZIZ);
            C21641219fz.LIZ(StringBuilderCache.release(sb));
            TimonTransmit.android_view_View_postDelayed(view, this.LIZIZ, j);
        }
    }
}
