package com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini;

import X.InterfaceC679930Qey;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini.InfiniBasePublishEntrance$saveDraftBeforePublish$1", f = "InfiniBasePublishEntrance.kt", i = {1, 2}, l = {76, 138, 144}, m = "invokeSuspend", n = {"$this$onComplete$iv", "$this$onError$iv"}, s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
public final class InfiniBasePublishEntrance$saveDraftBeforePublish$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC679930Qey $progressDialog;
    public final /* synthetic */ Function1<AwemeDraft, Unit> $saveDraftCallback;
    public Object L$0;
    public int label;
    public final /* synthetic */ InfiniBasePublishEntrance this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniBasePublishEntrance$saveDraftBeforePublish$1(InfiniBasePublishEntrance infiniBasePublishEntrance, InterfaceC679930Qey interfaceC679930Qey, Function1<? super AwemeDraft, Unit> function1, Continuation<? super InfiniBasePublishEntrance$saveDraftBeforePublish$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniBasePublishEntrance;
        this.$progressDialog = interfaceC679930Qey;
        this.$saveDraftCallback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniBasePublishEntrance$saveDraftBeforePublish$1(this.this$0, this.$progressDialog, this.$saveDraftCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r13.label
            r0 = 3
            r4 = 2
            r9 = 1
            if (r2 == 0) goto L17
            if (r2 == r9) goto L3d
            if (r2 == r4) goto L67
            if (r2 != r0) goto L8b
            kotlin.ResultKt.throwOnFailure(r14)
        L14:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L17:
            kotlin.ResultKt.throwOnFailure(r14)
            X.0Tsv r2 = X.C2268221DjV.LIZ()
            r2.LJJLIIIJL()
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService r8 = X.C0GGK.LIZIZ
            com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini.InfiniBasePublishEntrance r7 = r13.this$0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r6 = r7.LIZIZ
            com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r5 = com.ss.android.ugc.aweme.draft.model.DraftSaveFrom.PUBLISH
            kotlin.jvm.internal.ALambdaS893S0100000_9 r3 = new kotlin.jvm.internal.ALambdaS893S0100000_9
            r2 = 560(0x230, float:7.85E-43)
            r3.<init>(r7, r2)
            com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest r2 = com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt.visibleSave(r5, r3)
            r13.label = r9
            java.lang.Object r6 = r8.mo960saveDraft0E7RQCE(r6, r2, r13)
            if (r6 != r1) goto L46
            return r1
        L3d:
            kotlin.ResultKt.throwOnFailure(r14)
            kotlin.Result r14 = (kotlin.Result) r14
            java.lang.Object r6 = r14.m1875unboximpl()
        L46:
            kotlinx.coroutines.android.HandlerDispatcher r3 = X.C0MDO.LIZ
            X.0Qey r8 = r13.$progressDialog
            kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.draft.model.AwemeDraft, kotlin.Unit> r9 = r13.$saveDraftCallback
            com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini.InfiniBasePublishEntrance r10 = r13.this$0
            boolean r2 = kotlin.Result.m1872isFailureimpl(r6)
            if (r2 != 0) goto L6c
            if (r6 == 0) goto L6c
            com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini.InfiniBasePublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onComplete$1 r5 = new com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini.InfiniBasePublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onComplete$1
            r7 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            r13.L$0 = r6
            r13.label = r4
            java.lang.Object r2 = kotlinx.coroutines.BuildersKt.withContext(r3, r5, r13)
            if (r2 != r1) goto L6c
            return r1
        L67:
            java.lang.Object r6 = r13.L$0
            kotlin.ResultKt.throwOnFailure(r14)
        L6c:
            kotlinx.coroutines.android.HandlerDispatcher r2 = X.C0MDO.LIZ
            X.0Qey r10 = r13.$progressDialog
            kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.draft.model.AwemeDraft, kotlin.Unit> r11 = r13.$saveDraftCallback
            com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini.InfiniBasePublishEntrance r12 = r13.this$0
            java.lang.Throwable r8 = kotlin.Result.m1869exceptionOrNullimpl(r6)
            if (r8 == 0) goto L14
            com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini.InfiniBasePublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onError$1 r7 = new com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini.InfiniBasePublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onError$1
            r9 = 0
            r7.<init>(r8, r9, r10, r11, r12)
            r13.L$0 = r6
            r13.label = r0
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r7, r13)
            if (r0 != r1) goto L14
            return r1
        L8b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini.InfiniBasePublishEntrance$saveDraftBeforePublish$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
