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
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftSenderTransDataHandler$readDataLoop$1", f = "DraftTransDataHandler.kt", i = {}, l = {90, 94}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class DraftSenderTransDataHandler$readDataLoop$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ DraftSenderTransDataHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftSenderTransDataHandler$readDataLoop$1(DraftSenderTransDataHandler draftSenderTransDataHandler, Continuation<? super DraftSenderTransDataHandler$readDataLoop$1> continuation) {
        super(2, continuation);
        this.this$0 = draftSenderTransDataHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftSenderTransDataHandler$readDataLoop$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DraftSenderTransDataHandler draftSenderTransDataHandler;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dra.dra2.ha.DraftSenderTransDataHandler$readDataLoop$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                C765970TuS.LIZJ().LIZ(th);
                DraftSenderTransDataHandler draftSenderTransDataHandler2 = this.this$0;
                DraftTransStage draftTransStage = draftSenderTransDataHandler2.LJII;
                this.label = 2;
                if (draftSenderTransDataHandler2.LJI(draftTransStage, th, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            ResultKt.throwOnFailure(obj);
        }
        do {
            draftSenderTransDataHandler = this.this$0;
            this.label = 1;
        } while (draftSenderTransDataHandler.LJ(this) != coroutine_suspended);
        return coroutine_suspended;
    }
}
