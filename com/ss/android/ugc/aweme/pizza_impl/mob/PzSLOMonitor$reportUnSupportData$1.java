package com.ss.android.ugc.aweme.pizza_impl.mob;

import X.C1790570waS;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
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
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pizza_impl.mob.PzSLOMonitor$reportUnSupportData$1", f = "PzSLOMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class PzSLOMonitor$reportUnSupportData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $domains;
    public final /* synthetic */ List<String> $strategies;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PzSLOMonitor$reportUnSupportData$1(List<String> list, List<String> list2, Continuation<? super PzSLOMonitor$reportUnSupportData$1> continuation) {
        super(2, continuation);
        this.$domains = list;
        this.$strategies = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PzSLOMonitor$reportUnSupportData$1(this.$domains, this.$strategies, continuation);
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
            C1790570waS c1790570waS = C1790570waS.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("domains:");
            sb.append(this.$domains);
            sb.append(" \tstrategies:");
            sb.append(this.$strategies);
            c1790570waS.LJI("UnSupportData", StringBuilderCache.release(sb));
            JSONObject jSONObject = new JSONObject();
            List<String> list = this.$domains;
            List<String> list2 = this.$strategies;
            if (list != null && !list.isEmpty()) {
                jSONObject.put("domains", list);
            }
            if (list2 != null && !list2.isEmpty()) {
                jSONObject.put("strategies", list2);
            }
            BasePzSLO.LIZIZ(2, "nonsupport_config_data", jSONObject);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
