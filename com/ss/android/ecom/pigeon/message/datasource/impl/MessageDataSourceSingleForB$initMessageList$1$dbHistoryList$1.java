package com.ss.android.ecom.pigeon.message.datasource.impl;

import X.AbstractC1100010ece;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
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

@DebugMetadata(c = "com.ss.android.ecom.pigeon.message.datasource.impl.MessageDataSourceSingleForB$initMessageList$1$dbHistoryList$1", f = "MessageDataSourceSingleForB.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class MessageDataSourceSingleForB$initMessageList$1$dbHistoryList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ArrayList<IMProxyMessage>>, Object> {
    public int label;
    public final /* synthetic */ MessageDataSourceSingleForB<CONV_TYPE, MSG_TYPE> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageDataSourceSingleForB$initMessageList$1$dbHistoryList$1(MessageDataSourceSingleForB<CONV_TYPE, MSG_TYPE> messageDataSourceSingleForB, Continuation<? super MessageDataSourceSingleForB$initMessageList$1$dbHistoryList$1> continuation) {
        super(2, continuation);
        this.this$0 = messageDataSourceSingleForB;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MessageDataSourceSingleForB$initMessageList$1$dbHistoryList$1(this.this$0, continuation);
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
            AbstractC1100010ece abstractC1100010ece = this.this$0;
            String conversationId = abstractC1100010ece.LIZJ().getConversationId();
            int i = this.this$0.LIZLLL.LIZ;
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            List<IMProxyMessage> listInitMessageFromMsgDao = abstractC1100010ece.LIZLLL().initMessageFromMsgDao(conversationId, i);
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < listInitMessageFromMsgDao.size(); i2++) {
                IMProxyMessage iMProxyMessage = listInitMessageFromMsgDao.get(i2);
                if (iMProxyMessage.getMsgStatus() != 3 || (uid = this.this$0.LJIILIIL.getUid()) == null) {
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
