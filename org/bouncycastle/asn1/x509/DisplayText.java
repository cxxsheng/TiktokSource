package org.bouncycastle.asn1.x509;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1String;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERBMPString;
import org.bouncycastle.asn1.DERIA5String;
import org.bouncycastle.asn1.DERUTF8String;
import org.bouncycastle.asn1.DERVisibleString;

/* loaded from: classes41.dex */
public class DisplayText extends ASN1Object implements ASN1Choice {
    public int contentType;
    public ASN1String contents;

    public DisplayText(int i, String str) {
        str = str.length() > 200 ? str.substring(0, CameraPositionSearchWaitTime.DEFAULT) : str;
        this.contentType = i;
        ASN1String dERUTF8String = i != 0 ? i != 1 ? (i == 2 || i != 3) ? new DERUTF8String(str) : new DERVisibleString(str) : new DERBMPString(str) : new DERIA5String(str);
        this.contents = dERUTF8String;
    }

    public DisplayText(String str) {
        str = str.length() > 200 ? str.substring(0, CameraPositionSearchWaitTime.DEFAULT) : str;
        this.contentType = 2;
        this.contents = new DERUTF8String(str);
    }

    public DisplayText(ASN1String aSN1String) {
        int i;
        this.contents = aSN1String;
        if (aSN1String instanceof DERUTF8String) {
            i = 2;
        } else if (aSN1String instanceof DERBMPString) {
            i = 1;
        } else if (aSN1String instanceof DERIA5String) {
            i = 0;
        } else {
            if (!(aSN1String instanceof DERVisibleString)) {
                throw new IllegalArgumentException("unknown STRING type in DisplayText");
            }
            i = 3;
        }
        this.contentType = i;
    }

    public static DisplayText getInstance(Object obj) {
        if (obj instanceof ASN1String) {
            return new DisplayText((ASN1String) obj);
        }
        if (obj == null || (obj instanceof DisplayText)) {
            return (DisplayText) obj;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("illegal object in getInstance: ");
        sb.append(obj.getClass().getName());
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static DisplayText getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        return getInstance(aSN1TaggedObject.getObject());
    }

    public String getString() {
        return this.contents.getString();
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        return (ASN1Primitive) this.contents;
    }
}
