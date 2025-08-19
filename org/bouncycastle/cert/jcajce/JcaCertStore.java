package org.bouncycastle.cert.jcajce;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.util.CollectionStore;

/* loaded from: classes41.dex */
public class JcaCertStore extends CollectionStore {
    public JcaCertStore(Collection collection) {
        super(convertCerts(collection));
    }

    public static Collection convertCerts(Collection collection) throws CertificateEncodingException {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object obj : collection) {
            if (obj instanceof X509Certificate) {
                try {
                    arrayList.add(new X509CertificateHolder(((Certificate) obj).getEncoded()));
                } catch (IOException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unable to read encoding: ");
                    sb.append(e.getMessage());
                    throw new CertificateEncodingException(StringBuilderCache.release(sb));
                }
            } else {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
