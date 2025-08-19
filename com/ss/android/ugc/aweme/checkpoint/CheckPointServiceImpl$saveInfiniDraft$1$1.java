package com.ss.android.ugc.aweme.checkpoint;

import android.app.Activity;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl$saveInfiniDraft$1$1", f = "CheckPointServiceImpl.kt", i = {1, 2}, l = {1226, 1267, 1273}, m = "invokeSuspend", n = {"$this$onComplete$iv", "$this$onError$iv"}, s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
public final class CheckPointServiceImpl$saveInfiniDraft$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ AwemeDraft $draft;
    public final /* synthetic */ DraftSaveFrom $draftSaveFrom;
    public final /* synthetic */ boolean $withToast;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckPointServiceImpl$saveInfiniDraft$1$1(AwemeDraft awemeDraft, DraftSaveFrom draftSaveFrom, boolean z, Activity activity, Continuation<? super CheckPointServiceImpl$saveInfiniDraft$1$1> continuation) {
        super(2, continuation);
        this.$draft = awemeDraft;
        this.$draftSaveFrom = draftSaveFrom;
        this.$withToast = z;
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CheckPointServiceImpl$saveInfiniDraft$1$1(this.$draft, this.$draftSaveFrom, this.$withToast, this.$activity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r8 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r0 == 0) goto L18
            if (r0 == r5) goto L3d
            if (r0 == r4) goto L64
            if (r0 != r8) goto L85
            kotlin.ResultKt.throwOnFailure(r10)
        L15:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L18:
            kotlin.ResultKt.throwOnFailure(r10)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            r0.LJJLIIIJL()
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService r3 = X.C0GGK.LIZIZ
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r2 = r9.$draft
            com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r1 = r9.$draftSaveFrom
            r0 = 78
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = kotlin.jvm.internal.AFLambdaS362S0000000_9.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = (kotlin.jvm.internal.AFLambdaS362S0000000_9) r0
            com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest r0 = com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt.visibleSave(r1, r0)
            r9.label = r5
            java.lang.Object r5 = r3.mo961updateDraft0E7RQCE(r2, r0, r9)
            if (r5 != r7) goto L46
            return r7
        L3d:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.Result r10 = (kotlin.Result) r10
            java.lang.Object r5 = r10.m1875unboximpl()
        L46:
            kotlinx.coroutines.android.HandlerDispatcher r3 = X.C0MDO.LIZ
            boolean r2 = r9.$withToast
            android.app.Activity r1 = r9.$activity
            boolean r0 = kotlin.Result.m1872isFailureimpl(r5)
            if (r0 != 0) goto L69
            if (r5 == 0) goto L69
            com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl$saveInfiniDraft$1$1$invokeSuspend$$inlined$onComplete$1 r0 = new com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl$saveInfiniDraft$1$1$invokeSuspend$$inlined$onComplete$1
            r0.<init>(r5, r6, r2, r1)
            r9.L$0 = r5
            r9.label = r4
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r0, r9)
            if (r0 != r7) goto L69
            return r7
        L64:
            java.lang.Object r5 = r9.L$0
            kotlin.ResultKt.throwOnFailure(r10)
        L69:
            kotlinx.coroutines.android.HandlerDispatcher r4 = X.C0MDO.LIZ
            boolean r3 = r9.$withToast
            android.app.Activity r2 = r9.$activity
            java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r5)
            if (r1 == 0) goto L15
            com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl$saveInfiniDraft$1$1$invokeSuspend$$inlined$onError$1 r0 = new com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl$saveInfiniDraft$1$1$invokeSuspend$$inlined$onError$1
            r0.<init>(r1, r6, r3, r2)
            r9.L$0 = r5
            r9.label = r8
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r4, r0, r9)
            if (r0 != r7) goto L15
            return r7
        L85:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl$saveInfiniDraft$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
