package com.ss.android.ugc.aweme.homepage.tab.bottom;

import X.C1102660egv;
import X.C2307681FEl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent$showAnimation$3$1$params$1", f = "MPFBottomTabComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class MPFBottomTabComponent$showAnimation$3$1$params$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C2307681FEl>, Object> {
    public final /* synthetic */ String $bizId;
    public final /* synthetic */ long $startTime;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MPFBottomTabComponent$showAnimation$3$1$params$1(String str, long j, Continuation<? super MPFBottomTabComponent$showAnimation$3$1$params$1> continuation) {
        super(2, continuation);
        this.$bizId = str;
        this.$startTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MPFBottomTabComponent$showAnimation$3$1$params$1(this.$bizId, this.$startTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C2307681FEl> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C2307681FEl c2307681FElLIZ = C1102660egv.LIZIZ.LIZ(this.$bizId);
            if (c2307681FElLIZ != null) {
                c2307681FElLIZ.LJIIJ = this.$startTime;
                return c2307681FElLIZ;
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
