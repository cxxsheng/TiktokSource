package com.ss.android.ugc.aweme.feed.presenter.handler.loadmore;

import X.AbstractC1020580cYX;
import X.C1020420cYH;
import X.C1020630cYc;
import X.C1020750cYo;
import X.InterfaceC1020340cY9;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheLoadMoreExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.presenter.handler.RecommendFeedFetchHandler;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes17.dex */
public final class FeedCacheLoadMoreHandler extends RecommendFeedFetchHandler {

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.handler.loadmore.FeedCacheLoadMoreHandler", f = "FeedCacheLoadMoreHandler.kt", i = {0, 0}, l = {30, MotionEventCompat.AXIS_GENERIC_11}, m = "handle", n = {"chain", "model"}, s = {"L$0", "L$1"})
    /* renamed from: com.ss.android.ugc.aweme.feed.presenter.handler.loadmore.FeedCacheLoadMoreHandler$handle$1, reason: invalid class name */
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
            return FeedCacheLoadMoreHandler.this.handle(null, this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.handler.loadmore.FeedCacheLoadMoreHandler$handle$2", f = "FeedCacheLoadMoreHandler.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_5, MotionEventCompat.AXIS_GENERIC_7}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.presenter.handler.loadmore.FeedCacheLoadMoreHandler$handle$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> $chain;
        public final /* synthetic */ C1020630cYc $model;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(C1020630cYc c1020630cYc, InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> interfaceC1020340cY9, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$model = c1020630cYc;
            this.$chain = interfaceC1020340cY9;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$model, this.$chain, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FeedItemList feedItemListLJ;
            boolean z;
            List<Aweme> items;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z2 = true;
            if (i != 0) {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                FeedCacheLoader feedCacheLoader = FeedCacheLoader.LIZ;
                feedCacheLoader.getClass();
                synchronized (FeedCacheLoader.LIZJ) {
                    feedCacheLoader.getClass();
                    feedItemListLJ = FeedCacheLoader.LIZLLL().LJ(false);
                }
                if (feedItemListLJ != null && (items = feedItemListLJ.getItems()) != null && (!items.isEmpty())) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    C1020750cYo<FeedItemList> c1020750cYoLIZ = C1020420cYH.LIZ(C1020750cYo.LIZLLL, feedItemListLJ);
                    MutableSharedFlow<C1020750cYo<FeedItemList>> mutableSharedFlowLJIILIIL = this.$model.LJIILIIL();
                    this.label = 1;
                    if (mutableSharedFlowLJIILIIL.emit(c1020750cYoLIZ, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (((Number) FeedCacheLoadMoreExp.LIZ.getValue()).intValue() / 100 <= 0) {
                        z2 = false;
                    }
                    if (!z2) {
                        InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> interfaceC1020340cY9 = this.$chain;
                        AbstractC1020580cYX abstractC1020580cYXRequest = interfaceC1020340cY9.request();
                        this.label = 2;
                        if (interfaceC1020340cY9.LIZ(abstractC1020580cYXRequest, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d0  */
    @Override // X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.AbstractC1020580cYX, X.C1020630cYc> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.handler.loadmore.FeedCacheLoadMoreHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
