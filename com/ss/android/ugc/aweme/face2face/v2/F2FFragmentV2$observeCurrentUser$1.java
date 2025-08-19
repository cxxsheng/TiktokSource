package com.ss.android.ugc.aweme.face2face.v2;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.face2face.v2.F2FFragmentV2;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.face2face.v2.F2FFragmentV2$observeCurrentUser$1", f = "F2FFragmentV2.kt", i = {}, l = {345}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class F2FFragmentV2$observeCurrentUser$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ F2FFragmentV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2FFragmentV2$observeCurrentUser$1(F2FFragmentV2 f2FFragmentV2, Continuation<? super F2FFragmentV2$observeCurrentUser$1> continuation) {
        super(2, continuation);
        this.this$0 = f2FFragmentV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new F2FFragmentV2$observeCurrentUser$1(this.this$0, continuation);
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
            StateFlow<User> stateFlow = this.this$0.getVm().h;
            final F2FFragmentV2 f2FFragmentV2 = this.this$0;
            FlowCollector<? super User> flowCollector = new FlowCollector() { // from class: X.0Ll1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    User user = (User) obj2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("currentUser collect + ");
                    sb.append(user.getUid());
                    RelationLog.i("F2FFragmentV2", StringBuilderCache.release(sb));
                    TextView textViewVV = f2FFragmentV2.vV();
                    if (textViewVV != null) {
                        textViewVV.setText(UserNameUtils.LIZIZ(user, ""));
                    }
                    if (!Intrinsics.areEqual(user, f2FFragmentV2.getVm().f) && f2FFragmentV2.s) {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        final F2FFragmentV2 f2FFragmentV22 = f2FFragmentV2;
                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(f2FFragmentV22, 125));
                        valueAnimatorOfFloat.setDuration(500L);
                        valueAnimatorOfFloat.setStartDelay(250L);
                        valueAnimatorOfFloat.setInterpolator(new C1383480lzr());
                        Intrinsics.checkNotNull(valueAnimatorOfFloat);
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0Ll2
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                                TextView textViewVV2 = f2FFragmentV22.vV();
                                if (textViewVV2 != null) {
                                    textViewVV2.setVisibility(0);
                                }
                                TextView textViewVV3 = f2FFragmentV22.vV();
                                if (textViewVV3 != null) {
                                    textViewVV3.setAlpha(0.0f);
                                }
                                f2FFragmentV22.s = false;
                            }
                        });
                        valueAnimatorOfFloat.start();
                    }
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
