package com.ss.android.ugc.aweme.tools.external.profile.model;

import X.C423110Gbi;
import com.ss.android.ugc.aweme.inspire.model.InspireListResponse;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS3S0201100_9;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.external.profile.model.EffectTemplateCollectionModel$requestListInfo$1$response$1", f = "EffectTemplateCollectionModel.kt", i = {}, l = {164}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EffectTemplateCollectionModel$requestListInfo$1$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InspireListResponse>, Object> {
    public final /* synthetic */ int $count;
    public final /* synthetic */ long $cursor;
    public int label;
    public final /* synthetic */ C423110Gbi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectTemplateCollectionModel$requestListInfo$1$response$1(C423110Gbi c423110Gbi, long j, int i, Continuation<? super EffectTemplateCollectionModel$requestListInfo$1$response$1> continuation) {
        super(2, continuation);
        this.this$0 = c423110Gbi;
        this.$cursor = j;
        this.$count = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EffectTemplateCollectionModel$requestListInfo$1$response$1(this.this$0, this.$cursor, this.$count, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InspireListResponse> continuation) {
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
            C423110Gbi c423110Gbi = this.this$0;
            long j = this.$cursor;
            int i2 = this.$count;
            this.label = 1;
            c423110Gbi.getClass();
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            IExternalService.Companion.asyncSpi(null).execute(new ALambdaS3S0201100_9(j, (long) i2, (int) c423110Gbi, (C423110Gbi) cancellableContinuationImpl, (CancellableContinuation<? super InspireListResponse>) 2));
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
