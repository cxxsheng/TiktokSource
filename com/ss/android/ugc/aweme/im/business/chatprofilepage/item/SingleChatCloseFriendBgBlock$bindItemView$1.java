package com.ss.android.ugc.aweme.im.business.chatprofilepage.item;

import X.C0FSV;
import X.C394540FSf;
import X.C394640FSp;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.abtest.IMOneWayCFSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMEnableCFColorPopupExp;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.CloseFriendRelationUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatCloseFriendBgBlock$bindItemView$1", f = "SingleChatCloseFriendBgBlock.kt", i = {}, l = {GsonReflectExperiment.GSON_REDEX_CACHE_NEED}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SingleChatCloseFriendBgBlock$bindItemView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C394540FSf this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleChatCloseFriendBgBlock$bindItemView$1(C394540FSf c394540FSf, Continuation<? super SingleChatCloseFriendBgBlock$bindItemView$1> continuation) {
        super(2, continuation);
        this.this$0 = c394540FSf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SingleChatCloseFriendBgBlock$bindItemView$1(this.this$0, continuation);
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
                final C394540FSf c394540FSf = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0Lt7
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        boolean zLIZLLL;
                        IMUser iMUser = (IMUser) obj2;
                        if (IMOneWayCFSettings.LIZ()) {
                            zLIZLLL = CloseFriendRelationUtils.LJ(iMUser.getUid());
                        } else {
                            zLIZLLL = CloseFriendRelationUtils.LIZLLL(iMUser.getUid());
                        }
                        getClass();
                        boolean z = true;
                        int i2 = 0;
                        if (C1754270vdu.LIZIZ().LJLLJ() || !((Boolean) IMEnableCFColorPopupExp.LIZ.getValue()).booleanValue() || !CloseFriendRelationUtils.LIZIZ() || !zLIZLLL) {
                            z = false;
                        }
                        C394540FSf c394540FSf2 = c394540FSf;
                        if (!z) {
                            i2 = 8;
                        }
                        c394540FSf2.LJJIIJ(i2);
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
