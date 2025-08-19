package org.bouncycastle.asn1.dvcs;

import com.bytedance.memoryx.StringBuilderCache;
import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.cmp.PKIStatusInfo;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.asn1.ess.ESSCertID;
import org.bouncycastle.asn1.ocsp.CertID;
import org.bouncycastle.asn1.ocsp.CertStatus;
import org.bouncycastle.asn1.ocsp.OCSPResponse;
import org.bouncycastle.asn1.smime.SMIMECapabilities;
import org.bouncycastle.asn1.x509.Certificate;
import org.bouncycastle.asn1.x509.CertificateList;
import org.bouncycastle.asn1.x509.Extension;

/* loaded from: classes41.dex */
public class CertEtcToken extends ASN1Object implements ASN1Choice {
    public static final boolean[] explicit = {false, true, false, true, false, true, false, false, true};
    public Extension extension;
    public int tagNo;
    public ASN1Encodable value;

    public CertEtcToken(int i, ASN1Encodable aSN1Encodable) {
        this.tagNo = i;
        this.value = aSN1Encodable;
    }

    public CertEtcToken(ASN1TaggedObject aSN1TaggedObject) {
        ASN1Encodable sMIMECapabilities;
        int tagNo = aSN1TaggedObject.getTagNo();
        this.tagNo = tagNo;
        switch (tagNo) {
            case 0:
                sMIMECapabilities = Certificate.getInstance(aSN1TaggedObject, false);
                break;
            case 1:
                sMIMECapabilities = ESSCertID.getInstance(aSN1TaggedObject.getObject());
                break;
            case 2:
                sMIMECapabilities = PKIStatusInfo.getInstance(aSN1TaggedObject, false);
                break;
            case 3:
                sMIMECapabilities = ContentInfo.getInstance(aSN1TaggedObject.getObject());
                break;
            case 4:
                sMIMECapabilities = CertificateList.getInstance(aSN1TaggedObject, false);
                break;
            case 5:
                sMIMECapabilities = CertStatus.getInstance(aSN1TaggedObject.getObject());
                break;
            case 6:
                sMIMECapabilities = CertID.getInstance(aSN1TaggedObject, false);
                break;
            case 7:
                sMIMECapabilities = OCSPResponse.getInstance(aSN1TaggedObject, false);
                break;
            case 8:
                sMIMECapabilities = SMIMECapabilities.getInstance(aSN1TaggedObject.getObject());
                break;
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unknown tag: ");
                sb.append(this.tagNo);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        this.value = sMIMECapabilities;
    }

    public CertEtcToken(Extension extension) {
        this.tagNo = -1;
        this.extension = extension;
    }

    public static CertEtcToken[] arrayFromSequence(ASN1Sequence aSN1Sequence) {
        int size = aSN1Sequence.size();
        CertEtcToken[] certEtcTokenArr = new CertEtcToken[size];
        for (int i = 0; i != size; i++) {
            certEtcTokenArr[i] = getInstance(aSN1Sequence.getObjectAt(i));
        }
        return certEtcTokenArr;
    }

    public static CertEtcToken getInstance(Object obj) {
        if (obj instanceof CertEtcToken) {
            return (CertEtcToken) obj;
        }
        if (obj instanceof ASN1TaggedObject) {
            return new CertEtcToken((ASN1TaggedObject) obj);
        }
        if (obj != null) {
            return new CertEtcToken(Extension.getInstance(obj));
        }
        return null;
    }

    public Extension getExtension() {
        return this.extension;
    }

    public int getTagNo() {
        return this.tagNo;
    }

    public ASN1Encodable getValue() {
        return this.value;
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        Extension extension = this.extension;
        if (extension != null) {
            return extension.toASN1Primitive();
        }
        boolean[] zArr = explicit;
        int i = this.tagNo;
        return new DERTaggedObject(zArr[i], i, this.value);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CertEtcToken {\n");
        sb.append(this.value);
        sb.append("}\n");
        return StringBuilderCache.release(sb);
    }
}
