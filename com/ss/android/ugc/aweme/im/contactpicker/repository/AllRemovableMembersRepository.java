package com.ss.android.ugc.aweme.im.contactpicker.repository;

import X.AbstractC375240Egh;
import X.C0FDV;
import X.C1839270xr0;
import X.C375310Ego;
import X.InterfaceC375480Eh5;
import X.InterfaceC375560EhD;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class AllRemovableMembersRepository extends AbstractC375240Egh implements InterfaceC375560EhD, InterfaceC375480Eh5 {
    public final String c;
    public final CoroutineContext d;
    public final MutableStateFlow<C0FDV> e;
    public final MutableStateFlow<C375310Ego> f;
    public Job g;
    public List<? extends IMMember> h;
    public final Map<String, IMMember> i;
    public final Map<String, IMMember> j;

    @Override // X.InterfaceC375460Eh3
    public final boolean hasMore() {
        return false;
    }

    @Override // X.InterfaceC375460Eh3
    public final void loadMore() {
    }

    @Override // X.InterfaceC375460Eh3
    public final StateFlow Lh1() {
        return this.e;
    }

    @Override // X.InterfaceC375460Eh3
    public final MutableStateFlow WX() {
        return this.f;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.d;
    }

    @Override // X.InterfaceC375460Eh3
    public final void onDestroy() {
        CoroutineScopeKt.cancel$default(this, null, 1, null);
    }

    @Override // X.InterfaceC375460Eh3
    public final boolean isLoading() {
        if (this.e.getValue() == null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC375460Eh3
    public final void ni0() {
        this.g = BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AllRemovableMembersRepository$loadFirstPage$1(this, null), 2, null);
    }

    @Override // X.InterfaceC375480Eh5
    public final Object LIZ(String str) {
        List listEmptyList = this.h;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List listLJFF = C1839270xr0.LIZIZ.LJFF(str, listEmptyList, true);
        if (!(listLJFF instanceof List)) {
            listLJFF = null;
        }
        return LJFF(listLJFF);
    }

    @Override // X.InterfaceC375460Eh3
    public final void search(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(keyword, null), 2, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.repository.AllRemovableMembersRepository$search$1", f = "AllRemovableMembersRepository.kt", i = {}, l = {245, 243}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.contactpicker.repository.AllRemovableMembersRepository$search$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $keyword;
        public Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$keyword = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AllRemovableMembersRepository.this.new AnonymousClass1(this.$keyword, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector;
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
                flowCollector = (MutableSharedFlow) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                AllRemovableMembersRepository allRemovableMembersRepository = AllRemovableMembersRepository.this;
                flowCollector = allRemovableMembersRepository.f;
                String str = this.$keyword;
                this.L$0 = flowCollector;
                this.label = 1;
                obj = allRemovableMembersRepository.LIZ(str);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C375310Ego c375310Ego = new C375310Ego((List) obj, this.$keyword);
            this.L$0 = null;
            this.label = 2;
            if (flowCollector.emit(c375310Ego, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    public final List<IMMember> LJFF(List<? extends IMMember> list) {
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (IMMember iMMember : list) {
            if (iMMember.isAI()) {
                arrayList3.add(iMMember);
            } else {
                Member member = iMMember.getMember();
                if (member != null && member.getRole() == GroupRole.MANAGER.getValue()) {
                    arrayList.add(iMMember);
                } else {
                    Member member2 = iMMember.getMember();
                    if (member2 != null && member2.getRole() == GroupRole.ORDINARY.getValue()) {
                        arrayList2.add(iMMember);
                    }
                }
            }
            iMMember.setType(-1);
        }
        List<IMMember> arrayList4 = new ArrayList<>();
        LJI(15, arrayList, arrayList4);
        LJI(16, arrayList2, arrayList4);
        LJI(28, arrayList3, arrayList4);
        return arrayList4;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0061  */
    @Override // X.InterfaceC375560EhD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.util.List<java.lang.String> r6, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.contactpicker.repository.AllRemovableMembersRepository$findBySecUid$1
            if (r0 == 0) goto L61
            r4 = r7
            com.ss.android.ugc.aweme.im.contactpicker.repository.AllRemovableMembersRepository$findBySecUid$1 r4 = (com.ss.android.ugc.aweme.im.contactpicker.repository.AllRemovableMembersRepository$findBySecUid$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L61
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L4b
            if (r0 != r1) goto L68
            java.lang.Object r6 = r4.L$1
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r4 = r4.L$0
            com.ss.android.ugc.aweme.im.contactpicker.repository.AllRemovableMembersRepository r4 = (com.ss.android.ugc.aweme.im.contactpicker.repository.AllRemovableMembersRepository) r4
            kotlin.ResultKt.throwOnFailure(r3)
        L2a:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r6.iterator()
        L33:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L67
            java.lang.Object r1 = r2.next()
            java.util.Map<java.lang.String, com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember> r0 = r4.j
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L33
            r3.add(r0)
            goto L33
        L4b:
            kotlin.ResultKt.throwOnFailure(r3)
            kotlinx.coroutines.Job r0 = r5.g
            if (r0 == 0) goto L5f
            r4.L$0 = r5
            r4.L$1 = r6
            r4.label = r1
            java.lang.Object r0 = r0.join(r4)
            if (r0 != r2) goto L5f
            return r2
        L5f:
            r4 = r5
            goto L2a
        L61:
            com.ss.android.ugc.aweme.im.contactpicker.repository.AllRemovableMembersRepository$findBySecUid$1 r4 = new com.ss.android.ugc.aweme.im.contactpicker.repository.AllRemovableMembersRepository$findBySecUid$1
            r4.<init>(r5, r7)
            goto L12
        L67:
            return r3
        L68:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.contactpicker.repository.AllRemovableMembersRepository.LIZIZ(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AllRemovableMembersRepository(int i, String conversationId, LinkedHashMap selectedMap) {
        super(selectedMap, i);
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(selectedMap, "selectedMap");
        this.c = conversationId;
        this.d = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
        this.e = StateFlowKt.MutableStateFlow(null);
        this.f = StateFlowKt.MutableStateFlow(null);
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
    }

    public final void LJI(int i, List<IMMember> list, List<IMMember> list2) {
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.isEmpty()) {
            return;
        }
        final IMMember iMMember = (IMMember) arrayList.get(0);
        IMMember iMMember2 = new IMMember() { // from class: com.ss.android.ugc.aweme.im.contactpicker.repository.AllRemovableMembersRepository$wrapMember$1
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
        iMMember2.setTagModelMap(iMMember.getTagModelMap());
        iMMember2.setType(i);
        iMMember2.putExtra("count", Integer.valueOf(arrayList.size()));
        arrayList.set(0, iMMember2);
        ((ArrayList) list2).addAll(list);
    }
}
