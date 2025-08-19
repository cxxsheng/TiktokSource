package org.bouncycastle.asn1.misc;

import com.bytedance.memoryx.StringBuilderCache;
import org.bouncycastle.asn1.DERIA5String;

/* loaded from: classes41.dex */
public class VerisignCzagExtension extends DERIA5String {
    public VerisignCzagExtension(DERIA5String dERIA5String) {
        super(dERIA5String.getString());
    }

    @Override // org.bouncycastle.asn1.DERIA5String
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VerisignCzagExtension: ");
        sb.append(getString());
        return StringBuilderCache.release(sb);
    }
}
