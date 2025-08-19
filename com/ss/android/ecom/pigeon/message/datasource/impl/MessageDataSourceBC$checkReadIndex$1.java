package com.ss.android.ecom.pigeon.message.datasource.impl;

import Y.AComparatorS78S0000000_25;
import com.bytedance.common.profilesdk.ProfileManager;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ecom.pigeon.message.datasource.impl.MessageDataSourceBC$checkReadIndex$1", f = "MessageDataSourceBC.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class MessageDataSourceBC$checkReadIndex$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<IMessageBCModel> $opList;
    public int label;
    public final /* synthetic */ MessageDataSourceBC<CONV_TYPE, MSG_TYPE> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MessageDataSourceBC$checkReadIndex$1(List<? extends IMessageBCModel> list, MessageDataSourceBC<CONV_TYPE, MSG_TYPE> messageDataSourceBC, Continuation<? super MessageDataSourceBC$checkReadIndex$1> continuation) {
        super(2, continuation);
        this.$opList = list;
        this.this$0 = messageDataSourceBC;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MessageDataSourceBC$checkReadIndex$1(this.$opList, this.this$0, continuation);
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
            List<IMessageModel> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(this.$opList, new AComparatorS78S0000000_25(32));
            MessageDataSourceBC<CONV_TYPE, MSG_TYPE> messageDataSourceBC = this.this$0;
            for (IMessageModel iMessageModel : listSortedWith) {
                messageDataSourceBC.getClass();
                boolean zIsSelf = iMessageModel.isSelf();
                boolean z = !messageDataSourceBC.LJIIL.isForCMode();
                if (!zIsSelf && (!z || iMessageModel.getSenderRole() == 1)) {
                    String originalExtValue = iMessageModel.getOriginalExtValue("p:do_not_move_read_index");
                    String originalExtValue2 = iMessageModel.getOriginalExtValue("s:do_not_move_read_index");
                    if (!Intrinsics.areEqual(originalExtValue, ProfileManager.VERSION) && !Intrinsics.areEqual(originalExtValue, "true") && !Intrinsics.areEqual(originalExtValue2, ProfileManager.VERSION) && !Intrinsics.areEqual(originalExtValue2, "true")) {
                        messageDataSourceBC.LJIIL.LIZIZ.LIZJ(iMessageModel.LIZJ(), iMessageModel.getBizConversationId(), iMessageModel.getBizConversationId(), iMessageModel.getPigeonBizType(), false);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
