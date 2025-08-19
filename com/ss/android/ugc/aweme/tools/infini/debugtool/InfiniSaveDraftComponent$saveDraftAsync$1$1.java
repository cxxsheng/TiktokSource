package com.ss.android.ugc.aweme.tools.infini.debugtool;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftComponent$saveDraftAsync$1$1", f = "InfiniSaveDraftComponent.kt", i = {1, 2}, l = {287, 648, 654}, m = "invokeSuspend", n = {"$this$onComplete$iv", "$this$onError$iv"}, s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
public final class InfiniSaveDraftComponent$saveDraftAsync$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DraftSaveFrom $draftSaveFrom;
    public final /* synthetic */ Function2<AwemeDraft, String, Unit> $onFail;
    public final /* synthetic */ Function1<AwemeDraft, Unit> $onSuccess;
    public Object L$0;
    public int label;
    public final /* synthetic */ InfiniSaveDraftComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniSaveDraftComponent$saveDraftAsync$1$1(InfiniSaveDraftComponent infiniSaveDraftComponent, DraftSaveFrom draftSaveFrom, Function1<? super AwemeDraft, Unit> function1, Function2<? super AwemeDraft, ? super String, Unit> function2, Continuation<? super InfiniSaveDraftComponent$saveDraftAsync$1$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniSaveDraftComponent;
        this.$draftSaveFrom = draftSaveFrom;
        this.$onSuccess = function1;
        this.$onFail = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniSaveDraftComponent$saveDraftAsync$1$1(this.this$0, this.$draftSaveFrom, this.$onSuccess, this.$onFail, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            r8 = 0
            r5 = 3
            r2 = 2
            r7 = 1
            if (r0 == 0) goto L18
            if (r0 == r7) goto L3f
            if (r0 == r2) goto L68
            if (r0 != r5) goto L87
            kotlin.ResultKt.throwOnFailure(r13)
        L15:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L18:
            kotlin.ResultKt.throwOnFailure(r13)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            r0.LJJLIIIJL()
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService r6 = X.C0GGK.LIZIZ
            com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftComponent r0 = r12.this$0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r3 = r0.b
            com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r1 = r12.$draftSaveFrom
            r0 = 494(0x1ee, float:6.92E-43)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = kotlin.jvm.internal.AFLambdaS362S0000000_9.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = (kotlin.jvm.internal.AFLambdaS362S0000000_9) r0
            com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest r0 = com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt.visibleSave(r1, r0)
            r12.label = r7
            java.lang.Object r7 = r6.mo960saveDraft0E7RQCE(r3, r0, r12)
            if (r7 != r4) goto L48
            return r4
        L3f:
            kotlin.ResultKt.throwOnFailure(r13)
            kotlin.Result r13 = (kotlin.Result) r13
            java.lang.Object r7 = r13.m1875unboximpl()
        L48:
            kotlinx.coroutines.android.HandlerDispatcher r1 = X.C0MDO.LIZ
            com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r9 = r12.$draftSaveFrom
            com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftComponent r10 = r12.this$0
            kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.draft.model.AwemeDraft, kotlin.Unit> r11 = r12.$onSuccess
            boolean r0 = kotlin.Result.m1872isFailureimpl(r7)
            if (r0 != 0) goto L6d
            if (r7 == 0) goto L6d
            com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftComponent$saveDraftAsync$1$1$invokeSuspend$$inlined$onComplete$1 r6 = new com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftComponent$saveDraftAsync$1$1$invokeSuspend$$inlined$onComplete$1
            r6.<init>(r7, r8, r9, r10, r11)
            r12.L$0 = r7
            r12.label = r2
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r6, r12)
            if (r0 != r4) goto L6d
            return r4
        L68:
            java.lang.Object r7 = r12.L$0
            kotlin.ResultKt.throwOnFailure(r13)
        L6d:
            kotlinx.coroutines.android.HandlerDispatcher r3 = X.C0MDO.LIZ
            kotlin.jvm.functions.Function2<com.ss.android.ugc.aweme.draft.model.AwemeDraft, java.lang.String, kotlin.Unit> r2 = r12.$onFail
            java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r7)
            if (r1 == 0) goto L15
            com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftComponent$saveDraftAsync$1$1$invokeSuspend$$inlined$onError$1 r0 = new com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftComponent$saveDraftAsync$1$1$invokeSuspend$$inlined$onError$1
            r0.<init>(r1, r8, r2)
            r12.L$0 = r7
            r12.label = r5
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r0, r12)
            if (r0 != r4) goto L15
            return r4
        L87:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftComponent$saveDraftAsync$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
