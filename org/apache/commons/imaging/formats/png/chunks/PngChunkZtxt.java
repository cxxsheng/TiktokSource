package org.apache.commons.imaging.formats.png.chunks;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.zip.InflaterInputStream;
import org.apache.commons.imaging.ImageReadException;
import org.apache.commons.imaging.common.BinaryFunctions;

/* loaded from: classes41.dex */
public class PngChunkZtxt extends PngTextChunk {
    public final String keyword;
    public final String text;

    public PngChunkZtxt(int i, int i2, int i3, byte[] bArr) throws ImageReadException {
        super(i, i2, i3, bArr);
        int iFindNull = BinaryFunctions.findNull(bArr);
        if (iFindNull >= 0) {
            this.keyword = new String(bArr, 0, iFindNull, StandardCharsets.ISO_8859_1);
            int i4 = iFindNull + 1;
            int i5 = i4 + 1;
            byte b = bArr[i4];
            if (b == 0) {
                int length = bArr.length - i5;
                byte[] bArr2 = new byte[length];
                System.arraycopy(bArr, i5, bArr2, 0, length);
                this.text = new String(BinaryFunctions.getStreamBytes(new InflaterInputStream(new ByteArrayInputStream(bArr2))), StandardCharsets.ISO_8859_1);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PNG zTXt chunk has unexpected compression method: ");
            sb.append((int) b);
            throw new ImageReadException(StringBuilderCache.release(sb));
        }
        throw new ImageReadException("PNG zTXt chunk keyword is unterminated.");
    }
}
