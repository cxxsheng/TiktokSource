package com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM", f = "NearbyDiamondVM.kt", i = {0}, l = {392}, m = "tryRequestNearbySettingDataByRx", n = {"this"}, s = {"L$0"})
/* loaded from: classes17.dex */
public final class NearbyDiamondVM$tryRequestNearbySettingDataByRx$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NearbyDiamondVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyDiamondVM$tryRequestNearbySettingDataByRx$1(NearbyDiamondVM nearbyDiamondVM, Continuation<? super NearbyDiamondVM$tryRequestNearbySettingDataByRx$1> continuation) {
        super(continuation);
        this.this$0 = nearbyDiamondVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.cl1(null, null, this);
    }
}
