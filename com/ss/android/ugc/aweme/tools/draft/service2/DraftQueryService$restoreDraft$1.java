package com.ss.android.ugc.aweme.tools.draft.service2;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.service2.DraftQueryService", f = "DraftQueryService.kt", i = {}, l = {40}, m = "restoreDraft-0E7RQCE", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DraftQueryService$restoreDraft$1<T extends BaseShortVideoContext> extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DraftQueryService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftQueryService$restoreDraft$1(DraftQueryService draftQueryService, Continuation<? super DraftQueryService$restoreDraft$1> continuation) {
        super(continuation);
        this.this$0 = draftQueryService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo958restoreDraft0E7RQCE = this.this$0.mo958restoreDraft0E7RQCE(null, null, this);
        return objMo958restoreDraft0E7RQCE == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo958restoreDraft0E7RQCE : Result.m1865boximpl(objMo958restoreDraft0E7RQCE);
    }
}
