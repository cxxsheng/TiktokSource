package com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper", f = "GenerateCoverDiagnoseWithHelper.kt", i = {}, l = {51}, m = "updateCoverOptimize", n = {}, s = {})
/* loaded from: classes44.dex */
public final class GenerateCoverDiagnoseWithHelper$updateCoverOptimize$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GenerateCoverDiagnoseWithHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenerateCoverDiagnoseWithHelper$updateCoverOptimize$1(GenerateCoverDiagnoseWithHelper generateCoverDiagnoseWithHelper, Continuation<? super GenerateCoverDiagnoseWithHelper$updateCoverOptimize$1> continuation) {
        super(continuation);
        this.this$0 = generateCoverDiagnoseWithHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(0L, null, 0L, 0L, this);
    }
}
