package com.ss.android.ugc.aweme.recuser.core.viewmodel;

import X.AbstractC192281104e;
import X.C03WM;
import X.C100I;
import X.C100K;
import X.C102W;
import X.C104E;
import X.C104H;
import X.C104I;
import X.C104K;
import X.C104L;
import X.C104P;
import X.C192282104f;
import X.C192315105m;
import X.C19362310iI;
import X.C2336208yr;
import Y.AConsumerS125S0100000_38;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.core.item.bean.RecUserUser;
import com.ss.android.ugc.aweme.recuser.core.model.RecUserRepository;
import com.ss.android.ugc.aweme.recuser.core.model.RecUserUserObserver;
import com.ss.android.ugc.aweme.recuser.core.utils.RecUserUtilsKt;
import com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS86S0201000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes33.dex */
public final class RecUserViewModel extends ViewModel {
    public final C104P a;
    public C100K b;
    public final C104E c;
    public final C104L d;
    public final MutableLiveData<C104I> e;
    public final RecUserRepository f;
    public final List<String> g;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        hl1();
        this.f.LIZIZ();
    }

    public final void Zk1() {
        C104E c104e = this.c;
        synchronized (c104e.LIZ) {
            ((ArrayList) c104e.LIZIZ).clear();
        }
        c104e.LJ();
        C104I value = this.e.getValue();
        if (value != null && (value instanceof C104H)) {
            return;
        }
        RecUserUtilsKt.LIZ(this.e, new C104K(true, CollectionsKt__CollectionsKt.emptyList(), false));
    }

    public final List<User> bl1() {
        ArrayList arrayList;
        User user;
        C104E c104e = this.c;
        synchronized (c104e.LIZ) {
            List<C100K> list = c104e.LIZIZ;
            arrayList = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object obj = (C100K) it.next();
                if (obj instanceof User) {
                    user = (User) obj;
                } else {
                    user = null;
                }
                if (user != null) {
                    arrayList.add(user);
                }
            }
        }
        return arrayList;
    }

    public final void hl1() {
        List list = CollectionsKt___CollectionsKt.toList(this.g);
        ((ArrayList) this.g).clear();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportRateReal: uids=");
        sb.append(list);
        C192315105m.LIZIZ(this.a.LIZLLL.LJJ, StringBuilderCache.release(sb));
        if (!list.isEmpty()) {
            C19362310iI.LIZIZ.LJIILL().LIZ(new C03WM(this.a.LJ.LJIILLIIL, list)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 838), 136), new AConsumerS125S0100000_38((Function1) AFLambdaS378S0000000_20.get$arr$(181), 136));
        }
    }

    public final void el1(boolean z) {
        C104I value = this.e.getValue();
        if (value != null && (value instanceof C104H)) {
            return;
        }
        RecUserUtilsKt.LIZ(this.e, new C104H(z));
        this.f.LJFF();
    }

    public final void fl1(C100K item) {
        Intrinsics.checkNotNullParameter(item, "item");
        String id = item.id();
        Intrinsics.checkNotNullParameter(id, "id");
        gl1(SetsKt__SetsJVMKt.setOf(id));
    }

    public final void gl1(Collection<String> collection) {
        C104E c104e = this.c;
        ALambdaS511S0200000_38 aLambdaS511S0200000_38 = new ALambdaS511S0200000_38((Collection) collection, (Collection<String>) this, (RecUserViewModel) 142);
        c104e.getClass();
        c104e.LIZJ = false;
        synchronized (c104e.LIZ) {
            aLambdaS511S0200000_38.invoke(c104e);
        }
        c104e.LIZJ = true;
        c104e.LJ();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel$1", f = "RecUserViewModel.kt", i = {}, l = {306}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecUserViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel$1$2", f = "RecUserViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel$1$2, reason: invalid class name */
        /* loaded from: classes32.dex */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ RecUserViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(RecUserViewModel recUserViewModel, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = recUserViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    RecUserViewModel recUserViewModel = this.this$0;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("report rate when impr: 5s 计时结束, thread=");
                    sb.append(ThreadMethodProxy.currentThread().getName());
                    C192315105m.LIZIZ(recUserViewModel.a.LIZLLL.LJJ, StringBuilderCache.release(sb));
                    this.this$0.hl1();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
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
                Flow flowOnEach = FlowKt.onEach(FlowKt.flow(new C03481(null)), new AnonymousClass2(RecUserViewModel.this, null));
                this.label = 1;
                if (FlowKt.collect(flowOnEach, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel$1$1", f = "RecUserViewModel.kt", i = {0, 1}, l = {300, 301}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
        /* renamed from: com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03481 extends SuspendLambda implements Function2<FlowCollector<? super Unit>, Continuation<? super Unit>, Object> {
            public /* synthetic */ Object L$0;
            public int label;

            public C03481(Continuation<? super C03481> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C03481 c03481 = new C03481(continuation);
                c03481.L$0 = obj;
                return c03481;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(FlowCollector<? super Unit> flowCollector, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            /* JADX WARN: Removed duplicated region for block: B:13:0x0045 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:9:0x0031 A[RETURN] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0043 -> B:7:0x0015). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r0 = r8.label
                    r6 = 2
                    r5 = 1
                    if (r0 == 0) goto L46
                    if (r0 == r5) goto L32
                    if (r0 != r6) goto L4e
                    java.lang.Object r4 = r8.L$0
                    kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                    kotlin.ResultKt.throwOnFailure(r9)
                L15:
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserImpressionReportRateInterval.LIZ
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserImpressionReportRateInterval.LIZ
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r0 = r0.intValue()
                    long r2 = (long) r0
                    r0 = 1000(0x3e8, double:4.94E-321)
                    long r2 = r2 * r0
                    r8.L$0 = r4
                    r8.label = r5
                    java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r2, r8)
                    if (r0 != r7) goto L39
                    return r7
                L32:
                    java.lang.Object r4 = r8.L$0
                    kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                    kotlin.ResultKt.throwOnFailure(r9)
                L39:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    r8.L$0 = r4
                    r8.label = r6
                    java.lang.Object r0 = r4.emit(r0, r8)
                    if (r0 != r7) goto L15
                    return r7
                L46:
                    kotlin.ResultKt.throwOnFailure(r9)
                    java.lang.Object r4 = r8.L$0
                    kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                    goto L15
                L4e:
                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r1.<init>(r0)
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel.AnonymousClass1.C03481.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }
    }

    public final void al1(boolean z) {
        if (z) {
            List<C100K> listLIZLLL = this.c.LIZLLL();
            if ((listLIZLLL instanceof Collection) && ((ArrayList) listLIZLLL).isEmpty()) {
                return;
            }
            Iterator it = ((ArrayList) listLIZLLL).iterator();
            while (it.hasNext()) {
                if (it.next() instanceof C100I) {
                    C104E c104e = this.c;
                    synchronized (c104e.LIZ) {
                        ((ArrayList) c104e.LIZIZ).clear();
                    }
                    c104e.LJ();
                    return;
                }
            }
        }
    }

    public final int cl1(RecUserUser item) {
        int i;
        Intrinsics.checkNotNullParameter(item, "item");
        C104E c104e = this.c;
        String id = item.id();
        c104e.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (c104e.LIZ) {
            Iterator it = ((ArrayList) c104e.LIZIZ).iterator();
            i = 0;
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(((C100K) it.next()).id(), id)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
        }
        return i;
    }

    public final void dl1(LifecycleOwner owner, Observer<List<C100K>> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.c.LIZLLL.observe(owner, new C2336208yr(new ALambdaS511S0200000_38(this, (RecUserViewModel) observer, (Observer<List<C100K>>) 141)));
    }

    public final void Yk1(int i, C100K item) {
        Intrinsics.checkNotNullParameter(item, "item");
        C104E c104e = this.c;
        ALambdaS86S0201000_38 aLambdaS86S0201000_38 = new ALambdaS86S0201000_38(this, i, item, 4);
        c104e.getClass();
        c104e.LIZJ = false;
        synchronized (c104e.LIZ) {
            aLambdaS86S0201000_38.invoke(c104e);
        }
        c104e.LIZJ = true;
        c104e.LJ();
    }

    public RecUserViewModel(LifecycleOwner lifecycleOwner, C104P config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.c = new C104E();
        this.d = new C104L(config);
        ALambdaS922S0100000_38 aLambdaS922S0100000_38 = new ALambdaS922S0100000_38(this, 839);
        ALambdaS922S0100000_38 aLambdaS922S0100000_382 = new ALambdaS922S0100000_38(this, 840);
        ALambdaS922S0100000_38 aLambdaS922S0100000_383 = new ALambdaS922S0100000_38(this, 841);
        ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38(this, 683);
        AbstractC192281104e abstractC192281104e = config.LIZ;
        abstractC192281104e.getClass();
        boolean z = abstractC192281104e instanceof C192282104f;
        AbstractC192281104e abstractC192281104e2 = config.LIZ;
        abstractC192281104e2.getClass();
        boolean z2 = abstractC192281104e2 instanceof C192282104f;
        AbstractC192281104e abstractC192281104e3 = config.LIZ;
        abstractC192281104e3.getClass();
        boolean z3 = abstractC192281104e3 instanceof C192282104f;
        AbstractC192281104e abstractC192281104e4 = config.LIZ;
        abstractC192281104e4.getClass();
        new RecUserUserObserver(lifecycleOwner, aLambdaS922S0100000_38, aLambdaS922S0100000_382, aLambdaS922S0100000_383, aLambdaS869S0100000_38, false, z, z2, z3, abstractC192281104e4 instanceof C192282104f, 32).LIZ();
        this.e = new MutableLiveData<>();
        final RecUserRepository recUserRepository = new RecUserRepository(config, config.LIZLLL);
        recUserRepository.LJIIIIZZ = new C102W() { // from class: X.104D
            @Override // X.C102W
            public final void LIZIZ(Throwable throwable, boolean z4) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                this.LIZ.al1(z4);
                C104L c104l = this.LIZ.d;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRecUserRequestFailure isRefresh=");
                sb.append(z4);
                sb.append(", throwable: ");
                sb.append(throwable.getMessage());
                sb.append('}');
                c104l.LIZJ(StringBuilderCache.release(sb));
                RecUserUtilsKt.LIZ(this.LIZ.e, new C104G(throwable, z4));
            }

            @Override // X.C102W
            public final void LIZ(boolean z4, List list, boolean z5) {
                boolean z6;
                String strId;
                Intrinsics.checkNotNullParameter(list, "list");
                int i = this.LIZ.a.LIZLLL.LJJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RecUserViewModel: repo callback, isRefresh=");
                sb.append(z4);
                sb.append(", list.size=");
                sb.append(list.size());
                sb.append(", hasMore=");
                sb.append(z5);
                C192315105m.LIZIZ(i, StringBuilderCache.release(sb));
                C104L c104l = this.LIZ.d;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("RecUserViewModel: repo callback, isRefresh=");
                sb2.append(z4);
                sb2.append(", list.size=");
                sb2.append(list.size());
                sb2.append(", hasMore=");
                sb2.append(z5);
                c104l.LIZJ(StringBuilderCache.release(sb2));
                this.LIZ.al1(z4);
                RecUserViewModel recUserViewModel = this.LIZ;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    String strId2 = ((C100K) obj).id();
                    C100K c100k = recUserViewModel.b;
                    if (c100k != null) {
                        strId = c100k.id();
                    } else {
                        strId = null;
                    }
                    if (true ^ Intrinsics.areEqual(strId2, strId)) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    C104E c104e = this.LIZ.c;
                    c104e.getClass();
                    synchronized (c104e.LIZ) {
                        int size = ((ArrayList) c104e.LIZIZ).size();
                        ((ArrayList) c104e.LIZIZ).addAll(arrayList);
                        List<C100K> list2 = c104e.LIZIZ;
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) list2;
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            if (hashSet.add(((C100K) next).id())) {
                                arrayList2.add(next);
                            }
                        }
                        arrayList3.clear();
                        arrayList3.addAll(arrayList2);
                        if (size != ((ArrayList) c104e.LIZIZ).size()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                    }
                    c104e.LJ();
                    if (z6) {
                        RecUserUtilsKt.LIZ(this.LIZ.e, new C104K(z4, this.LIZ.c.LIZLLL(), z5));
                        IExternalExperimentService experimentService = IMProxy.get().getExperimentService();
                        List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf("light_interaction_reverse_receiver");
                        List<C100K> listLIZLLL = this.LIZ.c.LIZLLL();
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it2 = ((ArrayList) listLIZLLL).iterator();
                        while (it2.hasNext()) {
                            Object next2 = it2.next();
                            if (next2 instanceof User) {
                                arrayList4.add(next2);
                            }
                        }
                        ArrayList arrayList5 = new ArrayList();
                        Iterator it3 = arrayList4.iterator();
                        while (it3.hasNext()) {
                            Object obj2 = (C100K) it3.next();
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
                            String secUid = ((User) obj2).getSecUid();
                            if (secUid != null) {
                                arrayList5.add(secUid);
                            }
                        }
                        experimentService.LJJLIIIJ(listListOf, arrayList5);
                        return;
                    }
                }
                if (z5) {
                    RecUserRepository recUserRepository2 = recUserRepository;
                    recUserRepository2.getClass();
                    if (SettingsManager.getInstance().getBooleanValue("rec_user_retry_send_request_page_increment_switch", true)) {
                        recUserRepository2.LJII++;
                    }
                    recUserRepository2.LJI();
                    return;
                }
                RecUserUtilsKt.LIZ(this.LIZ.e, new C104K(z4, this.LIZ.c.LIZLLL(), false));
            }
        };
        this.f = recUserRepository;
        this.g = new ArrayList();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }
}
