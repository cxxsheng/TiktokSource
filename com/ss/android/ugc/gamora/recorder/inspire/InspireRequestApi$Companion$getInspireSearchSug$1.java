package com.ss.android.ugc.gamora.recorder.inspire;

import com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi$Companion", f = "InspireRequestApi.kt", i = {}, l = {253}, m = "getInspireSearchSug", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InspireRequestApi$Companion$getInspireSearchSug$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InspireRequestApi.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspireRequestApi$Companion$getInspireSearchSug$1(InspireRequestApi.Companion companion, Continuation<? super InspireRequestApi$Companion$getInspireSearchSug$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIJ(null, this);
    }
}
