package com.bytedance.locallife.cube.impl;

import X.C1GEW;
import com.bytedance.locallife.cube.ExtFunctionKt;
import com.bytedance.locallife.cube.mob.PoiLynxKitMonitor;
import com.bytedance.locallife.cube.mob.PoiLynxKitReportInfo;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.locallife.cube.impl.CubeInstance$cubeTiming$1$1", f = "CubeInstance.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes47.dex */
public final class CubeInstance$cubeTiming$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1GEW $it;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CubeInstance$cubeTiming$1$1(C1GEW c1gew, Continuation<? super CubeInstance$cubeTiming$1$1> continuation) {
        super(2, continuation);
        this.$it = c1gew;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CubeInstance$cubeTiming$1$1(this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        JSONObject jSONObjectLIZLLL;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1GEW c1gew = this.$it;
            String str = c1gew.LJ;
            String str2 = c1gew.LIZIZ;
            Map<String, Object> map = c1gew.LIZJ;
            JSONObject jSONObjectLIZLLL2 = null;
            if (map != null) {
                jSONObjectLIZLLL = ExtFunctionKt.LIZLLL(map);
            } else {
                jSONObjectLIZLLL = null;
            }
            Map<String, Object> map2 = this.$it.LIZLLL;
            if (map2 != null) {
                jSONObjectLIZLLL2 = ExtFunctionKt.LIZLLL(map2);
            }
            PoiLynxKitReportInfo poiLynxKitReportInfo = new PoiLynxKitReportInfo(null, str2, jSONObjectLIZLLL, jSONObjectLIZLLL2, str);
            poiLynxKitReportInfo.setEventName("cube_instance_timeline");
            PoiLynxKitMonitor.LIZIZ(poiLynxKitReportInfo);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
