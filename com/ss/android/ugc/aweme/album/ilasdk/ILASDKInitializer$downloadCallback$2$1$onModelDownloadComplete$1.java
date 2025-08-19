package com.ss.android.ugc.aweme.album.ilasdk;

import X.C1776240wDL;
import androidx.core.view.MotionEventCompat;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer$downloadCallback$2$1$onModelDownloadComplete$1", f = "ILASDKInitializer.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_16}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ILASDKInitializer$downloadCallback$2$1$onModelDownloadComplete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $duration;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILASDKInitializer$downloadCallback$2$1$onModelDownloadComplete$1(long j, Continuation<? super ILASDKInitializer$downloadCallback$2$1$onModelDownloadComplete$1> continuation) {
        super(2, continuation);
        this.$duration = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ILASDKInitializer$downloadCallback$2$1$onModelDownloadComplete$1(this.$duration, continuation);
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
            ILASDKInitializer.LIZ.getClass();
            Lazy lazy = ILASDKInitializer.LJFF;
            if (((SharedFlow) lazy.getValue()).getReplayCache().isEmpty()) {
                MutableSharedFlow mutableSharedFlow = (MutableSharedFlow) lazy.getValue();
                JediUnitEvent jediUnitEvent = new JediUnitEvent();
                this.label = 1;
                if (mutableSharedFlow.emit(jediUnitEvent, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ILA-onModelDownloadComplete cost:");
        sb.append(this.$duration);
        c1776240wDL.LJIIJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }
}
