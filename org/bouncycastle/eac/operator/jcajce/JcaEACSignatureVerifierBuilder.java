package org.bouncycastle.eac.operator.jcajce;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.eac.EACObjectIdentifiers;
import org.bouncycastle.eac.operator.EACSignatureVerifier;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.OperatorStreamException;
import org.bouncycastle.operator.RuntimeOperatorException;

/* loaded from: classes41.dex */
public class JcaEACSignatureVerifierBuilder {
    public EACHelper helper = new DefaultEACHelper();

    public class SignatureOutputStream extends OutputStream {
        public Signature sig;

        public SignatureOutputStream(Signature signature) {
            this.sig = signature;
        }

        public boolean verify(byte[] bArr) {
            return this.sig.verify(bArr);
        }

        @Override // java.io.OutputStream
        public void write(int i) throws SignatureException, OperatorStreamException {
            try {
                this.sig.update((byte) i);
            } catch (SignatureException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("exception in content signer: ");
                sb.append(e.getMessage());
                throw new OperatorStreamException(StringBuilderCache.release(sb), e);
            }
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws SignatureException, OperatorStreamException {
            try {
                this.sig.update(bArr);
            } catch (SignatureException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("exception in content signer: ");
                sb.append(e.getMessage());
                throw new OperatorStreamException(StringBuilderCache.release(sb), e);
            }
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws SignatureException, OperatorStreamException {
            try {
                this.sig.update(bArr, i, i2);
            } catch (SignatureException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("exception in content signer: ");
                sb.append(e.getMessage());
                throw new OperatorStreamException(StringBuilderCache.release(sb), e);
            }
        }
    }

    public static byte[] derEncode(byte[] bArr) {
        int length = bArr.length / 2;
        byte[] bArr2 = new byte[length];
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        System.arraycopy(bArr, length, bArr3, 0, length);
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        aSN1EncodableVector.add(new ASN1Integer(new BigInteger(1, bArr2)));
        aSN1EncodableVector.add(new ASN1Integer(new BigInteger(1, bArr3)));
        return new DERSequence(aSN1EncodableVector).getEncoded();
    }

    public EACSignatureVerifier build(final ASN1ObjectIdentifier aSN1ObjectIdentifier, PublicKey publicKey) throws OperatorCreationException, InvalidKeyException {
        try {
            Signature signature = this.helper.getSignature(aSN1ObjectIdentifier);
            signature.initVerify(publicKey);
            final SignatureOutputStream signatureOutputStream = new SignatureOutputStream(signature);
            return new EACSignatureVerifier() { // from class: org.bouncycastle.eac.operator.jcajce.JcaEACSignatureVerifierBuilder.1
                @Override // org.bouncycastle.eac.operator.EACSignatureVerifier
                public OutputStream getOutputStream() {
                    return signatureOutputStream;
                }

                @Override // org.bouncycastle.eac.operator.EACSignatureVerifier
                public ASN1ObjectIdentifier getUsageIdentifier() {
                    return aSN1ObjectIdentifier;
                }

                @Override // org.bouncycastle.eac.operator.EACSignatureVerifier
                public boolean verify(byte[] bArr) {
                    try {
                        if (!aSN1ObjectIdentifier.on(EACObjectIdentifiers.id_TA_ECDSA)) {
                            return signatureOutputStream.verify(bArr);
                        }
                        try {
                            return signatureOutputStream.verify(JcaEACSignatureVerifierBuilder.derEncode(bArr));
                        } catch (Exception unused) {
                            return false;
                        }
                    } catch (SignatureException e) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("exception obtaining signature: ");
                        sb.append(e.getMessage());
                        throw new RuntimeOperatorException(StringBuilderCache.release(sb), e);
                    }
                }
            };
        } catch (InvalidKeyException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid key: ");
            sb.append(e.getMessage());
            throw new OperatorCreationException(StringBuilderCache.release(sb), e);
        } catch (NoSuchAlgorithmException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unable to find algorithm: ");
            sb2.append(e2.getMessage());
            throw new OperatorCreationException(StringBuilderCache.release(sb2), e2);
        } catch (NoSuchProviderException e3) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("unable to find provider: ");
            sb3.append(e3.getMessage());
            throw new OperatorCreationException(StringBuilderCache.release(sb3), e3);
        }
    }

    public JcaEACSignatureVerifierBuilder setProvider(String str) {
        this.helper = new NamedEACHelper(str);
        return this;
    }

    public JcaEACSignatureVerifierBuilder setProvider(Provider provider) {
        this.helper = new ProviderEACHelper(provider);
        return this;
    }
}
