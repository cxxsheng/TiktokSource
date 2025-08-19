package org.bouncycastle.asn1.cmp;

import com.bytedance.memoryx.StringBuilderCache;
import org.bouncycastle.asn1.ASN1BitString;
import org.bouncycastle.asn1.DERBitString;

/* loaded from: classes41.dex */
public class PKIFailureInfo extends DERBitString {
    public PKIFailureInfo(int i) {
        super(ASN1BitString.getBytes(i), ASN1BitString.getPadBits(i));
    }

    public PKIFailureInfo(DERBitString dERBitString) {
        super(dERBitString.getBytes(), dERBitString.getPadBits());
    }

    @Override // org.bouncycastle.asn1.ASN1BitString
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PKIFailureInfo: 0x");
        sb.append(Integer.toHexString(intValue()));
        return StringBuilderCache.release(sb);
    }
}
