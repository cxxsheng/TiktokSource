package com.ss.android.ugc.aweme.payment.perf.lynx;

import X.C1694690u5o;
import X.C1694700u5p;
import X.InterfaceC1694710u5q;
import android.content.Context;
import android.os.Looper;
import android.os.MessageQueue;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.payment.experiment.LynxViewPreloadExperiment;
import com.ss.android.ugc.aweme.payment.perf.lynx.LynxViewPreloadManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.perf.lynx.LynxViewPreloadManager$preload$1", f = "LynxViewPreloadManager.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class LynxViewPreloadManager$preload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $activity;
    public final /* synthetic */ IAnnieXLifeCycle $annieXLifeCycle;
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ String $eventType;
    public final /* synthetic */ InterfaceC1694710u5q $factory;
    public final /* synthetic */ VideoItemParams $videoItemParams;
    public final /* synthetic */ long $workScene;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxViewPreloadManager$preload$1(Context context, long j, String str, VideoItemParams videoItemParams, Aweme aweme, IAnnieXLifeCycle iAnnieXLifeCycle, InterfaceC1694710u5q interfaceC1694710u5q, Continuation<? super LynxViewPreloadManager$preload$1> continuation) {
        super(2, continuation);
        this.$activity = context;
        this.$workScene = j;
        this.$eventType = str;
        this.$videoItemParams = videoItemParams;
        this.$aweme = aweme;
        this.$annieXLifeCycle = iAnnieXLifeCycle;
        this.$factory = interfaceC1694710u5q;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LynxViewPreloadManager$preload$1(this.$activity, this.$workScene, this.$eventType, this.$videoItemParams, this.$aweme, this.$annieXLifeCycle, this.$factory, continuation);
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
            LynxViewPreloadManager lynxViewPreloadManager = LynxViewPreloadManager.LIZ;
            Context context = this.$activity;
            this.label = 1;
            if (lynxViewPreloadManager.LJ(context, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        long j = this.$workScene;
        if (j != InterfaceC1694710u5q.LIZIZ && j != InterfaceC1694710u5q.LIZJ) {
            if (j == InterfaceC1694710u5q.LIZ) {
                int i2 = C1694700u5p.LIZ[LynxViewPreloadExperiment.LIZIZ().ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        TransmitHandler transmitHandler = LynxViewPreloadManager.LIZIZ;
                        final Context context2 = this.$activity;
                        final String str = this.$eventType;
                        final VideoItemParams videoItemParams = this.$videoItemParams;
                        final Aweme aweme = this.$aweme;
                        final IAnnieXLifeCycle iAnnieXLifeCycle = this.$annieXLifeCycle;
                        final InterfaceC1694710u5q interfaceC1694710u5q = this.$factory;
                        Boxing.boxBoolean(transmitHandler.postDelayed(new Runnable() { // from class: X.0u5r
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                LynxViewPreloadManager lynxViewPreloadManager2 = LynxViewPreloadManager.LIZ;
                                LynxViewPreloadManager.LJI(context2, str, videoItemParams, aweme, iAnnieXLifeCycle, interfaceC1694710u5q);
                            }
                        }, ((C1694690u5o) LynxViewPreloadExperiment.LIZIZ.getValue()).LIZLLL()));
                    }
                } else {
                    MessageQueue messageQueueMyQueue = Looper.myQueue();
                    final Context context3 = this.$activity;
                    final String str2 = this.$eventType;
                    final VideoItemParams videoItemParams2 = this.$videoItemParams;
                    final Aweme aweme2 = this.$aweme;
                    final IAnnieXLifeCycle iAnnieXLifeCycle2 = this.$annieXLifeCycle;
                    final InterfaceC1694710u5q interfaceC1694710u5q2 = this.$factory;
                    messageQueueMyQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0u5t
                        @Override // android.os.MessageQueue.IdleHandler
                        public final boolean queueIdle() {
                            LynxViewPreloadManager lynxViewPreloadManager2 = LynxViewPreloadManager.LIZ;
                            LynxViewPreloadManager.LJI(context3, str2, videoItemParams2, aweme2, iAnnieXLifeCycle2, interfaceC1694710u5q2);
                            return false;
                        }
                    });
                }
            }
        } else {
            LynxViewPreloadManager lynxViewPreloadManager2 = LynxViewPreloadManager.LIZ;
            LynxViewPreloadManager.LJI(this.$activity, this.$eventType, this.$videoItemParams, this.$aweme, this.$annieXLifeCycle, this.$factory);
        }
        return Unit.INSTANCE;
    }
}
