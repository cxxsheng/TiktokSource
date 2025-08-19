package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.inner;

import X.C0M1X;
import X.C1BH6;
import X.C383030EtG;
import X.C407720Frz;
import X.C551130Lci;
import X.InterfaceC1688750twE;
import X.InterfaceC2264641Ddj;
import X.InterfaceC551120Lch;
import X.InterfaceC552180LeP;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.ability.IC2FeedMobService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2feed.exp.C2InnerRefreshSelectFix;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.ugc.aweme.FallCardStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes6.dex */
public final class C2DetailFeedDataExtension extends CommonDataExtension<FeedParam, C0M1X> implements InterfaceC552180LeP<C1BH6, FeedItemList, C407720Frz> {
    public InterfaceC2264641Ddj view;
    public boolean hasMore = true;
    public final MutableSharedFlow<List<Aweme>> loadMoreResult = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    public boolean isInitRefresh = true;
    public final Lazy c2FeedMobService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(143));
    public final Lazy firstAweme$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 123));
    public boolean revertCache = true;
    public final Lazy c2AcViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 108));

    @DebugMetadata(c = "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.inner.C2DetailFeedDataExtension", f = "C2DetailFeedDataExtension.kt", i = {}, l = {125, 130}, m = "buildFullLoadMoreData", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.inner.C2DetailFeedDataExtension$buildFullLoadMoreData$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes54.dex */
    public static final class C2430481 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C2430481(Continuation<? super C2430481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return C2DetailFeedDataExtension.this.buildFullLoadMoreData(null, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return this.hasMore;
    }

    private final C2AcViewModel getC2AcViewModel() {
        return (C2AcViewModel) this.c2AcViewModel$delegate.getValue();
    }

    private final IC2FeedMobService getC2FeedMobService() {
        return (IC2FeedMobService) this.c2FeedMobService$delegate.getValue();
    }

    private final Aweme getFirstAweme() {
        return (Aweme) this.firstAweme$delegate.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    private final C0M1X getFlow() {
        C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
        String eventType = getFeedParam().getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        c2VariableStore.getClass();
        Object obj = C2VariableStore.LJIIIZ(eventType).LJIILJJIL;
        if (obj == null) {
            obj = null;
        }
        setInjectData(obj);
        return getInjectData();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        C0M1X injectData;
        BaseDataFlowViewModel<T, K>.a aVar;
        NextLiveData<Boolean> nextLiveData;
        C0M1X injectData2 = getInjectData();
        if (injectData2 != null || (injectData2 = getFlow()) != null) {
            injectData2.Il1(this);
        }
        Fragment fragmentP = getFeedContext().getFragmentP();
        if (fragmentP != null && (((injectData = getInjectData()) != null || (injectData = getFlow()) != null) && (aVar = injectData.f10126t) != null && (nextLiveData = BaseDataFlowViewModel.this.f10125m) != null)) {
            nextLiveData.observe(fragmentP, new C383030EtG(new ALambdaS892S0100000_8(this, 122)));
        }
        C0M1X injectData3 = getInjectData();
        if (injectData3 != null) {
            return injectData3.nl1();
        }
        return null;
    }

    @Override // X.InterfaceC552180LeP
    public void onRequestFailed(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        return super.onInit(view);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.inner.C2DetailFeedDataExtension$afterLoadMoreSuccess$1", f = "C2DetailFeedDataExtension.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.inner.C2DetailFeedDataExtension$afterLoadMoreSuccess$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> $flow;
        public final /* synthetic */ List<Aweme> $list;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> c2FeedAbsFlow, List<Aweme> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$flow = c2FeedAbsFlow;
            this.$list = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2DetailFeedDataExtension.this.new AnonymousClass1(this.$flow, this.$list, continuation);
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
                if (C2DetailFeedDataExtension.this.loadMoreResult.getSubscriptionCount().getValue().intValue() == 0) {
                    InterfaceC2264641Ddj interfaceC2264641Ddj = C2DetailFeedDataExtension.this.view;
                    if (interfaceC2264641Ddj == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("view");
                        interfaceC2264641Ddj = null;
                    }
                    interfaceC2264641Ddj.onLoadMoreResult(this.$flow.nl1(), true);
                } else {
                    MutableSharedFlow<List<Aweme>> mutableSharedFlow = C2DetailFeedDataExtension.this.loadMoreResult;
                    List<Aweme> listEmptyList = this.$list;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    this.label = 1;
                    if (mutableSharedFlow.emit(listEmptyList, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        BaseDataFlowViewModel<T, K>.a aVar;
        MutableLiveData<Boolean> mutableLiveData;
        C0M1X injectData;
        BaseDataFlowViewModel<T, K>.a aVar2;
        C0M1X injectData2;
        List<Aweme> listNl1;
        Aweme firstAweme;
        FallCardStruct fallCardStruct;
        if (this.isInitRefresh && ((injectData2 = getInjectData()) == null || (listNl1 = injectData2.nl1()) == null || listNl1.isEmpty() || ((firstAweme = getFirstAweme()) != null && (fallCardStruct = firstAweme.fallCardStruct) != null && fallCardStruct.isTidy))) {
            InterfaceC2264641Ddj interfaceC2264641Ddj = this.view;
            if (interfaceC2264641Ddj == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
                interfaceC2264641Ddj = null;
            }
            interfaceC2264641Ddj.showLoading();
        }
        if (!this.isInitRefresh && getFeedContext().feedDataContext().getCurrentPosition() == getFeedContext().feedDataContext().getItemCount() - 1) {
            getC2FeedMobService().LIZIZ();
        }
        C0M1X injectData3 = getInjectData();
        if (injectData3 != null && (aVar = injectData3.f10126t) != null && (mutableLiveData = BaseDataFlowViewModel.this.e) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boxing.boxBoolean(false)) && (injectData = getInjectData()) != null && (aVar2 = injectData.f10126t) != null && !BaseDataFlowViewModel.this.q) {
            this.hasMore = false;
            return CollectionsKt__CollectionsKt.emptyList();
        }
        C0M1X injectData4 = getInjectData();
        if (injectData4 != null) {
            injectData4.rl1(null);
        }
        return FlowKt.first(this.loadMoreResult, continuation);
    }

    public void beforeRequest(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> c2FeedAbsFlow, C1BH6 c1bh6) {
        C551130Lci.LIZIZ(c2FeedAbsFlow, c1bh6);
    }

    @Override // X.InterfaceC552180LeP
    public void beforeLoadMoreSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
        Intrinsics.checkNotNullParameter(flow, "flow");
    }

    @Override // X.InterfaceC552180LeP
    public void beforeRefreshSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
        Intrinsics.checkNotNullParameter(flow, "flow");
    }

    @Override // X.InterfaceC552180LeP
    public /* bridge */ /* synthetic */ void beforeRequest(C2FeedAbsFlow c2FeedAbsFlow, InterfaceC551120Lch interfaceC551120Lch) {
        beforeRequest((C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz>) c2FeedAbsFlow, (C1BH6) interfaceC551120Lch);
    }

    @Override // X.InterfaceC552180LeP
    public void afterLoadMoreSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(flow, list, null), 3, null);
    }

    @Override // X.InterfaceC552180LeP
    public void afterRefreshSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        InterfaceC2264641Ddj interfaceC2264641Ddj = this.view;
        if (interfaceC2264641Ddj == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            interfaceC2264641Ddj = null;
        }
        interfaceC2264641Ddj.onRefreshResult(list, true);
        afterRefreshSuccess$fixHolderSelected(list, this);
        this.isInitRefresh = false;
    }

    public static final void afterRefreshSuccess$fixHolderSelected(List<Aweme> list, C2DetailFeedDataExtension c2DetailFeedDataExtension) {
        InterfaceC1688750twE interfaceC1688750twE;
        IBaseListFragmentPanel iBaseListFragmentPanelR2;
        IFeedViewHolder curFeedViewHolder;
        if (list != null && list.size() == 1 && ((Boolean) C2InnerRefreshSelectFix.LIZ.getValue()).booleanValue()) {
            InterfaceC2264641Ddj interfaceC2264641Ddj = c2DetailFeedDataExtension.view;
            if (interfaceC2264641Ddj == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
                interfaceC2264641Ddj = null;
            }
            ActivityResultCaller fragment = interfaceC2264641Ddj.getFragment();
            if ((fragment instanceof InterfaceC1688750twE) && (interfaceC1688750twE = (InterfaceC1688750twE) fragment) != null && (iBaseListFragmentPanelR2 = interfaceC1688750twE.r2()) != null && (curFeedViewHolder = iBaseListFragmentPanelR2.getCurFeedViewHolder()) != null) {
                curFeedViewHolder.onViewHolderSelected(0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005e  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object buildFullLoadMoreData(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r7, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.inner.C2DetailFeedDataExtension.C2430481
            if (r0 == 0) goto L5e
            r4 = r8
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.inner.C2DetailFeedDataExtension$buildFullLoadMoreData$1 r4 = (com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.inner.C2DetailFeedDataExtension.C2430481) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5e
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r5 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 2
            r1 = 1
            if (r0 == 0) goto L26
            if (r0 == r1) goto L6c
            if (r0 != r2) goto L64
            kotlin.ResultKt.throwOnFailure(r5)
        L25:
            return r5
        L26:
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r0 = r6.revertCache
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel r0 = r6.getC2AcViewModel()
            kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> r0 = r0.f
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L55
            r0 = 0
            r6.revertCache = r0
            java.util.List r0 = r6.currentFeedData()
            int r0 = r0.size()
            if (r0 <= r1) goto L55
            r4.label = r1
            java.lang.Object r5 = super.buildFullLoadMoreData(r7, r4)
            if (r5 != r3) goto L6f
            return r3
        L55:
            r4.label = r2
            java.lang.Object r5 = super.buildFullLoadMoreData(r7, r4)
            if (r5 != r3) goto L25
            return r3
        L5e:
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.inner.C2DetailFeedDataExtension$buildFullLoadMoreData$1 r4 = new com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.inner.C2DetailFeedDataExtension$buildFullLoadMoreData$1
            r4.<init>(r8)
            goto L12
        L64:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L6c:
            kotlin.ResultKt.throwOnFailure(r5)
        L6f:
            java.util.Collection r5 = (java.util.Collection) r5
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r5)
            r0.remove(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.inner.C2DetailFeedDataExtension.buildFullLoadMoreData(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void afterRequest(C1BH6 c1bh6, C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> c2FeedAbsFlow, FeedItemList feedItemList) {
        C551130Lci.LIZ(c2FeedAbsFlow, c1bh6);
    }

    public void processNewResponse(FeedItemList feedItemList, C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> c2FeedAbsFlow, C1BH6 c1bh6) {
        C551130Lci.LIZJ(c2FeedAbsFlow, c1bh6);
    }

    @Override // X.InterfaceC552180LeP
    public /* bridge */ /* synthetic */ void afterRequest(InterfaceC551120Lch interfaceC551120Lch, C2FeedAbsFlow c2FeedAbsFlow, FeedItemList feedItemList) {
        afterRequest((C1BH6) interfaceC551120Lch, (C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz>) c2FeedAbsFlow, feedItemList);
    }

    @Override // X.InterfaceC552180LeP
    public /* bridge */ /* synthetic */ void processNewResponse(FeedItemList feedItemList, C2FeedAbsFlow c2FeedAbsFlow, InterfaceC551120Lch interfaceC551120Lch) {
        processNewResponse(feedItemList, (C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz>) c2FeedAbsFlow, (C1BH6) interfaceC551120Lch);
    }
}
