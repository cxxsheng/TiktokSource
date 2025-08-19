package org.bouncycastle.asn1.x509;

import com.bytedance.memoryx.StringBuilderCache;
import java.math.BigInteger;
import java.util.Hashtable;
import org.bouncycastle.asn1.ASN1Enumerated;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.util.Integers;

/* loaded from: classes41.dex */
public class CRLReason extends ASN1Object {
    public static final String[] reasonString = {"unspecified", "keyCompromise", "cACompromise", "affiliationChanged", "superseded", "cessationOfOperation", "certificateHold", "unknown", "removeFromCRL", "privilegeWithdrawn", "aACompromise"};
    public static final Hashtable table = new Hashtable();
    public ASN1Enumerated value;

    public CRLReason(int i) {
        this.value = new ASN1Enumerated(i);
    }

    public static CRLReason getInstance(Object obj) {
        if (obj instanceof CRLReason) {
            return (CRLReason) obj;
        }
        if (obj != null) {
            return lookup(ASN1Enumerated.getInstance(obj).intValueExact());
        }
        return null;
    }

    public static CRLReason lookup(int i) {
        Integer numValueOf = Integers.valueOf(i);
        Hashtable hashtable = table;
        if (!hashtable.containsKey(numValueOf)) {
            hashtable.put(numValueOf, new CRLReason(i));
        }
        return (CRLReason) hashtable.get(numValueOf);
    }

    public BigInteger getValue() {
        return this.value.getValue();
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        return this.value;
    }

    public String toString() {
        int iIntValue = getValue().intValue();
        String str = (iIntValue < 0 || iIntValue > 10) ? "invalid" : reasonString[iIntValue];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CRLReason: ");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
