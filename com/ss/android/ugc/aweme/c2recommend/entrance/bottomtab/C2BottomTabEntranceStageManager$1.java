package com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab;

import X.C855560XaZ;
import X.C855570Xaa;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.C2BottomTabStyleConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS30S0100100_1;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.C2BottomTabEntranceStageManager$1", f = "C2BottomTabEntranceStageManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class C2BottomTabEntranceStageManager$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C855570Xaa $config;
    public int label;
    public final /* synthetic */ C855560XaZ this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2BottomTabEntranceStageManager$1(C855570Xaa c855570Xaa, C855560XaZ c855560XaZ, Continuation<? super C2BottomTabEntranceStageManager$1> continuation) {
        super(2, continuation);
        this.$config = c855570Xaa;
        this.this$0 = c855560XaZ;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2BottomTabEntranceStageManager$1(this.$config, this.this$0, continuation);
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
            long jUptimeMillis = SystemClock.uptimeMillis();
            C2BottomTabStyleConfig c2BottomTabStyleConfigLIZIZ = this.$config.LIZIZ();
            if (c2BottomTabStyleConfigLIZIZ != null) {
                c2BottomTabStyleConfigLIZIZ.LIZJ(new ALambdaS30S0100100_1(this.this$0, jUptimeMillis, 0));
                return Unit.INSTANCE;
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
