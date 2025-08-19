package com.bytedance.ies.ugc.aweme.evil;

import X.C1868210ybg;
import com.bytedance.ies.ugc.aweme.script.core.FunctionToken;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.TempoScriptMethodModule$loadModule$1$invoke$1$1$1$1", f = "TempoScriptMethodModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class TempoScriptMethodModule$loadModule$1$invoke$$inlined$let$lambda$1$1$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ ALambdaS850S0100000_19 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempoScriptMethodModule$loadModule$1$invoke$$inlined$let$lambda$1$1$1(ALambdaS850S0100000_19 aLambdaS850S0100000_19, Continuation continuation) {
        super(1, continuation);
        this.this$0 = aLambdaS850S0100000_19;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new TempoScriptMethodModule$loadModule$1$invoke$$inlined$let$lambda$1$1$1(this.this$0, completion);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1868210ybg c1868210ybg = TempoScriptMethodModule.this.hostInfo;
            Object obj3 = null;
            if (c1868210ybg != null) {
                obj2 = c1868210ybg.LJFF;
            } else {
                obj2 = null;
            }
            if (!(obj2 instanceof Card)) {
                obj2 = null;
            }
            Card card = (Card) obj2;
            if (card != null && card.LJI()) {
                List args = ((TempoScriptMethodModule$loadModule$1$invoke$$inlined$let$lambda$1) this.this$0.l0).$args$inlined;
                Intrinsics.checkNotNullExpressionValue(args, "args");
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(args, 1);
                if (orNull instanceof FunctionToken) {
                    obj3 = orNull;
                }
                FunctionToken functionToken = (FunctionToken) obj3;
                if (functionToken != null) {
                    functionToken.invoke(new Object[0]);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
