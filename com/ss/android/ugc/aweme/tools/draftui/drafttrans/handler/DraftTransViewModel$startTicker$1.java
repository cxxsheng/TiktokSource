package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import X.C765970TuS;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.TickerChannelsKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$startTicker$1", f = "DraftTransViewModel.kt", i = {}, l = {474}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class DraftTransViewModel$startTicker$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ DraftTransViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftTransViewModel$startTicker$1(DraftTransViewModel draftTransViewModel, Continuation<? super DraftTransViewModel$startTicker$1> continuation) {
        super(2, continuation);
        this.this$0 = draftTransViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftTransViewModel$startTicker$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                ReceiveChannel<Unit> receiveChannel = this.this$0.y;
                if (receiveChannel != null) {
                    ReceiveChannel.DefaultImpls.cancel$default(receiveChannel, null, 1, null);
                }
                this.this$0.y = TickerChannelsKt.ticker$default(60000L, 60000L, null, null, 12, null);
                ReceiveChannel<Unit> receiveChannel2 = this.this$0.y;
                if (receiveChannel2 != null) {
                    this.label = 1;
                    if (receiveChannel2.receive(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            DraftTransViewModel draftTransViewModel = this.this$0;
            draftTransViewModel.o = false;
            draftTransViewModel.sl1();
            draftTransViewModel.rl1();
            draftTransViewModel.setState(AFLambdaS387S0000000_29.get$arr$(225));
            ReceiveChannel<Unit> receiveChannel3 = this.this$0.y;
            if (receiveChannel3 != null) {
                ReceiveChannel.DefaultImpls.cancel$default(receiveChannel3, null, 1, null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra2.ha.DraftTransViewModel$startTicker$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            C765970TuS.LIZJ().LIZ(e);
        }
        return Unit.INSTANCE;
    }
}
