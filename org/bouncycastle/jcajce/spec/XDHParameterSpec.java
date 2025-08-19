package org.bouncycastle.jcajce.spec;

import com.bytedance.memoryx.StringBuilderCache;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.edec.EdECObjectIdentifiers;

/* loaded from: classes41.dex */
public class XDHParameterSpec implements AlgorithmParameterSpec {
    public final String curveName;

    public XDHParameterSpec(String str) {
        if (!str.equalsIgnoreCase("X25519")) {
            if (!str.equalsIgnoreCase("X448")) {
                if (!str.equals(EdECObjectIdentifiers.id_X25519.getId())) {
                    if (!str.equals(EdECObjectIdentifiers.id_X448.getId())) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("unrecognized curve name: ");
                        sb.append(str);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                }
            }
            this.curveName = "X448";
            return;
        }
        this.curveName = "X25519";
    }

    public String getCurveName() {
        return this.curveName;
    }
}
