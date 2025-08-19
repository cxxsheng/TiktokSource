package org.apache.commons.imaging.formats.png.chunks;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.zip.InflaterInputStream;
import org.apache.commons.imaging.ImageReadException;
import org.apache.commons.imaging.common.BinaryFunctions;

/* loaded from: classes41.dex */
public class PngChunkIccp extends PngChunk {
    public static final Logger LOGGER = Logger.getLogger(PngChunkIccp.class.getName());
    public final byte[] compressedProfile;
    public final int compressionMethod;
    public final String profileName;
    public final byte[] uncompressedProfile;

    public PngChunkIccp(int i, int i2, int i3, byte[] bArr) throws ImageReadException {
        super(i, i2, i3, bArr);
        int iFindNull = BinaryFunctions.findNull(bArr);
        if (iFindNull >= 0) {
            byte[] bArr2 = new byte[iFindNull];
            System.arraycopy(bArr, 0, bArr2, 0, iFindNull);
            String str = new String(bArr2, StandardCharsets.ISO_8859_1);
            this.profileName = str;
            int i4 = iFindNull + 1;
            byte b = bArr[i4];
            this.compressionMethod = b;
            int i5 = i4 + 1;
            int length = bArr.length - i5;
            byte[] bArr3 = new byte[length];
            this.compressedProfile = bArr3;
            System.arraycopy(bArr, i5, bArr3, 0, length);
            Logger logger = LOGGER;
            Level level = Level.FINEST;
            if (logger.isLoggable(level)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ProfileName: ");
                sb.append(str);
                logger.finest(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ProfileName.length(): ");
                sb2.append(str.length());
                logger.finest(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("CompressionMethod: ");
                sb3.append((int) b);
                logger.finest(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("CompressedProfileLength: ");
                sb4.append(length);
                logger.finest(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("bytes.length: ");
                sb5.append(bArr.length);
                logger.finest(StringBuilderCache.release(sb5));
            }
            this.uncompressedProfile = BinaryFunctions.getStreamBytes(new InflaterInputStream(new ByteArrayInputStream(bArr3)));
            if (logger.isLoggable(level)) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("UncompressedProfile: ");
                sb6.append(Integer.toString(bArr.length));
                logger.finest(StringBuilderCache.release(sb6));
                return;
            }
            return;
        }
        throw new ImageReadException("PngChunkIccp: No Profile Name");
    }
}
