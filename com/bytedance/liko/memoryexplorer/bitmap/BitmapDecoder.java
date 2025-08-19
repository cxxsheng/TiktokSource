package com.bytedance.liko.memoryexplorer.bitmap;

import androidx.core.view.ViewCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.TaskScheduleExperiment;
import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes49.dex */
public class BitmapDecoder {
    public static final Map<String, BitmapExtractor> SUPPORTED_FORMATS;

    public interface BitmapDataProvider {
        String getBitmapConfigName();

        Dimension getDimension();

        byte[] getPixelBytes();
    }

    public interface BitmapExtractor {
        BufferedImage getImage(int i, int i2, byte[] bArr);
    }

    public static class ALPHA8BitmapExtractor implements BitmapExtractor {
        public ALPHA8BitmapExtractor() {
        }

        @Override // com.bytedance.liko.memoryexplorer.bitmap.BitmapDecoder.BitmapExtractor
        public BufferedImage getImage(int i, int i2, byte[] bArr) {
            BufferedImage bufferedImage = new BufferedImage(i, i2, 2);
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = i3 * i;
                for (int i5 = 0; i5 < i; i5++) {
                    bufferedImage.setRGB(i5, i3, (bArr[i4 + i5] << 24) | TaskScheduleExperiment.MASK_NORMAL_THREAD_SIZE | 65280 | 255);
                }
            }
            return bufferedImage;
        }
    }

    public static class ARGB8888BitmapExtractor implements BitmapExtractor {
        public ARGB8888BitmapExtractor() {
        }

        @Override // com.bytedance.liko.memoryexplorer.bitmap.BitmapDecoder.BitmapExtractor
        public BufferedImage getImage(int i, int i2, byte[] bArr) {
            BufferedImage bufferedImage = new BufferedImage(i, i2, 2);
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = i3 * i;
                for (int i5 = 0; i5 < i; i5++) {
                    int i6 = (i4 + i5) * 4;
                    bufferedImage.setRGB(i5, i3, (int) ((((bArr[i6] & 255) << 16) | 0 | ((bArr[i6 + 1] & 255) << 8) | (bArr[i6 + 2] & 255) | ((255 & bArr[i6 + 3]) << 24)) & 4294967295L));
                }
            }
            return bufferedImage;
        }
    }

    public static class RGB565BitmapExtractor implements BitmapExtractor {
        public RGB565BitmapExtractor() {
        }

        @Override // com.bytedance.liko.memoryexplorer.bitmap.BitmapDecoder.BitmapExtractor
        public BufferedImage getImage(int i, int i2, byte[] bArr) {
            BufferedImage bufferedImage = new BufferedImage(i, i2, 2);
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = i3 * i;
                for (int i5 = 0; i5 < i; i5++) {
                    int i6 = (i4 + i5) * 2;
                    int i7 = ((bArr[i6 + 1] << 8) & 65280) | (bArr[i6] & 255);
                    bufferedImage.setRGB(i5, i3, (((i7 & 31) * 255) / 31) | (((((i7 >>> 11) & 31) * 255) / 31) << 16) | ViewCompat.MEASURED_STATE_MASK | (((((i7 >>> 5) & 63) * 255) / 63) << 8));
                }
            }
            return bufferedImage;
        }
    }

    static {
        HashMap map = new HashMap();
        SUPPORTED_FORMATS = map;
        map.put("ARGB_8888", new ARGB8888BitmapExtractor());
        map.put("RGB_565", new RGB565BitmapExtractor());
        map.put("ALPHA_8", new ALPHA8BitmapExtractor());
    }

    public static BufferedImage decode(BitmapDataProvider bitmapDataProvider) {
        String bitmapConfigName = bitmapDataProvider.getBitmapConfigName();
        if (bitmapConfigName != null) {
            BitmapExtractor bitmapExtractor = SUPPORTED_FORMATS.get(bitmapConfigName);
            if (bitmapExtractor != null) {
                Dimension dimension = bitmapDataProvider.getDimension();
                if (dimension != null) {
                    if ((dimension.width > 1024 || dimension.height > 1024) && (dimension = bitmapDataProvider.getDimension()) == null) {
                        throw new RuntimeException("Unable to obtained scaled bitmap's dimensions");
                    }
                    return bitmapExtractor.getImage(dimension.width, dimension.height, bitmapDataProvider.getPixelBytes());
                }
                throw new RuntimeException("Unable to determine image dimensions.");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unsupported bitmap configuration: ");
            sb.append(bitmapConfigName);
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
        throw new RuntimeException("Unable to determine bitmap configuration");
    }
}
