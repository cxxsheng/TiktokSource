package com.ss.android.ugc.aweme.im.business.publish.preview;

import X.C1727100uw5;
import X.C581270MkE;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPublishConfigSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellAdapterController;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.publish.preview.MsgPublishPreviewFragment$loadData$1", f = "MsgPublishPreviewFragment.kt", i = {0, 1}, l = {411, 424}, m = "invokeSuspend", n = {"startTime", "controller"}, s = {"J$0", "L$0"})
/* loaded from: classes29.dex */
public final class MsgPublishPreviewFragment$loadData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SessionInfo $session;
    public long J$0;
    public Object L$0;
    public int label;
    public final /* synthetic */ MsgPublishPreviewFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgPublishPreviewFragment$loadData$1(MsgPublishPreviewFragment msgPublishPreviewFragment, SessionInfo sessionInfo, Continuation<? super MsgPublishPreviewFragment$loadData$1> continuation) {
        super(2, continuation);
        this.this$0 = msgPublishPreviewFragment;
        this.$session = sessionInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MsgPublishPreviewFragment$loadData$1(this.this$0, this.$session, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        int iIntValue;
        CellAdapterController cellAdapterControllerMV;
        Object objWithContext = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    cellAdapterControllerMV = (CellAdapterController) this.L$0;
                    ResultKt.throwOnFailure(objWithContext);
                    cellAdapterControllerMV.LIZ("MsgPublishPreviewFragment", -1, new ALambdaS559S0200000_34(this.this$0, cellAdapterControllerMV, 64));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = this.J$0;
            ResultKt.throwOnFailure(objWithContext);
        } else {
            ResultKt.throwOnFailure(objWithContext);
            jCurrentTimeMillis = System.currentTimeMillis();
            Object value = this.this$0.g.getValue();
            String conversationId = this.$session.getConversationId();
            if (conversationId == null) {
                conversationId = "";
            }
            List<Message> listEmptyList = this.this$0.f;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Integer numKV = this.this$0.KV();
            if (numKV != null) {
                iIntValue = numKV.intValue();
            } else {
                iIntValue = 0;
            }
            C581270MkE c581270MkE = (C581270MkE) this.this$0.j.LIZ.LIZLLL.LIZ(C581270MkE.class, null);
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            value.getClass();
            C1727100uw5.LIZ.getClass();
            objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new MsgPublishCheckHelper$cloneAndHandleMsgList$2(iIntValue, conversationId, listEmptyList, c581270MkE, null), this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List<? extends Message> list = (List) objWithContext;
        cellAdapterControllerMV = this.this$0.MV();
        if (cellAdapterControllerMV == null) {
            return Unit.INSTANCE;
        }
        cellAdapterControllerMV.LJIIJ(0, list);
        long jLJIIIIZZ = IMMsgPublishConfigSetting.LIZJ().LJIIIIZZ() - (System.currentTimeMillis() - jCurrentTimeMillis);
        if (jLJIIIIZZ > 0) {
            this.L$0 = cellAdapterControllerMV;
            this.label = 2;
            if (DelayKt.delay(jLJIIIIZZ, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        cellAdapterControllerMV.LIZ("MsgPublishPreviewFragment", -1, new ALambdaS559S0200000_34(this.this$0, cellAdapterControllerMV, 64));
        return Unit.INSTANCE;
    }
}
