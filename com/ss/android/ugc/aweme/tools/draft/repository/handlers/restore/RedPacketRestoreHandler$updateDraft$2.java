package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C429090GlM;
import X.InterfaceC427000Ghz;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import io.reactivex.SingleEmitter;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.RedPacketRestoreHandler$updateDraft$2", f = "RedPacketRestoreHandler.kt", i = {1, 2}, l = {204, 246, 252}, m = "invokeSuspend", n = {"$this$onComplete$iv", "$this$onError$iv"}, s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
public final class RedPacketRestoreHandler$updateDraft$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AwemeDraft $draft;
    public final /* synthetic */ InterfaceC427000Ghz $draftService;
    public final /* synthetic */ SingleEmitter<C429090GlM> $emitter;
    public Object L$0;
    public int label;
    public final /* synthetic */ RedPacketRestoreHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketRestoreHandler$updateDraft$2(AwemeDraft awemeDraft, RedPacketRestoreHandler redPacketRestoreHandler, InterfaceC427000Ghz interfaceC427000Ghz, SingleEmitter<C429090GlM> singleEmitter, Continuation<? super RedPacketRestoreHandler$updateDraft$2> continuation) {
        super(2, continuation);
        this.$draft = awemeDraft;
        this.this$0 = redPacketRestoreHandler;
        this.$draftService = interfaceC427000Ghz;
        this.$emitter = singleEmitter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RedPacketRestoreHandler$updateDraft$2(this.$draft, this.this$0, this.$draftService, this.$emitter, continuation);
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
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r13.label
            r9 = 0
            r6 = 3
            r2 = 2
            r7 = 1
            if (r0 == 0) goto L18
            if (r0 == r7) goto L3d
            if (r0 == r2) goto L66
            if (r0 != r6) goto L87
            kotlin.ResultKt.throwOnFailure(r14)
        L15:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L18:
            kotlin.ResultKt.throwOnFailure(r14)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            r0.LJJLIIIJL()
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService r4 = X.C0GGK.LIZIZ
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r3 = r13.$draft
            com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r1 = com.ss.android.ugc.aweme.draft.model.DraftSaveFrom.REDPACKAGE_RESTORE
            r0 = 453(0x1c5, float:6.35E-43)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = kotlin.jvm.internal.AFLambdaS362S0000000_9.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = (kotlin.jvm.internal.AFLambdaS362S0000000_9) r0
            com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest r0 = com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt.save(r1, r0)
            r13.label = r7
            java.lang.Object r8 = r4.mo961updateDraft0E7RQCE(r3, r0, r13)
            if (r8 != r5) goto L46
            return r5
        L3d:
            kotlin.ResultKt.throwOnFailure(r14)
            kotlin.Result r14 = (kotlin.Result) r14
            java.lang.Object r8 = r14.m1875unboximpl()
        L46:
            kotlinx.coroutines.android.HandlerDispatcher r1 = X.C0MDO.LIZ
            com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.RedPacketRestoreHandler r10 = r13.this$0
            X.0Ghz r11 = r13.$draftService
            io.reactivex.SingleEmitter<X.0GlM> r12 = r13.$emitter
            boolean r0 = kotlin.Result.m1872isFailureimpl(r8)
            if (r0 != 0) goto L6b
            if (r8 == 0) goto L6b
            com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.RedPacketRestoreHandler$updateDraft$2$invokeSuspend$$inlined$onComplete$1 r7 = new com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.RedPacketRestoreHandler$updateDraft$2$invokeSuspend$$inlined$onComplete$1
            r7.<init>(r8, r9, r10, r11, r12)
            r13.L$0 = r8
            r13.label = r2
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r7, r13)
            if (r0 != r5) goto L6b
            return r5
        L66:
            java.lang.Object r8 = r13.L$0
            kotlin.ResultKt.throwOnFailure(r14)
        L6b:
            kotlinx.coroutines.android.HandlerDispatcher r4 = X.C0MDO.LIZ
            com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.RedPacketRestoreHandler r3 = r13.this$0
            io.reactivex.SingleEmitter<X.0GlM> r2 = r13.$emitter
            java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r8)
            if (r1 == 0) goto L15
            com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.RedPacketRestoreHandler$updateDraft$2$invokeSuspend$$inlined$onError$1 r0 = new com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.RedPacketRestoreHandler$updateDraft$2$invokeSuspend$$inlined$onError$1
            r0.<init>(r1, r9, r3, r2)
            r13.L$0 = r8
            r13.label = r6
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r4, r0, r13)
            if (r0 != r5) goto L15
            return r5
        L87:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.RedPacketRestoreHandler$updateDraft$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
