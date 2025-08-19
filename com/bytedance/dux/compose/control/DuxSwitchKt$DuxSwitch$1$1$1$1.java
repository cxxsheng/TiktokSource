package com.bytedance.dux.compose.control;

import X.C373210EdQ;
import X.C386070EyA;
import androidx.compose.animation.core.Animatable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.dux.compose.control.DuxSwitchKt$DuxSwitch$1$1$1$1", f = "DuxSwitch.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DuxSwitchKt$DuxSwitch$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Animatable<Float, C373210EdQ> $offset;
    public final /* synthetic */ float $targetValue;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxSwitchKt$DuxSwitch$1$1$1$1(Animatable<Float, C373210EdQ> animatable, float f, Continuation<? super DuxSwitchKt$DuxSwitch$1$1$1$1> continuation) {
        super(2, continuation);
        this.$offset = animatable;
        this.$targetValue = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DuxSwitchKt$DuxSwitch$1$1$1$1(this.$offset, this.$targetValue, continuation);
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
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Animatable<Float, C373210EdQ> animatable = this.$offset;
            Float fBoxFloat = Boxing.boxFloat(this.$targetValue);
            C386070EyA<Float> c386070EyA = DuxSwitchKt.LJFF;
            this.label = 1;
            if (Animatable.LIZ(animatable, fBoxFloat, c386070EyA, null, this, 12) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
