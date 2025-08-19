package com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.tickle;

import X.C1725470utS;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.tickle.TickleAnimView$playEmojiBoomAnim$1", f = "TickleAnimView.kt", i = {}, l = {294}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class TickleAnimView$playEmojiBoomAnim$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ float $avatarCenterX;
    public final /* synthetic */ float $avatarCenterY;
    public final /* synthetic */ boolean $isLeft;
    public final /* synthetic */ LottieAnimationView $lottieView;
    public final /* synthetic */ C1725470utS $uiState;
    public int label;
    public final /* synthetic */ TickleAnimView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TickleAnimView$playEmojiBoomAnim$1(LottieAnimationView lottieAnimationView, C1725470utS c1725470utS, float f, float f2, TickleAnimView tickleAnimView, boolean z, Continuation<? super TickleAnimView$playEmojiBoomAnim$1> continuation) {
        super(2, continuation);
        this.$lottieView = lottieAnimationView;
        this.$uiState = c1725470utS;
        this.$avatarCenterX = f;
        this.$avatarCenterY = f2;
        this.this$0 = tickleAnimView;
        this.$isLeft = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TickleAnimView$playEmojiBoomAnim$1(this.$lottieView, this.$uiState, this.$avatarCenterX, this.$avatarCenterY, this.this$0, this.$isLeft, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String message = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            LottieAnimationView lottieAnimationView = this.$lottieView;
            C1725470utS c1725470utS = this.$uiState;
            this.label = 1;
            obj = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new TickleImageAssertDelegateKt$loadTickleLottieResource$2(c1725470utS, lottieAnimationView, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Pair pair = (Pair) obj;
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        Throwable runtimeException = (Throwable) pair.getSecond();
        if (zBooleanValue) {
            ViewExtensionsKt.LJIIIIZZ(this.$lottieView);
            if (this.$uiState.LJIIJJI == 0) {
                LottieAnimationView lottieAnimationView2 = this.$lottieView;
                float f = this.$avatarCenterX;
                int i2 = TickleAnimView.k;
                lottieAnimationView2.setX(f - (i2 / 2.0f));
                LottieAnimationView lottieAnimationView3 = this.$lottieView;
                float f2 = this.$avatarCenterY;
                int i3 = TickleAnimView.l;
                lottieAnimationView3.setY(f2 - (i3 / 2.0f));
                ViewExtensionKt.LJII(i2, i3, this.$lottieView);
                this.$lottieView.setScaleX(1.0f);
            } else {
                this.$lottieView.setX(0.0f);
                this.$lottieView.setY(this.$avatarCenterY - (TickleAnimView.l / 2.0f));
                int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(UIUtils.getScreenWidth(this.this$0.getContext()), TickleAnimView.f10462m);
                ViewExtensionKt.LJII(iCoerceAtMost, iCoerceAtMost, this.$lottieView);
                if (this.$isLeft) {
                    this.$lottieView.setScaleX(1.0f);
                } else {
                    this.$lottieView.setScaleX(-1.0f);
                }
            }
            LottieAnimationView lottieAnimationView4 = this.$lottieView;
            final LottieAnimationView lottieAnimationView5 = this.$lottieView;
            final TickleAnimView tickleAnimView = this.this$0;
            lottieAnimationView4.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0MEk
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    onAnimationEnd(animation);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ViewExtensionsKt.makeGone(lottieAnimationView5);
                    tickleAnimView.LIZIZ(0.0f, true);
                    Function0<Unit> function0 = tickleAnimView.g;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
            this.$lottieView.playAnimation();
        } else {
            Function0<Unit> function0 = this.this$0.g;
            if (function0 != null) {
                function0.invoke();
            }
            IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("playEmojiBoomAnim error ");
            if (runtimeException != null) {
                message = runtimeException.getMessage();
            }
            sb.append(message);
            String strRelease = StringBuilderCache.release(sb);
            if (runtimeException == null) {
                runtimeException = new RuntimeException("other");
            }
            IMLog2.LIZLLL(iMModuleTag, strRelease, runtimeException);
        }
        return Unit.INSTANCE;
    }
}
