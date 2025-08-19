package com.ss.android.ugc.aweme.socialnotice.detail;

import X.C376130Ei8;
import X.C376150EiA;
import X.InterfaceC2264641Ddj;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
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
public final class NoticeDetailDataExtension extends DetailFeedDataExtension<FeedParam, Object> implements CoroutineScope {
    public final int requestSource = 90;
    public final CoroutineContext coroutineContext = Dispatchers.getMain().getImmediate().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
    public final C376130Ei8 state = new C376130Ei8();

    @DebugMetadata(c = "com.ss.android.ugc.aweme.socialnotice.detail.NoticeDetailDataExtension", f = "NoticeDetailDataExtension.kt", i = {}, l = {72}, m = "doRefresh", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.socialnotice.detail.NoticeDetailDataExtension$doRefresh$1, reason: invalid class name */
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
            return NoticeDetailDataExtension.this.doRefresh(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return false;
    }

    public boolean showLoadingWhenRefresh() {
        return true;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    public final int getRequestSource() {
        return this.requestSource;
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
    public void loadLatest() {
        if (isLoadingLatest()) {
            return;
        }
        this.state.LIZJ = true;
        BuildersKt__Builders_commonKt.launch$default(this, new C376150EiA(this, false, false, true, 11), null, new C2433961(null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadMore() {
        if (isLoadingMore()) {
            return;
        }
        this.state.LIZIZ = true;
        BuildersKt__Builders_commonKt.launch$default(this, new C376150EiA(this, false, true, false, 13), null, new C2433971(null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void refresh() {
        if (isRefreshing()) {
            return;
        }
        if (showLoadingWhenRefresh()) {
            this.state.LIZ = true;
        }
        BuildersKt__Builders_commonKt.launch$default(this, new C376150EiA(this, true, false, false, 14), null, new C2433981(null), 2, null);
    }

    public Object doLoadLatest(Continuation<? super List<? extends Aweme>> continuation) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return super.onInit(view);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.socialnotice.detail.NoticeDetailDataExtension$loadLatest$1", f = "NoticeDetailDataExtension.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.socialnotice.detail.NoticeDetailDataExtension$loadLatest$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433961 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2433961(Continuation<? super C2433961> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NoticeDetailDataExtension.this.new C2433961(continuation);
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
                NoticeDetailDataExtension.this.getDetailPageView().showLoadLatestLoading();
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                NoticeDetailDataExtension$loadLatest$1$result$1 noticeDetailDataExtension$loadLatest$1$result$1 = new NoticeDetailDataExtension$loadLatest$1$result$1(NoticeDetailDataExtension.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, noticeDetailDataExtension$loadLatest$1$result$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            NoticeDetailDataExtension noticeDetailDataExtension = NoticeDetailDataExtension.this;
            noticeDetailDataExtension.state.LIZJ = false;
            noticeDetailDataExtension.getDetailPageView().onLoadLatestResult((List) obj, NoticeDetailDataExtension.this.hasLatest());
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.socialnotice.detail.NoticeDetailDataExtension$loadMore$1", f = "NoticeDetailDataExtension.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.socialnotice.detail.NoticeDetailDataExtension$loadMore$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433971 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2433971(Continuation<? super C2433971> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NoticeDetailDataExtension.this.new C2433971(continuation);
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
                NoticeDetailDataExtension.this.getDetailPageView().showLoadMoreLoading();
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                NoticeDetailDataExtension$loadMore$1$result$1 noticeDetailDataExtension$loadMore$1$result$1 = new NoticeDetailDataExtension$loadMore$1$result$1(NoticeDetailDataExtension.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, noticeDetailDataExtension$loadMore$1$result$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            NoticeDetailDataExtension noticeDetailDataExtension = NoticeDetailDataExtension.this;
            noticeDetailDataExtension.state.LIZIZ = false;
            noticeDetailDataExtension.getDetailPageView().onLoadMoreResult((List) obj, NoticeDetailDataExtension.this.hasMore());
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.socialnotice.detail.NoticeDetailDataExtension$refresh$1", f = "NoticeDetailDataExtension.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_16}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.socialnotice.detail.NoticeDetailDataExtension$refresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433981 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2433981(Continuation<? super C2433981> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NoticeDetailDataExtension.this.new C2433981(continuation);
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
                if (NoticeDetailDataExtension.this.showLoadingWhenRefresh()) {
                    NoticeDetailDataExtension.this.getDetailPageView().showLoading();
                }
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                NoticeDetailDataExtension$refresh$1$result$1 noticeDetailDataExtension$refresh$1$result$1 = new NoticeDetailDataExtension$refresh$1$result$1(NoticeDetailDataExtension.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, noticeDetailDataExtension$refresh$1$result$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            List list = (List) obj;
            NoticeDetailDataExtension.this.state.LIZ = false;
            if (list.isEmpty()) {
                NoticeDetailDataExtension.this.getDetailPageView().showLoadEmpty();
            } else {
                NoticeDetailDataExtension.this.getDetailPageView().onDetailSuccess((Aweme) list.get(0));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doRefresh(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r30) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.detail.NoticeDetailDataExtension.doRefresh(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0048, code lost:
    
        r7.add(r5, r4);
        r5 = r5 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object buildFullLoadLatestData(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r9, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r10) {
        /*
            r8 = this;
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.List r0 = r8.currentFeedData()
            r7.addAll(r0)
            java.util.Iterator r6 = r9.iterator()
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.detail.NoticeDetailDataExtension.buildFullLoadLatestData(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0047, code lost:
    
        r6.add(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object buildFullLoadMoreData(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r8, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r9) {
        /*
            r7 = this;
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.List r0 = r7.currentFeedData()
            r6.addAll(r0)
            java.util.Iterator r5 = r8.iterator()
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.detail.NoticeDetailDataExtension.buildFullLoadMoreData(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
