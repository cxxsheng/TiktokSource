package com.bytedance.locallife.aweme.groupon.container.impl.model;

import X.C972460bIv;
import X.C973460bKX;
import X.C973690bKu;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$1$buildTasks$1", f = "NearbyC2GrouponDataAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$1$buildTasks$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C973690bKu $model;
    public final /* synthetic */ C973460bKX $struct;
    public final /* synthetic */ C972460bIv $trace;
    public int label;
    public final /* synthetic */ NearbyC2GrouponDataAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$1$buildTasks$1(C972460bIv c972460bIv, NearbyC2GrouponDataAdapter nearbyC2GrouponDataAdapter, C973460bKX c973460bKX, C973690bKu c973690bKu, Continuation<? super NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$1$buildTasks$1> continuation) {
        super(2, continuation);
        this.$trace = c972460bIv;
        this.this$0 = nearbyC2GrouponDataAdapter;
        this.$struct = c973460bKX;
        this.$model = c973690bKu;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$1$buildTasks$1(this.$trace, this.this$0, this.$struct, this.$model, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:58:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0130  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$1$buildTasks$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
