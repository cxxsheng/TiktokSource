package com.ss.android.ugc.aweme.im.contactpicker.repository;

import X.AbstractC375240Egh;
import X.C0FDV;
import X.C375310Ego;
import X.InterfaceC375480Eh5;
import X.InterfaceC375560EhD;
import Y.AConsumerS96S0100000_8;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.api.ImFansGroupActiveApi;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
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
import kotlin.jvm.internal.ALambdaS79S0110000_8;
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
public final class InactiveMembersRepository extends AbstractC375240Egh {
    public final String c;
    public final int d;
    public final InterfaceC375560EhD e;
    public final InterfaceC375480Eh5 f;
    public final CoroutineContext g;
    public final MutableStateFlow<C0FDV> h;
    public final MutableStateFlow<C375310Ego> i;
    public final Set<String> j;
    public final List<IMContact> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10573m;
    public long n;
    public Disposable o;

    @Override // X.InterfaceC375460Eh3
    public final StateFlow Lh1() {
        return this.h;
    }

    @Override // X.InterfaceC375460Eh3
    public final MutableStateFlow WX() {
        return this.i;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.g;
    }

    @Override // X.InterfaceC375460Eh3
    public final boolean hasMore() {
        return this.f10573m;
    }

    @Override // X.InterfaceC375460Eh3
    public final boolean isLoading() {
        return this.l;
    }

    @Override // X.InterfaceC375460Eh3
    public final void loadMore() {
        LJFF(true);
    }

    @Override // X.InterfaceC375460Eh3
    public final void ni0() {
        LJFF(false);
    }

    @Override // X.InterfaceC375460Eh3
    public final void onDestroy() {
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        CoroutineScopeKt.cancel$default(this, null, 1, null);
    }

    @Override // X.AbstractC375240Egh
    public final List<IMContact> LJ() {
        ArrayList arrayList = new ArrayList();
        for (IMContact iMContact : this.k) {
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
        List<IMContact> list = this.k;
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
        if (i < ((ArrayList) this.k).size() && i < this.b) {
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
        for (IMContact iMContact : this.k) {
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
        if (this.f == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(keyword, null), 2, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.repository.InactiveMembersRepository$search$1", f = "InactiveMembersRepository.kt", i = {}, l = {130, 128}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.contactpicker.repository.InactiveMembersRepository$search$1, reason: invalid class name */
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
            return InactiveMembersRepository.this.new AnonymousClass1(this.$keyword, continuation);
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
                InactiveMembersRepository inactiveMembersRepository = InactiveMembersRepository.this;
                flowCollector = inactiveMembersRepository.i;
                InterfaceC375480Eh5 interfaceC375480Eh5 = inactiveMembersRepository.f;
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

    public final void LJFF(boolean z) {
        long j;
        if (this.l) {
            return;
        }
        this.l = true;
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        ImFansGroupActiveApi.LIZ.getClass();
        ImFansGroupActiveApi imFansGroupActiveApiLIZ = ImFansGroupActiveApi.Companion.LIZ();
        String str = this.c;
        if (z) {
            j = this.n;
        } else {
            j = 0;
        }
        this.o = imFansGroupActiveApiLIZ.getFansGroupActiveInfoPage(str, Long.valueOf(j), null, null, null, null, null, null, null, Integer.valueOf(this.d), null, 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS96S0100000_8(new ALambdaS79S0110000_8(this, z, 5), 8), new AConsumerS96S0100000_8(new ALambdaS79S0110000_8(this, z, 6), 8));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InactiveMembersRepository(String conversationId, int i, LinkedHashMap selectedMap, int i2, AllRemovableMembersRepository memberFinder, AllRemovableMembersRepository allRemovableMembersRepository) {
        super(selectedMap, i2);
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(selectedMap, "selectedMap");
        Intrinsics.checkNotNullParameter(memberFinder, "memberFinder");
        this.c = conversationId;
        this.d = i;
        this.e = memberFinder;
        this.f = allRemovableMembersRepository;
        this.g = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
        this.h = StateFlowKt.MutableStateFlow(null);
        this.i = StateFlowKt.MutableStateFlow(null);
        this.j = new LinkedHashSet();
        this.k = new ArrayList();
    }
}
