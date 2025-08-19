package com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui;

import X.C0MDT;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransScanerKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.android.HandlerDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene$insertDescWrapList$1", f = "DraftTransActivity.kt", i = {}, l = {993, 994}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DraftTransDoingScene$insertDescWrapList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public DraftTransDoingScene$insertDescWrapList$1(Continuation<? super DraftTransDoingScene$insertDescWrapList$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftTransDoingScene$insertDescWrapList$1(continuation);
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
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = DraftTransScanerKt.LIZIZ(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AwemeDraft awemeDraft = (AwemeDraft) obj;
        if (awemeDraft != null) {
            HandlerDispatcher handlerDispatcher = C0MDT.LIZ;
            DraftTransDoingScene$insertDescWrapList$1$1$1 draftTransDoingScene$insertDescWrapList$1$1$1 = new DraftTransDoingScene$insertDescWrapList$1$1$1(awemeDraft, null);
            this.label = 2;
            if (BuildersKt.withContext(handlerDispatcher, draftTransDoingScene$insertDescWrapList$1$1$1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
