package com.ss.android.ugc.aweme.watchlater.extension;

import X.AbstractC564900Lyv;
import X.C0M0H;
import X.C564870Lys;
import X.C565040Lz9;
import X.InterfaceC2264641Ddj;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterPageOptExperiment;
import com.ss.android.ugc.aweme.watchlater.network.model.request.FilterType;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class WatchLaterDataExtension extends CommonDataExtension<FeedParam, List<? extends Aweme>> {
    public final Lazy watchLaterDataFlow$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 718));
    public final Lazy shareVM$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 717));

    @DebugMetadata(c = "com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension", f = "WatchLaterDataExtension.kt", i = {}, l = {89}, m = "doLoadLatest", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension$doLoadLatest$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WatchLaterDataExtension.this.doLoadLatest(this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension", f = "WatchLaterDataExtension.kt", i = {}, l = {85}, m = "doLoadMore", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension$doLoadMore$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2434081 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C2434081(Continuation<? super C2434081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WatchLaterDataExtension.this.doLoadMore(this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension", f = "WatchLaterDataExtension.kt", i = {}, l = {79}, m = "doRefresh", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension$doRefresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2434091 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C2434091(Continuation<? super C2434091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WatchLaterDataExtension.this.doRefresh(this);
        }
    }

    private final WatchLaterDataFlow getWatchLaterDataFlow() {
        return (WatchLaterDataFlow) this.watchLaterDataFlow$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public C0M0H getDetailDataConfig() {
        C0M0H detailDataConfig = super.getDetailDataConfig();
        detailDataConfig.LIZJ = true;
        detailDataConfig.LIZLLL = true;
        return detailDataConfig;
    }

    public final C564870Lys getShareVM() {
        return (C564870Lys) this.shareVM$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        AbstractC564900Lyv<T, K>.b bVar;
        WatchLaterDataFlow watchLaterDataFlow = getWatchLaterDataFlow();
        if (watchLaterDataFlow != null && (bVar = watchLaterDataFlow.p) != null) {
            return bVar.LIZ.o;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        AbstractC564900Lyv<T, K>.b bVar;
        WatchLaterDataFlow watchLaterDataFlow = getWatchLaterDataFlow();
        if (watchLaterDataFlow != null && (bVar = watchLaterDataFlow.p) != null) {
            return bVar.LIZ.n;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        List<Aweme> list = (List) getInjectData();
        if (list == null) {
            WatchLaterDataFlow watchLaterDataFlow = getWatchLaterDataFlow();
            if (watchLaterDataFlow != null) {
                return watchLaterDataFlow.bl1();
            }
            return null;
        }
        return list;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doLoadLatest(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension.AnonymousClass1
            if (r0 == 0) goto L3c
            r4 = r6
            com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension$doLoadLatest$1 r4 = (com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension.AnonymousClass1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3c
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L29
            if (r1 != r0) goto L42
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            if (r3 != 0) goto L28
        L24:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L28:
            return r3
        L29:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow r1 = r5.getWatchLaterDataFlow()
            if (r1 == 0) goto L24
            r4.label = r0
            r0 = 0
            java.lang.Object r3 = r1.el1(r0, r4)
            if (r3 != r2) goto L22
            return r2
        L3c:
            com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension$doLoadLatest$1 r4 = new com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension$doLoadLatest$1
            r4.<init>(r6)
            goto L12
        L42:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension.doLoadLatest(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doLoadMore(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension.C2434081
            if (r0 == 0) goto L3c
            r4 = r6
            com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension$doLoadMore$1 r4 = (com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension.C2434081) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3c
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L29
            if (r1 != r0) goto L42
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            if (r3 != 0) goto L28
        L24:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L28:
            return r3
        L29:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow r1 = r5.getWatchLaterDataFlow()
            if (r1 == 0) goto L24
            r4.label = r0
            r0 = 0
            java.lang.Object r3 = r1.dl1(r0, r4)
            if (r3 != r2) goto L22
            return r2
        L3c:
            com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension$doLoadMore$1 r4 = new com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension$doLoadMore$1
            r4.<init>(r6)
            goto L12
        L42:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension.doLoadMore(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doRefresh(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension.C2434091
            if (r0 == 0) goto L47
            r6 = r8
            com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension$doRefresh$1 r6 = (com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension.C2434091) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L47
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 1
            if (r0 == 0) goto L29
            if (r0 != r4) goto L4d
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            if (r1 != 0) goto L28
        L24:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L28:
            return r1
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow r3 = r7.getWatchLaterDataFlow()
            if (r3 == 0) goto L24
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "watch_later_play"
            r2.put(r1, r0)
            r6.label = r4
            java.lang.Object r1 = r3.il1(r2, r6)
            if (r1 != r5) goto L22
            return r5
        L47:
            com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension$doRefresh$1 r6 = new com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension$doRefresh$1
            r6.<init>(r8)
            goto L12
        L4d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension.doRefresh(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (getShareVM().a == null) {
            String previousPage = getDetailFeedContext().LJJIL().getPreviousPage();
            FilterType filterType = FilterType.ITEM_DURATION;
            int value = filterType.getValue();
            if (WatchLaterPageOptExperiment.LIZIZ) {
                if (Intrinsics.areEqual(previousPage, "watch_later_list")) {
                    value = FilterType.ITEM_UN_FINISH.getValue();
                } else if (Intrinsics.areEqual(previousPage, "watch_later_finished_list")) {
                    value = FilterType.ITEM_FINISH.getValue();
                } else {
                    value = filterType.getValue();
                }
            }
            C564870Lys shareVM = getShareVM();
            WatchLaterDataFlow watchLaterDataFlowLIZ = C565040Lz9.LIZ(getDetailFeedContext().getActivity(), getInjectData(), value, 0, 20);
            if (watchLaterDataFlowLIZ != null) {
                long longExtra = getDetailFeedContext().getActivity().getIntent().getLongExtra("add_timestamp", -1L);
                if (longExtra > 0) {
                    watchLaterDataFlowLIZ.v = longExtra;
                    watchLaterDataFlowLIZ.w = longExtra;
                }
                int longExtra2 = (int) getDetailFeedContext().getActivity().getIntent().getLongExtra("total_list_num", -1L);
                if (longExtra2 > 0) {
                    watchLaterDataFlowLIZ.y = longExtra2;
                    getShareVM().b.setValue(Integer.valueOf(longExtra2));
                }
            } else {
                watchLaterDataFlowLIZ = null;
            }
            shareVM.a = watchLaterDataFlowLIZ;
        }
        return super.onInit(view);
    }
}
