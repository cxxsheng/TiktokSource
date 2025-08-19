package com.ss.android.ugc.aweme.feed.presenter.autoretry;

import X.AbstractC1020580cYX;
import X.C1020630cYc;
import X.C1020750cYo;
import X.C2178201A6l;
import X.C8296035v;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020820cYv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.http.legacy.client.HttpResponseException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.consumption.MonitorError;
import com.ss.android.ugc.aweme.feed.api.FeedFetchErrorException;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.presenter.handler.RecommendFeedFetchHandler;
import com.ss.android.ugc.aweme.feed.settings.FeedRetryRequestOptSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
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
import org.apache.http.conn.ConnectTimeoutException;

/* loaded from: classes17.dex */
public final class FeedRetryRequestManager implements CoroutineScope {
    public final C1020630cYc a;
    public final CoroutineContext b;
    public final boolean c;
    public InterfaceC1020820cYv d;
    public final Lazy e;
    public final Lazy f;
    public volatile AbstractC1020580cYX g;
    public volatile AbstractC1020580cYX h;
    public volatile int i;
    public volatile int j;
    public volatile Integer k;
    public volatile boolean l;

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
            FeedRetryRequestOptSettings.LIZ.getClass();
            return ((C8296035v) FeedRetryRequestOptSettings.LIZJ.getValue()).LIZ();
        }

        @Override // X.InterfaceC1020310cY6
        public Object handle(InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
            FeedRetryRequestManager.this.getClass();
            FeedRetryRequestManager feedRetryRequestManager = FeedRetryRequestManager.this;
            if (feedRetryRequestManager.c) {
                AbstractC1020580cYX abstractC1020580cYXRequest = interfaceC1020340cY9.request();
                FeedRetryRequestManager.this.LIZIZ(!Intrinsics.areEqual(r1.h, abstractC1020580cYXRequest));
                FeedRetryRequestManager.this.h = null;
                FeedRetryRequestManager feedRetryRequestManager2 = FeedRetryRequestManager.this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Save request:");
                sb.append(abstractC1020580cYXRequest);
                StringBuilderCache.release(sb);
                feedRetryRequestManager2.getClass();
                FeedRetryRequestManager.this.g = abstractC1020580cYXRequest;
            } else {
                feedRetryRequestManager.getClass();
            }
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
            FeedRetryRequestOptSettings.LIZ.getClass();
            return ((C8296035v) FeedRetryRequestOptSettings.LIZJ.getValue()).LIZ();
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x009c  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00f9  */
        @Override // X.InterfaceC1020310cY6
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object handle(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.feed.model.FeedItemList>, X.C1020630cYc> r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
            /*
                Method dump skipped, instructions count: 280
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedRetryRequestManager.ResponseHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public final void LIZIZ(boolean z) {
        this.g = null;
        if (z) {
            this.i = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reset resetRetryCount:");
        sb.append(z);
        StringBuilderCache.release(sb);
    }

    public FeedRetryRequestManager(C1020630cYc model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = model;
        this.b = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
        this.c = true;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 384));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 385));
        this.j = 100025;
    }

    public static int LIZ(C1020750cYo c1020750cYo) {
        try {
            Exception exc = c1020750cYo.LIZIZ;
            if (exc != null) {
                if (exc instanceof ApiServerException) {
                    return ((ApiServerException) exc).getErrorCode();
                }
                if (exc instanceof FeedFetchErrorException) {
                    return ((FeedFetchErrorException) exc).errorCode;
                }
                if (exc instanceof IllegalArgumentException) {
                    return MonitorError.DATA_PROCESSING_ERROR.getCode();
                }
                if (exc instanceof HttpResponseException) {
                    return ((HttpResponseException) exc).getStatusCode();
                }
                if (exc instanceof CronetIOException) {
                    int statusCode = ((CronetIOException) exc).getStatusCode();
                    if (statusCode == 0) {
                        return ((CronetIOException) exc).getCronetInternalErrorCode();
                    }
                    return statusCode;
                }
                if (exc instanceof NetworkNotAvailabeException) {
                    return MonitorError.NETWORK_NOT_AVAILABLE.getCode();
                }
                if (exc instanceof ConnectTimeoutException) {
                    return MonitorError.CONNECT_TIMEOUT_EXCEPTION.getCode();
                }
                return -C2178201A6l.LIZIZ(exc, null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre.aut4.fee154", "gercod", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
        }
        return 100025;
    }
}
