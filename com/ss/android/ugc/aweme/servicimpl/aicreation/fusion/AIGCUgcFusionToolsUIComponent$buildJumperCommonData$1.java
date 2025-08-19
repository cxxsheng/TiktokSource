package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent", f = "AIGCUgcFusionToolsUIComponent.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {1503, 1522, 1578}, m = "buildJumperCommonData", n = {"this", "needGenerateSticker", "needIntentDetect", "needUseCommonEffect", "this", "refImageResource", "loraUgcPrompt", "createObj", "createObjectType", "needGenerateSticker", "needIntentDetect", "needUseCommonEffect", "this", "refImageResource", "loraUgcPrompt", "createObj", "createObjectType", "albumAigcInputResource", "effect", "aigcType", "needGenerateSticker", "needIntentDetect", "needUseCommonEffect"}, s = {"L$0", "Z$0", "Z$1", "Z$2", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "Z$1", "Z$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "Z$1", "Z$2"})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsUIComponent$buildJumperCommonData$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$10;
    public Object L$11;
    public Object L$12;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public Object L$9;
    public boolean Z$0;
    public boolean Z$1;
    public boolean Z$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AIGCUgcFusionToolsUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsUIComponent$buildJumperCommonData$1(AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent, Continuation<? super AIGCUgcFusionToolsUIComponent$buildJumperCommonData$1> continuation) {
        super(continuation);
        this.this$0 = aIGCUgcFusionToolsUIComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.t0(this);
    }
}
