package com.ss.android.ugc.aweme.search.ai.commonbiz.performance.prefetch;

import X.C1197110h9G;
import X.C535030Krq;
import X.C535230KsA;
import X.InterfaceC1197080h9D;
import X.InterfaceC2327208xP;
import X.InterfaceC535040Krr;
import com.ss.android.ugc.aweme.search.ai.commonbiz.performance.preload.SearchAiPreloadHelper$prefetch$streamProvider$1;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SearchAiFeedPrefetchCore<T> implements InterfaceC1197080h9D<T> {
    public final InterfaceC2327208xP<T> LIZ;
    public final C535030Krq<T> LIZIZ;
    public final AtomicBoolean LIZJ;
    public final C535230KsA LIZLLL;

    @Override // X.InterfaceC1197080h9D
    public final Object LIZLLL() {
        return null;
    }

    @Override // X.InterfaceC1197080h9D
    public final ConcurrentLinkedDeque<C1197110h9G<T>> LJ() {
        return null;
    }

    @Override // X.InterfaceC1197080h9D
    public final boolean LJFF(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return false;
    }

    @Override // X.InterfaceC1197080h9D
    public final void stopStream() {
    }

    @Override // X.InterfaceC1197080h9D
    public final C535230KsA LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1197080h9D
    public final void LIZ() {
        this.LIZIZ.LIZ.clear();
    }

    @Override // X.InterfaceC1197080h9D
    public final Map<String, Object> getParams() {
        return MapsKt__MapsKt.emptyMap();
    }

    public final String toString() {
        return super.toString();
    }

    @Override // X.InterfaceC1197080h9D
    public final void startStreaming() {
        if (this.LIZJ.get()) {
            return;
        }
        this.LIZJ.set(true);
        this.LIZLLL.LIZ = Long.valueOf(System.currentTimeMillis());
        this.LIZ.LIZ(new ALambdaS896S0100000_12(this, 743));
    }

    @Override // X.InterfaceC1197080h9D
    public final void LIZJ(InterfaceC535040Krr<T> callback, boolean z) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C535030Krq<T> c535030Krq = this.LIZIZ;
        c535030Krq.getClass();
        c535030Krq.LIZ.add(callback);
        T t2 = c535030Krq.LIZIZ;
        if (t2 != null) {
            callback.onEvent(null, null, t2);
        }
    }

    public SearchAiFeedPrefetchCore(SearchAiPreloadHelper$prefetch$streamProvider$1 streamProvider, C535030Krq repo) {
        Intrinsics.checkNotNullParameter(streamProvider, "streamProvider");
        Intrinsics.checkNotNullParameter(repo, "repo");
        this.LIZ = streamProvider;
        this.LIZIZ = repo;
        this.LIZJ = new AtomicBoolean(false);
        new LinkedHashMap();
        this.LIZLLL = new C535230KsA(0);
    }
}
