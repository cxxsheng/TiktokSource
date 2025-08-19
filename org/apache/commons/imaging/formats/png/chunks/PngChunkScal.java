package org.apache.commons.imaging.formats.png.chunks;

import com.bytedance.memoryx.StringBuilderCache;
import java.nio.charset.StandardCharsets;
import org.apache.commons.imaging.ImageReadException;
import org.apache.commons.imaging.common.BinaryFunctions;

/* loaded from: classes41.dex */
public class PngChunkScal extends PngChunk {
    public final int unitSpecifier;
    public final double unitsPerPixelXAxis;
    public final double unitsPerPixelYAxis;

    private double toDouble(String str) throws ImageReadException {
        try {
            return Double.valueOf(str).doubleValue();
        } catch (NumberFormatException unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PNG sCAL error reading axis value - ");
            sb.append(str);
            throw new ImageReadException(StringBuilderCache.release(sb));
        }
    }

    public PngChunkScal(int i, int i2, int i3, byte[] bArr) throws ImageReadException {
        super(i, i2, i3, bArr);
        byte b = bArr[0];
        this.unitSpecifier = b;
        if (b != 1 && b != 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PNG sCAL invalid unit specifier: ");
            sb.append((int) b);
            throw new ImageReadException(StringBuilderCache.release(sb));
        }
        int iFindNull = BinaryFunctions.findNull(bArr);
        if (iFindNull >= 0) {
            this.unitsPerPixelXAxis = toDouble(new String(bArr, 1, iFindNull - 1, StandardCharsets.ISO_8859_1));
            int i4 = iFindNull + 1;
            if (i4 < i) {
                this.unitsPerPixelYAxis = toDouble(new String(bArr, i4, i - i4, StandardCharsets.ISO_8859_1));
                return;
            }
            throw new ImageReadException("PNG sCAL chunk missing the y axis value.");
        }
        throw new ImageReadException("PNG sCAL x and y axis value separator not found.");
    }
}
