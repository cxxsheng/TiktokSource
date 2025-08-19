package com.ss.android.ugc.aweme.payment.request;

import X.C0GGM;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.request.PlayletGoldTaskRequest$getGoldTaskRequest$2", f = "PlayletGoldTaskRequest.kt", i = {}, l = {BaseNotice.CREATOR, 64, 64}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PlayletGoldTaskRequest$getGoldTaskRequest$2 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends C0GGM>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $enterFrom;
    public final /* synthetic */ int $inspireType;
    public final /* synthetic */ String $scene;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletGoldTaskRequest$getGoldTaskRequest$2(String str, String str2, int i, Continuation<? super PlayletGoldTaskRequest$getGoldTaskRequest$2> continuation) {
        super(2, continuation);
        this.$enterFrom = str;
        this.$scene = str2;
        this.$inspireType = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayletGoldTaskRequest$getGoldTaskRequest$2 playletGoldTaskRequest$getGoldTaskRequest$2 = new PlayletGoldTaskRequest$getGoldTaskRequest$2(this.$enterFrom, this.$scene, this.$inspireType, continuation);
        playletGoldTaskRequest$getGoldTaskRequest$2.L$0 = obj;
        return playletGoldTaskRequest$getGoldTaskRequest$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends C0GGM>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Result<C0GGM>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Result<C0GGM>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006f A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r6 = 3
            r7 = 2
            r2 = 1
            if (r0 == 0) goto L19
            if (r0 == r2) goto La5
            if (r0 == r7) goto L52
            if (r0 == r6) goto La5
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L19:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r5 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
            java.lang.String r0 = r8.$enterFrom
            if (r0 == 0) goto L70
            int r0 = r0.length()
            if (r0 == 0) goto L70
            java.lang.String r0 = r8.$scene
            if (r0 == 0) goto L70
            int r0 = r0.length()
            if (r0 == 0) goto L70
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.payment.request.PlayletGoldTaskRequest.LIZ
            java.lang.Object r3 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            com.ss.android.ugc.aweme.payment.request.PlayletGoldTaskAPI r3 = (com.ss.android.ugc.aweme.payment.request.PlayletGoldTaskAPI) r3
            java.lang.String r2 = r8.$enterFrom
            int r1 = r8.$inspireType
            java.lang.String r0 = r8.$scene
            r8.L$0 = r5
            r8.label = r7
            java.lang.Object r9 = r3.getTaskConfig(r2, r1, r0, r8)
            if (r9 != r4) goto L59
            return r4
        L52:
            java.lang.Object r5 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
            kotlin.ResultKt.throwOnFailure(r9)
        L59:
            X.0GAR r9 = (X.C0GAR) r9
            X.0GGM r0 = r9.LIZ
            kotlin.Result.m1866constructorimpl(r0)
            kotlin.Result r1 = kotlin.Result.m1865boximpl(r0)
            r0 = 0
            r8.L$0 = r0
            r8.label = r6
            java.lang.Object r0 = r5.emit(r1, r8)
            if (r0 != r4) goto La8
            return r4
        L70:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "enterFrom = "
            r1.append(r0)
            java.lang.String r0 = r8.$enterFrom
            r1.append(r0)
            java.lang.String r0 = " scene = "
            r1.append(r0)
            java.lang.String r0 = r8.$scene
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.<init>(r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r3)
            kotlin.Result.m1866constructorimpl(r0)
            kotlin.Result r0 = kotlin.Result.m1865boximpl(r0)
            r8.label = r2
            java.lang.Object r0 = r5.emit(r0, r8)
            if (r0 != r4) goto La8
            return r4
        La5:
            kotlin.ResultKt.throwOnFailure(r9)
        La8:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.request.PlayletGoldTaskRequest$getGoldTaskRequest$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
