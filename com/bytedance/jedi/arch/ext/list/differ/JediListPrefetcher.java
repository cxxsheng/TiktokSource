package com.bytedance.jedi.arch.ext.list.differ;

/* loaded from: classes53.dex */
public final class JediListPrefetcher {
    public final boolean enablePrefetch;
    public final Fetcher fetcher;
    public final int prefetchDistance;

    public interface Fetcher {
        void tryPrefetch(int i);
    }

    public final Fetcher getFetcher() {
        return this.fetcher;
    }

    public final void loadAround$ext_list_release(int i) {
        if (!this.enablePrefetch) {
            return;
        }
        this.fetcher.tryPrefetch(i + this.prefetchDistance);
    }

    public JediListPrefetcher(Fetcher fetcher, boolean z, int i) {
        this.fetcher = fetcher;
        this.enablePrefetch = z;
        this.prefetchDistance = i;
    }
}
