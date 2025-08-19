package org.bouncycastle.asn1.misc;

import com.bytedance.memoryx.StringBuilderCache;
import org.bouncycastle.asn1.ASN1BitString;
import org.bouncycastle.asn1.DERBitString;

/* loaded from: classes41.dex */
public class NetscapeCertType extends DERBitString {
    public NetscapeCertType(int i) {
        super(ASN1BitString.getBytes(i), ASN1BitString.getPadBits(i));
    }

    public NetscapeCertType(DERBitString dERBitString) {
        super(dERBitString.getBytes(), dERBitString.getPadBits());
    }

    @Override // org.bouncycastle.asn1.ASN1BitString
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetscapeCertType: 0x");
        sb.append(Integer.toHexString(this.data[0] & 255));
        return StringBuilderCache.release(sb);
    }
}
