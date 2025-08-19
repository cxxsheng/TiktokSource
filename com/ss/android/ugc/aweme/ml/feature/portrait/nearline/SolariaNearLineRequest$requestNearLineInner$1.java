package com.ss.android.ugc.aweme.ml.feature.portrait.nearline;

import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequest$requestNearLineInner$1", f = "SolariaNearLineRequest.kt", i = {0, 1}, l = {48, 49}, m = "invokeSuspend", n = {"$this$flow", "result"}, s = {"L$0", "L$0"})
/* loaded from: classes54.dex */
public final class SolariaNearLineRequest$requestNearLineInner$1 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends JsonObject>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SolariaNearLineRequestBody $body;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SolariaNearLineRequest$requestNearLineInner$1(SolariaNearLineRequestBody solariaNearLineRequestBody, Continuation<? super SolariaNearLineRequest$requestNearLineInner$1> continuation) {
        super(2, continuation);
        this.$body = solariaNearLineRequestBody;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SolariaNearLineRequest$requestNearLineInner$1 solariaNearLineRequest$requestNearLineInner$1 = new SolariaNearLineRequest$requestNearLineInner$1(this.$body, continuation);
        solariaNearLineRequest$requestNearLineInner$1.L$0 = obj;
        return solariaNearLineRequest$requestNearLineInner$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends JsonObject>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Result<JsonObject>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Result<JsonObject>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 2
            r3 = 1
            if (r0 == 0) goto L38
            if (r0 == r3) goto L4e
            if (r0 != r4) goto L6a
            java.lang.Object r1 = r6.L$0
            kotlin.ResultKt.throwOnFailure(r7)
        L13:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "requestNearLine end success:"
            r2.append(r0)
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r1)
            r2.append(r0)
            java.lang.String r0 = " result:"
            r2.append(r0)
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L2f
            r1 = 0
        L2f:
            r2.append(r1)
            com.bytedance.memoryx.StringBuilderCache.release(r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r2 = r6.L$0
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequest r1 = com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequest.LIZ
            com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequestBody r0 = r6.$body
            r6.L$0 = r2
            r6.label = r3
            java.lang.Object r1 = r1.LIZ(r0, r6)
            if (r1 != r5) goto L5b
            return r5
        L4e:
            java.lang.Object r2 = r6.L$0
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r1 = r7.m1875unboximpl()
        L5b:
            kotlin.Result r0 = kotlin.Result.m1865boximpl(r1)
            r6.L$0 = r1
            r6.label = r4
            java.lang.Object r0 = r2.emit(r0, r6)
            if (r0 != r5) goto L13
            return r5
        L6a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequest$requestNearLineInner$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
