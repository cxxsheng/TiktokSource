package com.ss.android.ugc.aweme.im.business.sharemergepage;

import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ShareMergeMsgDbModel;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager$doRequestMsgList$2", f = "ShareMergeDataManager.kt", i = {}, l = {248}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ShareMergeDataManager$doRequestMsgList$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<ShareMergeMsgDbModel> $localData;
    public final /* synthetic */ List<Message> $netMsg;
    public int label;
    public final /* synthetic */ ShareMergeDataManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareMergeDataManager$doRequestMsgList$2(ShareMergeDataManager shareMergeDataManager, List<ShareMergeMsgDbModel> list, List<Message> list2, Continuation<? super ShareMergeDataManager$doRequestMsgList$2> continuation) {
        super(2, continuation);
        this.this$0 = shareMergeDataManager;
        this.$localData = list;
        this.$netMsg = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShareMergeDataManager$doRequestMsgList$2(this.this$0, this.$localData, this.$netMsg, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            ShareMergeDataManager shareMergeDataManager = this.this$0;
            List<ShareMergeMsgDbModel> list = this.$localData;
            List<Message> list2 = this.$netMsg;
            this.label = 1;
            if (shareMergeDataManager.LIZIZ(list, list2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
