package com.bytedance.locallife.cube.mob;

import X.C605102Hm;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.locallife.cube.experiments.CubeSettings;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

@DebugMetadata(c = "com.bytedance.locallife.cube.mob.PoiLynxKitMonitor$report$1", f = "PoiLynxKitMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class PoiLynxKitMonitor$report$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ PoiLynxKitReportInfo $info;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiLynxKitMonitor$report$1(PoiLynxKitReportInfo poiLynxKitReportInfo, Continuation<? super PoiLynxKitMonitor$report$1> continuation) {
        super(2, continuation);
        this.$info = poiLynxKitReportInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiLynxKitMonitor$report$1(this.$info, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CustomInfo.Builder builder = new CustomInfo.Builder(this.$info.getEventName());
            String cubeBid = CubeSettings.LIZ().getCubeBid();
            if (cubeBid == null) {
                cubeBid = "bid_poi";
            }
            builder.setBid(cubeBid);
            builder.setMetric(this.$info.getMetrics());
            builder.setUrl(C605102Hm.LIZ(this.$info.getUrl()));
            builder.setCategory(PoiLynxKitMonitor.LIZ(this.$info.getUrl(), this.$info.getEnterFrom(), this.$info.getCategory()));
            HybridMultiMonitor.getInstance().customReport(builder.build());
            PoiLynxKitMonitor.LIZJ(this.$info);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
