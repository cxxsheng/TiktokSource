package org.apache.commons.imaging;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import org.apache.commons.imaging.common.bytesource.ByteSource;
import org.apache.commons.imaging.common.bytesource.ByteSourceFile;
import org.apache.commons.imaging.common.bytesource.ByteSourceInputStream;

/* loaded from: classes41.dex */
public final class Imaging {
    public static final int[] MAGIC_NUMBERS_GIF = {71, 73};
    public static final int[] MAGIC_NUMBERS_PNG = {137, 80};
    public static final int[] MAGIC_NUMBERS_JPEG = {255, 216};
    public static final int[] MAGIC_NUMBERS_BMP = {66, 77};
    public static final int[] MAGIC_NUMBERS_TIFF_MOTOROLA = {77, 77};
    public static final int[] MAGIC_NUMBERS_TIFF_INTEL = {73, 73};
    public static final int[] MAGIC_NUMBERS_PAM = {80, 55};
    public static final int[] MAGIC_NUMBERS_PSD = {56, 66};
    public static final int[] MAGIC_NUMBERS_PBM_A = {80, 49};
    public static final int[] MAGIC_NUMBERS_PBM_B = {80, 52};
    public static final int[] MAGIC_NUMBERS_PGM_A = {80, 50};
    public static final int[] MAGIC_NUMBERS_PGM_B = {80, 53};
    public static final int[] MAGIC_NUMBERS_PPM_A = {80, 51};
    public static final int[] MAGIC_NUMBERS_PPM_B = {80, 54};
    public static final int[] MAGIC_NUMBERS_JBIG2_1 = {151, 74};
    public static final int[] MAGIC_NUMBERS_JBIG2_2 = {66, 50};
    public static final int[] MAGIC_NUMBERS_ICNS = {105, 99};
    public static final int[] MAGIC_NUMBERS_DCX = {177, 104};
    public static final int[] MAGIC_NUMBERS_RGBE = {35, 63};

    public static String getXmpXml(File file) {
        return getXmpXml(file, (Map<String, Object>) null);
    }

    public static ImageParser getImageParser(ByteSource byteSource) throws IOException, ImageReadException {
        ImageFormat imageFormatGuessFormat = guessFormat(byteSource);
        if (!imageFormatGuessFormat.equals(ImageFormats.UNKNOWN)) {
            for (ImageParser imageParser : ImageParser.getAllImageParsers()) {
                if (imageParser.canAcceptType(imageFormatGuessFormat)) {
                    return imageParser;
                }
            }
        }
        String filename = byteSource.getFilename();
        if (filename != null) {
            for (ImageParser imageParser2 : ImageParser.getAllImageParsers()) {
                if (imageParser2.canAcceptExtension(filename)) {
                    return imageParser2;
                }
            }
        }
        throw new ImageReadException("Can't parse this format.");
    }

