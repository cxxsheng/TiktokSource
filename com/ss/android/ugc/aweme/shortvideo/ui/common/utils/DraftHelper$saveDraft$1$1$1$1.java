package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.utils.DraftHelper$saveDraft$1$1$1$1", f = "DraftHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class DraftHelper$saveDraft$1$1$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<AwemeDraft, Unit> $preSaveProcessor;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DraftHelper$saveDraft$1$1$1$1(Function1<? super AwemeDraft, Unit> function1, Continuation<? super DraftHelper$saveDraft$1$1$1$1> continuation) {
        super(2, continuation);
        this.$preSaveProcessor = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DraftHelper$saveDraft$1$1$1$1 draftHelper$saveDraft$1$1$1$1 = new DraftHelper$saveDraft$1$1$1$1(this.$preSaveProcessor, continuation);
        draftHelper$saveDraft$1$1$1$1.L$0 = obj;
        return draftHelper$saveDraft$1$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AwemeDraft awemeDraft, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(awemeDraft, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.$preSaveProcessor.invoke(this.L$0);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
