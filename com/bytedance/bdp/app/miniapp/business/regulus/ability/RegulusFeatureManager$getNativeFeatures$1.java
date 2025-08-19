package com.bytedance.bdp.app.miniapp.business.regulus.ability;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.bdp.app.miniapp.business.regulus.ability.RegulusFeatureManager", f = "RegulusFeatureManager.kt", i = {0, 0, 0, 0, 0}, l = {150}, m = "getNativeFeatures", n = {"mpId", "pageUrl", "data", "feature", "cacheKey"}, s = {"L$0", "L$1", "L$2", "L$4", "L$5"})
/* loaded from: classes4.dex */
public final class RegulusFeatureManager$getNativeFeatures$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ RegulusFeatureManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegulusFeatureManager$getNativeFeatures$1(RegulusFeatureManager regulusFeatureManager, Continuation<? super RegulusFeatureManager$getNativeFeatures$1> continuation) {
        super(continuation);
        this.this$0 = regulusFeatureManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, null, this);
    }
}
