package com.ss.android.ugc.aweme.shortvideo.infini.draft;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.infini.draft.CreationDataDraftExtKt$createTempDraftForSaveLocal$2$1$1", f = "CreationDataDraftExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CreationDataDraftExtKt$createTempDraftForSaveLocal$2$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public CreationDataDraftExtKt$createTempDraftForSaveLocal$2$1$1(Continuation<? super CreationDataDraftExtKt$createTempDraftForSaveLocal$2$1$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CreationDataDraftExtKt$createTempDraftForSaveLocal$2$1$1 creationDataDraftExtKt$createTempDraftForSaveLocal$2$1$1 = new CreationDataDraftExtKt$createTempDraftForSaveLocal$2$1$1(continuation);
        creationDataDraftExtKt$createTempDraftForSaveLocal$2$1$1.L$0 = obj;
        return creationDataDraftExtKt$createTempDraftForSaveLocal$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AwemeDraft awemeDraft, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(awemeDraft, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ((AwemeDraft) this.L$0).LLLLLLZ(52);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
