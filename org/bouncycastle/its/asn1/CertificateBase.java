package org.bouncycastle.its.asn1;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;

/* loaded from: classes41.dex */
public class CertificateBase extends ASN1Object {
    public CertificateType type;
    public byte[] version;

    public CertificateBase(ASN1Sequence aSN1Sequence) {
    }

    public static CertificateBase getInstance(Object obj) {
        if (!(obj instanceof ImplicitCertificate) && !(obj instanceof ExplicitCertificate)) {
            if (obj == null) {
                return null;
            }
            ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(obj);
            if (!aSN1Sequence.getObjectAt(1).equals(CertificateType.Implicit) && !aSN1Sequence.getObjectAt(1).equals(CertificateType.Explicit)) {
                throw new IllegalArgumentException("unknown certificate type");
            }
            return getInstance(aSN1Sequence);
        }
        return (CertificateBase) obj;
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        return new DERSequence(new ASN1EncodableVector());
    }
}