    public static ImageFormat guessFormat(ByteSource byteSource) throws IOException {
        if (byteSource == null) {
            return ImageFormats.UNKNOWN;
        }
        InputStream inputStream = byteSource.getInputStream();
        try {
            int i = inputStream.read();
            int i2 = inputStream.read();
            if (i >= 0 && i2 >= 0) {
                int[] iArr = {i & 255, i2 & 255};
                if (compareBytePair(MAGIC_NUMBERS_GIF, iArr)) {
                    ImageFormats imageFormats = ImageFormats.GIF;
                    inputStream.close();
                    return imageFormats;
                }
                if (compareBytePair(MAGIC_NUMBERS_PNG, iArr)) {
                    ImageFormats imageFormats2 = ImageFormats.PNG;
                    inputStream.close();
                    return imageFormats2;
                }
                if (compareBytePair(MAGIC_NUMBERS_JPEG, iArr)) {
                    ImageFormats imageFormats3 = ImageFormats.JPEG;
                    inputStream.close();
                    return imageFormats3;
                }
                if (compareBytePair(MAGIC_NUMBERS_BMP, iArr)) {
                    ImageFormats imageFormats4 = ImageFormats.BMP;
                    inputStream.close();
                    return imageFormats4;
                }
                if (compareBytePair(MAGIC_NUMBERS_TIFF_MOTOROLA, iArr)) {
                    ImageFormats imageFormats5 = ImageFormats.TIFF;
                    inputStream.close();
                    return imageFormats5;
                }
                if (compareBytePair(MAGIC_NUMBERS_TIFF_INTEL, iArr)) {
                    ImageFormats imageFormats6 = ImageFormats.TIFF;
                    inputStream.close();
                    return imageFormats6;
                }
                if (compareBytePair(MAGIC_NUMBERS_PSD, iArr)) {
                    ImageFormats imageFormats7 = ImageFormats.PSD;
                    inputStream.close();
                    return imageFormats7;
                }
                if (compareBytePair(MAGIC_NUMBERS_PAM, iArr)) {
                    ImageFormats imageFormats8 = ImageFormats.PAM;
                    inputStream.close();
                    return imageFormats8;
                }
                if (compareBytePair(MAGIC_NUMBERS_PBM_A, iArr)) {
                    ImageFormats imageFormats9 = ImageFormats.PBM;
                    inputStream.close();
                    return imageFormats9;
                }
                if (compareBytePair(MAGIC_NUMBERS_PBM_B, iArr)) {
                    ImageFormats imageFormats10 = ImageFormats.PBM;
                    inputStream.close();
                    return imageFormats10;
                }
                if (compareBytePair(MAGIC_NUMBERS_PGM_A, iArr)) {
                    ImageFormats imageFormats11 = ImageFormats.PGM;
                    inputStream.close();
                    return imageFormats11;
                }
                if (compareBytePair(MAGIC_NUMBERS_PGM_B, iArr)) {
                    ImageFormats imageFormats12 = ImageFormats.PGM;
                    inputStream.close();
                    return imageFormats12;
                }
                if (compareBytePair(MAGIC_NUMBERS_PPM_A, iArr)) {
                    ImageFormats imageFormats13 = ImageFormats.PPM;
                    inputStream.close();
                    return imageFormats13;
                }
                if (compareBytePair(MAGIC_NUMBERS_PPM_B, iArr)) {
                    ImageFormats imageFormats14 = ImageFormats.PPM;
                    inputStream.close();
                    return imageFormats14;
                }
                if (compareBytePair(MAGIC_NUMBERS_JBIG2_1, iArr)) {
                    int i3 = inputStream.read();
                    int i4 = inputStream.read();
                    if (i3 >= 0 && i4 >= 0) {
                        if (compareBytePair(MAGIC_NUMBERS_JBIG2_2, new int[]{i3 & 255, i4 & 255})) {
                            ImageFormats imageFormats15 = ImageFormats.JBIG2;
                            inputStream.close();
                            return imageFormats15;
                        }
                    } else {
                        throw new ImageReadException("Couldn't read magic numbers to guess format.");
                    }
                } else {
                    if (compareBytePair(MAGIC_NUMBERS_ICNS, iArr)) {
                        ImageFormats imageFormats16 = ImageFormats.ICNS;
                        inputStream.close();
                        return imageFormats16;
                    }
                    if (compareBytePair(MAGIC_NUMBERS_DCX, iArr)) {
                        ImageFormats imageFormats17 = ImageFormats.DCX;
                        inputStream.close();
                        return imageFormats17;
                    }
                    if (compareBytePair(MAGIC_NUMBERS_RGBE, iArr)) {
                        ImageFormats imageFormats18 = ImageFormats.RGBE;
                        inputStream.close();
                        return imageFormats18;
                    }
                }
                ImageFormats imageFormats19 = ImageFormats.UNKNOWN;
                inputStream.close();
                return imageFormats19;
            }
            throw new ImageReadException("Couldn't read magic numbers to guess format.");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                        throw th2;
                    }
                }
                throw th2;
            }
        }
    }

    public static String getXmpXml(InputStream inputStream, String str) {
        return getXmpXml(inputStream, str, null);
    }

    public static String getXmpXml(ByteSource byteSource, Map<String, Object> map) {
        return getImageParser(byteSource).getXmpXml(byteSource, map);
    }

    public static boolean compareBytePair(int[] iArr, int[] iArr2) {
        if (iArr.length != 2 && iArr2.length != 2) {
            throw new RuntimeException("Invalid Byte Pair.");
        }
        if (iArr[0] != iArr2[0] || iArr[1] != iArr2[1]) {
            return false;
        }
        return true;
    }

    public static String getXmpXml(File file, Map<String, Object> map) {
        return getXmpXml(new ByteSourceFile(file), map);
    }

    public static String getXmpXml(InputStream inputStream, String str, Map<String, Object> map) {
        return getXmpXml(new ByteSourceInputStream(inputStream, str), map);
    }
}
