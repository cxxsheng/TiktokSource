package org.bouncycastle.cmc;

import com.bytedance.memoryx.StringBuilderCache;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.cert.X509CRLHolder;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.CMSSignedData;
import org.bouncycastle.util.Encodable;
import org.bouncycastle.util.Store;

/* loaded from: classes41.dex */
public class SimplePKIResponse implements Encodable {
    public final CMSSignedData certificateResponse;

    public SimplePKIResponse(ContentInfo contentInfo) throws CMCException {
        try {
            CMSSignedData cMSSignedData = new CMSSignedData(contentInfo);
            this.certificateResponse = cMSSignedData;
            if (cMSSignedData.getSignerInfos().size() != 0) {
                throw new CMCException("malformed response: SignerInfo structures found");
            }
            if (cMSSignedData.getSignedContent() != null) {
                throw new CMCException("malformed response: Signed Content found");
            }
        } catch (CMSException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("malformed response: ");
            sb.append(e.getMessage());
            throw new CMCException(StringBuilderCache.release(sb), e);
        }
    }

    public SimplePKIResponse(byte[] bArr) {
        this(parseBytes(bArr));
    }

    public static ContentInfo parseBytes(byte[] bArr) throws CMCException {
        try {
            return ContentInfo.getInstance(ASN1Primitive.fromByteArray(bArr));
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("malformed data: ");
            sb.append(e.getMessage());
            throw new CMCException(StringBuilderCache.release(sb), e);
        }
    }

    public Store<X509CRLHolder> getCRLs() {
        return this.certificateResponse.getCRLs();
    }

    public Store<X509CertificateHolder> getCertificates() {
        return this.certificateResponse.getCertificates();
    }

    @Override // org.bouncycastle.util.Encodable
    public byte[] getEncoded() {
        return this.certificateResponse.getEncoded();
    }
}
