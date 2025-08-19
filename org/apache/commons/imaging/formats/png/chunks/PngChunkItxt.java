package org.apache.commons.imaging.formats.png.chunks;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.zip.InflaterInputStream;
import org.apache.commons.imaging.ImageReadException;
import org.apache.commons.imaging.common.BinaryFunctions;

/* loaded from: classes41.dex */
public class PngChunkItxt extends PngTextChunk {
    public final String keyword;
    public final String languageTag;
    public final String text;
    public final String translatedKeyword;

    public String getKeyword() {
        return this.keyword;
    }

    public String getText() {
        return this.text;
    }

    public PngChunkItxt(int i, int i2, int i3, byte[] bArr) throws ImageReadException {
        boolean z;
        super(i, i2, i3, bArr);
        int iFindNull = BinaryFunctions.findNull(bArr);
        if (iFindNull >= 0) {
            this.keyword = new String(bArr, 0, iFindNull, StandardCharsets.ISO_8859_1);
            int i4 = iFindNull + 1;
            int i5 = i4 + 1;
            byte b = bArr[i4];
            if (b != 0) {
                if (b == 1) {
                    z = true;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PNG iTXt chunk has invalid compression flag: ");
                    sb.append((int) b);
                    throw new ImageReadException(StringBuilderCache.release(sb));
                }
            } else {
                z = false;
            }
            int i6 = i5 + 1;
            byte b2 = bArr[i5];
            if (z && b2 != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("PNG iTXt chunk has unexpected compression method: ");
                sb2.append((int) b2);
                throw new ImageReadException(StringBuilderCache.release(sb2));
            }
            int iFindNull2 = BinaryFunctions.findNull(bArr, i6);
            if (iFindNull2 >= 0) {
                this.languageTag = new String(bArr, i6, iFindNull2 - i6, StandardCharsets.ISO_8859_1);
                int i7 = iFindNull2 + 1;
                int iFindNull3 = BinaryFunctions.findNull(bArr, i7);
                if (iFindNull3 >= 0) {
                    this.translatedKeyword = new String(bArr, i7, iFindNull3 - i7, StandardCharsets.UTF_8);
                    int i8 = iFindNull3 + 1;
                    if (z) {
                        int length = bArr.length - i8;
                        byte[] bArr2 = new byte[length];
                        System.arraycopy(bArr, i8, bArr2, 0, length);
                        this.text = new String(BinaryFunctions.getStreamBytes(new InflaterInputStream(new ByteArrayInputStream(bArr2))), StandardCharsets.UTF_8);
                        return;
                    }
                    this.text = new String(bArr, i8, bArr.length - i8, StandardCharsets.UTF_8);
                    return;
                }
                throw new ImageReadException("PNG iTXt chunk translated keyword is not terminated.");
            }
            throw new ImageReadException("PNG iTXt chunk language tag is not terminated.");
        }
        throw new ImageReadException("PNG iTXt chunk keyword is not terminated.");
    }
}
