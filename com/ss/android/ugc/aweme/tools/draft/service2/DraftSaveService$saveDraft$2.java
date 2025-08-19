package com.ss.android.ugc.aweme.tools.draft.service2;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService", f = "DraftSaveService.kt", i = {}, l = {107}, m = "saveDraft-BWLJW6A", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DraftSaveService$saveDraft$2<T extends BaseShortVideoContext> extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DraftSaveService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftSaveService$saveDraft$2(DraftSaveService draftSaveService, Continuation<? super DraftSaveService$saveDraft$2> continuation) {
        super(continuation);
        this.this$0 = draftSaveService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLIZ = this.this$0.LIZ(null, null, null, this);
        return objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLIZ : Result.m1865boximpl(objLIZ);
    }
}
