package org.bouncycastle.cert.crmf;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.crmf.EncryptedValue;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.KeyWrapper;
import org.bouncycastle.operator.OperatorException;
import org.bouncycastle.operator.OutputEncryptor;
import org.bouncycastle.pkcs.PKCS8EncryptedPrivateKeyInfoBuilder;
import org.bouncycastle.util.Strings;

/* loaded from: classes41.dex */
public class EncryptedValueBuilder {
    public OutputEncryptor encryptor;
    public EncryptedValuePadder padder;
    public KeyWrapper wrapper;

    public EncryptedValueBuilder(KeyWrapper keyWrapper, OutputEncryptor outputEncryptor) {
        this(keyWrapper, outputEncryptor, null);
    }

    public EncryptedValueBuilder(KeyWrapper keyWrapper, OutputEncryptor outputEncryptor, EncryptedValuePadder encryptedValuePadder) {
        this.wrapper = keyWrapper;
        this.encryptor = outputEncryptor;
        this.padder = encryptedValuePadder;
    }

    private EncryptedValue encryptData(byte[] bArr) throws CRMFException, IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        OutputStream outputStream = this.encryptor.getOutputStream(byteArrayOutputStream);
        try {
            outputStream.write(bArr);
            outputStream.close();
            AlgorithmIdentifier algorithmIdentifier = this.encryptor.getAlgorithmIdentifier();
            try {
                this.wrapper.generateWrappedKey(this.encryptor.getKey());
                return new EncryptedValue(null, algorithmIdentifier, new DERBitString(this.wrapper.generateWrappedKey(this.encryptor.getKey())), this.wrapper.getAlgorithmIdentifier(), null, new DERBitString(byteArrayOutputStream.toByteArray()));
            } catch (OperatorException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cannot wrap key: ");
                sb.append(e.getMessage());
                throw new CRMFException(StringBuilderCache.release(sb), e);
            }
        } catch (IOException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cannot process data: ");
            sb2.append(e2.getMessage());
            throw new CRMFException(StringBuilderCache.release(sb2), e2);
        }
    }

    private byte[] padData(byte[] bArr) {
        EncryptedValuePadder encryptedValuePadder = this.padder;
        return encryptedValuePadder != null ? encryptedValuePadder.getPaddedData(bArr) : bArr;
    }

    public EncryptedValue build(PrivateKeyInfo privateKeyInfo) throws CRMFException, IOException {
        PKCS8EncryptedPrivateKeyInfoBuilder pKCS8EncryptedPrivateKeyInfoBuilder = new PKCS8EncryptedPrivateKeyInfoBuilder(privateKeyInfo);
        try {
            return new EncryptedValue(privateKeyInfo.getPrivateKeyAlgorithm(), this.encryptor.getAlgorithmIdentifier(), new DERBitString(this.wrapper.generateWrappedKey(this.encryptor.getKey())), this.wrapper.getAlgorithmIdentifier(), null, new DERBitString(pKCS8EncryptedPrivateKeyInfoBuilder.build(this.encryptor).getEncryptedData()));
        } catch (IllegalStateException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cannot encode key: ");
            sb.append(e.getMessage());
            throw new CRMFException(StringBuilderCache.release(sb), e);
        } catch (OperatorException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cannot wrap key: ");
            sb2.append(e2.getMessage());
            throw new CRMFException(StringBuilderCache.release(sb2), e2);
        }
    }

    public EncryptedValue build(X509CertificateHolder x509CertificateHolder) throws CRMFException {
        try {
            return encryptData(padData(x509CertificateHolder.getEncoded()));
        } catch (IOException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cannot encode certificate: ");
            sb.append(e.getMessage());
            throw new CRMFException(StringBuilderCache.release(sb), e);
        }
    }

    public EncryptedValue build(char[] cArr) {
        return encryptData(padData(Strings.toUTF8ByteArray(cArr)));
    }
}
