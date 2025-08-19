package com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner;

import X.C0FDV;
import X.C1839270xr0;
import X.C375310Ego;
import X.InterfaceC375460Eh3;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class TransferOwnerMembersRepository implements InterfaceC375460Eh3 {
    public final String a;
    public final CoroutineContext b;
    public final MutableStateFlow<C0FDV> c;
    public final MutableStateFlow<C375310Ego> d;
    public List<? extends IMMember> e;

    @Override // X.InterfaceC375460Eh3
    public final boolean hasMore() {
        return false;
    }

    @Override // X.InterfaceC375460Eh3
    public final void loadMore() {
    }

    @Override // X.InterfaceC375460Eh3
    public final StateFlow Lh1() {
        return this.c;
    }

    @Override // X.InterfaceC375460Eh3
    public final MutableStateFlow WX() {
        return this.d;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.b;
    }

    @Override // X.InterfaceC375460Eh3
    public final void onDestroy() {
        CoroutineScopeKt.cancel$default(this, null, 1, null);
    }

    @Override // X.InterfaceC375460Eh3
    public final boolean isLoading() {
        if (this.c.getValue() == null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC375460Eh3
    public final void ni0() {
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new TransferOwnerMembersRepository$loadFirstPage$1(this, null), 2, null);
    }

    @Override // X.InterfaceC375460Eh3
    public final void search(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(keyword, null), 2, null);
    }

    public TransferOwnerMembersRepository(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.a = conversationId;
        this.b = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
        this.c = StateFlowKt.MutableStateFlow(null);
        this.d = StateFlowKt.MutableStateFlow(null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerMembersRepository$search$1", f = "TransferOwnerMembersRepository.kt", i = {}, l = {144}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerMembersRepository$search$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $keyword;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$keyword = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TransferOwnerMembersRepository.this.new AnonymousClass1(this.$keyword, continuation);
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
                TransferOwnerMembersRepository transferOwnerMembersRepository = TransferOwnerMembersRepository.this;
                MutableStateFlow<C375310Ego> mutableStateFlow = transferOwnerMembersRepository.d;
                String str = this.$keyword;
                List listEmptyList = transferOwnerMembersRepository.e;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                List listLJFF = C1839270xr0.LIZIZ.LJFF(str, listEmptyList, true);
                if (!(listLJFF instanceof List)) {
                    listLJFF = null;
                }
                C375310Ego c375310Ego = new C375310Ego(transferOwnerMembersRepository.LIZ(listLJFF), this.$keyword);
                this.label = 1;
                if (mutableStateFlow.emit(c375310Ego, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final List<IMMember> LIZ(List<? extends IMMember> list) {
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (IMMember iMMember : list) {
            Member member = iMMember.getMember();
            if (member != null && member.getRole() == GroupRole.MANAGER.getValue()) {
                arrayList.add(iMMember);
            } else {
                Member member2 = iMMember.getMember();
                if (member2 != null && member2.getRole() == GroupRole.ORDINARY.getValue()) {
                    arrayList2.add(iMMember);
                }
            }
            iMMember.setType(-1);
        }
        List<IMMember> arrayList3 = new ArrayList<>();
        LIZIZ(15, arrayList, arrayList3);
        LIZIZ(16, arrayList2, arrayList3);
        return arrayList3;
    }

    public final void LIZIZ(int i, List<IMMember> list, List<IMMember> list2) {
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.isEmpty()) {
            return;
        }
        final IMMember iMMember = (IMMember) arrayList.get(0);
        IMMember iMMember2 = new IMMember() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.TransferOwnerMembersRepository$wrapMember$1
            @Override // com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember
            public boolean isAI() {
                return iMMember.isAI();
            }
        };
        iMMember2.setMember(iMMember.getMember());
        iMMember2.setImUser(iMMember.getImUser());
        iMMember2.setActiveInfo(iMMember.getActiveInfo());
        iMMember2.setClubInfo(iMMember.getClubInfo());
        iMMember2.setLiveSubscriptionInfo(iMMember.getLiveSubscriptionInfo());
        iMMember2.setFansValueInfo(iMMember.getFansValueInfo());
        iMMember2.setType(i);
        iMMember2.putExtra("count", Integer.valueOf(arrayList.size()));
        arrayList.set(0, iMMember2);
        ((ArrayList) list2).addAll(list);
    }
}
