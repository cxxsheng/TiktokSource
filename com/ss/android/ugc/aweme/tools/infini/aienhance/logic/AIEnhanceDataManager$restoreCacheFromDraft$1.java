package com.ss.android.ugc.aweme.tools.infini.aienhance.logic;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager", f = "AIEnhanceDataManager.kt", i = {0, 0, 0}, l = {142}, m = "restoreCacheFromDraft", n = {"this", "it", "originPath"}, s = {"L$0", "L$2", "L$3"})
/* loaded from: classes24.dex */
public final class AIEnhanceDataManager$restoreCacheFromDraft$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AIEnhanceDataManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIEnhanceDataManager$restoreCacheFromDraft$1(AIEnhanceDataManager aIEnhanceDataManager, Continuation<? super AIEnhanceDataManager$restoreCacheFromDraft$1> continuation) {
        super(continuation);
        this.this$0 = aIEnhanceDataManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIJJI(null, this);
    }
}
