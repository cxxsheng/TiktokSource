package com.ss.android.ugc.aweme.feed.presenter.handler.refresh;

import X.C1020420cYH;
import X.C1020630cYc;
import X.C1020750cYo;
import X.C1022650cbs;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.presenter.handler.RecommendFeedFetchHandler;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes17.dex */
public final class RefreshFromCacheHandler extends RecommendFeedFetchHandler {
    public final String TAG = "FeedFetchModel";
    public C1022650cbs mRefreshCacheManager;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.handler.refresh.RefreshFromCacheHandler", f = "RefreshFromCacheHandler.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_14, 48}, m = "handle", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.feed.presenter.handler.refresh.RefreshFromCacheHandler$handle$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RefreshFromCacheHandler.this.handle(null, this);
        }
    }

    public final C1022650cbs getMRefreshCacheManager() {
        return this.mRefreshCacheManager;
    }

    public final void bindRefreshCacheManager(C1022650cbs c1022650cbs) {
        this.mRefreshCacheManager = c1022650cbs;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.handler.refresh.RefreshFromCacheHandler$fetchListFromCache$2", f = "RefreshFromCacheHandler.kt", i = {}, l = {60, 61}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.presenter.handler.refresh.RefreshFromCacheHandler$fetchListFromCache$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C1020630cYc $model;
        public int label;
        public final /* synthetic */ RefreshFromCacheHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(C1020630cYc c1020630cYc, RefreshFromCacheHandler refreshFromCacheHandler, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$model = c1020630cYc;
            this.this$0 = refreshFromCacheHandler;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$model, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer numBoxInt;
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
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchListFromCache before size=");
                List<Aweme> items = this.$model.getItems();
                Integer numBoxInt2 = null;
                if (items != null) {
                    numBoxInt = Boxing.boxInt(items.size());
                } else {
                    numBoxInt = null;
                }
                sb.append(numBoxInt);
                StringBuilderCache.release(sb);
                if (this.$model.getItems() != null) {
                    C1022650cbs mRefreshCacheManager = this.this$0.getMRefreshCacheManager();
                    Intrinsics.checkNotNull(mRefreshCacheManager);
                    int i2 = mRefreshCacheManager.LIZ + 1;
                    List<Aweme> items2 = this.$model.getItems();
                    Intrinsics.checkNotNull(items2);
                    if (i2 < items2.size()) {
                        List<Aweme> items3 = this.$model.getItems();
                        Intrinsics.checkNotNull(items3);
                        C1022650cbs mRefreshCacheManager2 = this.this$0.getMRefreshCacheManager();
                        Intrinsics.checkNotNull(mRefreshCacheManager2);
                        items3.subList(0, mRefreshCacheManager2.LIZ + 1).clear();
                        C1022650cbs mRefreshCacheManager3 = this.this$0.getMRefreshCacheManager();
                        Intrinsics.checkNotNull(mRefreshCacheManager3);
                        mRefreshCacheManager3.LIZ = 0;
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fetchListFromCache after size=");
                List<Aweme> items4 = this.$model.getItems();
                if (items4 != null) {
                    numBoxInt2 = Boxing.boxInt(items4.size());
                }
                sb2.append(numBoxInt2);
                StringBuilderCache.release(sb2);
                this.label = 1;
                if (DelayKt.delay(400L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            MutableSharedFlow<C1020750cYo<FeedItemList>> mutableSharedFlowLJIILIIL = this.$model.LJIILIIL();
            C1020750cYo<FeedItemList> c1020750cYoLIZ = C1020420cYH.LIZ(C1020750cYo.LIZLLL, this.$model.getData());
            this.label = 2;
            if (mutableSharedFlowLJIILIIL.emit(c1020750cYoLIZ, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    public final Object fetchListFromCache(C1020630cYc c1020630cYc, Continuation<? super Unit> continuation) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new AnonymousClass2(c1020630cYc, this, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0091  */
    @Override // X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.AbstractC1020580cYX, X.C1020630cYc> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.feed.presenter.handler.refresh.RefreshFromCacheHandler.AnonymousClass1
            if (r0 == 0) goto L91
            r5 = r10
            com.ss.android.ugc.aweme.feed.presenter.handler.refresh.RefreshFromCacheHandler$handle$1 r5 = (com.ss.android.ugc.aweme.feed.presenter.handler.refresh.RefreshFromCacheHandler.AnonymousClass1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L91
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r2 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r1 = 2
            r6 = 1
            if (r0 == 0) goto L28
            if (r0 == r6) goto La0
            if (r0 != r1) goto L98
            kotlin.ResultKt.throwOnFailure(r2)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            kotlin.ResultKt.throwOnFailure(r2)
            java.lang.Object r7 = r9.request()
            X.0cYX r7 = (X.AbstractC1020580cYX) r7
            java.lang.Object r0 = r9.LIZIZ()
            X.0cdB r0 = (X.AbstractC1023460cdB) r0
            int r0 = r0.getListQueryType()
            if (r0 != r6) goto L44
            com.ss.android.ugc.aweme.commercialize.feed.IAdGapInfoLogService r0 = com.ss.android.ugc.aweme.commercialize.util.AdGapInfoLogUtils.LIZJ()
            r0.LIZ()
        L44:
            boolean r0 = r7 instanceof X.C1020460cYL
            if (r0 == 0) goto L84
            X.0cYL r7 = (X.C1020460cYL) r7
            boolean r0 = r7.LJIIZILJ
            if (r0 == 0) goto L84
            java.lang.Object r0 = r9.LIZIZ()
            X.0cYc r0 = (X.C1020630cYc) r0
            int r3 = r0.e
            java.lang.Object r0 = r9.request()
            X.0cYX r0 = (X.AbstractC1020580cYX) r0
            int r2 = r0.LIZ
            X.C1259500ilt.LIZ(r3, r2)
            X.197g r1 = X.C215293197g.LIZIZ
            X.0jej r0 = r1.LJJJI()
            r0.LJII()
            X.0i4J r1 = r1.LJJIL()
            int r0 = r7.LJIJ
            r1.LJI(r2, r3, r0, r6)
            java.lang.Object r0 = r9.LIZIZ()
            X.0cYc r0 = (X.C1020630cYc) r0
            r5.L$0 = r8
            r5.label = r6
            java.lang.Object r0 = r8.fetchListFromCache(r0, r5)
            if (r0 != r4) goto La8
            return r4
        L84:
            java.lang.Object r0 = r9.request()
            r5.label = r1
            java.lang.Object r0 = r9.LIZ(r0, r5)
            if (r0 != r4) goto L25
            return r4
        L91:
            com.ss.android.ugc.aweme.feed.presenter.handler.refresh.RefreshFromCacheHandler$handle$1 r5 = new com.ss.android.ugc.aweme.feed.presenter.handler.refresh.RefreshFromCacheHandler$handle$1
            r5.<init>(r10)
            goto L12
        L98:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        La0:
            java.lang.Object r0 = r5.L$0
            com.ss.android.ugc.aweme.feed.presenter.handler.refresh.RefreshFromCacheHandler r0 = (com.ss.android.ugc.aweme.feed.presenter.handler.refresh.RefreshFromCacheHandler) r0
            kotlin.ResultKt.throwOnFailure(r2)
            goto La9
        La8:
            r0 = r8
        La9:
            java.lang.String r2 = r0.TAG
            java.lang.String r1 = "refreshListInner-->refreshFromCache"
            r0 = 4
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r2, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.handler.refresh.RefreshFromCacheHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
