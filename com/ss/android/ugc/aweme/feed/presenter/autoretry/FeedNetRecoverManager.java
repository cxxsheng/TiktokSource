package com.ss.android.ugc.aweme.feed.presenter.autoretry;

import X.AbstractC1020580cYX;
import X.C1020510cYQ;
import X.C1020630cYc;
import X.C1020750cYo;
import X.C533500KpN;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020820cYv;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.presenter.handler.RecommendFeedFetchHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes17.dex */
public final class FeedNetRecoverManager implements CoroutineScope, Observer<Pair<? extends Integer, ? extends Integer>> {
    public final C1020630cYc a;
    public final Fragment b;
    public final CoroutineContext c;
    public final boolean d;
    public InterfaceC1020820cYv e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public volatile AbstractC1020580cYX i;
    public volatile AbstractC1020580cYX j;
    public volatile boolean k;
    public volatile boolean l;

    /* renamed from: m, reason: collision with root package name */
    public volatile int f10008m;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.c;
    }

    public final class RequestHandler extends RecommendFeedFetchHandler {
        public RequestHandler() {
        }

        @Override // X.InterfaceC1020310cY6
        public Object handle(InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
            FeedNetRecoverManager.this.getClass();
            FeedNetRecoverManager feedNetRecoverManager = FeedNetRecoverManager.this;
            if (feedNetRecoverManager.d) {
                AbstractC1020580cYX abstractC1020580cYXRequest = interfaceC1020340cY9.request();
                FeedNetRecoverManager.this.LIZ(!Intrinsics.areEqual(r1.j, abstractC1020580cYXRequest));
                FeedNetRecoverManager.this.j = null;
                if ((abstractC1020580cYXRequest instanceof C1020510cYQ) || abstractC1020580cYXRequest.LIZ == 4) {
                    FeedNetRecoverManager feedNetRecoverManager2 = FeedNetRecoverManager.this;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Save request:");
                    sb.append(abstractC1020580cYXRequest);
                    StringBuilderCache.release(sb);
                    feedNetRecoverManager2.getClass();
                    FeedNetRecoverManager.this.i = abstractC1020580cYXRequest;
                }
            } else {
                feedNetRecoverManager.getClass();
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
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0099  */
        @Override // X.InterfaceC1020310cY6
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object handle(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.feed.model.FeedItemList>, X.C1020630cYc> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            /*
                r8 = this;
                com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager r0 = com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager.this
                r0.getClass()
                com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager r1 = com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager.this
                boolean r0 = r1.d
                if (r0 == 0) goto L2a
                X.0cYX r0 = r1.i
                boolean r0 = r0 instanceof X.C1020510cYQ
                r1 = 1
                r3 = 0
                if (r0 == 0) goto L39
                java.lang.Object r0 = r9.request()
                X.0cYo r0 = (X.C1020750cYo) r0
                android.os.Bundle r2 = r0.LIZJ
                if (r2 == 0) goto L39
                java.lang.String r0 = "is_from_feed_cache"
                boolean r0 = r2.getBoolean(r0, r3)
                if (r0 != r1) goto L39
                com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager r0 = com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager.this
                r0.getClass()
            L2a:
                java.lang.Object r0 = r9.request()
                java.lang.Object r1 = r9.LIZ(r0, r10)
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                if (r1 != r0) goto L9f
                return r1
            L39:
                com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager r0 = com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager.this
                X.0cYX r0 = r0.i
                if (r0 == 0) goto L99
                com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager r0 = com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager.this
                java.lang.Object r2 = r9.request()
                X.0cYo r2 = (X.C1020750cYo) r2
                r0.getClass()
                boolean r0 = X.C1020740cYn.LIZJ(r2)
                r4 = 0
                if (r0 != 0) goto L99
                X.03iC r0 = X.C533500KpN.LIZ
                java.lang.Exception r2 = r2.LIZIZ
                boolean r0 = r2 instanceof com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException
                if (r0 == 0) goto L81
                com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException r2 = (com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException) r2
                if (r2 == 0) goto L81
                int r2 = r2.getStatusCode()
                r0 = -106(0xffffffffffffff96, float:NaN)
                if (r2 != r0) goto L81
            L65:
                com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager r0 = com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager.this
                r0.getClass()
                com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager r2 = com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager.this
                kotlinx.coroutines.CoroutineDispatcher r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()
                com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager$ResponseHandler$handle$2 r5 = new com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager$ResponseHandler$handle$2
                com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager r0 = com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager.this
                r5.<init>(r0, r4)
                r6 = 2
                r7 = r4
                kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r4, r5, r6, r7)
                com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager r0 = com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager.this
                r0.k = r1
                goto L2a
            L81:
                X.03iC r0 = X.C533500KpN.LIZIZ
                java.lang.Object r0 = r0.getValue()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                kotlin.Pair r0 = (kotlin.Pair) r0
                java.lang.Object r0 = r0.getSecond()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                if (r0 > r1) goto L99
                goto L65
            L99:
                com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager r0 = com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager.this
                r0.LIZ(r1)
                goto L2a
            L9f:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager.ResponseHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public final void LIZ(boolean z) {
        this.i = null;
        this.k = false;
        this.l = false;
        if (z) {
            this.f10008m = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reset resetRetryCount:");
        sb.append(z);
        StringBuilderCache.release(sb);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on net work changed from ");
        sb.append(((Number) it.getFirst()).intValue());
        sb.append(" to ");
        sb.append(((Number) it.getSecond()).intValue());
        StringBuilderCache.release(sb);
        if (((Number) it.getSecond()).intValue() <= 4) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new FeedNetRecoverManager$onNetRecover$1(this, null), 3, null);
    }

    public FeedNetRecoverManager(C1020630cYc model, Fragment fragment) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = model;
        this.b = fragment;
        this.c = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
        this.d = true;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 381));
        C533500KpN.LIZIZ.observeForever(this);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 382));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 383));
    }
}
