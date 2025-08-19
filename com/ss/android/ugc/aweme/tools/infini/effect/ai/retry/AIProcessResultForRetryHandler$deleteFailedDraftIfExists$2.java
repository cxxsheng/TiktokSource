package com.ss.android.ugc.aweme.tools.infini.effect.ai.retry;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.services.external.draft.IDraftDeleteService;
import com.ss.android.ugc.aweme.services.external.draft.IDraftQueryService;
import com.ss.android.ugc.aweme.services.external.draft.model.DeleteRequestKt;
import com.ss.android.ugc.aweme.services.external.draft.model.RestoreRequestKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.AIProcessResultForRetryHandler$deleteFailedDraftIfExists$2", f = "AIProcessResultForRetryHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIProcessResultForRetryHandler$deleteFailedDraftIfExists$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ String $oldDraftId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIProcessResultForRetryHandler$deleteFailedDraftIfExists$2(String str, Continuation<? super AIProcessResultForRetryHandler$deleteFailedDraftIfExists$2> continuation) {
        super(2, continuation);
        this.$oldDraftId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIProcessResultForRetryHandler$deleteFailedDraftIfExists$2(this.$oldDraftId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IAVDraftService iAVDraftServiceDraftService;
        IDraftQueryService queryService;
        AwemeDraft awemeDraftQueryDraft;
        IAVDraftService iAVDraftServiceDraftService2;
        IDraftDeleteService deleteService;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            IExternalService.Companion companion = IExternalService.Companion;
            IExternalService orNull = companion.getOrNull();
            Boolean boolBoxBoolean = null;
            if (orNull != null && (iAVDraftServiceDraftService = orNull.draftService()) != null && (queryService = iAVDraftServiceDraftService.getQueryService()) != null && (awemeDraftQueryDraft = queryService.queryDraft(this.$oldDraftId, RestoreRequestKt.restore(AFLambdaS362S0000000_9.get$arr$(522)))) != null) {
                IExternalService orNull2 = companion.getOrNull();
                if (orNull2 != null && (iAVDraftServiceDraftService2 = orNull2.draftService()) != null && (deleteService = iAVDraftServiceDraftService2.getDeleteService()) != null) {
                    boolBoxBoolean = Boxing.boxBoolean(deleteService.clean(awemeDraftQueryDraft, DeleteRequestKt.delete(AFLambdaS362S0000000_9.get$arr$(521))));
                }
                return Boxing.boxBoolean(Intrinsics.areEqual(boolBoxBoolean, Boxing.boxBoolean(true)));
            }
            return Boxing.boxBoolean(false);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
