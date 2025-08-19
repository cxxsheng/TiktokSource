package org.bouncycastle.x509;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes36.dex */
public class X509CollectionStoreParameters implements X509StoreParameters {
    public Collection collection;

    public X509CollectionStoreParameters(Collection collection) {
        if (collection == null) {
            throw new NullPointerException("collection cannot be null");
        }
        this.collection = collection;
    }

    public Object clone() {
        return new X509CollectionStoreParameters(this.collection);
    }

    public Collection getCollection() {
        return new ArrayList(this.collection);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("X509CollectionStoreParameters: [\n");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("  collection: ");
        sb.append(this.collection);
        sb.append("\n");
        stringBuffer.append(StringBuilderCache.release(sb));
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
