package com.ss.android.ugc.aweme.util;

import android.hardware.display.DisplayManager;
import android.view.Display;
import com.ss.android.ugc.aweme.util.MiraCastMonitor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.util.MiraCastMonitor$displayListener$2$1$onDisplayAdded$1", f = "MiraCastMonitor.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MiraCastMonitor$displayListener$2$1$onDisplayAdded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $displayId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiraCastMonitor$displayListener$2$1$onDisplayAdded$1(int i, Continuation<? super MiraCastMonitor$displayListener$2$1$onDisplayAdded$1> continuation) {
        super(2, continuation);
        this.$displayId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MiraCastMonitor$displayListener$2$1$onDisplayAdded$1(this.$displayId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Display display;
        int i;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(300L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        DisplayManager displayManager = MiraCastMonitor.LJFF;
        if (displayManager != null && (display = displayManager.getDisplay(this.$displayId)) != null && (i = this.$displayId) != 0 && MiraCastMonitor.LJ != MiraCastMonitor.MiraCastState.START) {
            MiraCastMonitor.LIZIZ = i;
            MiraCastMonitor.LIZLLL(i, display, MiraCastMonitor.LIZ(display));
        }
        return Unit.INSTANCE;
    }
}
