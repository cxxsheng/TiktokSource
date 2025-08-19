package com.ss.android.ugc.aweme.tools.infini.aienhance.apply;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent", f = "AiEnhanceApplyComponent.kt", i = {0, 0, 0, 0, 0}, l = {725}, m = "compileSceneCurrentFrame", n = {"this", "nleSetting", "compileFilePath", "hasInvoke", "startTime"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0"})
/* loaded from: classes11.dex */
public final class AiEnhanceApplyComponent$compileSceneCurrentFrame$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AiEnhanceApplyComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiEnhanceApplyComponent$compileSceneCurrentFrame$1(AiEnhanceApplyComponent aiEnhanceApplyComponent, Continuation<? super AiEnhanceApplyComponent$compileSceneCurrentFrame$1> continuation) {
        super(continuation);
        this.this$0 = aiEnhanceApplyComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.s0(this);
    }
}
