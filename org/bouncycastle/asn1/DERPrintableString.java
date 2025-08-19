package org.bouncycastle.asn1;

import com.bytedance.memoryx.StringBuilderCache;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Strings;

/* loaded from: classes41.dex */
public class DERPrintableString extends ASN1Primitive implements ASN1String {
    public final byte[] string;

    public DERPrintableString(String str) {
        this(str, false);
    }

    public DERPrintableString(String str, boolean z) {
        if (z && !isPrintableString(str)) {
            throw new IllegalArgumentException("string contains illegal characters");
        }
        this.string = Strings.toByteArray(str);
    }

    public DERPrintableString(byte[] bArr) {
        this.string = bArr;
    }

    public static DERPrintableString getInstance(Object obj) {
        if (obj == null || (obj instanceof DERPrintableString)) {
            return (DERPrintableString) obj;
        }
        if (!(obj instanceof byte[])) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("illegal object in getInstance: ");
            sb.append(obj.getClass().getName());
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        try {
            return (DERPrintableString) ASN1Primitive.fromByteArray((byte[]) obj);
        } catch (Exception e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("encoding error in getInstance: ");
            sb2.append(e.toString());
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
    }

    public static DERPrintableString getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        ASN1Primitive object = aSN1TaggedObject.getObject();
        return (z || (object instanceof DERPrintableString)) ? getInstance(object) : new DERPrintableString(ASN1OctetString.getInstance(object).getOctets());
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isPrintableString(java.lang.String r5) {
        /*
            int r4 = r5.length()
            r3 = 1
            int r4 = r4 - r3
        L6:
            if (r4 < 0) goto L46
            char r2 = r5.charAt(r4)
            r0 = 127(0x7f, float:1.78E-43)
            r1 = 0
            if (r2 <= r0) goto L12
            return r1
        L12:
            r0 = 97
            if (r0 > r2) goto L1d
            r0 = 122(0x7a, float:1.71E-43)
            if (r2 > r0) goto L45
        L1a:
            int r4 = r4 + (-1)
            goto L6
        L1d:
            r0 = 65
            if (r0 > r2) goto L26
            r0 = 90
            if (r2 > r0) goto L45
            goto L1a
        L26:
            r0 = 48
            if (r0 > r2) goto L2f
            r0 = 57
            if (r2 > r0) goto L33
            goto L1a
        L2f:
            r0 = 32
            if (r2 == r0) goto L1a
        L33:
            r0 = 58
            if (r2 == r0) goto L1a
            r0 = 61
            if (r2 == r0) goto L1a
            r0 = 63
            if (r2 == r0) goto L1a
            switch(r2) {
                case 39: goto L1a;
                case 40: goto L1a;
                case 41: goto L1a;
                default: goto L42;
            }
        L42:
            switch(r2) {
                case 43: goto L1a;
                case 44: goto L1a;
                case 45: goto L1a;
                case 46: goto L1a;
                case 47: goto L1a;
                default: goto L45;
            }
        L45:
            return r1
        L46:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.DERPrintableString.isPrintableString(java.lang.String):boolean");
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    public boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof DERPrintableString) {
            return Arrays.areEqual(this.string, ((DERPrintableString) aSN1Primitive).string);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    public void encode(ASN1OutputStream aSN1OutputStream, boolean z) {
        aSN1OutputStream.writeEncoded(z, 19, this.string);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    public int encodedLength() {
        return StreamUtil.calculateBodyLength(this.string.length) + 1 + this.string.length;
    }

    public byte[] getOctets() {
        return Arrays.clone(this.string);
    }

    @Override // org.bouncycastle.asn1.ASN1String
    public String getString() {
        return Strings.fromByteArray(this.string);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.ASN1Object
    public int hashCode() {
        return Arrays.hashCode(this.string);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    public boolean isConstructed() {
        return false;
    }

    public String toString() {
        return getString();
    }
}
