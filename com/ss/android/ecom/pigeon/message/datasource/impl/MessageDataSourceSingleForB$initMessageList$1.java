package com.ss.android.ecom.pigeon.message.datasource.impl;

import Y.AComparatorS78S0000000_25;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.base.PigeonLogger;
import com.ss.android.ecom.pigeon.base.thread.PigeonDispatchers;
import java.util.Collection;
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

@DebugMetadata(c = "com.ss.android.ecom.pigeon.message.datasource.impl.MessageDataSourceSingleForB$initMessageList$1", f = "MessageDataSourceSingleForB.kt", i = {0}, l = {94, 94}, m = "invokeSuspend", n = {"dbHistoryList"}, s = {"L$0"})
/* loaded from: classes19.dex */
public final class MessageDataSourceSingleForB$initMessageList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ MessageDataSourceSingleForB<CONV_TYPE, MSG_TYPE> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageDataSourceSingleForB$initMessageList$1(MessageDataSourceSingleForB<CONV_TYPE, MSG_TYPE> messageDataSourceSingleForB, Continuation<? super MessageDataSourceSingleForB$initMessageList$1> continuation) {
        super(2, continuation);
        this.this$0 = messageDataSourceSingleForB;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MessageDataSourceSingleForB$initMessageList$1 messageDataSourceSingleForB$initMessageList$1 = new MessageDataSourceSingleForB$initMessageList$1(this.this$0, continuation);
        messageDataSourceSingleForB$initMessageList$1.L$0 = obj;
        return messageDataSourceSingleForB$initMessageList$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Deferred deferredAsync$default;
        Collection collection;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.mes.dat3.im.MessageDataSourceSingleForB$initMessageList$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            PigeonLogger.ee("MessageDataSourceSingleForB#requestInitChatHistory", e);
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    collection = (Collection) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    this.this$0.LJIIJ.onQueryMessage(CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.plus(collection, (Iterable) obj), new AComparatorS78S0000000_25(36)), 0, "history_msg_api");
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            deferredAsync$default = (Deferred) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            PigeonDispatchers pigeonDispatchers = PigeonDispatchers.INSTANCE;
            Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, pigeonDispatchers.getIo(), null, new MessageDataSourceSingleForB$initMessageList$1$netHistoryList$1(this.this$0, null), 2, null);
            deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, pigeonDispatchers.getIo(), null, new MessageDataSourceSingleForB$initMessageList$1$dbHistoryList$1(this.this$0, null), 2, null);
            this.L$0 = deferredAsync$default;
            this.label = 1;
            obj = deferredAsync$default2.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        collection = (Collection) obj;
        this.L$0 = collection;
        this.label = 2;
        obj = deferredAsync$default.await(this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        this.this$0.LJIIJ.onQueryMessage(CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.plus(collection, (Iterable) obj), new AComparatorS78S0000000_25(36)), 0, "history_msg_api");
        return Unit.INSTANCE;
    }
}
