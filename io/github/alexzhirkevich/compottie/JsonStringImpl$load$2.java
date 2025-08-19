package io.github.alexzhirkevich.compottie;

import X.C369560EUd;
import io.github.alexzhirkevich.compottie.internal.Animation;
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
import kotlinx.serialization.json.Json;

@DebugMetadata(c = "io.github.alexzhirkevich.compottie.JsonStringImpl$load$2", f = "LottieCompositionSpec.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class JsonStringImpl$load$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LottieComposition>, Object> {
    public final /* synthetic */ String $arg0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonStringImpl$load$2(String str, Continuation<? super JsonStringImpl$load$2> continuation) {
        super(2, continuation);
        this.$arg0 = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JsonStringImpl$load$2(this.$arg0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LottieComposition> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String json = this.$arg0;
            Intrinsics.checkNotNullParameter(json, "json");
            Json json2 = (Json) C369560EUd.LIZ.getValue();
            json2.getSerializersModule();
            return new LottieComposition((Animation) json2.decodeFromString(Animation.Companion.serializer(), json));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
