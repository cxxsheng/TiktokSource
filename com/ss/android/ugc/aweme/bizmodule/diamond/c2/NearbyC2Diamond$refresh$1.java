package com.ss.android.ugc.aweme.bizmodule.diamond.c2;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond", f = "NearbyC2Diamond.kt", i = {0}, l = {2100}, m = "refresh", n = {"this"}, s = {"L$0"})
/* loaded from: classes17.dex */
public final class NearbyC2Diamond$refresh$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NearbyC2Diamond this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2Diamond$refresh$1(NearbyC2Diamond nearbyC2Diamond, Continuation<? super NearbyC2Diamond$refresh$1> continuation) {
        super(continuation);
        this.this$0 = nearbyC2Diamond;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJJJZI(null, null, this);
    }
}
