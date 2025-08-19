package com.ss.android.ugc.aweme.freeflowcard.freeflowmember;

import X.C1G1S;
import X.InterfaceC445720HTb;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager$freeFlowEventHelper$1", f = "FreeMemberManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class FreeMemberManager$freeFlowEventHelper$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $event;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FreeMemberManager$freeFlowEventHelper$1(String str, Continuation<? super FreeMemberManager$freeFlowEventHelper$1> continuation) {
        super(2, continuation);
        this.$event = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FreeMemberManager$freeFlowEventHelper$1(this.$event, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                InterfaceC445720HTb interfaceC445720HTbLJII = C1G1S.LJII();
                if (interfaceC445720HTbLJII != null) {
                    String str = this.$event;
                    FreeMemberManager freeMemberManager = FreeMemberManager.a;
                    interfaceC445720HTbLJII.onEvent(str, FreeMemberManager.LIZIZ());
                }
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fre1.fre13.FreeMemberManager$freeFlowEventHelper$1", "invokeSuspend", "java/lang/IllegalStateException", ProfileManager.VERSION);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
