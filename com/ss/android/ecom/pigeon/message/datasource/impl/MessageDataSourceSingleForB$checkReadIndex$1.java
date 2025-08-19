package com.ss.android.ecom.pigeon.message.datasource.impl;

import Y.AComparatorS78S0000000_25;
import com.ss.android.ecom.pigeon.conv.model.IConversationModel;
import com.ss.android.ecom.pigeon.message.model.IMessageBCModel;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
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
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ecom.pigeon.message.datasource.impl.MessageDataSourceSingleForB$checkReadIndex$1", f = "MessageDataSourceSingleForB.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class MessageDataSourceSingleForB$checkReadIndex$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<IMessageBCModel> $opList;
    public int label;
    public final /* synthetic */ MessageDataSourceSingleForB<CONV_TYPE, MSG_TYPE> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MessageDataSourceSingleForB$checkReadIndex$1(List<? extends IMessageBCModel> list, MessageDataSourceSingleForB<CONV_TYPE, MSG_TYPE> messageDataSourceSingleForB, Continuation<? super MessageDataSourceSingleForB$checkReadIndex$1> continuation) {
        super(2, continuation);
        this.$opList = list;
        this.this$0 = messageDataSourceSingleForB;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MessageDataSourceSingleForB$checkReadIndex$1(this.$opList, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IConversationModel iConversationModelLJFF;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<IMessageModel> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(this.$opList, new AComparatorS78S0000000_25(35));
            MessageDataSourceSingleForB<CONV_TYPE, MSG_TYPE> messageDataSourceSingleForB = this.this$0;
            for (IMessageModel iMessageModel : listSortedWith) {
                messageDataSourceSingleForB.getClass();
                if (!iMessageModel.isSelf() && iMessageModel.getSenderRole() == 1 && (iConversationModelLJFF = messageDataSourceSingleForB.LJFF()) != null) {
                    messageDataSourceSingleForB.LJIILIIL.LIZIZ.LIZJ(iMessageModel.LIZJ(), iConversationModelLJFF.getConversationIdIMCloud(), iConversationModelLJFF.getBizConversationId(), iConversationModelLJFF.getPigeonBizType(), false);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
