package com.ss.android.ugc.aweme.feed.model.coordinator.handler;

import X.C0G0D;
import X.C1020750cYo;
import X.C1023330ccy;
import X.C1023340ccz;
import X.C1023370cd2;
import X.C1023380cd3;
import X.C1023390cd4;
import X.C1023550cdK;
import X.C1024940cfZ;
import X.C2396831IlS;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.helper.FeedModelStatisticsHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedFlowCoordinator;
import com.ss.android.ugc.aweme.feed.preload.refactor.FTTolerateManager;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* loaded from: classes17.dex */
public final class FTFeedSuccessHandler implements InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> {
    public final FTFeedFlowCoordinator feedFlowCoordinator;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedSuccessHandler", f = "FTFeedSuccessHandler.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_14}, m = "handle", n = {"this", "chain"}, s = {"L$0", "L$1"})
    /* renamed from: com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedSuccessHandler$handle$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FTFeedSuccessHandler.this.handle(null, this);
        }
    }

    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    public final void log(String str) {
        C1023340ccz.LJ(this, str);
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    public FTFeedSuccessHandler(FTFeedFlowCoordinator feedFlowCoordinator) {
        Intrinsics.checkNotNullParameter(feedFlowCoordinator, "feedFlowCoordinator");
        this.feedFlowCoordinator = feedFlowCoordinator;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedSuccessHandler$tryAddTolerateData$2", f = "FTFeedSuccessHandler.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedSuccessHandler$tryAddTolerateData$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> $chain;
        public final /* synthetic */ CompletableDeferred<Unit> $deferred;
        public int label;
        public final /* synthetic */ FTFeedSuccessHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, CompletableDeferred<Unit> completableDeferred, FTFeedSuccessHandler fTFeedSuccessHandler, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$chain = interfaceC1020340cY9;
            this.$deferred = completableDeferred;
            this.this$0 = fTFeedSuccessHandler;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$chain, this.$deferred, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strLIZ;
            Boolean boolBoxBoolean;
            C1023370cd2 c1023370cd2LJJLL;
            C1023370cd2 c1023370cd2LJJLL2;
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
                FamiliarFeedList familiarFeedList = this.$chain.request().LIZ;
                List<FamiliarFeed> items = null;
                if (familiarFeedList != null && (c1023370cd2LJJLL2 = familiarFeedList.LJJLL()) != null) {
                    strLIZ = c1023370cd2LJJLL2.LIZ();
                } else {
                    strLIZ = null;
                }
                FamiliarFeedList familiarFeedList2 = this.$chain.request().LIZ;
                if (familiarFeedList2 != null && (c1023370cd2LJJLL = familiarFeedList2.LJJLL()) != null) {
                    boolBoxBoolean = Boxing.boxBoolean(c1023370cd2LJJLL.LIZLLL());
                } else {
                    boolBoxBoolean = null;
                }
                FamiliarFeedList familiarFeedListLIZIZ = FTTolerateManager.LIZIZ("server_downgrade", strLIZ, C0G0D.LIZLLL(boolBoxBoolean));
                if (familiarFeedListLIZIZ != null) {
                    items = familiarFeedListLIZIZ.getItems();
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$chain, items, familiarFeedListLIZIZ, this.$deferred, this.this$0, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedSuccessHandler$tryAddTolerateData$2$1", f = "FTFeedSuccessHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedSuccessHandler$tryAddTolerateData$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> $chain;
            public final /* synthetic */ CompletableDeferred<Unit> $deferred;
            public final /* synthetic */ FamiliarFeedList $tolerateData;
            public final /* synthetic */ List<FamiliarFeed> $tolerateItems;
            public int label;
            public final /* synthetic */ FTFeedSuccessHandler this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, List<FamiliarFeed> list, FamiliarFeedList familiarFeedList, CompletableDeferred<Unit> completableDeferred, FTFeedSuccessHandler fTFeedSuccessHandler, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$chain = interfaceC1020340cY9;
                this.$tolerateItems = list;
                this.$tolerateData = familiarFeedList;
                this.$deferred = completableDeferred;
                this.this$0 = fTFeedSuccessHandler;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$chain, this.$tolerateItems, this.$tolerateData, this.$deferred, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C1023370cd2 c1023370cd2LJJLL;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    FTTolerateManager.LIZ(this.$chain.LIZIZ(), this.$tolerateItems, new ALambdaS907S0100000_23(this.this$0, 375));
                    FamiliarFeedList familiarFeedList = this.$chain.request().LIZ;
                    if (familiarFeedList != null) {
                        c1023370cd2LJJLL = familiarFeedList.LJJLL();
                    } else {
                        c1023370cd2LJJLL = null;
                    }
                    FamiliarFeedList familiarFeedList2 = this.$tolerateData;
                    if (familiarFeedList2 != null) {
                        familiarFeedList2.LJLIL(c1023370cd2LJJLL);
                    }
                    List<FamiliarFeed> list = this.$tolerateItems;
                    if (list != null && !list.isEmpty()) {
                        Iterator<T> it = this.$tolerateItems.iterator();
                        while (it.hasNext()) {
                            AwemeService.LJIJI().LLIIIZ(((BaseFlowFeed) it.next()).getAweme());
                        }
                        this.$chain.LIZIZ().LJJIZ(this.$tolerateData, this.$tolerateItems);
                    }
                    CompletableDeferred<Unit> completableDeferred = this.$deferred;
                    Unit unit = Unit.INSTANCE;
                    completableDeferred.complete(unit);
                    return unit;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final void handleDataReset(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9) {
        ArrayList arrayList;
        FamiliarFeedList data;
        LogPbBean logPb;
        C1023340ccz.LJ(this, "data reset");
        C1023550cdK.LIZ();
        FeedModelStatisticsHelper.LIZ(interfaceC1020340cY9.LIZIZ().getListQueryType(), "homepage_familiar");
        C2396831IlS c2396831IlS = C2396831IlS.LIZIZ;
        List<FamiliarFeed> items = interfaceC1020340cY9.LIZIZ().getData().getItems();
        String imprId = null;
        if (items != null) {
            arrayList = new ArrayList();
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                Aweme aweme = ((BaseFlowFeed) it.next()).getAweme();
                if (aweme != null) {
                    arrayList.add(aweme);
                }
            }
        } else {
            arrayList = null;
        }
        c2396831IlS.LJIIIZ("familiar_feed", arrayList);
        FamiliarFeedList familiarFeedList = interfaceC1020340cY9.request().LIZ;
        Integer numValueOf = Integer.valueOf(interfaceC1020340cY9.LIZIZ().getListQueryType());
        FamiliarFeedList familiarFeedList2 = interfaceC1020340cY9.request().LIZ;
        if (familiarFeedList2 != null && (logPb = familiarFeedList2.getLogPb()) != null) {
            imprId = logPb.getImprId();
        }
        int level = 1;
        if (interfaceC1020340cY9.LIZIZ().getListQueryType() != 1 && (data = interfaceC1020340cY9.LIZIZ().getData()) != null) {
            level = data.getLevel();
        }
        C1024940cfZ.LIZLLL(familiarFeedList, numValueOf, imprId, level);
        C1023330ccy.LIZIZ();
    }

    public final Object tryAddTolerateData(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass2(interfaceC1020340cY9, completableDeferredCompletableDeferred$default, this, null), 3, null);
        Object objAwait = completableDeferredCompletableDeferred$default.await(continuation);
        if (objAwait == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objAwait;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x009e  */
    @Override // X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList>, com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel<X.InterfaceC1020390cYE>> r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedSuccessHandler.AnonymousClass1
            if (r0 == 0) goto L9e
            r3 = r12
            com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedSuccessHandler$handle$1 r3 = (com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedSuccessHandler.AnonymousClass1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L9e
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r4 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r1 = 1
            if (r0 == 0) goto L87
            if (r0 != r1) goto La8
            java.lang.Object r11 = r3.L$1
            X.0cY9 r11 = (X.InterfaceC1020340cY9) r11
            java.lang.Object r3 = r3.L$0
            com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedSuccessHandler r3 = (com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedSuccessHandler) r3
            kotlin.ResultKt.throwOnFailure(r4)
        L2a:
            java.lang.Object r2 = r11.request()
            X.0cYo r2 = (X.C1020750cYo) r2
            com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedFlowCoordinator r1 = r3.feedFlowCoordinator
            X.0ccw r4 = new X.0ccw
            java.lang.Object r0 = r11.LIZIZ()
            X.0cdB r0 = (X.AbstractC1023460cdB) r0
            int r5 = r0.getListQueryType()
            r6 = 1
            java.lang.Object r0 = r11.LIZIZ()
            com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel r0 = (com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel) r0
            java.util.List r7 = r0.LJJJJJ()
            java.lang.Object r0 = r11.LIZIZ()
            X.0G80 r0 = (X.C0G80) r0
            java.lang.Object r8 = r0.getData()
            com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList r8 = (com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList) r8
            DATA r9 = r2.LIZ
            com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList r9 = (com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList) r9
            r4.<init>(r5, r6, r7, r8, r9)
            r1.LIZIZ(r4)
            r3.handleDataReset(r11)
            boolean r2 = X.C1020740cYn.LIZJ(r2)
            java.lang.Object r1 = r11.LIZIZ()
            X.0G80 r1 = (X.C0G80) r1
            r0 = 0
            r1.mIsLoading = r0
            if (r2 == 0) goto La5
            java.util.List<X.0Fwf> r0 = r1.mNotifyListeners
            java.util.Iterator r1 = r0.iterator()
        L77:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto La5
            java.lang.Object r0 = r1.next()
            X.0Fwf r0 = (X.InterfaceC410620Fwf) r0
            r0.onSuccess()
            goto L77
        L87:
            kotlin.ResultKt.throwOnFailure(r4)
            java.lang.String r0 = "handle success"
            X.C1023340ccz.LJFF(r10, r0)
            r3.L$0 = r10
            r3.L$1 = r11
            r3.label = r1
            java.lang.Object r0 = r10.insertTolerateData(r11, r3)
            if (r0 != r2) goto L9c
            return r2
        L9c:
            r3 = r10
            goto L2a
        L9e:
            com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedSuccessHandler$handle$1 r3 = new com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedSuccessHandler$handle$1
            r3.<init>(r12)
            goto L12
        La5:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        La8:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.model.coordinator.handler.FTFeedSuccessHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object insertTolerateData(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        C1023370cd2 c1023370cd2LJJLL;
        String strLIZ;
        String strLIZ2;
        Boolean boolBoxBoolean;
        if (!C1023390cd4.LIZ) {
            return Unit.INSTANCE;
        }
        FamiliarFeedList familiarFeedList = interfaceC1020340cY9.request().LIZ;
        Boolean boolBoxBoolean2 = null;
        if (familiarFeedList != null) {
            c1023370cd2LJJLL = familiarFeedList.LJJLL();
        } else {
            c1023370cd2LJJLL = null;
        }
        FamiliarFeedList data = interfaceC1020340cY9.LIZIZ().getData();
        if (data != null) {
            data.LJLIL(c1023370cd2LJJLL);
        }
        if (interfaceC1020340cY9.LIZIZ().getListQueryType() == 1) {
            if (FTTolerateManager.LIZLLL(interfaceC1020340cY9.request().LIZ)) {
                Object objTryAddTolerateData = tryAddTolerateData(interfaceC1020340cY9, continuation);
                if (objTryAddTolerateData == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objTryAddTolerateData;
                }
                return Unit.INSTANCE;
            }
            if (c1023370cd2LJJLL != null && (strLIZ = c1023370cd2LJJLL.LIZ()) != null && strLIZ.length() != 0) {
                if (c1023370cd2LJJLL != null) {
                    strLIZ2 = c1023370cd2LJJLL.LIZ();
                } else {
                    strLIZ2 = null;
                }
                if (c1023370cd2LJJLL != null) {
                    boolBoxBoolean = Boxing.boxBoolean(c1023370cd2LJJLL.LIZJ());
                } else {
                    boolBoxBoolean = null;
                }
                boolean zLIZLLL = C0G0D.LIZLLL(boolBoxBoolean);
                if (c1023370cd2LJJLL != null) {
                    boolBoxBoolean2 = Boxing.boxBoolean(c1023370cd2LJJLL.LIZLLL());
                }
                FTTolerateManager.LJFF(new C1023380cd3("server_downgrade", strLIZ2, false, zLIZLLL, C0G0D.LIZLLL(boolBoxBoolean2), 0));
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
