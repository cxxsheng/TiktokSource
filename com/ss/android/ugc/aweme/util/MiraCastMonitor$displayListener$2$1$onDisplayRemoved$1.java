package com.ss.android.ugc.aweme.util;

import android.hardware.display.DisplayManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.util.MiraCastMonitor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.ss.android.ugc.aweme.util.MiraCastMonitor$displayListener$2$1$onDisplayRemoved$1", f = "MiraCastMonitor.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MiraCastMonitor$displayListener$2$1$onDisplayRemoved$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $displayId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiraCastMonitor$displayListener$2$1$onDisplayRemoved$1(int i, Continuation<? super MiraCastMonitor$displayListener$2$1$onDisplayRemoved$1> continuation) {
        super(2, continuation);
        this.$displayId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MiraCastMonitor$displayListener$2$1$onDisplayRemoved$1(this.$displayId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            if (DelayKt.delay(310L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        DisplayManager displayManager = MiraCastMonitor.LJFF;
        if ((displayManager == null || displayManager.getDisplay(this.$displayId) == null) && (i = this.$displayId) != 0 && i == MiraCastMonitor.LIZIZ && MiraCastMonitor.LJ == MiraCastMonitor.MiraCastState.START) {
            MiraCastMonitor.LJ = MiraCastMonitor.MiraCastState.STOP;
            BuildersKt__Builders_commonKt.launch$default(MiraCastMonitor.LIZLLL, Dispatchers.getMain(), null, new MiraCastMonitor$notifyStop$1(i, System.currentTimeMillis() - MiraCastMonitor.LIZ, null), 2, null);
            Keva keva = MiraCastMonitor.LIZJ;
            if (keva != null) {
                keva.storeLong("mirrorTime", 0L);
            }
        }
        return Unit.INSTANCE;
    }
}
