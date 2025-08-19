package com.bytedance.locallife.aweme.groupon.container.impl.refresh;

import com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2RefreshHandler;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2RefreshHandler$RefreshHandler", f = "NearbyC2RefreshHandler.kt", i = {0, 0, 1, 1}, l = {290, 340}, m = "doRefresh", n = {"this", "event", "this", "data"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes17.dex */
public final class NearbyC2RefreshHandler$RefreshHandler$doRefresh$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NearbyC2RefreshHandler.RefreshHandler<Data, ReqParams> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2RefreshHandler$RefreshHandler$doRefresh$1(NearbyC2RefreshHandler.RefreshHandler<Data, ReqParams> refreshHandler, Continuation<? super NearbyC2RefreshHandler$RefreshHandler$doRefresh$1> continuation) {
        super(continuation);
        this.this$0 = refreshHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
