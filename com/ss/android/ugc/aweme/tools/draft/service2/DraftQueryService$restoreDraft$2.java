package com.ss.android.ugc.aweme.tools.draft.service2;

import X.C426340Ggv;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.services.external.draft.exception.DraftQueryException;
import com.ss.android.ugc.aweme.services.external.draft.model.RestoreRequest;
import com.ss.android.ugc.aweme.tools.draft.database.core.DraftQueryComponent;
import com.ss.android.ugc.aweme.tools.draft.database.core.DraftSaveComponent;
import com.ss.android.ugc.aweme.tools.draft.service.InfiniDraftService;
import kotlin.Result;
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

/* JADX INFO: Add missing generic type declarations: [T] */
@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.service2.DraftQueryService$restoreDraft$2", f = "DraftQueryService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DraftQueryService$restoreDraft$2<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends T>>, Object> {
    public final /* synthetic */ AwemeDraft $draft;
    public final /* synthetic */ RestoreRequest $request;
    public int label;
    public final /* synthetic */ DraftQueryService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftQueryService$restoreDraft$2(RestoreRequest restoreRequest, AwemeDraft awemeDraft, DraftQueryService draftQueryService, Continuation<? super DraftQueryService$restoreDraft$2> continuation) {
        super(2, continuation);
        this.$request = restoreRequest;
        this.$draft = awemeDraft;
        this.this$0 = draftQueryService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftQueryService$restoreDraft$2(this.$request, this.$draft, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends T>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            DraftLoadFrom restoreFrom = this.$request.getRestoreFrom();
            AwemeDraft awemeDraftQueryDraft = this.$draft;
            if (restoreFrom.getEditDraftFrom() == 0) {
                this.this$0.getClass();
                awemeDraftQueryDraft = DraftQueryComponent.LJFF.queryDraft(this.$draft.LIZIZ());
                if (awemeDraftQueryDraft == null) {
                    Object objCreateFailure2 = ResultKt.createFailure(new IllegalStateException("save creation draft failed"));
                    Result.m1866constructorimpl(objCreateFailure2);
                    return Result.m1865boximpl(objCreateFailure2);
                }
                this.this$0.getClass();
                DraftSaveComponent.LJFF.saveDraft(awemeDraftQueryDraft, (DraftVisibility) null);
            }
            C426340Ggv c426340GgvLIZIZ = InfiniDraftService.LIZ.LIZIZ(awemeDraftQueryDraft, restoreFrom);
            if (c426340GgvLIZIZ.LIZ == 0) {
                objCreateFailure = c426340GgvLIZIZ.LIZIZ;
                Intrinsics.checkNotNull(objCreateFailure, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.tools.draft.service2.DraftQueryService.restoreDraft");
                Result.m1866constructorimpl(objCreateFailure);
            } else {
                objCreateFailure = ResultKt.createFailure(new DraftQueryException(c426340GgvLIZIZ.LIZ, "check load draft failed"));
                Result.m1866constructorimpl(objCreateFailure);
            }
            return Result.m1865boximpl(objCreateFailure);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
