package com.ss.android.ecom.pigeon.message.datasource.impl;

import Y.AComparatorS78S0000000_25;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.base.PigeonLogger;
import com.ss.android.ecom.pigeon.base.thread.PigeonDispatchers;
import com.ss.android.ecom.pigeon.conv.model.IConversationBCModel;
import com.ss.android.ecom.pigeon.message.model.IMessageBCModel;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ecom.pigeon.message.datasource.impl.MessageDataSourceBC$initMessageFromPigeon$1", f = "MessageDataSourceBC.kt", i = {}, l = {284}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class MessageDataSourceBC$initMessageFromPigeon$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ MessageDataSourceBC<IConversationBCModel, IMessageBCModel> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageDataSourceBC$initMessageFromPigeon$1(MessageDataSourceBC<IConversationBCModel, IMessageBCModel> messageDataSourceBC, Continuation<? super MessageDataSourceBC$initMessageFromPigeon$1> continuation) {
        super(2, continuation);
        this.this$0 = messageDataSourceBC;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MessageDataSourceBC$initMessageFromPigeon$1 messageDataSourceBC$initMessageFromPigeon$1 = new MessageDataSourceBC$initMessageFromPigeon$1(this.this$0, continuation);
        messageDataSourceBC$initMessageFromPigeon$1.L$0 = obj;
        return messageDataSourceBC$initMessageFromPigeon$1;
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
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, PigeonDispatchers.INSTANCE.getIo(), null, new MessageDataSourceBC$initMessageFromPigeon$1$netHistoryList$1(this.this$0, null), 2, null);
                this.label = 1;
                obj = deferredAsync$default.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.this$0.LJIIJ.onQueryMessage(CollectionsKt___CollectionsKt.sortedWith((List) obj, new AComparatorS78S0000000_25(33)), 0, "history_msg_api");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.mes.dat3.im.MessageDataSourceBC$initMessageFromPigeon$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            PigeonLogger.ee("ChatMessageModel#requestInitChatHistory", e);
        }
        return Unit.INSTANCE;
    }
}
