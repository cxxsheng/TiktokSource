package com.ss.android.ugc.gamora.recorder.inspire;

import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi$Companion", f = "InspireRequestApi.kt", i = {0, 0, 0, 1, 1, 1}, l = {146, BalanceExecutionNormalLow.ID}, m = "getInspireCollection", n = {"category", "isPreload", "start", "category", "isPreload", "start"}, s = {"L$0", "Z$0", "J$0", "L$0", "Z$0", "J$0"})
/* loaded from: classes2.dex */
public final class InspireRequestApi$Companion$getInspireCollection$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InspireRequestApi.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspireRequestApi$Companion$getInspireCollection$1(InspireRequestApi.Companion companion, Continuation<? super InspireRequestApi$Companion$getInspireCollection$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(null, null, 0L, false, this);
    }
}
