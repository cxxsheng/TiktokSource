package com.ss.android.ugc.aweme.homepage.dot;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.dot.TabBadgeStyleMonitorManager$monitorBadgeStyle$shouldSpecialStyle$1$1", f = "TabBadgeStyleMonitorManager.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class TabBadgeStyleMonitorManager$monitorBadgeStyle$shouldSpecialStyle$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Double>, Object> {
    public final /* synthetic */ TabBadgeStyleMonitorManager $this_getShouldSpecialStyle;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabBadgeStyleMonitorManager$monitorBadgeStyle$shouldSpecialStyle$1$1(TabBadgeStyleMonitorManager tabBadgeStyleMonitorManager, Continuation<? super TabBadgeStyleMonitorManager$monitorBadgeStyle$shouldSpecialStyle$1$1> continuation) {
        super(2, continuation);
        this.$this_getShouldSpecialStyle = tabBadgeStyleMonitorManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TabBadgeStyleMonitorManager$monitorBadgeStyle$shouldSpecialStyle$1$1(this.$this_getShouldSpecialStyle, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Double> continuation) {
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
            TabBadgeStyleMonitorManager tabBadgeStyleMonitorManager = this.$this_getShouldSpecialStyle;
            this.label = 1;
            obj = tabBadgeStyleMonitorManager.LIZ(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
