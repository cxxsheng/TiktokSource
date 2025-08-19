package org.bouncycastle.eac;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.ASN1ParsingException;
import org.bouncycastle.asn1.eac.CVCertificateRequest;
import org.bouncycastle.asn1.eac.PublicKeyDataObject;
import org.bouncycastle.eac.operator.EACSignatureVerifier;

/* loaded from: classes41.dex */
public class EACCertificateRequestHolder {
    public CVCertificateRequest request;

    public EACCertificateRequestHolder(CVCertificateRequest cVCertificateRequest) {
        this.request = cVCertificateRequest;
    }

    public EACCertificateRequestHolder(byte[] bArr) {
        this(parseBytes(bArr));
    }

    public static CVCertificateRequest parseBytes(byte[] bArr) throws Throwable {
        try {
            return CVCertificateRequest.getInstance(bArr);
        } catch (ClassCastException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("malformed data: ");
            sb.append(e.getMessage());
            throw new EACIOException(StringBuilderCache.release(sb), e);
        } catch (IllegalArgumentException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("malformed data: ");
            sb2.append(e2.getMessage());
            throw new EACIOException(StringBuilderCache.release(sb2), e2);
        } catch (ASN1ParsingException e3) {
            if (e3.getCause() instanceof IOException) {
                throw e3.getCause();
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("malformed data: ");
            sb3.append(e3.getMessage());
            throw new EACIOException(StringBuilderCache.release(sb3), e3);
        }
    }

    public PublicKeyDataObject getPublicKeyDataObject() {
        return this.request.getPublicKey();
    }

    public boolean isInnerSignatureValid(EACSignatureVerifier eACSignatureVerifier) throws EACException, IOException {
        try {
            OutputStream outputStream = eACSignatureVerifier.getOutputStream();
            outputStream.write(this.request.getCertificateBody().getEncoded("DER"));
            outputStream.close();
            return eACSignatureVerifier.verify(this.request.getInnerSignature());
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unable to process signature: ");
            sb.append(e.getMessage());
            throw new EACException(StringBuilderCache.release(sb), e);
        }
    }

    public CVCertificateRequest toASN1Structure() {
        return this.request;
    }
}
