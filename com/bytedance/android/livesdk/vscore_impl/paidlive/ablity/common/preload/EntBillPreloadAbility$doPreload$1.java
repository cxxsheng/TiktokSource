package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.preload;

import X.C07NN;
import X.C1695820u7d;
import X.C1915807Vp;
import X.C2317608vr;
import X.InterfaceC1910407Tn;
import X.InterfaceC1910507To;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.ability.common.PaidPreloadDataType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.preload.EntBillPreloadAbility$doPreload$1", f = "EntBillPreloadAbility.kt", i = {0, 0}, l = {187, 206}, m = "invokeSuspend", n = {"productId", "requestStartTime"}, s = {"L$0", "J$0"})
/* loaded from: classes28.dex */
public final class EntBillPreloadAbility$doPreload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ PaidPreloadDataType $apiType;
    public final /* synthetic */ int $buySource;
    public final /* synthetic */ String $currentPreloadKey;
    public final /* synthetic */ String $productId;
    public final /* synthetic */ PaidSceneEnum $sceneEnum;
    public long J$0;
    public Object L$0;
    public int label;
    public final /* synthetic */ EntBillPreloadAbility this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntBillPreloadAbility$doPreload$1(PaidPreloadDataType paidPreloadDataType, String str, int i, EntBillPreloadAbility entBillPreloadAbility, PaidSceneEnum paidSceneEnum, String str2, Continuation<? super EntBillPreloadAbility$doPreload$1> continuation) {
        super(2, continuation);
        this.$apiType = paidPreloadDataType;
        this.$productId = str;
        this.$buySource = i;
        this.this$0 = entBillPreloadAbility;
        this.$sceneEnum = paidSceneEnum;
        this.$currentPreloadKey = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EntBillPreloadAbility$doPreload$1(this.$apiType, this.$productId, this.$buySource, this.this$0, this.$sceneEnum, this.$currentPreloadKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final long jCurrentTimeMillis;
        final String str;
        InterfaceC1910507To interfaceC1910507ToLJII;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = this.J$0;
            str = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            jCurrentTimeMillis = System.currentTimeMillis();
            PaidPreloadDataType paidPreloadDataType = this.$apiType;
            int[] iArr = C1695820u7d.LIZ;
            if (iArr[paidPreloadDataType.ordinal()] == 1) {
                str = this.$productId;
            } else {
                str = "";
            }
            if (iArr[this.$apiType.ordinal()] == 1) {
                int i2 = this.$buySource;
                this.L$0 = str;
                this.J$0 = jCurrentTimeMillis;
                this.label = 1;
                obj = C2317608vr.LIZ(str, i2);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            String strLIZIZ = this.this$0.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("null buyPanelFlow with apiType=");
            sb.append(this.$apiType);
            sb.append(' ');
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            return Unit.INSTANCE;
        }
        Flow flow = (Flow) obj;
        if (flow != null) {
            InterfaceC1910407Tn interfaceC1910407TnPg = C07NN.LIZIZ(this.this$0.a).Pg(this.$sceneEnum);
            if (interfaceC1910407TnPg != null && (interfaceC1910507ToLJII = C1915807Vp.LJII(interfaceC1910407TnPg)) != null) {
                interfaceC1910507ToLJII.nn(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("product_id", str), TuplesKt.to("business_id", this.this$0.LJFF())));
            }
            final PaidPreloadDataType paidPreloadDataType2 = this.$apiType;
            final EntBillPreloadAbility entBillPreloadAbility = this.this$0;
            final String str2 = this.$currentPreloadKey;
            final PaidSceneEnum paidSceneEnum = this.$sceneEnum;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0u7c
                /* JADX WARN: Removed duplicated region for block: B:20:0x0172 A[PHI: r6
                  0x0172: PHI (r6v1 int) = (r6v0 int), (r6v2 int) binds: [B:18:0x016e, B:12:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
                    /*
                        Method dump skipped, instructions count: 584
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1695810u7c.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            };
            this.L$0 = null;
            this.label = 2;
            if (flow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        String strLIZIZ2 = this.this$0.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("null buyPanelFlow with apiType=");
        sb2.append(this.$apiType);
        sb2.append(' ');
        ALogger.i(strLIZIZ2, StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }
}
