package org.bouncycastle.cert.cmp;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.ASN1Object;

/* loaded from: classes41.dex */
public class CMPUtil {
    public static void derEncodeToStream(ASN1Object aSN1Object, OutputStream outputStream) throws IOException {
        try {
            aSN1Object.encodeTo(outputStream, "DER");
            outputStream.close();
        } catch (IOException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unable to DER encode object: ");
            sb.append(e.getMessage());
            throw new CMPRuntimeException(StringBuilderCache.release(sb), e);
        }
    }
}
