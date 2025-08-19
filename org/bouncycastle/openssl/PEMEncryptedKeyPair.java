package org.bouncycastle.openssl;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import org.bouncycastle.operator.OperatorCreationException;

/* loaded from: classes41.dex */
public class PEMEncryptedKeyPair {
    public final String dekAlgName;
    public final byte[] iv;
    public final byte[] keyBytes;
    public final PEMKeyPairParser parser;

    public PEMEncryptedKeyPair(String str, byte[] bArr, byte[] bArr2, PEMKeyPairParser pEMKeyPairParser) {
        this.dekAlgName = str;
        this.iv = bArr;
        this.keyBytes = bArr2;
        this.parser = pEMKeyPairParser;
    }

    public PEMKeyPair decryptKeyPair(PEMDecryptorProvider pEMDecryptorProvider) throws IOException {
        try {
            return this.parser.parse(pEMDecryptorProvider.get(this.dekAlgName).decrypt(this.keyBytes, this.iv));
        } catch (IOException e) {
            throw e;
        } catch (OperatorCreationException e2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cannot create extraction operator: ");
            sb.append(e2.getMessage());
            throw new PEMException(StringBuilderCache.release(sb), e2);
        } catch (Exception e3) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("exception processing key pair: ");
            sb2.append(e3.getMessage());
            throw new PEMException(StringBuilderCache.release(sb2), e3);
        }
    }

    public String getDekAlgName() {
        return this.dekAlgName;
    }
}
