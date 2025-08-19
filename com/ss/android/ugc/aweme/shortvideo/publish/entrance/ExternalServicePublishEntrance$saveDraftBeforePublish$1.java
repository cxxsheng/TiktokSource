package com.ss.android.ugc.aweme.shortvideo.publish.entrance;

import X.C746380T9l;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.publish.entrance.ExternalServicePublishEntrance$saveDraftBeforePublish$1", f = "ExternalServicePublishEntrance.kt", i = {1, 2}, l = {97, CameraPositionSearchWaitTime.DEFAULT, 206}, m = "invokeSuspend", n = {"$this$onComplete$iv", "$this$onError$iv"}, s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
public final class ExternalServicePublishEntrance$saveDraftBeforePublish$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Runnable $onFinish;
    public Object L$0;
    public int label;
    public final /* synthetic */ C746380T9l this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExternalServicePublishEntrance$saveDraftBeforePublish$1(C746380T9l c746380T9l, Runnable runnable, Continuation<? super ExternalServicePublishEntrance$saveDraftBeforePublish$1> continuation) {
        super(2, continuation);
        this.this$0 = c746380T9l;
        this.$onFinish = runnable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExternalServicePublishEntrance$saveDraftBeforePublish$1(this.this$0, this.$onFinish, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            r7 = 3
            r8 = 2
            r10 = 1
            r5 = 0
            if (r0 == 0) goto L18
            if (r0 == r10) goto L3e
            if (r0 == r8) goto L65
            if (r0 != r7) goto L84
            kotlin.ResultKt.throwOnFailure(r12)
        L15:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L18:
            kotlin.ResultKt.throwOnFailure(r12)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            r0.LJJLIIIJL()
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService r9 = X.C0GGK.LIZIZ
            X.0T9l r4 = r11.this$0
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r3 = r4.LIZIZ
            com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r2 = com.ss.android.ugc.aweme.draft.model.DraftSaveFrom.PUBLISH
            kotlin.jvm.internal.ALambdaS893S0100000_9 r1 = new kotlin.jvm.internal.ALambdaS893S0100000_9
            r0 = 559(0x22f, float:7.83E-43)
            r1.<init>(r4, r0)
            com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest r0 = com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt.visibleSave(r2, r1)
            r11.label = r10
            java.lang.Object r4 = r9.mo960saveDraft0E7RQCE(r3, r0, r11)
            if (r4 != r6) goto L47
            return r6
        L3e:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlin.Result r12 = (kotlin.Result) r12
            java.lang.Object r4 = r12.m1875unboximpl()
        L47:
            kotlinx.coroutines.android.HandlerDispatcher r3 = X.C0MDO.LIZ
            X.0T9l r2 = r11.this$0
            java.lang.Runnable r1 = r11.$onFinish
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
            if (r0 != 0) goto L6a
            if (r4 == 0) goto L6a
            com.ss.android.ugc.aweme.shortvideo.publish.entrance.ExternalServicePublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onComplete$1 r0 = new com.ss.android.ugc.aweme.shortvideo.publish.entrance.ExternalServicePublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onComplete$1
            r0.<init>(r4, r5, r2, r1)
            r11.L$0 = r4
            r11.label = r8
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r0, r11)
            if (r0 != r6) goto L6a
            return r6
        L65:
            java.lang.Object r4 = r11.L$0
            kotlin.ResultKt.throwOnFailure(r12)
        L6a:
            kotlinx.coroutines.android.HandlerDispatcher r3 = X.C0MDO.LIZ
            java.lang.Runnable r2 = r11.$onFinish
            java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r4)
            if (r1 == 0) goto L15
            com.ss.android.ugc.aweme.shortvideo.publish.entrance.ExternalServicePublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onError$1 r0 = new com.ss.android.ugc.aweme.shortvideo.publish.entrance.ExternalServicePublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onError$1
            r0.<init>(r1, r5, r2)
            r11.L$0 = r4
            r11.label = r7
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r0, r11)
            if (r0 != r6) goto L15
            return r6
        L84:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.publish.entrance.ExternalServicePublishEntrance$saveDraftBeforePublish$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
