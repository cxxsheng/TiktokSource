package org.bouncycastle.asn1.isismtt.x509;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.x509.GeneralName;

/* loaded from: classes41.dex */
public class Admissions extends ASN1Object {
    public GeneralName admissionAuthority;
    public NamingAuthority namingAuthority;
    public ASN1Sequence professionInfos;

    public Admissions(ASN1Sequence aSN1Sequence) {
        if (aSN1Sequence.size() > 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Bad sequence size: ");
            sb.append(aSN1Sequence.size());
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        Enumeration objects = aSN1Sequence.getObjects();
        Object objNextElement = (ASN1Encodable) objects.nextElement();
        if (objNextElement instanceof ASN1TaggedObject) {
            ASN1TaggedObject aSN1TaggedObject = (ASN1TaggedObject) objNextElement;
            int tagNo = aSN1TaggedObject.getTagNo();
            if (tagNo == 0) {
                this.admissionAuthority = GeneralName.getInstance(aSN1TaggedObject, true);
            } else {
                if (tagNo != 1) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Bad tag number: ");
                    sb2.append(aSN1TaggedObject.getTagNo());
                    throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                }
                this.namingAuthority = NamingAuthority.getInstance(aSN1TaggedObject, true);
            }
            objNextElement = (ASN1Encodable) objects.nextElement();
        }
        if (objNextElement instanceof ASN1TaggedObject) {
            ASN1TaggedObject aSN1TaggedObject2 = (ASN1TaggedObject) objNextElement;
            if (aSN1TaggedObject2.getTagNo() != 1) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Bad tag number: ");
                sb3.append(aSN1TaggedObject2.getTagNo());
                throw new IllegalArgumentException(StringBuilderCache.release(sb3));
            }
            this.namingAuthority = NamingAuthority.getInstance(aSN1TaggedObject2, true);
            objNextElement = objects.nextElement();
        }
        this.professionInfos = ASN1Sequence.getInstance(objNextElement);
        if (objects.hasMoreElements()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Bad object encountered: ");
            sb4.append(objects.nextElement().getClass());
            throw new IllegalArgumentException(StringBuilderCache.release(sb4));
        }
    }

    public Admissions(GeneralName generalName, NamingAuthority namingAuthority, ProfessionInfo[] professionInfoArr) {
        this.admissionAuthority = generalName;
        this.namingAuthority = namingAuthority;
        this.professionInfos = new DERSequence(professionInfoArr);
    }

    public static Admissions getInstance(Object obj) {
        if (obj == null || (obj instanceof Admissions)) {
            return (Admissions) obj;
        }
        if (obj instanceof ASN1Sequence) {
            return new Admissions((ASN1Sequence) obj);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("illegal object in getInstance: ");
        sb.append(obj.getClass().getName());
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public GeneralName getAdmissionAuthority() {
        return this.admissionAuthority;
    }

    public NamingAuthority getNamingAuthority() {
        return this.namingAuthority;
    }

    public ProfessionInfo[] getProfessionInfos() {
        ProfessionInfo[] professionInfoArr = new ProfessionInfo[this.professionInfos.size()];
        Enumeration objects = this.professionInfos.getObjects();
        int i = 0;
        while (objects.hasMoreElements()) {
            professionInfoArr[i] = ProfessionInfo.getInstance(objects.nextElement());
            i++;
        }
        return professionInfoArr;
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(3);
        GeneralName generalName = this.admissionAuthority;
        if (generalName != null) {
            aSN1EncodableVector.add(new DERTaggedObject(true, 0, generalName));
        }
        NamingAuthority namingAuthority = this.namingAuthority;
        if (namingAuthority != null) {
            aSN1EncodableVector.add(new DERTaggedObject(true, 1, namingAuthority));
        }
        aSN1EncodableVector.add(this.professionInfos);
        return new DERSequence(aSN1EncodableVector);
    }
}
