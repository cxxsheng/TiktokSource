package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate;

import X.C0FF8;
import X.C1706920uPX;
import com.bytedance.im.core.model.MessageReadStatusModel;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.ReadStateViewModelV2$setup$1$onMsgInit$1", f = "ReadStateViewModelV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class ReadStateViewModelV2$setup$1$onMsgInit$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ MessageReadStatusModel $snapReadModel;
    public final /* synthetic */ C1706920uPX $snapSelfMsg;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadStateViewModelV2$setup$1$onMsgInit$1(MessageReadStatusModel messageReadStatusModel, C1706920uPX c1706920uPX, Continuation<? super ReadStateViewModelV2$setup$1$onMsgInit$1> continuation) {
        super(2, continuation);
        this.$snapReadModel = messageReadStatusModel;
        this.$snapSelfMsg = c1706920uPX;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReadStateViewModelV2$setup$1$onMsgInit$1(this.$snapReadModel, this.$snapSelfMsg, continuation);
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
            List<Long> readUidList = this.$snapReadModel.getReadUidList();
            Intrinsics.checkNotNullExpressionValue(readUidList, "getReadUidList(...)");
            List<Long> listTake = CollectionsKt___CollectionsKt.take(readUidList, 3);
            if (listTake != null) {
                C1706920uPX c1706920uPX = this.$snapSelfMsg;
                for (Long l : listTake) {
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LIZ = l.toString();
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LJ = "ReadStateController-getIMUser-uid-secuid";
                    IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
                    if (iMUserLJJ != null) {
                        c1706920uPX.LIZLLL.add(iMUserLJJ);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
