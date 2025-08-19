package org.bouncycastle.cert.jcajce;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.cert.CRLException;
import java.security.cert.CertificateException;
import java.security.cert.X509CRL;
import org.bouncycastle.cert.X509CRLHolder;

/* loaded from: classes41.dex */
public class JcaX509CRLConverter {
    public CertHelper helper;

    public class ExCRLException extends CRLException {
        public Throwable cause;

        public ExCRLException(String str, Throwable th) {
            super(str);
            this.cause = th;
        }

        @Override // java.lang.Throwable
        public Throwable getCause() {
            return this.cause;
        }
    }

    public JcaX509CRLConverter() {
        this.helper = new DefaultCertHelper();
        this.helper = new DefaultCertHelper();
    }

    public X509CRL getCRL(X509CRLHolder x509CRLHolder) throws ExCRLException {
        try {
            return (X509CRL) this.helper.getCertificateFactory("X.509").generateCRL(new ByteArrayInputStream(x509CRLHolder.getEncoded()));
        } catch (IOException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception parsing certificate: ");
            sb.append(e.getMessage());
            throw new ExCRLException(StringBuilderCache.release(sb), e);
        } catch (NoSuchProviderException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cannot find required provider:");
            sb2.append(e2.getMessage());
            throw new ExCRLException(StringBuilderCache.release(sb2), e2);
        } catch (CertificateException e3) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("cannot create factory: ");
            sb3.append(e3.getMessage());
            throw new ExCRLException(StringBuilderCache.release(sb3), e3);
        }
    }

    public JcaX509CRLConverter setProvider(String str) {
        this.helper = new NamedCertHelper(str);
        return this;
    }

    public JcaX509CRLConverter setProvider(Provider provider) {
        this.helper = new ProviderCertHelper(provider);
        return this;
    }
}
