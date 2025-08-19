package com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner;

import X.C0FDT;
import X.C0FDV;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerMembersRepository$loadFirstPage$1", f = "TransferOwnerMembersRepository.kt", i = {}, l = {49, 52}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class TransferOwnerMembersRepository$loadFirstPage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ TransferOwnerMembersRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferOwnerMembersRepository$loadFirstPage$1(TransferOwnerMembersRepository transferOwnerMembersRepository, Continuation<? super TransferOwnerMembersRepository$loadFirstPage$1> continuation) {
        super(2, continuation);
        this.this$0 = transferOwnerMembersRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransferOwnerMembersRepository$loadFirstPage$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Member member;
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
            IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "TransferOwnerMembersRepository getGroupMemberList start", null);
            String str = this.this$0.a;
            this.label = 1;
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            GroupMemberManager.LJIIJJI(str, new Function1<List<? extends IMMember>, Unit>() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerMembersRepository$getGroupMemberList$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMMember> list) {
                    List<? extends IMMember> list2 = list;
                    Continuation<List<? extends IMMember>> continuation = safeContinuation;
                    Result.m1866constructorimpl(list2);
                    continuation.resumeWith(list2);
                    IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "TransferOwnerMembersRepository getGroupMemberList end", null);
                    return Unit.INSTANCE;
                }
            }, true);
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List<IMMember> list = (List) obj;
        TransferOwnerMembersRepository transferOwnerMembersRepository = this.this$0;
        transferOwnerMembersRepository.getClass();
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (IMMember iMMember : list) {
                Member member2 = iMMember.getMember();
                if ((member2 != null && member2.getRole() == GroupRole.ORDINARY.getValue()) || ((member = iMMember.getMember()) != null && member.getRole() == GroupRole.MANAGER.getValue())) {
                    iMMember.setType(-1);
                    arrayList.add(iMMember);
                }
            }
        }
        transferOwnerMembersRepository.e = arrayList;
        TransferOwnerMembersRepository transferOwnerMembersRepository2 = this.this$0;
        MutableStateFlow<C0FDV> mutableStateFlow = transferOwnerMembersRepository2.c;
        C0FDT c0fdt = new C0FDT(false, transferOwnerMembersRepository2.LIZ(transferOwnerMembersRepository2.e), CollectionsKt__CollectionsKt.emptyList(), false);
        this.label = 2;
        if (mutableStateFlow.emit(c0fdt, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
