package org.bouncycastle.asn1;

/* loaded from: classes41.dex */
public class DLFactory {
    public static final ASN1Sequence EMPTY_SEQUENCE = new DLSequence();
    public static final ASN1Set EMPTY_SET = new DLSet();

    public static ASN1Sequence createSequence(ASN1EncodableVector aSN1EncodableVector) {
        return aSN1EncodableVector.size() < 1 ? EMPTY_SEQUENCE : new DLSequence(aSN1EncodableVector);
    }

    public static ASN1Set createSet(ASN1EncodableVector aSN1EncodableVector) {
        return aSN1EncodableVector.size() < 1 ? EMPTY_SET : new DLSet(aSN1EncodableVector);
    }
}
