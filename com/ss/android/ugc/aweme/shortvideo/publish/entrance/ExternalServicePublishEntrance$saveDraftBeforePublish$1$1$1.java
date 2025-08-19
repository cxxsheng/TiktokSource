package com.ss.android.ugc.aweme.shortvideo.publish.entrance;

import X.C746380T9l;
import X.C749650TMa;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.publish.entrance.ExternalServicePublishEntrance$saveDraftBeforePublish$1$1$1", f = "ExternalServicePublishEntrance.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ExternalServicePublishEntrance$saveDraftBeforePublish$1$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C746380T9l this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExternalServicePublishEntrance$saveDraftBeforePublish$1$1$1(C746380T9l c746380T9l, Continuation<? super ExternalServicePublishEntrance$saveDraftBeforePublish$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = c746380T9l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ExternalServicePublishEntrance$saveDraftBeforePublish$1$1$1 externalServicePublishEntrance$saveDraftBeforePublish$1$1$1 = new ExternalServicePublishEntrance$saveDraftBeforePublish$1$1$1(this.this$0, continuation);
        externalServicePublishEntrance$saveDraftBeforePublish$1$1$1.L$0 = obj;
        return externalServicePublishEntrance$saveDraftBeforePublish$1$1$1;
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
            AwemeDraft awemeDraft = (AwemeDraft) this.L$0;
            this.this$0.LIZLLL = awemeDraft;
            C749650TMa c749650TMa = C749650TMa.LIZ;
            if (awemeDraft == null) {
                Intrinsics.throwUninitializedPropertyAccessException("draft");
                awemeDraft = null;
            }
            String strLJJIJIIJI = awemeDraft.LJJIJIIJI();
            c749650TMa.getClass();
            C749650TMa.LJIIJ(strLJJIJIIJI);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
