package com.ss.android.ugc.aweme.aigc.net.server;

import com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi", f = "AigcLoraBusinessServerImpl.kt", i = {}, l = {238, ReportExperiment.MASK_REPORT}, m = "getAiLoraRecommendKeywords", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$getAiLoraRecommendKeywords$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AigcLoraBusinessServerImpl.InnerAigcLoraPortraitServerApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$getAiLoraRecommendKeywords$1(AigcLoraBusinessServerImpl.InnerAigcLoraPortraitServerApi innerAigcLoraPortraitServerApi, Continuation<? super AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$getAiLoraRecommendKeywords$1> continuation) {
        super(continuation);
        this.this$0 = innerAigcLoraPortraitServerApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJFF(this);
    }
}
