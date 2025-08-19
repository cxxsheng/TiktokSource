package com.ss.android.ugc.aweme.im.contactpicker.repository;

import X.AbstractC375240Egh;
import X.C0FDV;
import X.C375310Ego;
import X.InterfaceC375480Eh5;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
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
import kotlin.jvm.internal.ALambdaS892S0100000_8;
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
public final class NotFollowGroupOwnerRepository extends AbstractC375240Egh {
    public final String c;
    public final InterfaceC375480Eh5 d;
    public final CoroutineContext e;
    public final MutableStateFlow<C0FDV> f;
    public final MutableStateFlow<C375310Ego> g;
    public final List<IMContact> h;
    public boolean i;

    @Override // X.InterfaceC375460Eh3
    public final boolean hasMore() {
        return false;
    }

    @Override // X.InterfaceC375460Eh3
    public final StateFlow Lh1() {
        return this.f;
    }

    @Override // X.InterfaceC375460Eh3
    public final MutableStateFlow WX() {
        return this.g;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.e;
    }

    @Override // X.InterfaceC375460Eh3
    public final boolean isLoading() {
        return this.i;
    }

    @Override // X.InterfaceC375460Eh3
    public final void onDestroy() {
        CoroutineScopeKt.cancel$default(this, null, 1, null);
    }

    @Override // X.InterfaceC375460Eh3
    public final void loadMore() {
        if (!this.i) {
            this.i = true;
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            GroupMemberManager.LJIIL(this.c, new ALambdaS892S0100000_8(this, 192));
        }
    }

    @Override // X.InterfaceC375460Eh3
    public final void ni0() {
        if (!this.i) {
            this.i = true;
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            GroupMemberManager.LJIIL(this.c, new ALambdaS892S0100000_8(this, 192));
        }
    }

    @Override // X.AbstractC375240Egh
    public final List<IMContact> LJ() {
        ArrayList arrayList = new ArrayList();
        for (IMContact iMContact : this.h) {
            if (this.a.containsKey(iMContact.getSingleId())) {
                this.a.remove(iMContact.getSingleId());
                arrayList.add(iMContact);
            }
        }
        return arrayList;
    }

    @Override // X.AbstractC375240Egh
    public final boolean LIZJ() {
        int i;
        List<IMContact> list = this.h;
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            Iterator<IMContact> it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (this.a.containsKey(it.next().getSingleId()) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i < ((ArrayList) this.h).size() && i < this.b) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC375240Egh
    public final List<IMContact> LIZLLL() {
        int size = this.b - this.a.size();
        if (size <= 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (IMContact iMContact : this.h) {
            if (!this.a.containsKey(iMContact.getSingleId())) {
                this.a.put(iMContact.getSingleId(), iMContact);
                arrayList.add(iMContact);
                size--;
                if (size == 0) {
                    break;
                }
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC375460Eh3
    public final void search(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (this.d == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(keyword, null), 2, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.repository.NotFollowGroupOwnerRepository$search$1", f = "NotFollowGroupOwnerRepository.kt", i = {}, l = {120, 118}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.contactpicker.repository.NotFollowGroupOwnerRepository$search$1, reason: invalid class name */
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
            return NotFollowGroupOwnerRepository.this.new AnonymousClass1(this.$keyword, continuation);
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
                NotFollowGroupOwnerRepository notFollowGroupOwnerRepository = NotFollowGroupOwnerRepository.this;
                flowCollector = notFollowGroupOwnerRepository.g;
                InterfaceC375480Eh5 interfaceC375480Eh5 = notFollowGroupOwnerRepository.d;
                String str = this.$keyword;
                this.L$0 = flowCollector;
                this.label = 1;
                obj = interfaceC375480Eh5.LIZ(str);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotFollowGroupOwnerRepository(String conversationId, LinkedHashMap selectedMap, int i, AllRemovableMembersRepository allRemovableMembersRepository) {
        super(selectedMap, i);
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(selectedMap, "selectedMap");
        this.c = conversationId;
        this.d = allRemovableMembersRepository;
        this.e = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
        this.f = StateFlowKt.MutableStateFlow(null);
        this.g = StateFlowKt.MutableStateFlow(null);
        this.h = new ArrayList();
    }
}
