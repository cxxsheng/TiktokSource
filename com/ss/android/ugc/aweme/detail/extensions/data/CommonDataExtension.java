package com.ss.android.ugc.aweme.detail.extensions.data;

import X.C376140Ei9;
import X.C376160EiB;
import X.InterfaceC2264641Ddj;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes54.dex */
public abstract class CommonDataExtension<PARAM extends FeedParam, T> extends DetailFeedDataExtension<PARAM, T> implements CoroutineScope {
    public final CoroutineContext coroutineContext = Dispatchers.getMain().getImmediate().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
    public final C376140Ei9 state = new C376140Ei9();

    public Object buildFullLoadLatestData(List<? extends Aweme> list, Continuation<? super List<? extends Aweme>> continuation) {
        return buildFullLoadLatestData$suspendImpl(this, list, continuation);
    }

    public Object buildFullLoadMoreData(List<? extends Aweme> list, Continuation<? super List<? extends Aweme>> continuation) {
        return buildFullLoadMoreData$suspendImpl(this, list, continuation);
    }

    public Object doLoadLatest(Continuation<? super List<? extends Aweme>> continuation) {
        return doLoadLatest$suspendImpl(this, continuation);
    }

    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        return doLoadMore$suspendImpl(this, continuation);
    }

    public Object doRefresh(Continuation<? super List<? extends Aweme>> continuation) {
        return doRefresh$suspendImpl(this, continuation);
    }

    public boolean showLoadingWhenRefresh() {
        return true;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingLatest() {
        return this.state.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingMore() {
        return this.state.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isRefreshing() {
        return this.state.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void onDestroy() {
        CoroutineScopeKt.cancel$default(this, null, 1, null);
    }

    public final List<Aweme> currentFeedData() {
        return getFeedContext().feedDataContext().v3();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public final void loadLatest() {
        if (isLoadingLatest()) {
            return;
        }
        this.state.LIZJ = true;
        BuildersKt__Builders_commonKt.launch$default(this, new C376160EiB(this, false, false, true, 11), null, new AnonymousClass1(this, null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public final void loadMore() {
        if (isLoadingMore()) {
            return;
        }
        this.state.LIZIZ = true;
        BuildersKt__Builders_commonKt.launch$default(this, new C376160EiB(this, false, true, false, 13), null, new C2430681(this, null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public final void refresh() {
        if (isRefreshing()) {
            return;
        }
        if (showLoadingWhenRefresh()) {
            this.state.LIZ = true;
        }
        BuildersKt__Builders_commonKt.launch$default(this, new C376160EiB(this, true, false, false, 14), null, new C2430691(this, null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onInit(view);
        return true;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension$loadLatest$1", f = "CommonDataExtension.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension$loadLatest$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ CommonDataExtension<PARAM, T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CommonDataExtension<PARAM, T> commonDataExtension, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = commonDataExtension;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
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
                this.this$0.getDetailPageView().showLoadLatestLoading();
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                CommonDataExtension$loadLatest$1$result$1 commonDataExtension$loadLatest$1$result$1 = new CommonDataExtension$loadLatest$1$result$1(this.this$0, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, commonDataExtension$loadLatest$1$result$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            CommonDataExtension<PARAM, T> commonDataExtension = this.this$0;
            commonDataExtension.state.LIZJ = false;
            commonDataExtension.getDetailPageView().onLoadLatestResult((List) obj, this.this$0.hasLatest());
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension$loadMore$1", f = "CommonDataExtension.kt", i = {}, l = {GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension$loadMore$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2430681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ CommonDataExtension<PARAM, T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2430681(CommonDataExtension<PARAM, T> commonDataExtension, Continuation<? super C2430681> continuation) {
            super(2, continuation);
            this.this$0 = commonDataExtension;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2430681(this.this$0, continuation);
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
                this.this$0.getDetailPageView().showLoadMoreLoading();
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                CommonDataExtension$loadMore$1$result$1 commonDataExtension$loadMore$1$result$1 = new CommonDataExtension$loadMore$1$result$1(this.this$0, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, commonDataExtension$loadMore$1$result$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            CommonDataExtension<PARAM, T> commonDataExtension = this.this$0;
            commonDataExtension.state.LIZIZ = false;
            commonDataExtension.getDetailPageView().onLoadMoreResult((List) obj, this.this$0.hasMore());
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension$refresh$1", f = "CommonDataExtension.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension$refresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2430691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ CommonDataExtension<PARAM, T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2430691(CommonDataExtension<PARAM, T> commonDataExtension, Continuation<? super C2430691> continuation) {
            super(2, continuation);
            this.this$0 = commonDataExtension;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2430691(this.this$0, continuation);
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
                if (this.this$0.showLoadingWhenRefresh()) {
                    this.this$0.getDetailPageView().showLoading();
                }
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                CommonDataExtension$refresh$1$result$1 commonDataExtension$refresh$1$result$1 = new CommonDataExtension$refresh$1$result$1(this.this$0, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, commonDataExtension$refresh$1$result$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            List<T> list = (List) obj;
            this.this$0.state.LIZ = false;
            if (list.isEmpty()) {
                this.this$0.getDetailPageView().showLoadEmpty();
            } else {
                this.this$0.getDetailPageView().onRefreshResult(list, this.this$0.hasMore());
            }
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ <PARAM extends FeedParam, T> Object doLoadLatest$suspendImpl(CommonDataExtension<PARAM, T> commonDataExtension, Continuation<? super List<? extends Aweme>> continuation) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* synthetic */ <PARAM extends FeedParam, T> Object doLoadMore$suspendImpl(CommonDataExtension<PARAM, T> commonDataExtension, Continuation<? super List<? extends Aweme>> continuation) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* synthetic */ <PARAM extends FeedParam, T> Object doRefresh$suspendImpl(CommonDataExtension<PARAM, T> commonDataExtension, Continuation<? super List<? extends Aweme>> continuation) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0048, code lost:
    
        r7.add(r5, r4);
        r5 = r5 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ <PARAM extends com.ss.android.ugc.aweme.feed.param.FeedParam, T> java.lang.Object buildFullLoadLatestData$suspendImpl(com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension<PARAM, T> r5, java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r6, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r7) {
        /*
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.List r0 = r5.currentFeedData()
            r7.addAll(r0)
            java.util.Iterator r6 = r6.iterator()
            r5 = 0
        L11:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L4f
            java.lang.Object r4 = r6.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = (com.ss.android.ugc.aweme.feed.model.Aweme) r4
            java.util.Iterator r3 = r7.iterator()
        L21:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L48
            java.lang.Object r2 = r3.next()
            r1 = r2
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            java.lang.String r0 = r1.getAid()
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L21
            java.lang.String r1 = r1.getAid()
            java.lang.String r0 = r4.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L21
            if (r2 != 0) goto L11
        L48:
            int r0 = r5 + 1
            r7.add(r5, r4)
            r5 = r0
            goto L11
        L4f:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension.buildFullLoadLatestData$suspendImpl(com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0047, code lost:
    
        r6.add(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ <PARAM extends com.ss.android.ugc.aweme.feed.param.FeedParam, T> java.lang.Object buildFullLoadMoreData$suspendImpl(com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension<PARAM, T> r4, java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r5, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r6) {
        /*
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.List r0 = r4.currentFeedData()
            r6.addAll(r0)
            java.util.Iterator r5 = r5.iterator()
        L10:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L4b
            java.lang.Object r4 = r5.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = (com.ss.android.ugc.aweme.feed.model.Aweme) r4
            java.util.Iterator r3 = r6.iterator()
        L20:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L47
            java.lang.Object r2 = r3.next()
            r1 = r2
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            java.lang.String r0 = r1.getAid()
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L20
            java.lang.String r1 = r1.getAid()
            java.lang.String r0 = r4.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L20
            if (r2 != 0) goto L10
        L47:
            r6.add(r4)
            goto L10
        L4b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension.buildFullLoadMoreData$suspendImpl(com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
