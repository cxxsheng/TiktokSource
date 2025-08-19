package org.bouncycastle.asn1.cmp;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.crmf.CertReqMessages;
import org.bouncycastle.asn1.pkcs.CertificationRequest;

/* loaded from: classes41.dex */
public class PKIBody extends ASN1Object implements ASN1Choice {
    public ASN1Encodable body;
    public int tagNo;

    public PKIBody(int i, ASN1Encodable aSN1Encodable) {
        this.tagNo = i;
        this.body = getBodyForType(i, aSN1Encodable);
    }

    public PKIBody(ASN1TaggedObject aSN1TaggedObject) {
        int tagNo = aSN1TaggedObject.getTagNo();
        this.tagNo = tagNo;
        this.body = getBodyForType(tagNo, aSN1TaggedObject.getObject());
    }

    public static ASN1Encodable getBodyForType(int i, ASN1Encodable aSN1Encodable) {
        switch (i) {
            case 0:
                return CertReqMessages.getInstance(aSN1Encodable);
            case 1:
                return CertRepMessage.getInstance(aSN1Encodable);
            case 2:
                return CertReqMessages.getInstance(aSN1Encodable);
            case 3:
                return CertRepMessage.getInstance(aSN1Encodable);
            case 4:
                return CertificationRequest.getInstance(aSN1Encodable);
            case 5:
                return POPODecKeyChallContent.getInstance(aSN1Encodable);
            case 6:
                return POPODecKeyRespContent.getInstance(aSN1Encodable);
            case 7:
                return CertReqMessages.getInstance(aSN1Encodable);
            case 8:
                return CertRepMessage.getInstance(aSN1Encodable);
            case 9:
                return CertReqMessages.getInstance(aSN1Encodable);
            case 10:
                return KeyRecRepContent.getInstance(aSN1Encodable);
            case 11:
                return RevReqContent.getInstance(aSN1Encodable);
            case 12:
                return RevRepContent.getInstance(aSN1Encodable);
            case 13:
                return CertReqMessages.getInstance(aSN1Encodable);
            case 14:
                return CertRepMessage.getInstance(aSN1Encodable);
            case 15:
                return CAKeyUpdAnnContent.getInstance(aSN1Encodable);
            case 16:
                return CMPCertificate.getInstance(aSN1Encodable);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return RevAnnContent.getInstance(aSN1Encodable);
            case 18:
                return CRLAnnContent.getInstance(aSN1Encodable);
            case 19:
                return PKIConfirmContent.getInstance(aSN1Encodable);
            case 20:
                return PKIMessages.getInstance(aSN1Encodable);
            case 21:
                return GenMsgContent.getInstance(aSN1Encodable);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return GenRepContent.getInstance(aSN1Encodable);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return ErrorMsgContent.getInstance(aSN1Encodable);
            case 24:
                return CertConfirmContent.getInstance(aSN1Encodable);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return PollReqContent.getInstance(aSN1Encodable);
            case 26:
                return PollRepContent.getInstance(aSN1Encodable);
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unknown tag number: ");
                sb.append(i);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }

    public static PKIBody getInstance(Object obj) {
        if (obj == null || (obj instanceof PKIBody)) {
            return (PKIBody) obj;
        }
        if (obj instanceof ASN1TaggedObject) {
            return new PKIBody((ASN1TaggedObject) obj);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid object: ");
        sb.append(obj.getClass().getName());
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public ASN1Encodable getContent() {
        return this.body;
    }

    public int getType() {
        return this.tagNo;
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        return new DERTaggedObject(true, this.tagNo, this.body);
    }
}
