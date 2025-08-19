package com.ss.android.ugc.aweme.playlet.playfailed;

import X.C1312000k8Z;
import X.InterfaceC1310080k5T;
import com.ss.android.ugc.aweme.exp.PlayletPlayFailedRefreshSettings;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.playfailed.PlayletPlayFailComponent$onRefreshSeries$1", f = "PlayletPlayFailComponent.kt", i = {}, l = {CameraPositionSearchWaitTime.DEFAULT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class PlayletPlayFailComponent$onRefreshSeries$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ PlayletPlayFailComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletPlayFailComponent$onRefreshSeries$1(PlayletPlayFailComponent playletPlayFailComponent, Continuation<? super PlayletPlayFailComponent$onRefreshSeries$1> continuation) {
        super(2, continuation);
        this.this$0 = playletPlayFailComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayletPlayFailComponent$onRefreshSeries$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC1310080k5T legacy;
        SimVideoUrlModel simVideoUrlModel;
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
            if (DelayKt.delay(1500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (PlayletPlayFailedRefreshSettings.LIZ().LJ()) {
            ISimPlayer iSimPlayerLLIIJLIL = this.this$0.a.feedPlayerContext().LJIIJ().LLIIJLIL();
            if (iSimPlayerLLIIJLIL != null && (legacy = iSimPlayerLLIIJLIL.getLegacy()) != null && (simVideoUrlModel = ((C1312000k8Z) legacy).LIZ.LIZLLL) != null) {
                if (!PlayletPlayFailedUtils.LIZJ(simVideoUrlModel.getCdnUrlExpired(), null, "onRefreshSeries") && PlayletPlayFailedUtils.LIZLLL(this.this$0.getCurrentAweme(), "onRefreshSeries")) {
                    PlayletPlayFailComponent playletPlayFailComponent = this.this$0;
                    playletPlayFailComponent.LJLLI(playletPlayFailComponent.getCurrentAweme(), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("data_from", "onRefreshSeries_check")));
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }
}
