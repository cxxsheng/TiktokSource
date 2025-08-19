package com.ss.android.ugc.aweme.tools.draft.service2;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService", f = "DraftSaveService.kt", i = {}, l = {100}, m = "saveDraft-0E7RQCE", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DraftSaveService$saveDraft$1<T extends BaseShortVideoContext> extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DraftSaveService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftSaveService$saveDraft$1(DraftSaveService draftSaveService, Continuation<? super DraftSaveService$saveDraft$1> continuation) {
        super(continuation);
        this.this$0 = draftSaveService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo960saveDraft0E7RQCE = this.this$0.mo960saveDraft0E7RQCE(null, null, this);
        return objMo960saveDraft0E7RQCE == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo960saveDraft0E7RQCE : Result.m1865boximpl(objMo960saveDraft0E7RQCE);
    }
}
