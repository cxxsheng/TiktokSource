package org.bouncycastle.asn1.esf;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1String;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.x509.DisplayText;
import org.bouncycastle.asn1.x509.NoticeReference;

/* loaded from: classes41.dex */
public class SPUserNotice extends ASN1Object {
    public DisplayText explicitText;
    public NoticeReference noticeRef;

    public SPUserNotice(ASN1Sequence aSN1Sequence) {
        Enumeration objects = aSN1Sequence.getObjects();
        while (objects.hasMoreElements()) {
            Object objNextElement = objects.nextElement();
            if ((objNextElement instanceof DisplayText) || (objNextElement instanceof ASN1String)) {
                this.explicitText = DisplayText.getInstance(objNextElement);
            } else {
                if (!(objNextElement instanceof NoticeReference) && !(objNextElement instanceof ASN1Sequence)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Invalid element in 'SPUserNotice': ");
                    sb.append(objNextElement.getClass().getName());
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                this.noticeRef = NoticeReference.getInstance(objNextElement);
            }
        }
    }

    public SPUserNotice(NoticeReference noticeReference, DisplayText displayText) {
        this.noticeRef = noticeReference;
        this.explicitText = displayText;
    }

    public static SPUserNotice getInstance(Object obj) {
        if (obj instanceof SPUserNotice) {
            return (SPUserNotice) obj;
        }
        if (obj != null) {
            return new SPUserNotice(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public DisplayText getExplicitText() {
        return this.explicitText;
    }

    public NoticeReference getNoticeRef() {
        return this.noticeRef;
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(2);
        NoticeReference noticeReference = this.noticeRef;
        if (noticeReference != null) {
            aSN1EncodableVector.add(noticeReference);
        }
        DisplayText displayText = this.explicitText;
        if (displayText != null) {
            aSN1EncodableVector.add(displayText);
        }
        return new DERSequence(aSN1EncodableVector);
    }
}
