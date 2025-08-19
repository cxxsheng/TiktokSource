package com.ss.android.ugc.aweme.notmaintenance.bottomtab;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.notmaintenance.bottomtab.NearbyDotManager", f = "NearbyDotManager.kt", i = {0}, l = {229}, m = "degradeNearbyDot", n = {"this"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class NearbyDotManager$degradeNearbyDot$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NearbyDotManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyDotManager$degradeNearbyDot$1(NearbyDotManager nearbyDotManager, Continuation<? super NearbyDotManager$degradeNearbyDot$1> continuation) {
        super(continuation);
        this.this$0 = nearbyDotManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(this);
    }
}
