package com.ss.android.ugc.aweme.mix.publish;

import X.C090O;
import X.C090P;
import X.C090Q;
import X.C1700060uET;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.mix.model.MixItemMoveResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mix.publish.AddCompilationViewModel$requestAddOrMoveMixBatchJx$1", f = "AddCompilationViewModel.kt", i = {}, l = {128, 130}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AddCompilationViewModel$requestAddOrMoveMixBatchJx$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C090O>, Object> {
    public final /* synthetic */ List<Triple<Aweme, String, Boolean>> $awemes;
    public final /* synthetic */ C1700060uET $feedBottomBarVM;
    public final /* synthetic */ String $targetMixId;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AddCompilationViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AddCompilationViewModel$requestAddOrMoveMixBatchJx$1(AddCompilationViewModel addCompilationViewModel, List<? extends Triple<? extends Aweme, String, Boolean>> list, String str, C1700060uET c1700060uET, Continuation<? super AddCompilationViewModel$requestAddOrMoveMixBatchJx$1> continuation) {
        super(2, continuation);
        this.this$0 = addCompilationViewModel;
        this.$awemes = list;
        this.$targetMixId = str;
        this.$feedBottomBarVM = c1700060uET;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AddCompilationViewModel$requestAddOrMoveMixBatchJx$1 addCompilationViewModel$requestAddOrMoveMixBatchJx$1 = new AddCompilationViewModel$requestAddOrMoveMixBatchJx$1(this.this$0, this.$awemes, this.$targetMixId, this.$feedBottomBarVM, continuation);
        addCompilationViewModel$requestAddOrMoveMixBatchJx$1.L$0 = obj;
        return addCompilationViewModel$requestAddOrMoveMixBatchJx$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C090O> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.mix.publish.AddCompilationViewModel$requestAddOrMoveMixBatchJx$1$1", f = "AddCompilationViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.mix.publish.AddCompilationViewModel$requestAddOrMoveMixBatchJx$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C090O>, Object> {
        public final /* synthetic */ C1700060uET $feedBottomBarVM;
        public final /* synthetic */ List<C090P> $results;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<C090P> list, C1700060uET c1700060uET, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$results = list;
            this.$feedBottomBarVM = c1700060uET;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$results, this.$feedBottomBarVM, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C090O> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MixStruct mixStructLJJLIIIJLJLI;
            MixItemMoveResponse mixItemMoveResponse;
            MixStruct mixStructLJJLIIIJLJLI2;
            QLiveData<C090Q> qLiveData;
            MixItemMoveResponse mixItemMoveResponse2;
            MixItemMoveResponse mixItemMoveResponse3;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List<C090P> list = this.$results;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    C090P c090p = (C090P) obj2;
                    if (c090p.LJ && (((mixItemMoveResponse2 = c090p.LIZ) != null && mixItemMoveResponse2.status_code == 0 && mixItemMoveResponse2.LJJLIIIJLJLI() != null) || ((mixItemMoveResponse3 = c090p.LIZ) != null && mixItemMoveResponse3.status_code == 3016005))) {
                        arrayList.add(obj2);
                    } else {
                        arrayList2.add(obj2);
                    }
                }
                Pair pair = new Pair(arrayList, arrayList2);
                List<C090P> list2 = (List) pair.getFirst();
                List list3 = (List) pair.getSecond();
                C1700060uET c1700060uET = this.$feedBottomBarVM;
                for (C090P c090p2 : list2) {
                    MixItemMoveResponse mixItemMoveResponse4 = c090p2.LIZ;
                    if (mixItemMoveResponse4 != null && (mixStructLJJLIIIJLJLI2 = mixItemMoveResponse4.LJJLIIIJLJLI()) != null) {
                        if (c1700060uET != null && (qLiveData = c1700060uET.c) != null) {
                            qLiveData.postValue(new C090Q(mixStructLJJLIIIJLJLI2, c090p2.LIZJ));
                        }
                        AwemeService.LJIJI().LLIIIZ(c090p2.LIZIZ);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((C090P) it.next()).LIZJ);
                }
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(((C090P) it2.next()).LIZJ);
                }
                C090P c090p3 = (C090P) CollectionsKt___CollectionsKt.firstOrNull(list2);
                if (c090p3 != null && (mixItemMoveResponse = c090p3.LIZ) != null) {
                    mixStructLJJLIIIJLJLI = mixItemMoveResponse.LJJLIIIJLJLI();
                } else {
                    mixStructLJJLIIIJLJLI = null;
                }
                return new C090O(arrayList3, arrayList4, mixStructLJJLIIIJLJLI);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Object objAwaitAll = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objAwaitAll);
                    return (C090O) objAwaitAll;
                }
                ResultKt.throwOnFailure(objAwaitAll);
            } else {
                ResultKt.throwOnFailure(objAwaitAll);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                AddCompilationViewModel addCompilationViewModel = this.this$0;
                if (addCompilationViewModel.c) {
                    return new C090O(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null);
                }
                addCompilationViewModel.c = true;
                List<Triple<Aweme, String, Boolean>> list = this.$awemes;
                String str = this.$targetMixId;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Triple triple = (Triple) it.next();
                    Aweme aweme = (Aweme) triple.getFirst();
                    String str2 = (String) triple.getSecond();
                    boolean zBooleanValue = ((Boolean) triple.getThird()).booleanValue();
                    CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                    if (zBooleanValue) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, null, new AddCompilationViewModel$requestAddOrMoveMixBatchJx$1$results$1$1(z, aweme, str2, addCompilationViewModel, str, null), 2, null));
                }
                this.label = 1;
                objAwaitAll = AwaitKt.awaitAll(arrayList, this);
                if (objAwaitAll == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1((List) objAwaitAll, this.$feedBottomBarVM, null);
            this.label = 2;
            objAwaitAll = BuildersKt.withContext(main, anonymousClass1, this);
            if (objAwaitAll == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (C090O) objAwaitAll;
        } finally {
            this.this$0.c = false;
        }
    }
}
