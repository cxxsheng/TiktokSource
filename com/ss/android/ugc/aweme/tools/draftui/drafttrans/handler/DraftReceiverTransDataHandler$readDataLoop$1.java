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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$readDataLoop$1", f = "DraftTransDataHandler.kt", i = {}, l = {337, 341}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class DraftReceiverTransDataHandler$readDataLoop$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ DraftReceiverTransDataHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftReceiverTransDataHandler$readDataLoop$1(DraftReceiverTransDataHandler draftReceiverTransDataHandler, Continuation<? super DraftReceiverTransDataHandler$readDataLoop$1> continuation) {
        super(2, continuation);
        this.this$0 = draftReceiverTransDataHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftReceiverTransDataHandler$readDataLoop$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DraftReceiverTransDataHandler draftReceiverTransDataHandler;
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dra.dra2.ha.DraftReceiverTransDataHandler$readDataLoop$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                C765970TuS.LIZJ().LIZ(th);
                DraftReceiverTransDataHandler draftReceiverTransDataHandler2 = this.this$0;
                DraftTransStage draftTransStage = draftReceiverTransDataHandler2.LJI;
                this.label = 2;
                if (draftReceiverTransDataHandler2.LJII(draftTransStage, th, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            ResultKt.throwOnFailure(obj);
        }
        do {
            draftReceiverTransDataHandler = this.this$0;
            this.label = 1;
        } while (draftReceiverTransDataHandler.LJ(this) != coroutine_suspended);
        return coroutine_suspended;
    }
}
