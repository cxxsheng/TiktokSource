package org.apache.commons.imaging.formats.png.chunks;

import com.bytedance.memoryx.StringBuilderCache;
import java.nio.charset.StandardCharsets;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.commons.imaging.ImageReadException;
import org.apache.commons.imaging.common.BinaryFunctions;

/* loaded from: classes41.dex */
public class PngChunkText extends PngTextChunk {
    public static final Logger LOGGER = Logger.getLogger(PngChunkText.class.getName());
    public final String keyword;
    public final String text;

    public PngChunkText(int i, int i2, int i3, byte[] bArr) throws ImageReadException {
        super(i, i2, i3, bArr);
        int iFindNull = BinaryFunctions.findNull(bArr);
        if (iFindNull >= 0) {
            String str = new String(bArr, 0, iFindNull, StandardCharsets.ISO_8859_1);
            this.keyword = str;
            int i4 = iFindNull + 1;
            String str2 = new String(bArr, i4, bArr.length - i4, StandardCharsets.ISO_8859_1);
            this.text = str2;
            Logger logger = LOGGER;
            if (logger.isLoggable(Level.FINEST)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Keyword: ");
                sb.append(str);
                logger.finest(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Text: ");
                sb2.append(str2);
                logger.finest(StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        throw new ImageReadException("PNG tEXt chunk keyword is not terminated.");
    }
}
