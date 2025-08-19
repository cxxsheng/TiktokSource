package com.bytedance.locallife.aweme.groupon.guesslike.help;

import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.guesslike.help.RealtimeUserActionsUtil", f = "RealtimeUserActionsUtil.kt", i = {}, l = {GsonReflectExperiment.GSON_REDEX_CACHE_NEED}, m = "appendTo", n = {}, s = {})
/* loaded from: classes17.dex */
public final class RealtimeUserActionsUtil$appendTo$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ RealtimeUserActionsUtil this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealtimeUserActionsUtil$appendTo$1(RealtimeUserActionsUtil realtimeUserActionsUtil, Continuation<? super RealtimeUserActionsUtil$appendTo$1> continuation) {
        super(continuation);
        this.this$0 = realtimeUserActionsUtil;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
