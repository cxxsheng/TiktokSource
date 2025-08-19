package com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper", f = "GenerateCoverDiagnoseWithHelper.kt", i = {}, l = {18}, m = "pollServerCoverDiagnoseOptimization", n = {}, s = {})
/* loaded from: classes44.dex */
public final class GenerateCoverDiagnoseWithHelper$pollServerCoverDiagnoseOptimization$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GenerateCoverDiagnoseWithHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenerateCoverDiagnoseWithHelper$pollServerCoverDiagnoseOptimization$1(GenerateCoverDiagnoseWithHelper generateCoverDiagnoseWithHelper, Continuation<? super GenerateCoverDiagnoseWithHelper$pollServerCoverDiagnoseOptimization$1> continuation) {
        super(continuation);
        this.this$0 = generateCoverDiagnoseWithHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(0L, this);
    }
}
