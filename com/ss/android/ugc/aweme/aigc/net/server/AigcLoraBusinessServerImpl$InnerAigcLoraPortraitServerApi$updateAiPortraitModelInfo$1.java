package com.ss.android.ugc.aweme.aigc.net.server;

import com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi", f = "AigcLoraBusinessServerImpl.kt", i = {}, l = {204, 206}, m = "updateAiPortraitModelInfo", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$updateAiPortraitModelInfo$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AigcLoraBusinessServerImpl.InnerAigcLoraPortraitServerApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$updateAiPortraitModelInfo$1(AigcLoraBusinessServerImpl.InnerAigcLoraPortraitServerApi innerAigcLoraPortraitServerApi, Continuation<? super AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$updateAiPortraitModelInfo$1> continuation) {
        super(continuation);
        this.this$0 = innerAigcLoraPortraitServerApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIJ(null, this);
    }
}
