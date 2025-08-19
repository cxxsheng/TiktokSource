package org.bouncycastle.asn1;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;

/* loaded from: classes41.dex */
public abstract class ASN1Null extends ASN1Primitive {
    public static ASN1Null getInstance(Object obj) {
        if (obj instanceof ASN1Null) {
            return (ASN1Null) obj;
        }
        if (obj == null) {
            return null;
        }
        try {
            return getInstance(ASN1Primitive.fromByteArray((byte[]) obj));
        } catch (IOException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("failed to construct NULL from byte[]: ");
            sb.append(e.getMessage());
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        } catch (ClassCastException unused) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unknown object in getInstance(): ");
            sb2.append(obj.getClass().getName());
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    public boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        return aSN1Primitive instanceof ASN1Null;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    public abstract void encode(ASN1OutputStream aSN1OutputStream, boolean z);

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.ASN1Object
    public int hashCode() {
        return -1;
    }

    public String toString() {
        return "NULL";
    }
}
