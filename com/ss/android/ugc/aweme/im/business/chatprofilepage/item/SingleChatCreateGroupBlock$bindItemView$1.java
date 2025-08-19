package com.ss.android.ugc.aweme.im.business.chatprofilepage.item;

import X.C0FSU;
import X.C0FSV;
import X.C394640FSp;
import Y.ACListenerS21S0200000_8;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatCreateGroupBlock$bindItemView$1", f = "SingleChatCreateGroupBlock.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SingleChatCreateGroupBlock$bindItemView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C0FSU this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleChatCreateGroupBlock$bindItemView$1(C0FSU c0fsu, Continuation<? super SingleChatCreateGroupBlock$bindItemView$1> continuation) {
        super(2, continuation);
        this.this$0 = c0fsu;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SingleChatCreateGroupBlock$bindItemView$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objLIZ;
        MutableSharedFlow mutableSharedFlowLJIIIIZZ;
        Flow flowFilterNotNull;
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
            C394640FSp c394640FSp = this.this$0.d;
            if (c394640FSp != null) {
                objLIZ = c394640FSp.LIZ(C0FSV.class);
            } else {
                objLIZ = null;
            }
            C0FSV c0fsv = (C0FSV) objLIZ;
            if (c0fsv != null && (mutableSharedFlowLJIIIIZZ = c0fsv.LJIIIIZZ()) != null && (flowFilterNotNull = FlowKt.filterNotNull(mutableSharedFlowLJIIIIZZ)) != null) {
                final C0FSU c0fsu = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0FST
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        IMUser iMUser = (IMUser) obj2;
                        C0FSU c0fsu2 = c0fsu;
                        c0fsu2.getClass();
                        int i2 = 0;
                        if (iMUser.getFollowStatus() != 2 || Intrinsics.areEqual(iMUser.getUid(), C0FQE.LIZ()) || ConversationExtKt.LLJJJIL(iMUser)) {
                            i2 = 8;
                        }
                        c0fsu2.LJJIIJ(i2);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0fsu2.LJIILJJIL(), new ACListenerS21S0200000_8(c0fsu2, iMUser, 16));
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowFilterNotNull.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
