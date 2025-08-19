package com.ss.android.ugc.aweme.applet.publish;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.applet.publish.XiguaPublishFragment$saveDraft$1", f = "XiguaPublishFragment.kt", i = {1, 2}, l = {969, 1266, 1272}, m = "invokeSuspend", n = {"$this$onComplete$iv", "$this$onError$iv"}, s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
public final class XiguaPublishFragment$saveDraft$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AwemeDraft $draft;
    public final /* synthetic */ DraftSaveFrom $draftSaveFrom;
    public final /* synthetic */ boolean $showToast;
    public Object L$0;
    public int label;
    public final /* synthetic */ XiguaPublishFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiguaPublishFragment$saveDraft$1(AwemeDraft awemeDraft, DraftSaveFrom draftSaveFrom, XiguaPublishFragment xiguaPublishFragment, boolean z, Continuation<? super XiguaPublishFragment$saveDraft$1> continuation) {
        super(2, continuation);
        this.$draft = awemeDraft;
        this.$draftSaveFrom = draftSaveFrom;
        this.this$0 = xiguaPublishFragment;
        this.$showToast = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XiguaPublishFragment$saveDraft$1(this.$draft, this.$draftSaveFrom, this.this$0, this.$showToast, continuation);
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
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            r4 = 3
            r7 = 2
            r6 = 1
            if (r0 == 0) goto L17
            if (r0 == r6) goto L3c
            if (r0 == r7) goto L62
            if (r0 != r4) goto L86
            kotlin.ResultKt.throwOnFailure(r12)
        L14:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L17:
            kotlin.ResultKt.throwOnFailure(r12)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            r0.LJJLIIIJL()
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService r5 = X.C0GGK.LIZIZ
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r2 = r11.$draft
            com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r1 = r11.$draftSaveFrom
            r0 = 70
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = kotlin.jvm.internal.AFLambdaS362S0000000_9.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = (kotlin.jvm.internal.AFLambdaS362S0000000_9) r0
            com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest r0 = com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt.visibleSave(r1, r0)
            r11.label = r6
            java.lang.Object r2 = r5.mo961updateDraft0E7RQCE(r2, r0, r11)
            if (r2 != r3) goto L45
            return r3
        L3c:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlin.Result r12 = (kotlin.Result) r12
            java.lang.Object r2 = r12.m1875unboximpl()
        L45:
            kotlinx.coroutines.android.HandlerDispatcher r6 = X.C0MDU.LIZ
            com.ss.android.ugc.aweme.applet.publish.XiguaPublishFragment r5 = r11.this$0
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            r1 = 0
            if (r0 != 0) goto L67
            if (r2 == 0) goto L67
            com.ss.android.ugc.aweme.applet.publish.XiguaPublishFragment$saveDraft$1$invokeSuspend$$inlined$onComplete$1 r0 = new com.ss.android.ugc.aweme.applet.publish.XiguaPublishFragment$saveDraft$1$invokeSuspend$$inlined$onComplete$1
            r0.<init>(r2, r1, r5)
            r11.L$0 = r2
            r11.label = r7
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r6, r0, r11)
            if (r0 != r3) goto L67
            return r3
        L62:
            java.lang.Object r2 = r11.L$0
            kotlin.ResultKt.throwOnFailure(r12)
        L67:
            kotlinx.coroutines.android.HandlerDispatcher r0 = X.C0MDU.LIZ
            com.ss.android.ugc.aweme.applet.publish.XiguaPublishFragment r8 = r11.this$0
            boolean r9 = r11.$showToast
            com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r10 = r11.$draftSaveFrom
            java.lang.Throwable r6 = kotlin.Result.m1869exceptionOrNullimpl(r2)
            if (r6 == 0) goto L14
            com.ss.android.ugc.aweme.applet.publish.XiguaPublishFragment$saveDraft$1$invokeSuspend$$inlined$onError$1 r5 = new com.ss.android.ugc.aweme.applet.publish.XiguaPublishFragment$saveDraft$1$invokeSuspend$$inlined$onError$1
            r7 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            r11.L$0 = r2
            r11.label = r4
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r5, r11)
            if (r0 != r3) goto L14
            return r3
        L86:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.applet.publish.XiguaPublishFragment$saveDraft$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
