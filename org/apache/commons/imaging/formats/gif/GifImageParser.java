package org.apache.commons.imaging.formats.gif;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.commons.imaging.FormatCompliance;
import org.apache.commons.imaging.ImageFormat;
import org.apache.commons.imaging.ImageFormats;
import org.apache.commons.imaging.ImageParser;
import org.apache.commons.imaging.ImageReadException;
import org.apache.commons.imaging.common.BinaryFunctions;
import org.apache.commons.imaging.common.bytesource.ByteSource;
import org.apache.commons.imaging.common.mylzw.MyLzwDecompressor;

/* loaded from: classes41.dex */
public class GifImageParser extends ImageParser {
    public static final Logger LOGGER = Logger.getLogger(GifImageParser.class.getName());
    public static final String[] ACCEPTED_EXTENSIONS = {".gif"};
    public static final byte[] GIF_HEADER_SIGNATURE = {71, 73, 70};
    public static final byte[] XMP_APPLICATION_ID_AND_AUTH_CODE = {88, 77, 80, 32, 68, 97, 116, 97, 88, 77, 80};

    private int simplePow(int i, int i2) {
        int i3 = 1;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 *= i;
        }
        return i3;
    }

    @Override // org.apache.commons.imaging.ImageParser
    public String[] getAcceptedExtensions() {
        return ACCEPTED_EXTENSIONS;
    }

    public GifImageParser() {
        super.setByteOrder(ByteOrder.LITTLE_ENDIAN);
    }

    @Override // org.apache.commons.imaging.ImageParser
    public ImageFormat[] getAcceptedTypes() {
        return new ImageFormat[]{ImageFormats.GIF};
    }

    private int convertColorTableSize(int i) {
        return simplePow(2, i + 1) * 3;
    }

    private byte[] readSubBlock(InputStream inputStream) {
        return BinaryFunctions.readBytes("block", inputStream, BinaryFunctions.readByte("block_size", inputStream, "GIF: corrupt block") & 255, "GIF: corrupt block");
    }

    private GenericGifBlock readGenericGIFBlock(InputStream inputStream, int i) {
        return readGenericGIFBlock(inputStream, i, null);
    }

    private byte[] readColorTable(InputStream inputStream, int i) {
        return BinaryFunctions.readBytes("block", inputStream, convertColorTableSize(i), "GIF: corrupt Color Table");
    }

    private GraphicControlExtension readGraphicControlExtension(int i, InputStream inputStream) throws IOException {
        boolean z;
        BinaryFunctions.readByte("block_size", inputStream, "GIF: corrupt GraphicControlExt");
        byte b = BinaryFunctions.readByte("packed fields", inputStream, "GIF: corrupt GraphicControlExt");
        int i2 = (b & 28) >> 2;
        if ((b & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        int i3 = BinaryFunctions.read2Bytes("delay in milliseconds", inputStream, "GIF: corrupt GraphicControlExt", getByteOrder());
        int i4 = BinaryFunctions.readByte("transparent color index", inputStream, "GIF: corrupt GraphicControlExt") & 255;
        BinaryFunctions.readByte("block terminator", inputStream, "GIF: corrupt GraphicControlExt");
        return new GraphicControlExtension(i, b, i2, z, i3, i4);
    }

    @Override // org.apache.commons.imaging.ImageParser
    public String getXmpXml(ByteSource byteSource, Map<String, Object> map) throws IOException {
        InputStream inputStream = byteSource.getInputStream();
        try {
            GifHeaderInfo header = readHeader(inputStream, null);
            if (header.globalColorTableFlag) {
                readColorTable(inputStream, header.sizeOfGlobalColorTable);
            }
            List<GifBlock> blocks = readBlocks(header, inputStream, true, null);
            ArrayList arrayList = new ArrayList();
            for (GifBlock gifBlock : blocks) {
                if (gifBlock.blockCode == 8703) {
                    byte[] bArrAppendSubBlocks = ((GenericGifBlock) gifBlock).appendSubBlocks(true);
                    int length = bArrAppendSubBlocks.length;
                    byte[] bArr = XMP_APPLICATION_ID_AND_AUTH_CODE;
                    if (length >= bArr.length && BinaryFunctions.compareBytes(bArrAppendSubBlocks, 0, bArr, 0, bArr.length)) {
                        byte[] bArr2 = new byte[256];
                        for (int i = 0; i <= 255; i++) {
                            bArr2[i] = (byte) (255 - i);
                        }
                        int length2 = bArrAppendSubBlocks.length;
                        byte[] bArr3 = XMP_APPLICATION_ID_AND_AUTH_CODE;
                        if (length2 < bArr3.length + 256) {
                            continue;
                        } else if (BinaryFunctions.compareBytes(bArrAppendSubBlocks, bArrAppendSubBlocks.length - 256, bArr2, 0, 256)) {
                            arrayList.add(new String(bArrAppendSubBlocks, bArr3.length, bArrAppendSubBlocks.length - (bArr3.length + 256), StandardCharsets.UTF_8));
                        } else {
                            throw new ImageReadException("XMP block in GIF missing magic trailer.");
                        }
                    }
                }
            }
            if (arrayList.size() < 1) {
                if (inputStream != null) {
                    inputStream.close();
                }
                return null;
            }
            if (arrayList.size() <= 1) {
                String str = (String) arrayList.get(0);
                if (inputStream != null) {
                    inputStream.close();
                }
                return str;
            }
            throw new ImageReadException("More than one XMP Block in GIF.");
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

    private GifHeaderInfo readHeader(InputStream inputStream, FormatCompliance formatCompliance) throws IOException, ImageReadException {
        boolean z;
        boolean z2;
        byte b = BinaryFunctions.readByte("identifier1", inputStream, "Not a Valid GIF File");
        byte b2 = BinaryFunctions.readByte("identifier2", inputStream, "Not a Valid GIF File");
        byte b3 = BinaryFunctions.readByte("identifier3", inputStream, "Not a Valid GIF File");
        byte b4 = BinaryFunctions.readByte("version1", inputStream, "Not a Valid GIF File");
        byte b5 = BinaryFunctions.readByte("version2", inputStream, "Not a Valid GIF File");
        byte b6 = BinaryFunctions.readByte("version3", inputStream, "Not a Valid GIF File");
        if (formatCompliance != null) {
            formatCompliance.compareBytes("Signature", GIF_HEADER_SIGNATURE, new byte[]{b, b2, b3});
            formatCompliance.compare("version", 56, b4);
            formatCompliance.compare("version", new int[]{55, 57}, b5);
            formatCompliance.compare("version", 97, b6);
        }
        Logger logger = LOGGER;
        Level level = Level.FINEST;
        if (logger.isLoggable(level)) {
            BinaryFunctions.printCharQuad("identifier: ", (b << 16) | (b2 << 8) | (b3 << 0));
            BinaryFunctions.printCharQuad("version: ", (b4 << 16) | (b5 << 8) | (b6 << 0));
        }
        int i = BinaryFunctions.read2Bytes("Logical Screen Width", inputStream, "Not a Valid GIF File", getByteOrder());
        int i2 = BinaryFunctions.read2Bytes("Logical Screen Height", inputStream, "Not a Valid GIF File", getByteOrder());
        if (formatCompliance != null) {
            formatCompliance.checkBounds("Width", 1, UserPublishActiveness.INVALID_VALUE, i);
            formatCompliance.checkBounds("Height", 1, UserPublishActiveness.INVALID_VALUE, i2);
        }
        byte b7 = BinaryFunctions.readByte("Packed Fields", inputStream, "Not a Valid GIF File");
        byte b8 = BinaryFunctions.readByte("Background Color Index", inputStream, "Not a Valid GIF File");
        byte b9 = BinaryFunctions.readByte("Pixel Aspect Ratio", inputStream, "Not a Valid GIF File");
        if (logger.isLoggable(level)) {
            BinaryFunctions.printByteBits("PackedFields bits", b7);
        }
        if ((b7 & 128) > 0) {
            z = true;
        } else {
            z = false;
        }
        if (logger.isLoggable(level)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GlobalColorTableFlag: ");
            sb.append(z);
            logger.finest(StringBuilderCache.release(sb));
        }
        byte b10 = (byte) ((b7 >> 4) & 7);
        if (logger.isLoggable(level)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ColorResolution: ");
            sb2.append((int) b10);
            logger.finest(StringBuilderCache.release(sb2));
        }
        if ((b7 & 8) > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (logger.isLoggable(level)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("SortFlag: ");
            sb3.append(z2);
            logger.finest(StringBuilderCache.release(sb3));
        }
        byte b11 = (byte) (b7 & 7);
        if (logger.isLoggable(level)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("SizeofGlobalColorTable: ");
            sb4.append((int) b11);
            logger.finest(StringBuilderCache.release(sb4));
        }
        if (formatCompliance != null && z && b8 != -1) {
            formatCompliance.checkBounds("Background Color Index", 0, convertColorTableSize(b11), b8);
        }
        return new GifHeaderInfo(b, b2, b3, b4, b5, b6, i, i2, b7, b8, b9, z, b10, z2, b11);
    }

    private GenericGifBlock readGenericGIFBlock(InputStream inputStream, int i, byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        if (bArr != null) {
            arrayList.add(bArr);
        }
        while (true) {
            byte[] subBlock = readSubBlock(inputStream);
            if (subBlock.length < 1) {
                return new GenericGifBlock(i, arrayList);
            }
            arrayList.add(subBlock);
        }
    }

    private List<GifBlock> readBlocks(GifHeaderInfo gifHeaderInfo, InputStream inputStream, boolean z, FormatCompliance formatCompliance) throws IOException, ImageReadException {
        ArrayList arrayList = new ArrayList();
        while (true) {
            int i = inputStream.read();
            if (i != -1) {
                if (i != 0) {
                    if (i != 33) {
                        if (i != 44) {
                            if (i == 59) {
                                return arrayList;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("GIF: unknown code: ");
                            sb.append(i);
                            throw new ImageReadException(StringBuilderCache.release(sb));
                        }
                        arrayList.add(readImageDescriptor(gifHeaderInfo, i, inputStream, z, formatCompliance));
                    } else {
                        int i2 = inputStream.read();
                        int i3 = 8448 | (i2 & 255);
                        if (i2 != 1) {
                            if (i2 != 249) {
                                if (i2 != 254) {
                                    if (i2 != 255) {
                                        if (formatCompliance != null) {
                                            formatCompliance.addComment("Unknown block", i3);
                                        }
                                        arrayList.add(readGenericGIFBlock(inputStream, i3));
                                    } else {
                                        byte[] subBlock = readSubBlock(inputStream);
                                        if (formatCompliance != null) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("Unknown Application Extension (");
                                            sb2.append(new String(subBlock, StandardCharsets.US_ASCII));
                                            sb2.append(")");
                                            formatCompliance.addComment(StringBuilderCache.release(sb2), i3);
                                        }
                                        if (subBlock != null && subBlock.length > 0) {
                                            arrayList.add(readGenericGIFBlock(inputStream, i3, subBlock));
                                        }
                                    }
                                }
                            } else {
                                arrayList.add(readGraphicControlExtension(i3, inputStream));
                            }
                        }
                        arrayList.add(readGenericGIFBlock(inputStream, i3));
                    }
                }
            } else {
                throw new ImageReadException("GIF: unexpected end of data");
            }
        }
    }

    private ImageDescriptor readImageDescriptor(GifHeaderInfo gifHeaderInfo, int i, InputStream inputStream, boolean z, FormatCompliance formatCompliance) throws IOException, ImageReadException {
        boolean z2;
        boolean z3;
        byte[] colorTable;
        byte[] bArrDecompress;
        int i2 = BinaryFunctions.read2Bytes("Image Left Position", inputStream, "Not a Valid GIF File", getByteOrder());
        int i3 = BinaryFunctions.read2Bytes("Image Top Position", inputStream, "Not a Valid GIF File", getByteOrder());
        int i4 = BinaryFunctions.read2Bytes("Image Width", inputStream, "Not a Valid GIF File", getByteOrder());
        int i5 = BinaryFunctions.read2Bytes("Image Height", inputStream, "Not a Valid GIF File", getByteOrder());
        byte b = BinaryFunctions.readByte("Packed Fields", inputStream, "Not a Valid GIF File");
        boolean z4 = false;
        if (formatCompliance != null) {
            formatCompliance.checkBounds("Width", 1, gifHeaderInfo.logicalScreenWidth, i4);
            formatCompliance.checkBounds("Height", 1, gifHeaderInfo.logicalScreenHeight, i5);
            formatCompliance.checkBounds("Left Position", 0, gifHeaderInfo.logicalScreenWidth - i4, i2);
            formatCompliance.checkBounds("Top Position", 0, gifHeaderInfo.logicalScreenHeight - i5, i3);
        }
        Logger logger = LOGGER;
        Level level = Level.FINEST;
        if (logger.isLoggable(level)) {
            BinaryFunctions.printByteBits("PackedFields bits", b);
        }
        if (((b >> 7) & 1) > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (logger.isLoggable(level)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LocalColorTableFlag: ");
            sb.append(z2);
            logger.finest(StringBuilderCache.release(sb));
        }
        if (((b >> 6) & 1) > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (logger.isLoggable(level)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Interlace Flag: ");
            sb2.append(z3);
            logger.finest(StringBuilderCache.release(sb2));
        }
        if (((b >> 5) & 1) > 0) {
            z4 = true;
        }
        if (logger.isLoggable(level)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Sort Flag: ");
            sb3.append(z4);
            logger.finest(StringBuilderCache.release(sb3));
        }
        byte b2 = (byte) (b & 7);
        if (logger.isLoggable(level)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("SizeofLocalColorTable: ");
            sb4.append((int) b2);
            logger.finest(StringBuilderCache.release(sb4));
        }
        if (z2) {
            colorTable = readColorTable(inputStream, b2);
        } else {
            colorTable = null;
        }
        if (!z) {
            bArrDecompress = new MyLzwDecompressor(inputStream.read(), ByteOrder.LITTLE_ENDIAN).decompress(new ByteArrayInputStream(readGenericGIFBlock(inputStream, -1).appendSubBlocks()), i4 * i5);
        } else {
            int i6 = inputStream.read();
            if (logger.isLoggable(level)) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("LZWMinimumCodeSize: ");
                sb5.append(i6);
                logger.finest(StringBuilderCache.release(sb5));
            }
            readGenericGIFBlock(inputStream, -1);
            bArrDecompress = null;
        }
        return new ImageDescriptor(i, i2, i3, i4, i5, b, z2, z3, z4, b2, colorTable, bArrDecompress);
    }
}
