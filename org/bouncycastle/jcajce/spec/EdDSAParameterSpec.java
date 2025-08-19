package org.bouncycastle.jcajce.spec;

import com.bytedance.memoryx.StringBuilderCache;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.edec.EdECObjectIdentifiers;

/* loaded from: classes41.dex */
public class EdDSAParameterSpec implements AlgorithmParameterSpec {
    public final String curveName;

    public EdDSAParameterSpec(String str) {
        if (!str.equalsIgnoreCase("Ed25519")) {
            if (!str.equalsIgnoreCase("Ed448")) {
                if (!str.equals(EdECObjectIdentifiers.id_Ed25519.getId())) {
                    if (!str.equals(EdECObjectIdentifiers.id_Ed448.getId())) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("unrecognized curve name: ");
                        sb.append(str);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                }
            }
            this.curveName = "Ed448";
            return;
        }
        this.curveName = "Ed25519";
    }

    public String getCurveName() {
        return this.curveName;
    }
}
