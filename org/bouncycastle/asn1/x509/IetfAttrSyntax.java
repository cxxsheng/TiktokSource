package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import java.util.Vector;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.DERUTF8String;

/* loaded from: classes41.dex */
public class IetfAttrSyntax extends ASN1Object {
    public GeneralNames policyAuthority;
    public int valueChoice;
    public Vector values = new Vector();

    /* JADX WARN: Removed duplicated region for block: B:34:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public IetfAttrSyntax(org.bouncycastle.asn1.ASN1Sequence r5) {
        /*
            r4 = this;
            r4.<init>()
            java.util.Vector r0 = new java.util.Vector
            r0.<init>()
            r4.values = r0
            r0 = -1
            r4.valueChoice = r0
            r2 = 0
            org.bouncycastle.asn1.ASN1Encodable r0 = r5.getObjectAt(r2)
            boolean r0 = r0 instanceof org.bouncycastle.asn1.ASN1TaggedObject
            r1 = 2
            if (r0 == 0) goto L61
            org.bouncycastle.asn1.ASN1Encodable r0 = r5.getObjectAt(r2)
            org.bouncycastle.asn1.ASN1TaggedObject r0 = (org.bouncycastle.asn1.ASN1TaggedObject) r0
            org.bouncycastle.asn1.x509.GeneralNames r0 = org.bouncycastle.asn1.x509.GeneralNames.getInstance(r0, r2)
        L21:
            r4.policyAuthority = r0
            r2 = 1
        L24:
            org.bouncycastle.asn1.ASN1Encodable r0 = r5.getObjectAt(r2)
            boolean r0 = r0 instanceof org.bouncycastle.asn1.ASN1Sequence
            if (r0 == 0) goto L81
            org.bouncycastle.asn1.ASN1Encodable r0 = r5.getObjectAt(r2)
            org.bouncycastle.asn1.ASN1Sequence r0 = (org.bouncycastle.asn1.ASN1Sequence) r0
            java.util.Enumeration r3 = r0.getObjects()
        L36:
            boolean r0 = r3.hasMoreElements()
            if (r0 == 0) goto L80
            java.lang.Object r2 = r3.nextElement()
            boolean r0 = r2 instanceof org.bouncycastle.asn1.ASN1ObjectIdentifier
            if (r0 == 0) goto L55
            r1 = 2
        L45:
            int r0 = r4.valueChoice
            if (r0 >= 0) goto L4b
            r4.valueChoice = r1
        L4b:
            int r0 = r4.valueChoice
            if (r1 != r0) goto L70
            java.util.Vector r0 = r4.values
            r0.addElement(r2)
            goto L36
        L55:
            boolean r0 = r2 instanceof org.bouncycastle.asn1.DERUTF8String
            if (r0 == 0) goto L5b
            r1 = 3
            goto L45
        L5b:
            boolean r0 = r2 instanceof org.bouncycastle.asn1.DEROctetString
            if (r0 == 0) goto L78
            r1 = 1
            goto L45
        L61:
            int r0 = r5.size()
            if (r0 != r1) goto L24
            org.bouncycastle.asn1.ASN1Encodable r0 = r5.getObjectAt(r2)
            org.bouncycastle.asn1.x509.GeneralNames r0 = org.bouncycastle.asn1.x509.GeneralNames.getInstance(r0)
            goto L21
        L70:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Mix of value types in IetfAttrSyntax"
            r1.<init>(r0)
            throw r1
        L78:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Bad value type encoding IetfAttrSyntax"
            r1.<init>(r0)
            throw r1
        L80:
            return
        L81:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Non-IetfAttrSyntax encoding"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.x509.IetfAttrSyntax.<init>(org.bouncycastle.asn1.ASN1Sequence):void");
    }

    public static IetfAttrSyntax getInstance(Object obj) {
        if (obj instanceof IetfAttrSyntax) {
            return (IetfAttrSyntax) obj;
        }
        if (obj != null) {
            return new IetfAttrSyntax(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public GeneralNames getPolicyAuthority() {
        return this.policyAuthority;
    }

    public int getValueType() {
        return this.valueChoice;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object[] getValues() {
        int i = 0;
        if (getValueType() == 1) {
            int size = this.values.size();
            ASN1OctetString[] aSN1OctetStringArr = new ASN1OctetString[size];
            while (i != size) {
                aSN1OctetStringArr[i] = this.values.elementAt(i);
                i++;
            }
            return aSN1OctetStringArr;
        }
        if (getValueType() == 2) {
            int size2 = this.values.size();
            ASN1ObjectIdentifier[] aSN1ObjectIdentifierArr = new ASN1ObjectIdentifier[size2];
            while (i != size2) {
                aSN1ObjectIdentifierArr[i] = this.values.elementAt(i);
                i++;
            }
            return aSN1ObjectIdentifierArr;
        }
        int size3 = this.values.size();
        DERUTF8String[] dERUTF8StringArr = new DERUTF8String[size3];
        while (i != size3) {
            dERUTF8StringArr[i] = this.values.elementAt(i);
            i++;
        }
        return dERUTF8StringArr;
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(2);
        GeneralNames generalNames = this.policyAuthority;
        if (generalNames != null) {
            aSN1EncodableVector.add(new DERTaggedObject(0, generalNames));
        }
        ASN1EncodableVector aSN1EncodableVector2 = new ASN1EncodableVector(this.values.size());
        Enumeration enumerationElements = this.values.elements();
        while (enumerationElements.hasMoreElements()) {
            aSN1EncodableVector2.add((ASN1Encodable) enumerationElements.nextElement());
        }
        aSN1EncodableVector.add(new DERSequence(aSN1EncodableVector2));
        return new DERSequence(aSN1EncodableVector);
    }
}
