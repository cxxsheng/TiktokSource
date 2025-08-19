package io.github.alexzhirkevich.compottie;

import X.C0EVB;
import X.C0FOV;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "io.github.alexzhirkevich.compottie.LottiePainterKt$rememberLottiePainter$painter$2$1$fonts$1", f = "LottiePainter.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LottiePainterKt$rememberLottiePainter$painter$2$1$fonts$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends C0FOV>>, Object> {
    public final /* synthetic */ LottieComposition $composition;
    public final /* synthetic */ C0EVB $fontManager;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottiePainterKt$rememberLottiePainter$painter$2$1$fonts$1(LottieComposition lottieComposition, C0EVB c0evb, Continuation<? super LottiePainterKt$rememberLottiePainter$painter$2$1$fonts$1> continuation) {
        super(2, continuation);
        this.$composition = lottieComposition;
        this.$fontManager = c0evb;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LottiePainterKt$rememberLottiePainter$painter$2$1$fonts$1(this.$composition, this.$fontManager, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, ? extends C0FOV>> continuation) {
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
            LottieComposition lottieComposition = this.$composition;
            C0EVB c0evb = this.$fontManager;
            if (c0evb == null) {
                c0evb = new C0EVB() { // from class: X.0EVC
                    @Override // X.C0EVB
                    public final void LIZ() {
                    }
                };
            }
            this.label = 1;
            lottieComposition.getClass();
            obj = CoroutineScopeKt.coroutineScope(new LottieComposition$loadFonts$2(lottieComposition, c0evb, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
