package com.ss.android.ugc.aweme.tools.draft.service2;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService", f = "DraftSaveService.kt", i = {}, l = {78}, m = "updateDraft-0E7RQCE", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DraftSaveService$updateDraft$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DraftSaveService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftSaveService$updateDraft$1(DraftSaveService draftSaveService, Continuation<? super DraftSaveService$updateDraft$1> continuation) {
        super(continuation);
        this.this$0 = draftSaveService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo961updateDraft0E7RQCE = this.this$0.mo961updateDraft0E7RQCE((AwemeDraft) null, (SaveRequest) null, this);
        return objMo961updateDraft0E7RQCE == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo961updateDraft0E7RQCE : Result.m1865boximpl(objMo961updateDraft0E7RQCE);
    }
}
