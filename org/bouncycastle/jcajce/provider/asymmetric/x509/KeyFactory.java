package org.bouncycastle.jcajce.provider.asymmetric.x509;

import com.bytedance.memoryx.StringBuilderCache;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

/* loaded from: classes41.dex */
public class KeyFactory extends KeyFactorySpi {
    @Override // java.security.KeyFactorySpi
    public PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof PKCS8EncodedKeySpec)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unknown KeySpec type: ");
            sb.append(keySpec.getClass().getName());
            throw new InvalidKeySpecException(StringBuilderCache.release(sb));
        }
        try {
            PrivateKeyInfo privateKeyInfo = PrivateKeyInfo.getInstance(((PKCS8EncodedKeySpec) keySpec).getEncoded());
            PrivateKey privateKey = BouncyCastleProvider.getPrivateKey(privateKeyInfo);
            if (privateKey != null) {
                return privateKey;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("no factory found for OID: ");
            sb2.append(privateKeyInfo.getPrivateKeyAlgorithm().getAlgorithm());
            throw new InvalidKeySpecException(StringBuilderCache.release(sb2));
        } catch (Exception e) {
            throw new InvalidKeySpecException(e.toString());
        }
    }

    @Override // java.security.KeyFactorySpi
    public PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof X509EncodedKeySpec)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unknown KeySpec type: ");
            sb.append(keySpec.getClass().getName());
            throw new InvalidKeySpecException(StringBuilderCache.release(sb));
        }
        try {
            SubjectPublicKeyInfo subjectPublicKeyInfo = SubjectPublicKeyInfo.getInstance(((X509EncodedKeySpec) keySpec).getEncoded());
            PublicKey publicKey = BouncyCastleProvider.getPublicKey(subjectPublicKeyInfo);
            if (publicKey != null) {
                return publicKey;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("no factory found for OID: ");
            sb2.append(subjectPublicKeyInfo.getAlgorithm().getAlgorithm());
            throw new InvalidKeySpecException(StringBuilderCache.release(sb2));
        } catch (Exception e) {
            throw new InvalidKeySpecException(e.toString());
        }
    }

    @Override // java.security.KeyFactorySpi
    public KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (cls.isAssignableFrom(PKCS8EncodedKeySpec.class) && key.getFormat().equals("PKCS#8")) {
            return new PKCS8EncodedKeySpec(key.getEncoded());
        }
        if (cls.isAssignableFrom(X509EncodedKeySpec.class) && key.getFormat().equals("X.509")) {
            return new X509EncodedKeySpec(key.getEncoded());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("not implemented yet ");
        sb.append(key);
        sb.append(" ");
        sb.append(cls);
        throw new InvalidKeySpecException(StringBuilderCache.release(sb));
    }

    @Override // java.security.KeyFactorySpi
    public Key engineTranslateKey(Key key) throws InvalidKeyException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("not implemented yet ");
        sb.append(key);
        throw new InvalidKeyException(StringBuilderCache.release(sb));
    }
}
