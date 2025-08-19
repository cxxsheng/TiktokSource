package com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api;

import com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion", f = "CoverDiagnoseApi.kt", i = {}, l = {124}, m = "deleteCoverOptimization", n = {}, s = {})
/* loaded from: classes44.dex */
public final class CoverDiagnoseApi$Companion$deleteCoverOptimization$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CoverDiagnoseApi.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverDiagnoseApi$Companion$deleteCoverOptimization$1(CoverDiagnoseApi.Companion companion, Continuation<? super CoverDiagnoseApi$Companion$deleteCoverOptimization$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
