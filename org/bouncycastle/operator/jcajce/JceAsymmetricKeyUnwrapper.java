package org.bouncycastle.operator.jcajce;

import java.security.PrivateKey;
import java.security.Provider;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.jcajce.util.DefaultJcaJceHelper;
import org.bouncycastle.jcajce.util.NamedJcaJceHelper;
import org.bouncycastle.jcajce.util.ProviderJcaJceHelper;
import org.bouncycastle.operator.AsymmetricKeyUnwrapper;

/* loaded from: classes41.dex */
public class JceAsymmetricKeyUnwrapper extends AsymmetricKeyUnwrapper {
    public Map extraMappings;
    public OperatorHelper helper;
    public PrivateKey privKey;
    public boolean unwrappedKeyMustBeEncodable;

    public JceAsymmetricKeyUnwrapper(AlgorithmIdentifier algorithmIdentifier, PrivateKey privateKey) {
        super(algorithmIdentifier);
        this.helper = new OperatorHelper(new DefaultJcaJceHelper());
        this.extraMappings = new HashMap();
        this.privKey = privateKey;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0043, code lost:
    
        if (r0.length == 0) goto L16;
     */
    @Override // org.bouncycastle.operator.KeyUnwrapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.bouncycastle.operator.GenericKey generateUnwrappedKey(org.bouncycastle.asn1.x509.AlgorithmIdentifier r6, byte[] r7) throws java.security.NoSuchAlgorithmException, java.io.IOException, java.security.InvalidKeyException, org.bouncycastle.operator.OperatorException, java.security.InvalidAlgorithmParameterException {
        /*
            r5 = this;
            org.bouncycastle.operator.jcajce.OperatorHelper r2 = r5.helper     // Catch: javax.crypto.BadPaddingException -> L66 javax.crypto.IllegalBlockSizeException -> L81 java.security.InvalidKeyException -> L9c
            org.bouncycastle.asn1.x509.AlgorithmIdentifier r0 = r5.getAlgorithmIdentifier()     // Catch: javax.crypto.BadPaddingException -> L66 javax.crypto.IllegalBlockSizeException -> L81 java.security.InvalidKeyException -> L9c
            org.bouncycastle.asn1.ASN1ObjectIdentifier r1 = r0.getAlgorithm()     // Catch: javax.crypto.BadPaddingException -> L66 javax.crypto.IllegalBlockSizeException -> L81 java.security.InvalidKeyException -> L9c
            java.util.Map r0 = r5.extraMappings     // Catch: javax.crypto.BadPaddingException -> L66 javax.crypto.IllegalBlockSizeException -> L81 java.security.InvalidKeyException -> L9c
            javax.crypto.Cipher r3 = r2.createAsymmetricWrapper(r1, r0)     // Catch: javax.crypto.BadPaddingException -> L66 javax.crypto.IllegalBlockSizeException -> L81 java.security.InvalidKeyException -> L9c
            org.bouncycastle.operator.jcajce.OperatorHelper r1 = r5.helper     // Catch: javax.crypto.BadPaddingException -> L66 javax.crypto.IllegalBlockSizeException -> L81 java.security.InvalidKeyException -> L9c
            org.bouncycastle.asn1.x509.AlgorithmIdentifier r0 = r5.getAlgorithmIdentifier()     // Catch: javax.crypto.BadPaddingException -> L66 javax.crypto.IllegalBlockSizeException -> L81 java.security.InvalidKeyException -> L9c
            java.security.AlgorithmParameters r4 = r1.createAlgorithmParameters(r0)     // Catch: javax.crypto.BadPaddingException -> L66 javax.crypto.IllegalBlockSizeException -> L81 java.security.InvalidKeyException -> L9c
            r1 = 4
            r2 = 0
            if (r4 == 0) goto L24
            java.security.PrivateKey r0 = r5.privKey     // Catch: java.lang.Throwable -> L47
            r3.init(r1, r0, r4)     // Catch: java.lang.Throwable -> L47
            goto L29
        L24:
            java.security.PrivateKey r0 = r5.privKey     // Catch: java.lang.Throwable -> L47
            r3.init(r1, r0)     // Catch: java.lang.Throwable -> L47
        L29:
            org.bouncycastle.operator.jcajce.OperatorHelper r1 = r5.helper     // Catch: java.lang.Throwable -> L47
            org.bouncycastle.asn1.ASN1ObjectIdentifier r0 = r6.getAlgorithm()     // Catch: java.lang.Throwable -> L47
            java.lang.String r1 = r1.getKeyAlgorithmName(r0)     // Catch: java.lang.Throwable -> L47
            r0 = 3
            java.security.Key r1 = r3.unwrap(r7, r1, r0)     // Catch: java.lang.Throwable -> L47
            boolean r0 = r5.unwrappedKeyMustBeEncodable     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto L46
            byte[] r0 = r1.getEncoded()
            if (r0 == 0) goto L49
            int r0 = r0.length
            if (r0 != 0) goto L46
            goto L49
        L46:
            r2 = r1
        L47:
            if (r2 != 0) goto L60
        L49:
            java.security.PrivateKey r1 = r5.privKey     // Catch: javax.crypto.BadPaddingException -> L66 javax.crypto.IllegalBlockSizeException -> L81 java.security.InvalidKeyException -> L9c
            r0 = 2
            r3.init(r0, r1)     // Catch: javax.crypto.BadPaddingException -> L66 javax.crypto.IllegalBlockSizeException -> L81 java.security.InvalidKeyException -> L9c
            javax.crypto.spec.SecretKeySpec r2 = new javax.crypto.spec.SecretKeySpec     // Catch: javax.crypto.BadPaddingException -> L66 javax.crypto.IllegalBlockSizeException -> L81 java.security.InvalidKeyException -> L9c
            byte[] r1 = r3.doFinal(r7)     // Catch: javax.crypto.BadPaddingException -> L66 javax.crypto.IllegalBlockSizeException -> L81 java.security.InvalidKeyException -> L9c
            org.bouncycastle.asn1.ASN1ObjectIdentifier r0 = r6.getAlgorithm()     // Catch: javax.crypto.BadPaddingException -> L66 javax.crypto.IllegalBlockSizeException -> L81 java.security.InvalidKeyException -> L9c
            java.lang.String r0 = r0.getId()     // Catch: javax.crypto.BadPaddingException -> L66 javax.crypto.IllegalBlockSizeException -> L81 java.security.InvalidKeyException -> L9c
            r2.<init>(r1, r0)     // Catch: javax.crypto.BadPaddingException -> L66 javax.crypto.IllegalBlockSizeException -> L81 java.security.InvalidKeyException -> L9c
        L60:
            org.bouncycastle.operator.jcajce.JceGenericKey r0 = new org.bouncycastle.operator.jcajce.JceGenericKey     // Catch: javax.crypto.BadPaddingException -> L66 javax.crypto.IllegalBlockSizeException -> L81 java.security.InvalidKeyException -> L9c
            r0.<init>(r6, r2)     // Catch: javax.crypto.BadPaddingException -> L66 javax.crypto.IllegalBlockSizeException -> L81 java.security.InvalidKeyException -> L9c
            return r0
        L66:
            r3 = move-exception
            org.bouncycastle.operator.OperatorException r2 = new org.bouncycastle.operator.OperatorException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "bad padding: "
            r1.append(r0)
            java.lang.String r0 = r3.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0, r3)
            throw r2
        L81:
            r3 = move-exception
            org.bouncycastle.operator.OperatorException r2 = new org.bouncycastle.operator.OperatorException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "illegal blocksize: "
            r1.append(r0)
            java.lang.String r0 = r3.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0, r3)
            throw r2
        L9c:
            r3 = move-exception
            org.bouncycastle.operator.OperatorException r2 = new org.bouncycastle.operator.OperatorException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "key invalid: "
            r1.append(r0)
            java.lang.String r0 = r3.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0, r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.operator.jcajce.JceAsymmetricKeyUnwrapper.generateUnwrappedKey(org.bouncycastle.asn1.x509.AlgorithmIdentifier, byte[]):org.bouncycastle.operator.GenericKey");
    }

    public JceAsymmetricKeyUnwrapper setAlgorithmMapping(ASN1ObjectIdentifier aSN1ObjectIdentifier, String str) {
        this.extraMappings.put(aSN1ObjectIdentifier, str);
        return this;
    }

    public JceAsymmetricKeyUnwrapper setMustProduceEncodableUnwrappedKey(boolean z) {
        this.unwrappedKeyMustBeEncodable = z;
        return this;
    }

    public JceAsymmetricKeyUnwrapper setProvider(String str) {
        this.helper = new OperatorHelper(new NamedJcaJceHelper(str));
        return this;
    }

    public JceAsymmetricKeyUnwrapper setProvider(Provider provider) {
        this.helper = new OperatorHelper(new ProviderJcaJceHelper(provider));
        return this;
    }
}
