package org.bouncycastle.jce.provider;

import java.security.cert.TrustAnchor;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x500.X500NameStyle;
import org.bouncycastle.jcajce.interfaces.BCX509Certificate;
import org.bouncycastle.x509.X509AttributeCertificate;

/* loaded from: classes41.dex */
public class PrincipalUtils {
    public static X500Name getCA(TrustAnchor trustAnchor) {
        notNull(trustAnchor);
        return getX500Name(trustAnchor.getCA());
    }

    public static byte[] getEncoded(X500Principal x500Principal) {
        notNull(x500Principal);
        byte[] encoded = x500Principal.getEncoded();
        notNull(encoded);
        return encoded;
    }

    public static X500Name getEncodedIssuerPrincipal(Object obj) {
        return obj instanceof X509Certificate ? getIssuerPrincipal((X509Certificate) obj) : getX500Name((X500Principal) ((X509AttributeCertificate) obj).getIssuer().getPrincipals()[0]);
    }

    public static X500Name getIssuerPrincipal(X509CRL x509crl) {
        notNull(x509crl);
        return getX500Name(x509crl.getIssuerX500Principal());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static X500Name getIssuerPrincipal(X509Certificate x509Certificate) {
        if (!(x509Certificate instanceof BCX509Certificate)) {
            notNull(x509Certificate);
            return getX500Name(x509Certificate.getIssuerX500Principal());
        }
        X500Name issuerX500Name = ((BCX509Certificate) x509Certificate).getIssuerX500Name();
        notNull(issuerX500Name);
        return issuerX500Name;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static X500Name getSubjectPrincipal(X509Certificate x509Certificate) {
        if (!(x509Certificate instanceof BCX509Certificate)) {
            notNull(x509Certificate);
            return getX500Name(x509Certificate.getSubjectX500Principal());
        }
        X500Name subjectX500Name = ((BCX509Certificate) x509Certificate).getSubjectX500Name();
        notNull(subjectX500Name);
        return subjectX500Name;
    }

    public static X500Name getX500Name(X500Principal x500Principal) {
        X500Name x500Name = X500Name.getInstance(getEncoded(x500Principal));
        notNull(x500Name);
        return x500Name;
    }

    public static X500Name getX500Name(X500NameStyle x500NameStyle, X500Principal x500Principal) {
        X500Name x500Name = X500Name.getInstance(x500NameStyle, getEncoded(x500Principal));
        notNull(x500Name);
        return x500Name;
    }

    public static TrustAnchor notNull(TrustAnchor trustAnchor) {
        if (trustAnchor != null) {
            return trustAnchor;
        }
        throw new IllegalStateException();
    }

    public static X509CRL notNull(X509CRL x509crl) {
        if (x509crl != null) {
            return x509crl;
        }
        throw new IllegalStateException();
    }

    public static X509Certificate notNull(X509Certificate x509Certificate) {
        if (x509Certificate != null) {
            return x509Certificate;
        }
        throw new IllegalStateException();
    }

    public static X500Principal notNull(X500Principal x500Principal) {
        if (x500Principal != null) {
            return x500Principal;
        }
        throw new IllegalStateException();
    }

    public static X500Name notNull(X500Name x500Name) {
        if (x500Name != null) {
            return x500Name;
        }
        throw new IllegalStateException();
    }

    public static byte[] notNull(byte[] bArr) {
        if (bArr != null) {
            return bArr;
        }
        throw new IllegalStateException();
    }
}
