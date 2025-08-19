package com.bytedance.locallife.aweme.groupon.container.impl.refresh;

import X.C972280bId;
import X.C972310bIg;
import X.C973600bKl;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2RefreshHandler$refresh$1$4$2$1", f = "NearbyC2RefreshHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyC2RefreshHandler$refresh$1$4$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C973600bKl $event;
    public final /* synthetic */ C972280bId $monitorConfig;
    public final /* synthetic */ List<C972310bIg> $monitorRefreshResult;
    public final /* synthetic */ long $startTime;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2RefreshHandler$refresh$1$4$2$1(C972280bId c972280bId, C973600bKl c973600bKl, List<C972310bIg> list, long j, Continuation<? super NearbyC2RefreshHandler$refresh$1$4$2$1> continuation) {
        super(2, continuation);
        this.$monitorConfig = c972280bId;
        this.$event = c973600bKl;
        this.$monitorRefreshResult = list;
        this.$startTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyC2RefreshHandler$refresh$1$4$2$1(this.$monitorConfig, this.$event, this.$monitorRefreshResult, this.$startTime, continuation);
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
            this.$monitorConfig.LIZJ.invoke(this.$event, this.$monitorRefreshResult, Boxing.boxLong(System.currentTimeMillis() - this.$startTime));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
