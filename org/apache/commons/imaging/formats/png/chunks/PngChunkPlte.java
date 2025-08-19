package org.apache.commons.imaging.formats.png.chunks;

import androidx.core.view.ViewCompat;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.apache.commons.imaging.ImageReadException;
import org.apache.commons.imaging.common.BinaryFunctions;

/* loaded from: classes41.dex */
public class PngChunkPlte extends PngChunk {
    public final int[] rgb;

    public PngChunkPlte(int i, int i2, int i3, byte[] bArr) throws IOException, ImageReadException {
        super(i, i2, i3, bArr);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        if (i % 3 == 0) {
            int i4 = i / 3;
            this.rgb = new int[i4];
            for (int i5 = 0; i5 < i4; i5++) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("red[");
                sb.append(i5);
                sb.append("]");
                byte b = BinaryFunctions.readByte(StringBuilderCache.release(sb), byteArrayInputStream, "Not a Valid Png File: PLTE Corrupt");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("green[");
                sb2.append(i5);
                sb2.append("]");
                byte b2 = BinaryFunctions.readByte(StringBuilderCache.release(sb2), byteArrayInputStream, "Not a Valid Png File: PLTE Corrupt");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("blue[");
                sb3.append(i5);
                sb3.append("]");
                this.rgb[i5] = ((b & 255) << 16) | ViewCompat.MEASURED_STATE_MASK | ((b2 & 255) << 8) | ((BinaryFunctions.readByte(StringBuilderCache.release(sb3), byteArrayInputStream, "Not a Valid Png File: PLTE Corrupt") & 255) << 0);
            }
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("PLTE: wrong length: ");
        sb4.append(i);
        throw new ImageReadException(StringBuilderCache.release(sb4));
    }
}
