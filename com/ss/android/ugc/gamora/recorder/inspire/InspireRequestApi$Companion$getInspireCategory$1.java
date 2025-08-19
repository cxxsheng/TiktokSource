package com.ss.android.ugc.gamora.recorder.inspire;

import com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi$Companion", f = "InspireRequestApi.kt", i = {0, 0}, l = {65}, m = "getInspireCategory", n = {"isPreload", "start"}, s = {"Z$0", "J$0"})
/* loaded from: classes2.dex */
public final class InspireRequestApi$Companion$getInspireCategory$1 extends ContinuationImpl {
    public long J$0;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InspireRequestApi.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspireRequestApi$Companion$getInspireCategory$1(InspireRequestApi.Companion companion, Continuation<? super InspireRequestApi$Companion$getInspireCategory$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(false, this);
    }
}
