package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import X.C0UYU;
import X.C1382570lyO;
import X.C1382580lyP;
import X.C1382650lyW;
import X.C1383060lzB;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$writeReceiveDraftBeginMsg$1", f = "DraftTransDataHandler.kt", i = {}, l = {394, 398, 400}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class DraftReceiverTransDataHandler$writeReceiveDraftBeginMsg$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0UYU $receiveDraftBeginInfo;
    public int label;
    public final /* synthetic */ DraftReceiverTransDataHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftReceiverTransDataHandler$writeReceiveDraftBeginMsg$1(DraftReceiverTransDataHandler draftReceiverTransDataHandler, C0UYU c0uyu, Continuation<? super DraftReceiverTransDataHandler$writeReceiveDraftBeginMsg$1> continuation) {
        super(2, continuation);
        this.this$0 = draftReceiverTransDataHandler;
        this.$receiveDraftBeginInfo = c0uyu;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftReceiverTransDataHandler$writeReceiveDraftBeginMsg$1(this.this$0, this.$receiveDraftBeginInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DraftTransStage draftTransStage;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1 && i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                DraftReceiverTransDataHandler draftReceiverTransDataHandler = this.this$0;
                if (this.$receiveDraftBeginInfo.LIZJ()) {
                    draftTransStage = DraftTransStage.TRANSFER;
                } else {
                    draftTransStage = DraftTransStage.END;
                }
                draftReceiverTransDataHandler.LJI = draftTransStage;
                C1383060lzB c1383060lzB = this.this$0.LIZJ;
                C0UYU c0uyu = this.$receiveDraftBeginInfo;
                this.label = 1;
                C1382570lyO.LIZ("receive_draft_begin");
                Object objLIZJ = C1382580lyP.LIZJ(c1383060lzB, new C1382650lyW("receive_draft_begin", c0uyu), this);
                if (objLIZJ != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objLIZJ = Unit.INSTANCE;
                }
                if (objLIZJ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra2.ha.DraftReceiverTransDataHandler$writeReceiveDraftBeginMsg$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            C765970TuS.LIZJ().LIZ(e);
            if (this.$receiveDraftBeginInfo.LIZJ()) {
                DraftReceiverTransDataHandler draftReceiverTransDataHandler2 = this.this$0;
                DraftTransStage draftTransStage2 = DraftTransStage.TRANSFER;
                this.label = 2;
                if (draftReceiverTransDataHandler2.LJII(draftTransStage2, e, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                DraftReceiverTransDataHandler draftReceiverTransDataHandler3 = this.this$0;
                DraftTransStage draftTransStage3 = DraftTransStage.END;
                this.label = 3;
                if (draftReceiverTransDataHandler3.LJII(draftTransStage3, e, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
