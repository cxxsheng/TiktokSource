package com.ss.android.ugc.aweme.tools.infini.aienhance.panel;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.aienhance.panel.AiEnhancePanelComponent", f = "AiEnhancePanelComponent.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {312, 317, 323}, m = "initNLEAndRequestAiEnhance", n = {"this", "surfaceRect", "originPath", "startTime", "aipCacheReady", "beforeRequestTime", "this", "originPath", "startTime", "aipCacheReady", "beforeRequestTime", "this", "originPath", "result", "startTime", "aipCacheReady", "afterRequestTime"}, s = {"L$0", "L$1", "L$2", "J$0", "Z$0", "J$1", "L$0", "L$1", "J$0", "Z$0", "J$1", "L$0", "L$1", "L$2", "J$0", "Z$0", "J$1"})
/* loaded from: classes24.dex */
public final class AiEnhancePanelComponent$initNLEAndRequestAiEnhance$1 extends ContinuationImpl {
    public long J$0;
    public long J$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AiEnhancePanelComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiEnhancePanelComponent$initNLEAndRequestAiEnhance$1(AiEnhancePanelComponent aiEnhancePanelComponent, Continuation<? super AiEnhancePanelComponent$initNLEAndRequestAiEnhance$1> continuation) {
        super(continuation);
        this.this$0 = aiEnhancePanelComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.x0(0L, this);
    }
}
