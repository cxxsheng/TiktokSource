package org.bouncycastle.asn1;

/* loaded from: classes41.dex */
public interface ASN1TaggedObjectParser extends ASN1Encodable, InMemoryRepresentable {
    ASN1Encodable getObjectParser(int i, boolean z);

    int getTagNo();
}
