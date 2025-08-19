package com.ss.android.ugc.aweme.im.share.sharelist.data;

import X.C560020Lr3;
import com.bytedance.im.core.client.IMEnum;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.data.UpdateContactHelper$updateListFromShareComplete$1", f = "UpdateContactHelper.kt", i = {0}, l = {51, 52}, m = "invokeSuspend", n = {"shareMemberList"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class UpdateContactHelper$updateListFromShareComplete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<IMContact> $list;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UpdateContactHelper$updateListFromShareComplete$1(List<? extends IMContact> list, Continuation<? super UpdateContactHelper$updateListFromShareComplete$1> continuation) {
        super(2, continuation);
        this.$list = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpdateContactHelper$updateListFromShareComplete$1(this.$list, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        String conversationId;
        IMConversation iMConversation;
        ArrayList arrayList;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r1 = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
            arrayList = r1;
        } else {
            ResultKt.throwOnFailure(obj);
            List<IMContact> list = this.$list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (IMContact iMContact : list) {
                if (iMContact instanceof IMUser) {
                    i = IMEnum.ConversationType.SINGLE_CHAT;
                } else {
                    i = IMEnum.ConversationType.GROUP_CHAT;
                }
                Integer numBoxInt = Boxing.boxInt(i);
                String uidS = iMContact.getUidS();
                String secUid = iMContact.getSecUid();
                if ((iMContact instanceof IMConversation) && (iMConversation = (IMConversation) iMContact) != null) {
                    conversationId = iMConversation.getConversationId();
                } else {
                    conversationId = null;
                }
                arrayList2.add(new C560020Lr3(numBoxInt, uidS, secUid, conversationId, null));
            }
            UpdateContactHelper updateContactHelper = UpdateContactHelper.LIZ;
            this.L$0 = arrayList2;
            this.label = 1;
            Object objLIZIZ = updateContactHelper.LIZIZ(arrayList2, this);
            arrayList = arrayList2;
            if (objLIZIZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        UpdateContactHelper updateContactHelper2 = UpdateContactHelper.LIZ;
        this.L$0 = null;
        this.label = 2;
        if (updateContactHelper2.LJFF(arrayList, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
