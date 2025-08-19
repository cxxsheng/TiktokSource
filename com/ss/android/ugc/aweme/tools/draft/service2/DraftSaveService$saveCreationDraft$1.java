package com.ss.android.ugc.aweme.tools.draft.service2;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService", f = "DraftSaveService.kt", i = {0, 0, 0}, l = {55}, m = "saveCreationDraft-0E7RQCE", n = {"this", "request", "draft"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
public final class DraftSaveService$saveCreationDraft$1<T extends BaseShortVideoContext> extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DraftSaveService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftSaveService$saveCreationDraft$1(DraftSaveService draftSaveService, Continuation<? super DraftSaveService$saveCreationDraft$1> continuation) {
        super(continuation);
        this.this$0 = draftSaveService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo959saveCreationDraft0E7RQCE = this.this$0.mo959saveCreationDraft0E7RQCE(null, null, this);
        return objMo959saveCreationDraft0E7RQCE == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo959saveCreationDraft0E7RQCE : Result.m1865boximpl(objMo959saveCreationDraft0E7RQCE);
    }
}
