package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C0GFS;
import X.C0GGK;
import X.C1G59;
import X.C2268221DjV;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS8S3100000_9;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$updateDraftForPostProcess$2$1", f = "AICreationQueueServiceImpl.kt", i = {}, l = {1712}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AICreationQueueServiceImpl$updateDraftForPostProcess$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<AwemeDraft> $continuation;
    public final /* synthetic */ String $draftId;
    public final /* synthetic */ String $postFirstFramePath;
    public final /* synthetic */ Effect $postProcessEffect;
    public final /* synthetic */ String $postResultPath;
    public final /* synthetic */ String $postWatermarkResultPath;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AICreationQueueServiceImpl$updateDraftForPostProcess$2$1(String str, String str2, String str3, Effect effect, String str4, CancellableContinuation<? super AwemeDraft> cancellableContinuation, Continuation<? super AICreationQueueServiceImpl$updateDraftForPostProcess$2$1> continuation) {
        super(2, continuation);
        this.$draftId = str;
        this.$postResultPath = str2;
        this.$postWatermarkResultPath = str3;
        this.$postProcessEffect = effect;
        this.$postFirstFramePath = str4;
        this.$continuation = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationQueueServiceImpl$updateDraftForPostProcess$2$1(this.$draftId, this.$postResultPath, this.$postWatermarkResultPath, this.$postProcessEffect, this.$postFirstFramePath, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objMo962updateDraft0E7RQCE;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objMo962updateDraft0E7RQCE = ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C2268221DjV.LIZ().LJJLIIIJL();
            DraftSaveService draftSaveService = C0GGK.LIZIZ;
            String str = this.$draftId;
            SaveRequest saveRequestSave = SaveRequestKt.save(DraftSaveFrom.AI_CREATION_QUEUE, new ALambdaS8S3100000_9(this.$postResultPath, this.$postWatermarkResultPath, this.$postProcessEffect, this.$postFirstFramePath, 2));
            this.label = 1;
            objMo962updateDraft0E7RQCE = draftSaveService.mo962updateDraft0E7RQCE(str, saveRequestSave, this);
            if (objMo962updateDraft0E7RQCE == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str2 = this.$draftId;
        CancellableContinuation<AwemeDraft> cancellableContinuation = this.$continuation;
        if (Result.m1873isSuccessimpl(objMo962updateDraft0E7RQCE)) {
            C0GFS c0gfs = C0GFS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update draft async image ");
            sb.append(str2);
            sb.append(" success");
            C1G59.LJII(c0gfs, "ai_creation_async", StringBuilderCache.release(sb));
            Result.m1866constructorimpl(objMo962updateDraft0E7RQCE);
            cancellableContinuation.resumeWith(objMo962updateDraft0E7RQCE);
        }
        String str3 = this.$draftId;
        CancellableContinuation<AwemeDraft> cancellableContinuation2 = this.$continuation;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objMo962updateDraft0E7RQCE);
        if (thM1869exceptionOrNullimpl != null) {
            C0GFS c0gfs2 = C0GFS.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("update draft ");
            sb2.append(str3);
            sb2.append(" failed, error: ");
            sb2.append(thM1869exceptionOrNullimpl.getMessage());
            C1G59.LJII(c0gfs2, "ai_creation_async", StringBuilderCache.release(sb2));
            Result.m1866constructorimpl(null);
            cancellableContinuation2.resumeWith(null);
        }
        return Unit.INSTANCE;
    }
}
