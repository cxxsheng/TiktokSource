package org.bouncycastle.asn1.crmf;

import com.bytedance.memoryx.StringBuilderCache;
import org.bouncycastle.asn1.ASN1Integer;

/* loaded from: classes41.dex */
public class SubsequentMessage extends ASN1Integer {
    public static final SubsequentMessage encrCert = new SubsequentMessage(0);
    public static final SubsequentMessage challengeResp = new SubsequentMessage(1);

    public SubsequentMessage(int i) {
        super(i);
    }

    public static SubsequentMessage valueOf(int i) {
        if (i == 0) {
            return encrCert;
        }
        if (i == 1) {
            return challengeResp;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown value: ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
