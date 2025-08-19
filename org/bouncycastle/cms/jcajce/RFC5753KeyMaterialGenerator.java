package org.bouncycastle.cms.jcajce;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import org.bouncycastle.asn1.cms.ecc.ECCCMSSharedInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.util.Pack;

/* loaded from: classes41.dex */
public class RFC5753KeyMaterialGenerator implements KeyMaterialGenerator {
    @Override // org.bouncycastle.cms.jcajce.KeyMaterialGenerator
    public byte[] generateKDFMaterial(AlgorithmIdentifier algorithmIdentifier, int i, byte[] bArr) {
        try {
            return new ECCCMSSharedInfo(algorithmIdentifier, bArr, Pack.intToBigEndian(i)).getEncoded("DER");
        } catch (IOException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unable to create KDF material: ");
            sb.append(e);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
    }
}
