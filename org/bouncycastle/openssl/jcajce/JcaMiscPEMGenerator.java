package org.bouncycastle.openssl.jcajce;

import com.bytedance.memoryx.StringBuilderCache;
import java.security.Key;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.CRLException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.cert.jcajce.JcaX509CRLHolder;
import org.bouncycastle.cert.jcajce.JcaX509CertificateHolder;
import org.bouncycastle.openssl.MiscPEMGenerator;
import org.bouncycastle.openssl.PEMEncryptor;

/* loaded from: classes41.dex */
public class JcaMiscPEMGenerator extends MiscPEMGenerator {
    public String algorithm;
    public Object obj;
    public char[] password;
    public Provider provider;
    public SecureRandom random;

    public JcaMiscPEMGenerator(Object obj) {
        super(convertObject(obj));
    }

    public JcaMiscPEMGenerator(Object obj, PEMEncryptor pEMEncryptor) {
        super(convertObject(obj), pEMEncryptor);
    }

    public static Object convertObject(Object obj) {
        if (obj instanceof X509Certificate) {
            try {
                return new JcaX509CertificateHolder((X509Certificate) obj);
            } catch (CertificateEncodingException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Cannot encode object: ");
                sb.append(e.toString());
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        if (!(obj instanceof X509CRL)) {
            return obj instanceof KeyPair ? convertObject(((KeyPair) obj).getPrivate()) : obj instanceof PrivateKey ? PrivateKeyInfo.getInstance(((Key) obj).getEncoded()) : obj instanceof PublicKey ? SubjectPublicKeyInfo.getInstance(((PublicKey) obj).getEncoded()) : obj;
        }
        try {
            return new JcaX509CRLHolder((X509CRL) obj);
        } catch (CRLException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Cannot encode object: ");
            sb2.append(e2.toString());
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
    }
}
