package com.ss.android.ugc.aweme.im.contactpicker.repository;

import X.C0FDT;
import X.C0FDV;
import X.C1723450uqC;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.repository.AllRemovableMembersRepository$loadFirstPage$1", f = "AllRemovableMembersRepository.kt", i = {}, l = {88, 93}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AllRemovableMembersRepository$loadFirstPage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AllRemovableMembersRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AllRemovableMembersRepository$loadFirstPage$1(AllRemovableMembersRepository allRemovableMembersRepository, Continuation<? super AllRemovableMembersRepository$loadFirstPage$1> continuation) {
        super(2, continuation);
        this.this$0 = allRemovableMembersRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AllRemovableMembersRepository$loadFirstPage$1 allRemovableMembersRepository$loadFirstPage$1 = new AllRemovableMembersRepository$loadFirstPage$1(this.this$0, continuation);
        allRemovableMembersRepository$loadFirstPage$1.L$0 = obj;
        return allRemovableMembersRepository$loadFirstPage$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Member member;
        Member member2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.this$0.c);
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AllRemovableMembersRepository$loadFirstPage$1$memberListJob$1(conversationLJII, this.this$0, ConversationExtKt.LIZLLL(conversationLJII), null), 3, null);
            this.label = 1;
            obj = deferredAsync$default.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List<IMMember> list = (List) obj;
        List<IMContact> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        AllRemovableMembersRepository allRemovableMembersRepository = this.this$0;
        allRemovableMembersRepository.getClass();
        Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(allRemovableMembersRepository.c);
        if (conversationLJII2 != null && (member2 = conversationLJII2.getMember()) != null && member2.getRole() == GroupRole.OWNER.getValue()) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (IMMember iMMember : list) {
                Member member3 = iMMember.getMember();
                if ((member3 != null && member3.getRole() == GroupRole.ORDINARY.getValue()) || ((member = iMMember.getMember()) != null && member.getRole() == GroupRole.MANAGER.getValue() && z)) {
                    iMMember.setType(-1);
                    allRemovableMembersRepository.i.put(iMMember.getSingleId(), iMMember);
                    String secUid = iMMember.getSecUid();
                    if (secUid != null) {
                        allRemovableMembersRepository.j.put(secUid, iMMember);
                    }
                    arrayList.add(iMMember);
                }
            }
        }
        if (listEmptyList != null) {
            for (IMContact iMContact : listEmptyList) {
                iMContact.setType(-1);
                allRemovableMembersRepository.i.put(iMContact.getSingleId(), iMContact);
                String secUid2 = iMContact.getSecUid();
                if (secUid2 != null) {
                    allRemovableMembersRepository.j.put(secUid2, iMContact);
                }
                arrayList.add(iMContact);
            }
        }
        allRemovableMembersRepository.h = arrayList;
        AllRemovableMembersRepository allRemovableMembersRepository2 = this.this$0;
        MutableStateFlow<C0FDV> mutableStateFlow = allRemovableMembersRepository2.e;
        C0FDT c0fdt = new C0FDT(false, allRemovableMembersRepository2.LJFF(allRemovableMembersRepository2.h), CollectionsKt__CollectionsKt.emptyList(), false);
        this.label = 2;
        if (mutableStateFlow.emit(c0fdt, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
