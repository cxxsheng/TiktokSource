package com.ss.android.ugc.aweme.notmaintenance.bottomtab;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.notmaintenance.bottomtab.NearbyDotManager", f = "NearbyDotManager.kt", i = {}, l = {112, 113, 117, 122}, m = "setNearbyTabDot", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyDotManager$setNearbyTabDot$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NearbyDotManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyDotManager$setNearbyTabDot$1(NearbyDotManager nearbyDotManager, Continuation<? super NearbyDotManager$setNearbyTabDot$1> continuation) {
        super(continuation);
        this.this$0 = nearbyDotManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(null, null, this);
    }
}
