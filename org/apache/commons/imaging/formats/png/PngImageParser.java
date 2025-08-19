package org.apache.commons.imaging.formats.png;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.commons.imaging.ImageFormat;
import org.apache.commons.imaging.ImageFormats;
import org.apache.commons.imaging.ImageParser;
import org.apache.commons.imaging.ImageReadException;
import org.apache.commons.imaging.common.BinaryFunctions;
import org.apache.commons.imaging.common.bytesource.ByteSource;
import org.apache.commons.imaging.formats.png.chunks.PngChunk;
import org.apache.commons.imaging.formats.png.chunks.PngChunkGama;
import org.apache.commons.imaging.formats.png.chunks.PngChunkIccp;
import org.apache.commons.imaging.formats.png.chunks.PngChunkIdat;
import org.apache.commons.imaging.formats.png.chunks.PngChunkIhdr;
import org.apache.commons.imaging.formats.png.chunks.PngChunkItxt;
import org.apache.commons.imaging.formats.png.chunks.PngChunkPhys;
import org.apache.commons.imaging.formats.png.chunks.PngChunkPlte;
import org.apache.commons.imaging.formats.png.chunks.PngChunkScal;
import org.apache.commons.imaging.formats.png.chunks.PngChunkText;
import org.apache.commons.imaging.formats.png.chunks.PngChunkZtxt;

/* loaded from: classes41.dex */
public class PngImageParser extends ImageParser {
    public static final Logger LOGGER = Logger.getLogger(PngImageParser.class.getName());
    public static final String[] ACCEPTED_EXTENSIONS = {".png"};

    @Override // org.apache.commons.imaging.ImageParser
    public String[] getAcceptedExtensions() {
        return (String[]) ACCEPTED_EXTENSIONS.clone();
    }

    @Override // org.apache.commons.imaging.ImageParser
    public ImageFormat[] getAcceptedTypes() {
        return new ImageFormat[]{ImageFormats.PNG};
    }

    public void readSignature(InputStream inputStream) throws IOException, ImageReadException {
        BinaryFunctions.readAndVerifyBytes(inputStream, PngConstants.PNG_SIGNATURE, "Not a Valid PNG Segment: Incorrect Signature");
    }

    private boolean keepChunk(int i, ChunkType[] chunkTypeArr) {
        if (chunkTypeArr == null) {
            return true;
        }
        for (ChunkType chunkType : chunkTypeArr) {
            if (chunkType.value == i) {
                return true;
            }
        }
        return false;
    }

    @Override // org.apache.commons.imaging.ImageParser
    public String getXmpXml(ByteSource byteSource, Map<String, Object> map) throws IOException, ImageReadException {
        List<PngChunk> chunks = readChunks(byteSource, new ChunkType[]{ChunkType.iTXt}, false);
        if (chunks == null || chunks.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<PngChunk> it = chunks.iterator();
        while (it.hasNext()) {
            PngChunkItxt pngChunkItxt = (PngChunkItxt) it.next();
            if (pngChunkItxt.getKeyword().equals("XML:com.adobe.xmp")) {
                arrayList.add(pngChunkItxt);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() <= 1) {
            return ((PngChunkItxt) arrayList.get(0)).getText();
        }
        throw new ImageReadException("PNG contains more than one XMP chunk.");
    }

    private List<PngChunk> readChunks(ByteSource byteSource, ChunkType[] chunkTypeArr, boolean z) throws IOException {
        InputStream inputStream = byteSource.getInputStream();
        try {
            readSignature(inputStream);
            List<PngChunk> chunks = readChunks(inputStream, chunkTypeArr, z);
            if (inputStream != null) {
                inputStream.close();
            }
            return chunks;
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

    private List<PngChunk> readChunks(InputStream inputStream, ChunkType[] chunkTypeArr, boolean z) throws IOException {
        int i;
        byte[] bytes;
        ArrayList arrayList = new ArrayList();
        do {
            int i2 = BinaryFunctions.read4Bytes("Length", inputStream, "Not a Valid PNG File", getByteOrder());
            i = BinaryFunctions.read4Bytes("ChunkType", inputStream, "Not a Valid PNG File", getByteOrder());
            Logger logger = LOGGER;
            Level level = Level.FINEST;
            if (logger.isLoggable(level)) {
                BinaryFunctions.printCharQuad("ChunkType", i);
                debugNumber("Length", i2, 4);
            }
            boolean zKeepChunk = keepChunk(i, chunkTypeArr);
            if (zKeepChunk) {
                bytes = BinaryFunctions.readBytes("Chunk Data", inputStream, i2, "Not a Valid PNG File: Couldn't read Chunk Data.");
            } else {
                BinaryFunctions.skipBytes(inputStream, i2, "Not a Valid PNG File");
                bytes = null;
            }
            if (logger.isLoggable(level) && bytes != null) {
                debugNumber("bytes", bytes.length, 4);
            }
            int i3 = BinaryFunctions.read4Bytes("CRC", inputStream, "Not a Valid PNG File", getByteOrder());
            if (zKeepChunk) {
                if (i == ChunkType.iCCP.value) {
                    arrayList.add(new PngChunkIccp(i2, i, i3, bytes));
                } else if (i == ChunkType.tEXt.value) {
                    arrayList.add(new PngChunkText(i2, i, i3, bytes));
                } else if (i == ChunkType.zTXt.value) {
                    arrayList.add(new PngChunkZtxt(i2, i, i3, bytes));
                } else if (i == ChunkType.IHDR.value) {
                    arrayList.add(new PngChunkIhdr(i2, i, i3, bytes));
                } else if (i == ChunkType.PLTE.value) {
                    arrayList.add(new PngChunkPlte(i2, i, i3, bytes));
                } else if (i == ChunkType.pHYs.value) {
                    arrayList.add(new PngChunkPhys(i2, i, i3, bytes));
                } else if (i == ChunkType.sCAL.value) {
                    arrayList.add(new PngChunkScal(i2, i, i3, bytes));
                } else if (i == ChunkType.IDAT.value) {
                    arrayList.add(new PngChunkIdat(i2, i, i3, bytes));
                } else if (i == ChunkType.gAMA.value) {
                    arrayList.add(new PngChunkGama(i2, i, i3, bytes));
                } else if (i == ChunkType.iTXt.value) {
                    arrayList.add(new PngChunkItxt(i2, i, i3, bytes));
                } else {
                    arrayList.add(new PngChunk(i2, i, i3, bytes));
                }
                if (z) {
                    return arrayList;
                }
            }
        } while (i != ChunkType.IEND.value);
        return arrayList;
    }
}
