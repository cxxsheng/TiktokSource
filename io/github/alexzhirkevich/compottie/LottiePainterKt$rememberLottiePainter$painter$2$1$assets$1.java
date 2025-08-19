package io.github.alexzhirkevich.compottie;

import X.C0EV8;
import io.github.alexzhirkevich.compottie.internal.assets.LottieAsset;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "io.github.alexzhirkevich.compottie.LottiePainterKt$rememberLottiePainter$painter$2$1$assets$1", f = "LottiePainter.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LottiePainterKt$rememberLottiePainter$painter$2$1$assets$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends LottieAsset>>, Object> {
    public final /* synthetic */ C0EV8 $assetsManager;
    public final /* synthetic */ LottieComposition $composition;
    public final /* synthetic */ boolean $copy;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottiePainterKt$rememberLottiePainter$painter$2$1$assets$1(LottieComposition lottieComposition, C0EV8 c0ev8, boolean z, Continuation<? super LottiePainterKt$rememberLottiePainter$painter$2$1$assets$1> continuation) {
        super(2, continuation);
        this.$composition = lottieComposition;
        this.$assetsManager = c0ev8;
        this.$copy = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LottiePainterKt$rememberLottiePainter$painter$2$1$assets$1(this.$composition, this.$assetsManager, this.$copy, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends LottieAsset>> continuation) {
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
            C0EV8 c0ev8 = this.$assetsManager;
            if (c0ev8 == null) {
                c0ev8 = new C0EV8() { // from class: X.0EV7
                    @Override // X.C0EV8
                    public final Object LIZ(C370480EXr c370480EXr, Continuation<? super C0EV6> continuation) {
                        return null;
                    }
                };
            }
            boolean z = this.$copy;
            this.label = 1;
            obj = lottieComposition.LIZIZ(c0ev8, z, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
