package io.github.alexzhirkevich.compottie;

import X.C0EVB;
import X.C0FOV;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "io.github.alexzhirkevich.compottie.LottieComposition$loadFonts$2", f = "LottieComposition.kt", i = {}, l = {283}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LottieComposition$loadFonts$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends C0FOV>>, Object> {
    public final /* synthetic */ C0EVB $fontManager;
    public Object L$0;
    public int label;
    public final /* synthetic */ LottieComposition this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieComposition$loadFonts$2(LottieComposition lottieComposition, C0EVB c0evb, Continuation<? super LottieComposition$loadFonts$2> continuation) {
        super(2, continuation);
        this.this$0 = lottieComposition;
        this.$fontManager = c0evb;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LottieComposition$loadFonts$2(this.this$0, this.$fontManager, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, ? extends C0FOV>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map<String, C0FOV> map;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                map = (Map) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            LottieComposition lottieComposition = this.this$0;
            map = lottieComposition.LJIIIZ;
            C0EVB c0evb = this.$fontManager;
            this.L$0 = map;
            this.label = 1;
            lottieComposition.getClass();
            obj = CoroutineScopeKt.coroutineScope(new LottieComposition$loadFontsInternal$2(lottieComposition, c0evb, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return MapsKt__MapsKt.plus(map, (Map) obj);
    }
}
