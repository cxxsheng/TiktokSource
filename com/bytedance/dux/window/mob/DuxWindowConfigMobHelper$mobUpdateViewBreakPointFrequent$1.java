package com.bytedance.dux.window.mob;

import X.C08HR;
import X.C1EI9;
import X.C2333508yQ;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.dux.window.mob.DuxWindowConfigMobHelper$mobUpdateViewBreakPointFrequent$1", f = "DuxWindowConfigMobHelper.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class DuxWindowConfigMobHelper$mobUpdateViewBreakPointFrequent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, String> $param;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxWindowConfigMobHelper$mobUpdateViewBreakPointFrequent$1(Map<String, String> map, Continuation<? super DuxWindowConfigMobHelper$mobUpdateViewBreakPointFrequent$1> continuation) {
        super(2, continuation);
        this.$param = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DuxWindowConfigMobHelper$mobUpdateViewBreakPointFrequent$1(this.$param, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Map<String, String> params = this.$param;
        Intrinsics.checkNotNullParameter(params, "params");
        C08HR c08hr = C2333508yQ.LIZ;
        if (c08hr != null) {
            c08hr.LIZJ("update_view_break_point_frequent", params);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateViewBreakPoint call frequent！ ");
        sb.append(this.$param);
        C1EI9.LIZIZ("DuxWindowConfigMobHelper", StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }
}
