package org.bouncycastle.asn1.misc;

import com.bytedance.memoryx.StringBuilderCache;
import org.bouncycastle.asn1.DERIA5String;

/* loaded from: classes41.dex */
public class NetscapeRevocationURL extends DERIA5String {
    public NetscapeRevocationURL(DERIA5String dERIA5String) {
        super(dERIA5String.getString());
    }

    @Override // org.bouncycastle.asn1.DERIA5String
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetscapeRevocationURL: ");
        sb.append(getString());
        return StringBuilderCache.release(sb);
    }
}
