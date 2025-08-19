package org.bouncycastle.asn1.x509;

import com.bytedance.memoryx.StringBuilderCache;
import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERTaggedObject;

/* loaded from: classes41.dex */
public class Target extends ASN1Object implements ASN1Choice {
    public GeneralName targGroup;
    public GeneralName targName;

    public Target(int i, GeneralName generalName) {
        this(new DERTaggedObject(i, generalName));
    }

    public Target(ASN1TaggedObject aSN1TaggedObject) {
        int tagNo = aSN1TaggedObject.getTagNo();
        if (tagNo == 0) {
            this.targName = GeneralName.getInstance(aSN1TaggedObject, true);
        } else {
            if (tagNo == 1) {
                this.targGroup = GeneralName.getInstance(aSN1TaggedObject, true);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unknown tag: ");
            sb.append(aSN1TaggedObject.getTagNo());
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }

    public static Target getInstance(Object obj) {
        if (obj == null || (obj instanceof Target)) {
            return (Target) obj;
        }
        if (obj instanceof ASN1TaggedObject) {
            return new Target((ASN1TaggedObject) obj);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown object in factory: ");
        sb.append(obj.getClass());
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public GeneralName getTargetGroup() {
        return this.targGroup;
    }

    public GeneralName getTargetName() {
        return this.targName;
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        GeneralName generalName = this.targName;
        return generalName != null ? new DERTaggedObject(true, 0, generalName) : new DERTaggedObject(true, 1, this.targGroup);
    }
}
