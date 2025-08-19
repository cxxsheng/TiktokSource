package com.ss.android.ugc.aweme.xray.feature;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xray.feature.FeatureAnalysisManager", f = "FeatureAnalysisManager.kt", i = {0}, l = {152}, m = "analysis", n = {"result"}, s = {"L$0"})
/* loaded from: classes32.dex */
public final class FeatureAnalysisManager$analysis$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FeatureAnalysisManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeatureAnalysisManager$analysis$1(FeatureAnalysisManager featureAnalysisManager, Continuation<? super FeatureAnalysisManager$analysis$1> continuation) {
        super(continuation);
        this.this$0 = featureAnalysisManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
