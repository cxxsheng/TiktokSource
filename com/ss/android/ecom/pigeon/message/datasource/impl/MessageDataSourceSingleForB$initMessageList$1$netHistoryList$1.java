package com.ss.android.ecom.pigeon.message.datasource.impl;

import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ecom.pigeon.message.datasource.impl.MessageDataSourceSingleForB$initMessageList$1$netHistoryList$1", f = "MessageDataSourceSingleForB.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class MessageDataSourceSingleForB$initMessageList$1$netHistoryList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends IMProxyMessage>>, Object> {
    public int label;
    public final /* synthetic */ MessageDataSourceSingleForB<CONV_TYPE, MSG_TYPE> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageDataSourceSingleForB$initMessageList$1$netHistoryList$1(MessageDataSourceSingleForB<CONV_TYPE, MSG_TYPE> messageDataSourceSingleForB, Continuation<? super MessageDataSourceSingleForB$initMessageList$1$netHistoryList$1> continuation) {
        super(2, continuation);
        this.this$0 = messageDataSourceSingleForB;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MessageDataSourceSingleForB$initMessageList$1$netHistoryList$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends IMProxyMessage>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            MessageDataSourceSingleForB<CONV_TYPE, MSG_TYPE> messageDataSourceSingleForB = this.this$0;
            return messageDataSourceSingleForB.LJIJ(messageDataSourceSingleForB.LIZLLL.LIZ);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
