package com.bytedance.dux.compose.capability;

import X.C373070EdC;
import X.InterfaceC373060EdB;
import androidx.core.view.MotionEventCompat;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.bytedance.dux.compose.capability.DuxLottieKt$DuxLottieAnimation$composition$1$1", f = "DuxLottie.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DuxLottieKt$DuxLottieAnimation$composition$1$1 extends SuspendLambda implements Function1<Continuation<? super InterfaceC373060EdB>, Object> {
    public final /* synthetic */ String $lottieAnimationResPath;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxLottieKt$DuxLottieAnimation$composition$1$1(String str, Continuation<? super DuxLottieKt$DuxLottieAnimation$composition$1$1> continuation) {
        super(1, continuation);
        this.$lottieAnimationResPath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new DuxLottieKt$DuxLottieAnimation$composition$1$1(this.$lottieAnimationResPath, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super InterfaceC373060EdB> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C373070EdC c373070EdC = InterfaceC373060EdB.LIZ;
            String str = this.$lottieAnimationResPath;
            this.label = 1;
            obj = DuxLottieKt.LIZIZ(c373070EdC, str, "files", new DuxLottieKt$ResourceString$2(null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
