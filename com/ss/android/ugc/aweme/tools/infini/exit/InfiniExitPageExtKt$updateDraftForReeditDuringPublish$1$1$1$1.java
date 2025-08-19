package com.ss.android.ugc.aweme.tools.infini.exit;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.exit.InfiniExitPageExtKt$updateDraftForReeditDuringPublish$1$1$1$1", f = "InfiniExitPageExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class InfiniExitPageExtKt$updateDraftForReeditDuringPublish$1$1$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public InfiniExitPageExtKt$updateDraftForReeditDuringPublish$1$1$1$1(Continuation<? super InfiniExitPageExtKt$updateDraftForReeditDuringPublish$1$1$1$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InfiniExitPageExtKt$updateDraftForReeditDuringPublish$1$1$1$1 infiniExitPageExtKt$updateDraftForReeditDuringPublish$1$1$1$1 = new InfiniExitPageExtKt$updateDraftForReeditDuringPublish$1$1$1$1(continuation);
        infiniExitPageExtKt$updateDraftForReeditDuringPublish$1$1$1$1.L$0 = obj;
        return infiniExitPageExtKt$updateDraftForReeditDuringPublish$1$1$1$1;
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
            ((AwemeDraft) this.L$0).LLLLLLZ(57);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
