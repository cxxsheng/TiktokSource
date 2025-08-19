package com.ss.android.ugc.aweme.homepage.tab.dotcheck;

import X.AbstractC19912112om;
import X.InterfaceC893003Uf;
import com.ss.android.ugc.aweme.dot.ITabDotCheckFetcher;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TabDotCheckFetcherManager implements InterfaceC893003Uf {
    public static final Lazy<Map<String, ITabDotCheckFetcher>> LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS297S0000000_1.get$arr$(559));
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS297S0000000_1.get$arr$(560));

    @Override // X.InterfaceC893003Uf
    public final AbstractC19912112om LIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (this.LIZ.compareAndSet(false, true)) {
            ((ConcurrentHashMap) this.LIZIZ.getValue()).putAll(LIZJ.getValue());
        }
        ITabDotCheckFetcher iTabDotCheckFetcher = (ITabDotCheckFetcher) ((ConcurrentHashMap) this.LIZIZ.getValue()).get(tabId);
        if (iTabDotCheckFetcher != null) {
            return iTabDotCheckFetcher.LIZIZ();
        }
        return null;
    }

    @Override // X.InterfaceC893003Uf
    public final Map<String, String> LIZIZ(String tabId) {
        Map<String, String> mapLIZ;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (this.LIZ.compareAndSet(false, true)) {
            ((ConcurrentHashMap) this.LIZIZ.getValue()).putAll(LIZJ.getValue());
        }
        ITabDotCheckFetcher iTabDotCheckFetcher = (ITabDotCheckFetcher) ((ConcurrentHashMap) this.LIZIZ.getValue()).get(tabId);
        if (iTabDotCheckFetcher == null || (mapLIZ = iTabDotCheckFetcher.LIZ()) == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return mapLIZ;
    }
}
