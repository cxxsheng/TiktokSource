package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog;

import X.C972830bJW;
import X.C980630bW6;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper$cacheDiamondInfo$1", f = "NearbyC2DialogHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyC2DialogHelper$cacheDiamondInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DiamondPropsCacheData $diamondPropsData;
    public int label;
    public final /* synthetic */ NearbyC2DialogHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2DialogHelper$cacheDiamondInfo$1(NearbyC2DialogHelper nearbyC2DialogHelper, DiamondPropsCacheData diamondPropsCacheData, Continuation<? super NearbyC2DialogHelper$cacheDiamondInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = nearbyC2DialogHelper;
        this.$diamondPropsData = diamondPropsCacheData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyC2DialogHelper$cacheDiamondInfo$1(this.this$0, this.$diamondPropsData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C972830bJW<DiamondPropsCacheManager> c972830bJW = DiamondPropsCacheManager.LJFF;
            DiamondPropsCacheManager diamondPropsCacheManagerLIZ = C980630bW6.LIZ(this.this$0.LIZJ);
            if (diamondPropsCacheManagerLIZ != null) {
                diamondPropsCacheManagerLIZ.LIZIZ(this.$diamondPropsData, false);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
