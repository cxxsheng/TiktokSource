package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import X.C1382570lyO;
import X.C1382580lyP;
import X.C1382620lyT;
import X.C1383060lzB;
import X.C765970TuS;
import X.C960860b0D;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftSenderTransDataHandler$writeRetryDraftMsg$1", f = "DraftTransDataHandler.kt", i = {}, l = {186, 189}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class DraftSenderTransDataHandler$writeRetryDraftMsg$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C960860b0D $info;
    public int label;
    public final /* synthetic */ DraftSenderTransDataHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftSenderTransDataHandler$writeRetryDraftMsg$1(DraftSenderTransDataHandler draftSenderTransDataHandler, C960860b0D c960860b0D, Continuation<? super DraftSenderTransDataHandler$writeRetryDraftMsg$1> continuation) {
        super(2, continuation);
        this.this$0 = draftSenderTransDataHandler;
        this.$info = c960860b0D;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftSenderTransDataHandler$writeRetryDraftMsg$1(this.this$0, this.$info, continuation);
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
                if (i == 1 || i == 2) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                this.this$0.LJII = DraftTransStage.RETRY;
                C1383060lzB c1383060lzB = this.this$0.LIZJ;
                C960860b0D c960860b0D = this.$info;
                this.label = 1;
                C1382570lyO.LIZ("sender_retry_send");
                Object objLIZJ = C1382580lyP.LIZJ(c1383060lzB, new C1382620lyT("sender_retry_send", c960860b0D), this);
                if (objLIZJ != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objLIZJ = Unit.INSTANCE;
                }
                if (objLIZJ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra2.ha.DraftSenderTransDataHandler$writeRetryDraftMsg$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            C765970TuS.LIZJ().LIZ(e);
            DraftSenderTransDataHandler draftSenderTransDataHandler = this.this$0;
            DraftTransStage draftTransStage = DraftTransStage.RETRY;
            this.label = 2;
            if (draftSenderTransDataHandler.LJI(draftTransStage, e, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
