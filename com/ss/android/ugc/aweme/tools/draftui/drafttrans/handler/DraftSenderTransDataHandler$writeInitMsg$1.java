package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import X.C1382410ly8;
import X.C1382570lyO;
import X.C1382580lyP;
import X.C1382630lyU;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftSenderTransDataHandler$writeInitMsg$1", f = "DraftTransDataHandler.kt", i = {}, l = {131, 134}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class DraftSenderTransDataHandler$writeInitMsg$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1382410ly8 $bundle;
    public int label;
    public final /* synthetic */ DraftSenderTransDataHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftSenderTransDataHandler$writeInitMsg$1(DraftSenderTransDataHandler draftSenderTransDataHandler, C1382410ly8 c1382410ly8, Continuation<? super DraftSenderTransDataHandler$writeInitMsg$1> continuation) {
        super(2, continuation);
        this.this$0 = draftSenderTransDataHandler;
        this.$bundle = c1382410ly8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftSenderTransDataHandler$writeInitMsg$1(this.this$0, this.$bundle, continuation);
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
                this.this$0.LJII = DraftTransStage.INIT;
                C1383060lzB c1383060lzB = this.this$0.LIZJ;
                C1382410ly8 c1382410ly8 = this.$bundle;
                this.label = 1;
                C1382570lyO.LIZ("sender_init_success");
                Object objLIZJ = C1382580lyP.LIZJ(c1383060lzB, new C1382630lyU("sender_init_success", c1382410ly8), this);
                if (objLIZJ != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objLIZJ = Unit.INSTANCE;
                }
                if (objLIZJ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra2.ha.DraftSenderTransDataHandler$writeInitMsg$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            C765970TuS.LIZJ().LIZ(e);
            DraftSenderTransDataHandler draftSenderTransDataHandler = this.this$0;
            DraftTransStage draftTransStage = DraftTransStage.INIT;
            this.label = 2;
            if (draftSenderTransDataHandler.LJI(draftTransStage, e, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
