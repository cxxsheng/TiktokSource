package com.ss.android.ugc.aweme.dylite_homepage_setting.setting;

import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.dylite_homepage_setting.setting.DyLiteHomePageSettingDialog$showLuckyBagPanel$1$3$2$onAnimationEnd$1", f = "DyLiteHomePageSettingDialog.kt", i = {}, l = {198, CameraPositionSearchWaitTime.DEFAULT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class DyLiteHomePageSettingDialog$showLuckyBagPanel$1$3$2$onAnimationEnd$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LottieAnimationView $this_apply;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DyLiteHomePageSettingDialog$showLuckyBagPanel$1$3$2$onAnimationEnd$1(LottieAnimationView lottieAnimationView, Continuation<? super DyLiteHomePageSettingDialog$showLuckyBagPanel$1$3$2$onAnimationEnd$1> continuation) {
        super(2, continuation);
        this.$this_apply = lottieAnimationView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DyLiteHomePageSettingDialog$showLuckyBagPanel$1$3$2$onAnimationEnd$1(this.$this_apply, continuation);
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
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    this.$this_apply.playAnimation();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.$this_apply.cancelAnimation();
            this.label = 1;
            if (DelayKt.delay(750L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.$this_apply.setProgress(0.0f);
        this.label = 2;
        if (DelayKt.delay(750L, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        this.$this_apply.playAnimation();
        return Unit.INSTANCE;
    }
}
