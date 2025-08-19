package com.bytedance.ilasdk.internal;

import X.AbstractC1867680yap;
import X.AbstractC1867850yb6;
import X.C1867780yaz;
import com.bytedance.ilasdk.jni.AssetVector;
import com.bytedance.ilasdk.jni.MomentConfigVector;
import com.bytedance.ilasdk.jni.MomentType;
import com.bytedance.ilasdk.jni.MomentVector;
import com.bytedance.ilasdk.jni.Scan;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ilasdk.internal.ILASDKImpl$aggregate$1", f = "ILASDKImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class ILASDKImpl$aggregate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AssetVector $assets;
    public final /* synthetic */ AbstractC1867850yb6 $finish;
    public final /* synthetic */ AbstractC1867680yap $progress;
    public final /* synthetic */ boolean $refresh;
    public final /* synthetic */ int $spiteRangeSize;
    public final /* synthetic */ MomentConfigVector $strategies;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILASDKImpl$aggregate$1(MomentConfigVector momentConfigVector, AbstractC1867680yap abstractC1867680yap, AbstractC1867850yb6 abstractC1867850yb6, AssetVector assetVector, int i, boolean z, Continuation<? super ILASDKImpl$aggregate$1> continuation) {
        super(2, continuation);
        this.$strategies = momentConfigVector;
        this.$progress = abstractC1867680yap;
        this.$finish = abstractC1867850yb6;
        this.$assets = assetVector;
        this.$spiteRangeSize = i;
        this.$refresh = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ILASDKImpl$aggregate$1(this.$strategies, this.$progress, this.$finish, this.$assets, this.$spiteRangeSize, this.$refresh, continuation);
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
            if (this.$strategies.size() == 1 && this.$strategies.get(0).getMoment_type_() == MomentType.MomentTypePastYearMemory) {
                this.$strategies.get(0).setDelegate_(ILASDKImpl.LJIJJ);
            }
            final AbstractC1867850yb6 abstractC1867850yb6 = this.$finish;
            final AbstractC1867680yap abstractC1867680yap = this.$progress;
            AbstractC1867850yb6 abstractC1867850yb62 = new AbstractC1867850yb6() { // from class: X.0yb5
                @Override // X.AbstractC1867850yb6
                public final void LIZ(int i, boolean z, MomentVector momentVector) {
                    abstractC1867850yb6.LIZ(i, z, momentVector);
                    if (z) {
                        C1867780yaz c1867780yaz = C1867780yaz.LIZ;
                        Object[] objArr = {abstractC1867680yap, abstractC1867850yb6, this};
                        c1867780yaz.getClass();
                        C1867780yaz.LIZIZ(objArr);
                    }
                }
            };
            Scan scan = ILASDKImpl.LJIIIIZZ;
            if (scan != null) {
                scan.BeginScan();
                C1867780yaz c1867780yaz = C1867780yaz.LIZ;
                Object[] objArr = {this.$progress, this.$finish, abstractC1867850yb62};
                c1867780yaz.getClass();
                C1867780yaz.LIZ(objArr);
                Scan scan2 = ILASDKImpl.LJIIIIZZ;
                if (scan2 != null) {
                    scan2.AggregateMoment(this.$assets, this.$spiteRangeSize, this.$strategies, this.$progress, abstractC1867850yb62, this.$refresh);
                    return Unit.INSTANCE;
                }
                "Required value was null.".toString();
                throw new IllegalStateException("Required value was null.");
            }
            "Required value was null.".toString();
            throw new IllegalStateException("Required value was null.");
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
