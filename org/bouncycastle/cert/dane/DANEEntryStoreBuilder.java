package org.bouncycastle.cert.dane;

/* loaded from: classes41.dex */
public class DANEEntryStoreBuilder {
    public final DANEEntryFetcherFactory daneEntryFetcher;

    public DANEEntryStoreBuilder(DANEEntryFetcherFactory dANEEntryFetcherFactory) {
        this.daneEntryFetcher = dANEEntryFetcherFactory;
    }

    public DANEEntryStore build(String str) {
        return new DANEEntryStore(this.daneEntryFetcher.build(str).getEntries());
    }
}
