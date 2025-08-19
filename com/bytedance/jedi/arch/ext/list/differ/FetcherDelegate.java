package com.bytedance.jedi.arch.ext.list.differ;

import com.bytedance.jedi.arch.ext.list.differ.JediListPrefetcher;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public abstract class FetcherDelegate implements JediListPrefetcher.Fetcher {
    public boolean a;
    public boolean b;
    public int c;

    public abstract void LIZ();

    public abstract void LIZIZ(AnonymousClass1 anonymousClass1);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.jedi.arch.ext.list.differ.FetcherDelegate$tryPrefetch$1] */
    @Override // com.bytedance.jedi.arch.ext.list.differ.JediListPrefetcher.Fetcher
    public final void tryPrefetch(final int i) {
        this.b = true;
        LIZIZ(new Function1<Integer, Unit>() { // from class: com.bytedance.jedi.arch.ext.list.differ.FetcherDelegate.tryPrefetch.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                int iIntValue = i - num.intValue();
                FetcherDelegate fetcherDelegate = this;
                fetcherDelegate.c = Math.max(fetcherDelegate.c, iIntValue);
                FetcherDelegate fetcherDelegate2 = this;
                if (fetcherDelegate2.c > 0 && !fetcherDelegate2.a) {
                    fetcherDelegate2.a = true;
                    fetcherDelegate2.LIZ();
                }
                return Unit.INSTANCE;
            }
        });
    }
}
