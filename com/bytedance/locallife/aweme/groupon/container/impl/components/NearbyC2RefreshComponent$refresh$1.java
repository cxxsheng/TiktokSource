package com.bytedance.locallife.aweme.groupon.container.impl.components;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent", f = "NearbyC2RefreshComponent.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {355, 361}, m = "refresh", n = {"this", "params", "coroutineContext", "homepageRefreshParams", "this", "params", "prerenderType"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
/* loaded from: classes17.dex */
public final class NearbyC2RefreshComponent$refresh$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NearbyC2RefreshComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2RefreshComponent$refresh$1(NearbyC2RefreshComponent nearbyC2RefreshComponent, Continuation<? super NearbyC2RefreshComponent$refresh$1> continuation) {
        super(continuation);
        this.this$0 = nearbyC2RefreshComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJJJZI(null, null, this);
    }
}
