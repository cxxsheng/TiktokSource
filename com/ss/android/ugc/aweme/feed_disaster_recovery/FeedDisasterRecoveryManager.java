package com.ss.android.ugc.aweme.feed_disaster_recovery;

import X.AbstractC1020580cYX;
import X.C01R3;
import X.C1020630cYc;
import X.C1020750cYo;
import X.C2178201A6l;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.ss.android.http.legacy.client.HttpResponseException;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.exp.FeedDisasterRecoveryExperiment;
import com.ss.android.ugc.aweme.feed.api.FeedFetchErrorException;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.presenter.handler.RecommendFeedFetchHandler;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes17.dex */
public final class FeedDisasterRecoveryManager implements CoroutineScope {
    public final C1020630cYc a;
    public final CoroutineContext b;
    public final Lazy c;
    public final Lazy d;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.b;
    }

    public final class RequestHandler extends RecommendFeedFetchHandler {
        public RequestHandler() {
        }

        @Override // com.ss.android.ugc.aweme.feed.presenter.handler.RecommendFeedFetchHandler, X.InterfaceC1020310cY6
        public boolean canHandle(InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> chain) {
            Intrinsics.checkNotNullParameter(chain, "chain");
            C01R3 c01r3 = FeedDisasterRecoveryExperiment.LIZ;
            return FeedDisasterRecoveryExperiment.LIZJ;
        }

        @Override // X.InterfaceC1020310cY6
        public Object handle(InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
            Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
            if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLIZ;
            }
            return Unit.INSTANCE;
        }
    }

    public final class ResponseHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
        @Override // X.InterfaceC1020310cY6
        public CoroutineDispatcher dispatcher() {
            return null;
        }

        public ResponseHandler() {
        }

        @Override // X.InterfaceC1020310cY6
        public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
            Intrinsics.checkNotNullParameter(chain, "chain");
            C01R3 c01r3 = FeedDisasterRecoveryExperiment.LIZ;
            return FeedDisasterRecoveryExperiment.LIZJ;
        }

        private final int getErrorCode(Exception exc) {
            if (exc instanceof ApiServerException) {
                return ((ApiException) exc).getErrorCode();
            }
            if (exc instanceof FeedFetchErrorException) {
                return ((FeedFetchErrorException) exc).errorCode;
            }
            if (exc instanceof HttpResponseException) {
                return ((HttpResponseException) exc).getStatusCode();
            }
            if (exc instanceof CronetIOException) {
                CronetIOException cronetIOException = (CronetIOException) exc;
                int statusCode = cronetIOException.getStatusCode();
                if (statusCode != 0) {
                    return statusCode;
                }
                return cronetIOException.getCronetInternalErrorCode();
            }
            return -C2178201A6l.LIZIZ(exc, null);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [DATA, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
        private final void handleCacheData(List<? extends Aweme> list, C1020750cYo<FeedItemList> c1020750cYo) {
            LogPbBean logPbBean;
            ?? feedItemList = new FeedItemList();
            feedItemList.setItems(list);
            Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list);
            if (aweme != null) {
                logPbBean = aweme.logPb;
            } else {
                logPbBean = null;
            }
            feedItemList.setLogPb(logPbBean);
            feedItemList.setHasMore(1);
            c1020750cYo.LIZ = feedItemList;
        }

        /* JADX WARN: Removed duplicated region for block: B:65:0x011c  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x012c  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x0148  */
        @Override // X.InterfaceC1020310cY6
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object handle(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.feed.model.FeedItemList>, X.C1020630cYc> r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
            /*
                Method dump skipped, instructions count: 388
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed_disaster_recovery.FeedDisasterRecoveryManager.ResponseHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public FeedDisasterRecoveryManager(C1020630cYc model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = model;
        this.b = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 399));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 400));
    }
}
