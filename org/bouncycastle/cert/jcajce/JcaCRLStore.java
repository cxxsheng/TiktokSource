package org.bouncycastle.cert.jcajce;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.security.cert.CRLException;
import java.security.cert.X509CRL;
import java.util.ArrayList;
import java.util.Collection;
import org.bouncycastle.cert.X509CRLHolder;
import org.bouncycastle.util.CollectionStore;

/* loaded from: classes41.dex */
public class JcaCRLStore extends CollectionStore {
    public JcaCRLStore(Collection collection) {
        super(convertCRLs(collection));
    }

    public static Collection convertCRLs(Collection collection) throws CRLException {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object obj : collection) {
            if (obj instanceof X509CRL) {
                try {
                    arrayList.add(new X509CRLHolder(((X509CRL) obj).getEncoded()));
                } catch (IOException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cannot read encoding: ");
                    sb.append(e.getMessage());
                    throw new CRLException(StringBuilderCache.release(sb));
                }
            } else {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
