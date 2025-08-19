package org.apache.commons.imaging.formats.psd;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apache.commons.imaging.ImageFormat;
import org.apache.commons.imaging.ImageFormats;
import org.apache.commons.imaging.ImageParser;
import org.apache.commons.imaging.ImageReadException;
import org.apache.commons.imaging.common.BinaryFunctions;
import org.apache.commons.imaging.common.bytesource.ByteSource;

/* loaded from: classes41.dex */
public class PsdImageParser extends ImageParser {
    public static final String[] ACCEPTED_EXTENSIONS = {".psd"};

    public PsdImageParser() {
        super.setByteOrder(ByteOrder.BIG_ENDIAN);
    }

    @Override // org.apache.commons.imaging.ImageParser
    public String[] getAcceptedExtensions() {
        return (String[]) ACCEPTED_EXTENSIONS.clone();
    }

    @Override // org.apache.commons.imaging.ImageParser
    public ImageFormat[] getAcceptedTypes() {
        return new ImageFormat[]{ImageFormats.PSD};
    }

    private PsdImageContents readImageContents(ByteSource byteSource) throws IOException {
        InputStream inputStream = byteSource.getInputStream();
        try {
            PsdImageContents imageContents = readImageContents(inputStream);
            if (inputStream != null) {
                inputStream.close();
            }
            return imageContents;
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

    private PsdImageContents readImageContents(InputStream inputStream) throws IOException, ImageReadException {
        PsdHeaderInfo header = readHeader(inputStream);
        int i = BinaryFunctions.read4Bytes("ColorModeDataLength", inputStream, "Not a Valid PSD File", getByteOrder());
        BinaryFunctions.skipBytes(inputStream, i);
        int i2 = BinaryFunctions.read4Bytes("ImageResourcesLength", inputStream, "Not a Valid PSD File", getByteOrder());
        BinaryFunctions.skipBytes(inputStream, i2);
        int i3 = BinaryFunctions.read4Bytes("LayerAndMaskDataLength", inputStream, "Not a Valid PSD File", getByteOrder());
        BinaryFunctions.skipBytes(inputStream, i3);
        return new PsdImageContents(header, i, i2, i3, BinaryFunctions.read2Bytes("Compression", inputStream, "Not a Valid PSD File", getByteOrder()));
    }

    private PsdHeaderInfo readHeader(InputStream inputStream) throws IOException, ImageReadException {
        BinaryFunctions.readAndVerifyBytes(inputStream, new byte[]{56, 66, 80, 83}, "Not a Valid PSD File");
        return new PsdHeaderInfo(BinaryFunctions.read2Bytes("Version", inputStream, "Not a Valid PSD File", getByteOrder()), BinaryFunctions.readBytes("Reserved", inputStream, 6, "Not a Valid PSD File"), BinaryFunctions.read2Bytes("Channels", inputStream, "Not a Valid PSD File", getByteOrder()), BinaryFunctions.read4Bytes("Rows", inputStream, "Not a Valid PSD File", getByteOrder()), BinaryFunctions.read4Bytes("Columns", inputStream, "Not a Valid PSD File", getByteOrder()), BinaryFunctions.read2Bytes("Depth", inputStream, "Not a Valid PSD File", getByteOrder()), BinaryFunctions.read2Bytes("Mode", inputStream, "Not a Valid PSD File", getByteOrder()));
    }

    private boolean keepImageResourceBlock(int i, int[] iArr) {
        if (iArr == null) {
            return true;
        }
        for (int i2 : iArr) {
            if (i == i2) {
                return true;
            }
        }
        return false;
    }

    private InputStream getInputStream(ByteSource byteSource, int i) throws IOException, ImageReadException {
        InputStream inputStream = byteSource.getInputStream();
        if (i == 0) {
            return inputStream;
        }
        BinaryFunctions.skipBytes(inputStream, 26L);
        int i2 = BinaryFunctions.read4Bytes("ColorModeDataLength", inputStream, "Not a Valid PSD File", getByteOrder());
        if (i == 1) {
            return inputStream;
        }
        BinaryFunctions.skipBytes(inputStream, i2);
        int i3 = BinaryFunctions.read4Bytes("ImageResourcesLength", inputStream, "Not a Valid PSD File", getByteOrder());
        if (i == 2) {
            return inputStream;
        }
        BinaryFunctions.skipBytes(inputStream, i3);
        int i4 = BinaryFunctions.read4Bytes("LayerAndMaskDataLength", inputStream, "Not a Valid PSD File", getByteOrder());
        if (i == 3) {
            return inputStream;
        }
        BinaryFunctions.skipBytes(inputStream, i4);
        BinaryFunctions.read2Bytes("Compression", inputStream, "Not a Valid PSD File", getByteOrder());
        if (i == 4) {
            return inputStream;
        }
        if (inputStream != null) {
            inputStream.close();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getInputStream: Unknown Section: ");
        sb.append(i);
        throw new ImageReadException(StringBuilderCache.release(sb));
    }

    @Override // org.apache.commons.imaging.ImageParser
    public String getXmpXml(ByteSource byteSource, Map<String, Object> map) throws IOException, ImageReadException {
        PsdImageContents imageContents = readImageContents(byteSource);
        if (imageContents != null) {
            if (imageContents.header != null) {
                List<ImageResourceBlock> imageResourceBlocks = readImageResourceBlocks(byteSource, new int[]{1060}, -1);
                if (imageResourceBlocks == null || imageResourceBlocks.size() < 1) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(imageResourceBlocks);
                if (arrayList.size() < 1) {
                    return null;
                }
                if (arrayList.size() <= 1) {
                    byte[] bArr = ((ImageResourceBlock) arrayList.get(0)).data;
                    return new String(bArr, 0, bArr.length, StandardCharsets.UTF_8);
                }
                throw new ImageReadException("PSD contains more than one XMP block.");
            }
            throw new ImageReadException("PSD: Couldn't read Header");
        }
        throw new ImageReadException("PSD: Couldn't read blocks");
    }

    private List<ImageResourceBlock> readImageResourceBlocks(byte[] bArr, int[] iArr, int i) {
        return readImageResourceBlocks(new ByteArrayInputStream(bArr), iArr, i, bArr.length);
    }

    private List<ImageResourceBlock> readImageResourceBlocks(ByteSource byteSource, int[] iArr, int i) throws IOException {
        InputStream inputStream = byteSource.getInputStream();
        try {
            InputStream inputStream2 = getInputStream(byteSource, 2);
            try {
                List<ImageResourceBlock> imageResourceBlocks = readImageResourceBlocks(BinaryFunctions.readBytes("ImageResources", inputStream2, readImageContents(inputStream).ImageResourcesLength, "Not a Valid PSD File"), iArr, i);
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                return imageResourceBlocks;
            } finally {
            }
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

    private List<ImageResourceBlock> readImageResourceBlocks(InputStream inputStream, int[] iArr, int i, int i2) throws IOException, ImageReadException {
        ArrayList arrayList = new ArrayList();
        while (i2 > 0) {
            BinaryFunctions.readAndVerifyBytes(inputStream, new byte[]{56, 66, 73, 77}, "Not a Valid PSD File");
            int i3 = BinaryFunctions.read2Bytes("ID", inputStream, "Not a Valid PSD File", getByteOrder());
            byte b = BinaryFunctions.readByte("NameLength", inputStream, "Not a Valid PSD File");
            byte[] bytes = BinaryFunctions.readBytes("NameData", inputStream, b, "Not a Valid PSD File");
            int i4 = (((i2 - 4) - 2) - 1) - b;
            if ((b + 1) % 2 != 0) {
                BinaryFunctions.readByte("NameDiscard", inputStream, "Not a Valid PSD File");
                i4--;
            }
            int i5 = BinaryFunctions.read4Bytes("Size", inputStream, "Not a Valid PSD File", getByteOrder());
            byte[] bytes2 = BinaryFunctions.readBytes("Data", inputStream, i5, "Not a Valid PSD File");
            i2 = (i4 - 4) - i5;
            if (i5 % 2 != 0) {
                BinaryFunctions.readByte("DataDiscard", inputStream, "Not a Valid PSD File");
                i2--;
            }
            if (keepImageResourceBlock(i3, iArr)) {
                arrayList.add(new ImageResourceBlock(i3, bytes, bytes2));
                if (i >= 0 && arrayList.size() >= i) {
                    break;
                }
            }
        }
        return arrayList;
    }
}
