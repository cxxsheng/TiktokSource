package com.ss.android.ecom.pigeon.message.datasource.impl;

import com.ss.android.ecom.pigeon.conv.model.IConversationBCModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.message.model.IMessageBCModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ecom.pigeon.message.datasource.impl.MessageDataSourceBC$loadMoreHistoryFromPigeon$1$dbHistoryList$1", f = "MessageDataSourceBC.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class MessageDataSourceBC$loadMoreHistoryFromPigeon$1$dbHistoryList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ArrayList<IMProxyMessage>>, Object> {
    public int label;
    public final /* synthetic */ MessageDataSourceBC<IConversationBCModel, IMessageBCModel> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageDataSourceBC$loadMoreHistoryFromPigeon$1$dbHistoryList$1(MessageDataSourceBC<IConversationBCModel, IMessageBCModel> messageDataSourceBC, Continuation<? super MessageDataSourceBC$loadMoreHistoryFromPigeon$1$dbHistoryList$1> continuation) {
        super(2, continuation);
        this.this$0 = messageDataSourceBC;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MessageDataSourceBC$loadMoreHistoryFromPigeon$1$dbHistoryList$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ArrayList<IMProxyMessage>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String uid;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            MessageDataSourceBC<IConversationBCModel, IMessageBCModel> messageDataSourceBC = this.this$0;
            String conversationId = messageDataSourceBC.LIZJ().getConversationId();
            int i = this.this$0.LIZLLL.LIZ;
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            List<IMProxyMessage> listInitMessageFromMsgDao = messageDataSourceBC.LIZLLL().initMessageFromMsgDao(conversationId, i);
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < listInitMessageFromMsgDao.size(); i2++) {
                IMProxyMessage iMProxyMessage = listInitMessageFromMsgDao.get(i2);
                if (iMProxyMessage.getMsgStatus() != 3 || (uid = this.this$0.LJIIL.getUid()) == null) {
                    break;
                }
                long sender = iMProxyMessage.getSender();
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid);
                if (longOrNull == null || sender != longOrNull.longValue()) {
                    break;
                }
                arrayList.add(iMProxyMessage);
            }
            return arrayList;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
