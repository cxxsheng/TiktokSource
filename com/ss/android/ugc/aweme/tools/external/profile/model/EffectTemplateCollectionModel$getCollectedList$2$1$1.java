package com.ss.android.ugc.aweme.tools.external.profile.model;

import X.C0G9Z;
import X.C423110Gbi;
import com.ss.android.ugc.aweme.inspire.model.CollectScene;
import com.ss.android.ugc.aweme.inspire.model.InspireListResponse;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.external.profile.model.EffectTemplateCollectionModel$getCollectedList$2$1$1", f = "EffectTemplateCollectionModel.kt", i = {}, l = {179}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EffectTemplateCollectionModel$getCollectedList$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<InspireListResponse> $cont;
    public final /* synthetic */ int $count;
    public final /* synthetic */ long $cursor;
    public final /* synthetic */ IExternalService $this_execute;
    public int label;
    public final /* synthetic */ C423110Gbi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EffectTemplateCollectionModel$getCollectedList$2$1$1(IExternalService iExternalService, long j, int i, C423110Gbi c423110Gbi, CancellableContinuation<? super InspireListResponse> cancellableContinuation, Continuation<? super EffectTemplateCollectionModel$getCollectedList$2$1$1> continuation) {
        super(2, continuation);
        this.$this_execute = iExternalService;
        this.$cursor = j;
        this.$count = i;
        this.this$0 = c423110Gbi;
        this.$cont = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EffectTemplateCollectionModel$getCollectedList$2$1$1(this.$this_execute, this.$cursor, this.$count, this.this$0, this.$cont, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
            C0G9Z c0g9zCreativeCollectService = this.$this_execute.creativeCollectService();
            long j = this.$cursor;
            int i2 = this.$count;
            CollectScene collectScene = CollectScene.PROFILE_COLLECT_TAB;
            String str = this.this$0.getmSecUid();
            this.label = 1;
            obj = c0g9zCreativeCollectService.getCollectedList(j, i2, collectScene, "", null, str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        CancellableContinuation<InspireListResponse> cancellableContinuation = this.$cont;
        Result.m1866constructorimpl(obj);
        cancellableContinuation.resumeWith(obj);
        return Unit.INSTANCE;
    }
}
