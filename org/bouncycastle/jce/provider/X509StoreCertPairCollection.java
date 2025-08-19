package org.bouncycastle.jce.provider;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import org.bouncycastle.util.CollectionStore;
import org.bouncycastle.util.Selector;
import org.bouncycastle.x509.X509CollectionStoreParameters;
import org.bouncycastle.x509.X509StoreParameters;
import org.bouncycastle.x509.X509StoreSpi;

/* loaded from: classes41.dex */
public class X509StoreCertPairCollection extends X509StoreSpi {
    public CollectionStore _store;

    @Override // org.bouncycastle.x509.X509StoreSpi
    public Collection engineGetMatches(Selector selector) {
        return this._store.getMatches(selector);
    }

    @Override // org.bouncycastle.x509.X509StoreSpi
    public void engineInit(X509StoreParameters x509StoreParameters) {
        if (x509StoreParameters instanceof X509CollectionStoreParameters) {
            this._store = new CollectionStore(((X509CollectionStoreParameters) x509StoreParameters).getCollection());
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Initialization parameters must be an instance of ");
        sb.append(X509CollectionStoreParameters.class.getName());
        sb.append(".");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
