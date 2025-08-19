package com.ss.android.ugc.aweme.face2face.v2;

import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.face2face.v2.F2FFragmentV2;
import com.ss.android.ugc.aweme.face2face.v2.PageState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import t.TimonTransmit;

@DebugMetadata(c = "com.ss.android.ugc.aweme.face2face.v2.F2FFragmentV2$observePageState$1", f = "F2FFragmentV2.kt", i = {}, l = {274}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class F2FFragmentV2$observePageState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ F2FFragmentV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2FFragmentV2$observePageState$1(F2FFragmentV2 f2FFragmentV2, Continuation<? super F2FFragmentV2$observePageState$1> continuation) {
        super(2, continuation);
        this.this$0 = f2FFragmentV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new F2FFragmentV2$observePageState$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            StateFlow<PageState> stateFlow = this.this$0.getVm().l;
            final F2FFragmentV2 f2FFragmentV2 = this.this$0;
            FlowCollector<? super PageState> flowCollector = new FlowCollector() { // from class: X.0lPa
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    PageState pageState = (PageState) obj2;
                    int i2 = C1361000lPb.LIZ[pageState.ordinal()];
                    if (i2 != 1) {
                        String str = "朋友进入抖一抖后，你可以分享视频给 Ta";
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 == 4) {
                                    TextView textViewXV = f2FFragmentV2.xV();
                                    if (textViewXV != null) {
                                        textViewXV.setVisibility(0);
                                    }
                                    View view = (View) f2FFragmentV2.f.getValue();
                                    if (view != null) {
                                        view.setVisibility(0);
                                    }
                                    View view2 = (View) f2FFragmentV2.h.getValue();
                                    if (view2 != null) {
                                        view2.setVisibility(8);
                                    }
                                    final F2FFragmentV2 f2FFragmentV22 = f2FFragmentV2;
                                    f2FFragmentV22.getClass();
                                    if (ArraysKt___ArraysKt.contains(new PageState[]{PageState.LOADING, PageState.LONG_TIME_LOADING}, f2FFragmentV22.r)) {
                                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(f2FFragmentV22, 57));
                                        valueAnimatorOfFloat.setDuration(250L);
                                        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                                        Intrinsics.checkNotNull(valueAnimatorOfFloat);
                                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0lHB
                                            public DelegateAnimatorListener _d_p;

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationCancel(Animator animator) {
                                                Intrinsics.checkNotNullParameter(animator, "animator");
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationRepeat(Animator animator) {
                                                Intrinsics.checkNotNullParameter(animator, "animator");
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationStart(Animator animator) {
                                                Intrinsics.checkNotNullParameter(animator, "animator");
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationEnd(Animator animator) {
                                                Intrinsics.checkNotNullParameter(animator, "animator");
                                                LottieAnimationView lottieAnimationViewWV = f2FFragmentV22.wV();
                                                if (lottieAnimationViewWV != null) {
                                                    lottieAnimationViewWV.setVisibility(8);
                                                }
                                                View view3 = (View) f2FFragmentV22.d.getValue();
                                                if (view3 != null) {
                                                    view3.setAlpha(0.0f);
                                                }
                                            }
                                        });
                                        valueAnimatorOfFloat.start();
                                    } else {
                                        LottieAnimationView lottieAnimationViewWV = f2FFragmentV22.wV();
                                        if (lottieAnimationViewWV != null) {
                                            lottieAnimationViewWV.setVisibility(8);
                                        }
                                        View view3 = (View) f2FFragmentV22.d.getValue();
                                        if (view3 != null) {
                                            view3.setAlpha(0.0f);
                                        }
                                    }
                                    View view4 = (View) f2FFragmentV2.g.getValue();
                                    if (view4 != null) {
                                        view4.setVisibility(0);
                                    }
                                    View view5 = (View) f2FFragmentV2.u.getValue();
                                    if (view5 != null) {
                                        view5.setVisibility(0);
                                    }
                                } else {
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else {
                                TextView textViewXV2 = f2FFragmentV2.xV();
                                if (textViewXV2 != null) {
                                    String strLJIIIZ = C0W6H.LIZIZ().LJIIIZ();
                                    if (strLJIIIZ != null && strLJIIIZ.length() > 0) {
                                        str = strLJIIIZ;
                                    }
                                    textViewXV2.setText(str);
                                }
                                View view6 = (View) f2FFragmentV2.f.getValue();
                                if (view6 != null) {
                                    view6.setVisibility(0);
                                }
                                f2FFragmentV2.s = true;
                            }
                        } else {
                            TextView textViewXV3 = f2FFragmentV2.xV();
                            if (textViewXV3 != null) {
                                String strLIZLLL = C0W6H.LIZIZ().LIZLLL();
                                if (strLIZLLL != null && strLIZLLL.length() > 0) {
                                    str = strLIZLLL;
                                }
                                textViewXV3.setText(str);
                            }
                            TextView textViewXV4 = f2FFragmentV2.xV();
                            if (textViewXV4 != null) {
                                textViewXV4.setVisibility(0);
                            }
                            View view7 = (View) f2FFragmentV2.f.getValue();
                            if (view7 != null) {
                                view7.setVisibility(0);
                            }
                            View view8 = (View) f2FFragmentV2.h.getValue();
                            if (view8 != null) {
                                view8.setVisibility(8);
                            }
                            LottieAnimationView lottieAnimationViewWV2 = f2FFragmentV2.wV();
                            if (lottieAnimationViewWV2 != null) {
                                lottieAnimationViewWV2.setVisibility(0);
                            }
                            View view9 = (View) f2FFragmentV2.d.getValue();
                            if (view9 != null) {
                                view9.setAlpha(1.0f);
                            }
                            LottieAnimationView lottieAnimationViewWV3 = f2FFragmentV2.wV();
                            if (lottieAnimationViewWV3 != null) {
                                lottieAnimationViewWV3.setAlpha(1.0f);
                            }
                            View view10 = (View) f2FFragmentV2.g.getValue();
                            if (view10 != null) {
                                view10.setVisibility(0);
                            }
                            TextView textViewVV = f2FFragmentV2.vV();
                            if (textViewVV != null) {
                                textViewVV.setVisibility(8);
                            }
                            View view11 = (View) f2FFragmentV2.u.getValue();
                            if (view11 != null) {
                                view11.setVisibility(8);
                            }
                            f2FFragmentV2.s = true;
                        }
                    } else {
                        TextView textViewXV5 = f2FFragmentV2.xV();
                        if (textViewXV5 != null) {
                            textViewXV5.setVisibility(8);
                        }
                        View view12 = (View) f2FFragmentV2.f.getValue();
                        if (view12 != null) {
                            view12.setVisibility(8);
                        }
                        View view13 = (View) f2FFragmentV2.h.getValue();
                        if (view13 != null) {
                            view13.setVisibility(0);
                        }
                        LottieAnimationView lottieAnimationViewWV4 = f2FFragmentV2.wV();
                        if (lottieAnimationViewWV4 != null) {
                            lottieAnimationViewWV4.setVisibility(8);
                        }
                        View view14 = (View) f2FFragmentV2.d.getValue();
                        if (view14 != null) {
                            view14.setAlpha(0.0f);
                        }
                        View view15 = (View) f2FFragmentV2.g.getValue();
                        if (view15 != null) {
                            view15.setVisibility(8);
                        }
                        TextView textViewVV2 = f2FFragmentV2.vV();
                        if (textViewVV2 != null) {
                            textViewVV2.setVisibility(8);
                        }
                        View view16 = (View) f2FFragmentV2.u.getValue();
                        if (view16 != null) {
                            view16.setVisibility(8);
                        }
                        f2FFragmentV2.s = true;
                    }
                    f2FFragmentV2.r = pageState;
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (stateFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
