package com.ss.android.ugc.aweme.ai.request.sse;

import X.AbstractC1183920gnz;
import X.C1183430gnC;
import X.C1183940go1;
import X.C2333841GHb;
import X.C535240KsB;
import X.InterfaceC1183450gnE;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchStreamCore<T> {
    public final InterfaceC1183450gnE LIZ;
    public final AbstractC1183920gnz<T> LIZIZ;
    public C2333841GHb LIZJ;
    public final AtomicBoolean LIZLLL;
    public final Map<String, Object> LJ;
    public final C535240KsB LJFF;

    public final void LIZ() {
        if (this.LIZLLL.get()) {
            return;
        }
        this.LIZLLL.set(true);
        this.LJFF.LIZ = Long.valueOf(System.currentTimeMillis());
        this.LIZ.LIZ(new ALambdaS910S0100000_26((SearchStreamCore) this, 9));
    }

    public SearchStreamCore(C1183430gnC streamProvider, C1183940go1 repo) {
        Intrinsics.checkNotNullParameter(streamProvider, "streamProvider");
        Intrinsics.checkNotNullParameter(repo, "repo");
        this.LIZ = streamProvider;
        this.LIZIZ = repo;
        this.LIZLLL = new AtomicBoolean(false);
        this.LJ = new LinkedHashMap();
        this.LJFF = new C535240KsB(0);
    }
}
