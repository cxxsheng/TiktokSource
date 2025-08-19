package com.bytedance.kmp.live.ug.livetab.skylight;

import X.C0EV9;
import X.C373210EdQ;
import X.C386030Ey6;
import X.C386050Ey8;
import X.C386080EyB;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.RepeatMode;
import androidx.core.view.MotionEventCompat;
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

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightUserComponentKt$LiveTabSkylightUserComponent$2$1", f = "LiveTabSkylightUserComponent.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_14, MotionEventCompat.AXIS_GENERIC_16}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LiveTabSkylightUserComponentKt$LiveTabSkylightUserComponent$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0EV9<Boolean> $animateState$delegate;
    public final /* synthetic */ Animatable<Float, C373210EdQ> $scale;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveTabSkylightUserComponentKt$LiveTabSkylightUserComponent$2$1(Animatable<Float, C373210EdQ> animatable, C0EV9<Boolean> c0ev9, Continuation<? super LiveTabSkylightUserComponentKt$LiveTabSkylightUserComponent$2$1> continuation) {
        super(2, continuation);
        this.$scale = animatable;
        this.$animateState$delegate = c0ev9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveTabSkylightUserComponentKt$LiveTabSkylightUserComponent$2$1(this.$scale, this.$animateState$delegate, continuation);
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
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            if (!this.$animateState$delegate.getValue().booleanValue()) {
                Animatable<Float, C373210EdQ> animatable = this.$scale;
                Float fBoxFloat = Boxing.boxFloat(0.0f);
                this.label = 1;
                if (animatable.LJ(fBoxFloat, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                Animatable<Float, C373210EdQ> animatable2 = this.$scale;
                Float fBoxFloat2 = Boxing.boxFloat(1.0f);
                C386080EyB c386080EyBLIZ = C386030Ey6.LIZ(C386030Ey6.LIZJ(1300, 0, C386050Ey8.LIZ, 2), RepeatMode.Restart, 4);
                this.label = 2;
                if (Animatable.LIZ(animatable2, fBoxFloat2, c386080EyBLIZ, null, this, 12) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
