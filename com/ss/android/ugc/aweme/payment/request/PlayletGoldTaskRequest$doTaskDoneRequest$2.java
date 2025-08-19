package com.ss.android.ugc.aweme.payment.request;

import X.C0GGN;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.request.PlayletGoldTaskRequest$doTaskDoneRequest$2", f = "PlayletGoldTaskRequest.kt", i = {1}, l = {81, 90, 92, 94}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class PlayletGoldTaskRequest$doTaskDoneRequest$2 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends C0GGN>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $enterFrom;
    public final /* synthetic */ int $inspireType;
    public final /* synthetic */ String $reqUniqueId;
    public final /* synthetic */ String $scene;
    public final /* synthetic */ Integer $taskId;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletGoldTaskRequest$doTaskDoneRequest$2(String str, String str2, String str3, int i, Integer num, Continuation<? super PlayletGoldTaskRequest$doTaskDoneRequest$2> continuation) {
        super(2, continuation);
        this.$enterFrom = str;
        this.$scene = str2;
        this.$reqUniqueId = str3;
        this.$inspireType = i;
        this.$taskId = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayletGoldTaskRequest$doTaskDoneRequest$2 playletGoldTaskRequest$doTaskDoneRequest$2 = new PlayletGoldTaskRequest$doTaskDoneRequest$2(this.$enterFrom, this.$scene, this.$reqUniqueId, this.$inspireType, this.$taskId, continuation);
        playletGoldTaskRequest$doTaskDoneRequest$2.L$0 = obj;
        return playletGoldTaskRequest$doTaskDoneRequest$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends C0GGN>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Result<C0GGN>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Result<C0GGN>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ab  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.request.PlayletGoldTaskRequest$doTaskDoneRequest$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
