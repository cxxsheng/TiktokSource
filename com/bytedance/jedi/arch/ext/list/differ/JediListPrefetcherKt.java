package com.bytedance.jedi.arch.ext.list.differ;

import X.C326630CkU;
import com.bytedance.jedi.arch.ext.list.differ.JediListPrefetcher;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class JediListPrefetcherKt {
    public static final JediListPrefetcher asPrefetcher(JediListPrefetcher.Fetcher fetcher, boolean z, int i) {
        Intrinsics.checkNotNullParameter(fetcher, "<this>");
        C326630CkU c326630CkU = new C326630CkU(fetcher);
        if (z && i <= 0) {
            throw new IllegalArgumentException("Prefetch distance must be a positive number when prefetch is enabled");
        }
        return new JediListPrefetcher(c326630CkU.LIZ, z, i);
    }
}
