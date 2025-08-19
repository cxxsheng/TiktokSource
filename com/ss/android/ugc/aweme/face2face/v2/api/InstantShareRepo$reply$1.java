package com.ss.android.ugc.aweme.face2face.v2.api;

import X.C2331208y3;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.face2face.v2.api.model.InstantShareResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.face2face.v2.api.InstantShareRepo$reply$1", f = "InstantShareApi.kt", i = {}, l = {40, 40}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class InstantShareRepo$reply$1 extends SuspendLambda implements Function2<FlowCollector<? super InstantShareResponse>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C2331208y3 $params;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstantShareRepo$reply$1(C2331208y3 c2331208y3, Continuation<? super InstantShareRepo$reply$1> continuation) {
        super(2, continuation);
        this.$params = c2331208y3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InstantShareRepo$reply$1 instantShareRepo$reply$1 = new InstantShareRepo$reply$1(this.$params, continuation);
        instantShareRepo$reply$1.L$0 = obj;
        return instantShareRepo$reply$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super InstantShareResponse> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = this.L$1;
            flowCollector = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            flowCollector = (FlowCollector) this.L$0;
            obj2 = InstantShareRepo.LIZ;
            IInstantShareApi iInstantShareApi = InstantShareRepo.LIZIZ;
            C2331208y3 c2331208y3 = this.$params;
            String str = c2331208y3.LIZ;
            int i2 = c2331208y3.LIZIZ;
            this.L$0 = flowCollector;
            this.L$1 = obj2;
            this.label = 1;
            obj = iInstantShareApi.reply(str, i2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        BaseResponse baseResponse = (BaseResponse) obj;
        obj2.getClass();
        InstantShareRepo.LIZ(baseResponse);
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        if (flowCollector.emit(baseResponse, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
