package org.bouncycastle.cert.dane;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.operator.DigestCalculator;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.Hex;

/* loaded from: classes41.dex */
public class DANEEntrySelectorFactory {
    public final DigestCalculator digestCalculator;

    public DANEEntrySelectorFactory(DigestCalculator digestCalculator) {
        this.digestCalculator = digestCalculator;
    }

    public DANEEntrySelector createSelector(String str) throws DANEException, IOException {
        byte[] uTF8ByteArray = Strings.toUTF8ByteArray(str.substring(0, str.indexOf(64)));
        try {
            OutputStream outputStream = this.digestCalculator.getOutputStream();
            outputStream.write(uTF8ByteArray);
            outputStream.close();
            byte[] digest = this.digestCalculator.getDigest();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Strings.fromByteArray(Hex.encode(digest)));
            sb.append("._smimecert.");
            sb.append(str.substring(str.indexOf(64) + 1));
            return new DANEEntrySelector(StringBuilderCache.release(sb));
        } catch (IOException e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Unable to calculate digest string: ");
            sb2.append(e.getMessage());
            throw new DANEException(StringBuilderCache.release(sb2), e);
        }
    }
}
