package com.ss.android.socialbase.appdownloader.util.parser.zip;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.zip.CRC32;
import java.util.zip.Deflater;
import java.util.zip.ZipException;

/* loaded from: classes49.dex */
public class ZipOutputStream extends FilterOutputStream {
    public static final String DEFAULT_ENCODING = null;
    public static final int EFS_FLAG = 2048;
    public byte[] buf;
    public final Calendar calendarInstance;
    public long cdLength;
    public long cdOffset;
    public String comment;
    public final CRC32 crc;
    public UnicodeExtraFieldPolicy createUnicodeExtraFields;
    public final Deflater def;
    public String encoding;
    public final List<ZipEntry> entries;
    public CurrentEntry entry;
    public boolean fallbackToUTF8;
    public boolean finished;
    public boolean hasCompressionLevelChanged;
    public boolean hasUsedZip64;
    public int level;
    public int method;
    public final Map<ZipEntry, Long> offsets;
    public final byte[] oneByte;
    public final RandomAccessFile raf;
    public boolean useUTF8Flag;
    public long written;
    public Zip64Mode zip64Mode;
    public ZipEncoding zipEncoding;
    public static final byte[] EMPTY = new byte[0];
    public static final byte[] ZERO = {0, 0};
    public static final byte[] LZERO = {0, 0, 0, 0};
    public static final byte[] ONE = ZipLong.getBytes(1);
    public static final byte[] LFH_SIG = ZipLong.LFH_SIG.getBytes();
    public static final byte[] DD_SIG = ZipLong.DD_SIG.getBytes();
    public static final byte[] CFH_SIG = ZipLong.CFH_SIG.getBytes();
    public static final byte[] EOCD_SIG = ZipLong.getBytes(101010256);
    public static final byte[] ZIP64_EOCD_SIG = ZipLong.getBytes(101075792);
    public static final byte[] ZIP64_EOCD_LOC_SIG = ZipLong.getBytes(117853008);

    public static final class UnicodeExtraFieldPolicy {
        public static final UnicodeExtraFieldPolicy ALWAYS = new UnicodeExtraFieldPolicy("always");
        public static final UnicodeExtraFieldPolicy NEVER = new UnicodeExtraFieldPolicy("never");
        public static final UnicodeExtraFieldPolicy NOT_ENCODEABLE = new UnicodeExtraFieldPolicy("not encodeable");
        public final String name;

        public String toString() {
            return this.name;
        }

        public UnicodeExtraFieldPolicy(String str) {
            this.name = str;
        }
    }

    public String getEncoding() {
        return this.encoding;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        OutputStream outputStream = ((FilterOutputStream) this).out;
        if (outputStream != null) {
            outputStream.flush();
        }
    }

    public boolean isSeekable() {
        if (this.raf != null) {
            return true;
        }
        return false;
    }

    private void deflateUntilInputIsNeeded() throws IOException {
        while (!this.def.needsInput()) {
            deflate();
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.finished) {
            finish();
        }
        destroy();
    }

    public void destroy() throws IOException {
        RandomAccessFile randomAccessFile = this.raf;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
        OutputStream outputStream = ((FilterOutputStream) this).out;
        if (outputStream != null) {
            outputStream.close();
        }
    }

    private void flushDeflater() throws IOException {
        if (this.entry.entry.getMethod() == 8) {
            this.def.finish();
            while (!this.def.finished()) {
                deflate();
            }
        }
    }

    public final void deflate() throws IOException {
        Deflater deflater = this.def;
        byte[] bArr = this.buf;
        int iDeflate = deflater.deflate(bArr, 0, bArr.length);
        if (iDeflate > 0) {
            writeCounted(this.buf, 0, iDeflate);
        }
    }

    private void preClose() throws IOException {
        if (!this.finished) {
            CurrentEntry currentEntry = this.entry;
            if (currentEntry != null) {
                if (!currentEntry.hasWritten) {
                    write(EMPTY, 0, 0);
                    return;
                }
                return;
            }
            throw new IOException("No current entry to close");
        }
        throw new IOException("Stream has already been finished");
    }

    private void writeCentralDirectoryInChunks() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(70000);
        Iterator<ZipEntry> it = this.entries.iterator();
        while (true) {
            int i = 0;
            while (it.hasNext()) {
                byteArrayOutputStream.write(createCentralFileHeader(it.next()));
                i++;
                if (i > 1000) {
                    break;
                }
            }
            writeCounted(byteArrayOutputStream.toByteArray());
            return;
            writeCounted(byteArrayOutputStream.toByteArray());
            byteArrayOutputStream.reset();
        }
    }

    public void closeEntry() throws IOException {
        preClose();
        flushDeflater();
        Zip64Mode effectiveZip64Mode = getEffectiveZip64Mode(this.entry.entry);
        long j = this.written - this.entry.dataStart;
        long value = this.crc.getValue();
        this.crc.reset();
        closeEntry(handleSizesAndCrc(j, value, effectiveZip64Mode));
    }

    public void finish() throws IOException {
        if (!this.finished) {
            if (this.entry != null) {
                closeEntry();
            }
            this.cdOffset = this.written;
            writeCentralDirectoryInChunks();
            this.cdLength = this.written - this.cdOffset;
            writeZip64CentralDirectory();
            writeCentralDirectoryEnd();
            this.offsets.clear();
            this.entries.clear();
            this.def.end();
            this.finished = true;
            return;
        }
        throw new IOException("This archive has already been finished");
    }

    public void writeCentralDirectoryEnd() throws IOException {
        writeCounted(EOCD_SIG);
        byte[] bArr = ZERO;
        writeCounted(bArr);
        writeCounted(bArr);
        int size = this.entries.size();
        if (size > 65535 && this.zip64Mode == Zip64Mode.Never) {
            throw new Zip64RequiredException("archive contains more than 65535 entries.");
        }
        if (this.cdOffset > 4294967295L && this.zip64Mode == Zip64Mode.Never) {
            throw new Zip64RequiredException("archive's size exceeds the limit of 4GByte.");
        }
        byte[] bytes = ZipShort.getBytes(Math.min(size, 65535));
        writeCounted(bytes);
        writeCounted(bytes);
        writeCounted(ZipLong.getBytes(Math.min(this.cdLength, 4294967295L)));
        writeCounted(ZipLong.getBytes(Math.min(this.cdOffset, 4294967295L)));
        ByteBuffer byteBufferEncode = this.zipEncoding.encode(this.comment);
        int iLimit = byteBufferEncode.limit() - byteBufferEncode.position();
        writeCounted(ZipShort.getBytes(iLimit));
        writeCounted(byteBufferEncode.array(), byteBufferEncode.arrayOffset(), iLimit);
    }

    public void writeZip64CentralDirectory() throws IOException {
        if (this.zip64Mode == Zip64Mode.Never) {
            return;
        }
        if (!this.hasUsedZip64 && (this.cdOffset >= 4294967295L || this.cdLength >= 4294967295L || this.entries.size() >= 65535)) {
            this.hasUsedZip64 = true;
        }
        if (!this.hasUsedZip64) {
            return;
        }
        long j = this.written;
        writeOut(ZIP64_EOCD_SIG);
        writeOut(ZipEightByteInteger.getBytes(44L));
        writeOut(ZipShort.getBytes(45));
        writeOut(ZipShort.getBytes(45));
        byte[] bArr = LZERO;
        writeOut(bArr);
        writeOut(bArr);
        byte[] bytes = ZipEightByteInteger.getBytes(this.entries.size());
        writeOut(bytes);
        writeOut(bytes);
        writeOut(ZipEightByteInteger.getBytes(this.cdLength));
        writeOut(ZipEightByteInteger.getBytes(this.cdOffset));
        writeOut(ZIP64_EOCD_LOC_SIG);
        writeOut(bArr);
        writeOut(ZipEightByteInteger.getBytes(j));
        writeOut(ONE);
    }

    public void setComment(String str) {
        this.comment = str;
    }

    public void setCreateUnicodeExtraFields(UnicodeExtraFieldPolicy unicodeExtraFieldPolicy) {
        this.createUnicodeExtraFields = unicodeExtraFieldPolicy;
    }

    public void setFallbackToUTF8(boolean z) {
        this.fallbackToUTF8 = z;
    }

    public void setMethod(int i) {
        this.method = i;
    }

    public void setUseZip64(Zip64Mode zip64Mode) {
        this.zip64Mode = zip64Mode;
    }

    public static final class CurrentEntry {
        public long bytesRead;
        public boolean causedUseOfZip64;
        public long dataStart;
        public final ZipEntry entry;
        public boolean hasWritten;
        public long localDataStart;

        public CurrentEntry(ZipEntry zipEntry) {
            this.entry = zipEntry;
        }
    }

    public static long adjustToLong(int i) {
        return ZipUtil.adjustToLong(i);
    }

    public static byte[] toDosTime(long j) {
        return ZipUtil.toDosTime(j);
    }

    private void writeCounted(byte[] bArr) throws IOException {
        writeCounted(bArr, 0, bArr.length);
    }

    public boolean canWriteEntryData(ZipEntry zipEntry) {
        return ZipUtil.canHandleEntryData(zipEntry);
    }

    public void writeCentralFileHeader(ZipEntry zipEntry) throws IOException {
        writeCounted(createCentralFileHeader(zipEntry));
    }

    public final void writeOut(byte[] bArr) throws IOException {
        writeOut(bArr, 0, bArr.length);
    }

    private ByteBuffer getName(ZipEntry zipEntry) {
        return getEntryEncoding(zipEntry).encode(zipEntry.getName());
    }

    private boolean hasZip64Extra(ZipEntry zipEntry) {
        if (zipEntry.getExtraField(Zip64ExtendedInformationExtraField.HEADER_ID) != null) {
            return true;
        }
        return false;
    }

    private boolean isDeflatedToOutputStream(int i) {
        if (i == 8 && this.raf == null) {
            return true;
        }
        return false;
    }

    public static ZipLong toDosTime(Date date) {
        return ZipUtil.toDosTime(date);
    }

    public void setUseLanguageEncodingFlag(boolean z) {
        boolean z2;
        if (z && ZipEncodingHelper.isUTF8(this.encoding)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.useUTF8Flag = z2;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.oneByte;
        bArr[0] = (byte) (i & 255);
        write(bArr, 0, 1);
    }

    private boolean checkIfNeedsZip64(Zip64Mode zip64Mode) throws Zip64RequiredException {
        boolean zIsZip64Required = isZip64Required(this.entry.entry, zip64Mode);
        if (zIsZip64Required && zip64Mode == Zip64Mode.Never) {
            throw new Zip64RequiredException(Zip64RequiredException.getEntryTooBigMessage(this.entry.entry));
        }
        return zIsZip64Required;
    }

    private void closeEntry(boolean z) throws IOException {
        if (this.raf != null) {
            rewriteSizesAndCrc(z);
        }
        writeDataDescriptor(this.entry.entry);
        this.entry = null;
    }

    private ZipEncoding getEntryEncoding(ZipEntry zipEntry) {
        if (!this.zipEncoding.canEncode(zipEntry.getName()) && this.fallbackToUTF8) {
            return ZipEncodingHelper.UTF8_ZIP_ENCODING;
        }
        return this.zipEncoding;
    }

    private Zip64ExtendedInformationExtraField getZip64Extra(ZipEntry zipEntry) {
        CurrentEntry currentEntry = this.entry;
        if (currentEntry != null) {
            currentEntry.causedUseOfZip64 = !this.hasUsedZip64;
        }
        this.hasUsedZip64 = true;
        Zip64ExtendedInformationExtraField zip64ExtendedInformationExtraField = (Zip64ExtendedInformationExtraField) zipEntry.getExtraField(Zip64ExtendedInformationExtraField.HEADER_ID);
        if (zip64ExtendedInformationExtraField == null) {
            zip64ExtendedInformationExtraField = new Zip64ExtendedInformationExtraField();
        }
        zipEntry.addAsFirstExtraField(zip64ExtendedInformationExtraField);
        return zip64ExtendedInformationExtraField;
    }

    private boolean isTooLageForZip32(ZipEntry zipEntry) {
        if (zipEntry.getSize() < 4294967295L && zipEntry.getCompressedSize() < 4294967295L) {
            return false;
        }
        return true;
    }

    private void setDefaults(ZipEntry zipEntry) {
        if (zipEntry.getMethod() == -1) {
            zipEntry.setMethod(this.method);
        }
        if (zipEntry.getTime() == -1) {
            zipEntry.setTime(System.currentTimeMillis());
        }
    }

    public void setEncoding(String str) {
        this.encoding = str;
        this.zipEncoding = ZipEncodingHelper.getZipEncoding(str);
        if (this.useUTF8Flag && !ZipEncodingHelper.isUTF8(str)) {
            this.useUTF8Flag = false;
        }
    }

    private Zip64Mode getEffectiveZip64Mode(ZipEntry zipEntry) {
        if (this.zip64Mode == Zip64Mode.AsNeeded && this.raf == null && zipEntry.getMethod() == 8 && zipEntry.getSize() == -1) {
            return Zip64Mode.Never;
        }
        return this.zip64Mode;
    }

    public void setLevel(int i) {
        if (i >= -1 && i <= 9) {
            if (this.level == i) {
                return;
            }
            this.hasCompressionLevelChanged = true;
            this.level = i;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid compression level: ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public void writeLocalFileHeader(ZipEntry zipEntry) throws IOException {
        boolean zCanEncode = this.zipEncoding.canEncode(zipEntry.getName());
        ByteBuffer name = getName(zipEntry);
        if (this.createUnicodeExtraFields != UnicodeExtraFieldPolicy.NEVER) {
            addUnicodeExtraFields(zipEntry, zCanEncode, name);
        }
        byte[] bArrCreateLocalFileHeader = createLocalFileHeader(zipEntry, name, zCanEncode);
        long j = this.written;
        this.offsets.put(zipEntry, Long.valueOf(j));
        this.entry.localDataStart = j + 14;
        writeCounted(bArrCreateLocalFileHeader);
        this.entry.dataStart = this.written;
    }

    public ZipOutputStream(OutputStream outputStream) {
        super(outputStream);
        this.comment = "";
        this.level = -1;
        this.method = 8;
        this.entries = new LinkedList();
        this.crc = new CRC32();
        this.written = 0L;
        this.cdOffset = 0L;
        this.cdLength = 0L;
        this.offsets = new HashMap();
        this.encoding = null;
        this.zipEncoding = ZipEncodingHelper.getZipEncoding(DEFAULT_ENCODING);
        this.def = new Deflater(this.level, true);
        this.buf = new byte[512];
        this.useUTF8Flag = true;
        this.fallbackToUTF8 = false;
        this.createUnicodeExtraFields = UnicodeExtraFieldPolicy.NEVER;
        this.hasUsedZip64 = false;
        this.zip64Mode = Zip64Mode.AsNeeded;
        this.calendarInstance = Calendar.getInstance();
        this.oneByte = new byte[1];
        this.raf = null;
    }

    private byte[] createCentralFileHeader(ZipEntry zipEntry) throws Zip64RequiredException {
        boolean z;
        long jLongValue = this.offsets.get(zipEntry).longValue();
        if (!hasZip64Extra(zipEntry) && zipEntry.getCompressedSize() < 4294967295L && zipEntry.getSize() < 4294967295L && jLongValue < 4294967295L && this.zip64Mode != Zip64Mode.Always) {
            z = false;
        } else {
            z = true;
        }
        if (z && this.zip64Mode == Zip64Mode.Never) {
            throw new Zip64RequiredException("archive's size exceeds the limit of 4GByte.");
        }
        handleZip64Extra(zipEntry, jLongValue, z);
        return createCentralFileHeader(zipEntry, getName(zipEntry), jLongValue, z);
    }

    private void validateSizeInformation(Zip64Mode zip64Mode) throws ZipException {
        if (this.entry.entry.getMethod() == 0 && this.raf == null) {
            if (this.entry.entry.getSize() != -1) {
                if (this.entry.entry.getCrc() != -1) {
                    ZipEntry zipEntry = this.entry.entry;
                    zipEntry.setCompressedSize(zipEntry.getSize());
                } else {
                    throw new ZipException("crc checksum is required for STORED method when not writing to a file");
                }
            } else {
                throw new ZipException("uncompressed size is required for STORED method when not writing to a file");
            }
        }
        if ((this.entry.entry.getSize() >= 4294967295L || this.entry.entry.getCompressedSize() >= 4294967295L) && zip64Mode == Zip64Mode.Never) {
            throw new Zip64RequiredException(Zip64RequiredException.getEntryTooBigMessage(this.entry.entry));
        }
    }

    public byte[] getBytes(String str) throws ZipException {
        try {
            ByteBuffer byteBufferEncode = ZipEncodingHelper.getZipEncoding(this.encoding).encode(str);
            int iLimit = byteBufferEncode.limit();
            byte[] bArr = new byte[iLimit];
            System.arraycopy(byteBufferEncode.array(), byteBufferEncode.arrayOffset(), bArr, 0, iLimit);
            return bArr;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.par.z.zip1", "gbyt1", "java/io/IOException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to encode name: ");
            sb.append(e.getMessage());
            throw new ZipException(StringBuilderCache.release(sb));
        }
    }

    public void writeDataDescriptor(ZipEntry zipEntry) throws IOException {
        if (zipEntry.getMethod() == 8 && this.raf == null) {
            writeCounted(DD_SIG);
            writeCounted(ZipLong.getBytes(zipEntry.getCrc()));
            if (!hasZip64Extra(zipEntry)) {
                writeCounted(ZipLong.getBytes(zipEntry.getCompressedSize()));
                writeCounted(ZipLong.getBytes(zipEntry.getSize()));
            } else {
                writeCounted(ZipEightByteInteger.getBytes(zipEntry.getCompressedSize()));
                writeCounted(ZipEightByteInteger.getBytes(zipEntry.getSize()));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZipOutputStream(File file) throws IOException {
        RandomAccessFile randomAccessFile;
        super(null);
        RandomAccessFile randomAccessFile2 = null;
        this.comment = "";
        this.level = -1;
        this.method = 8;
        this.entries = new LinkedList();
        this.crc = new CRC32();
        this.written = 0L;
        this.cdOffset = 0L;
        this.cdLength = 0L;
        this.offsets = new HashMap();
        this.encoding = null;
        this.zipEncoding = ZipEncodingHelper.getZipEncoding(DEFAULT_ENCODING);
        this.def = new Deflater(this.level, true);
        this.buf = new byte[512];
        this.useUTF8Flag = true;
        this.fallbackToUTF8 = false;
        this.createUnicodeExtraFields = UnicodeExtraFieldPolicy.NEVER;
        this.hasUsedZip64 = false;
        this.zip64Mode = Zip64Mode.AsNeeded;
        this.calendarInstance = Calendar.getInstance();
        this.oneByte = new byte[1];
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
        } catch (IOException e) {
            e = e;
            randomAccessFile = null;
        }
        try {
            randomAccessFile.setLength(0L);
        } catch (IOException e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.par.z.zip1", "<i", "java/io/IOException", ProfileManager.VERSION);
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.close();
                } catch (IOException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.soc26.app16.uti.par.z.zip1", "<i", "java/io/IOException", ProfileManager.VERSION);
                }
            } else {
                randomAccessFile2 = randomAccessFile;
            }
            ((FilterOutputStream) this).out = Files.newOutputStream(file.toPath(), new OpenOption[0]);
            randomAccessFile = randomAccessFile2;
            this.raf = randomAccessFile;
        }
        this.raf = randomAccessFile;
    }

    private void rewriteSizesAndCrc(boolean z) throws IOException {
        long filePointer = this.raf.getFilePointer();
        this.raf.seek(this.entry.localDataStart);
        writeOut(ZipLong.getBytes(this.entry.entry.getCrc()));
        if (hasZip64Extra(this.entry.entry) && z) {
            ZipLong zipLong = ZipLong.ZIP64_MAGIC;
            writeOut(zipLong.getBytes());
            writeOut(zipLong.getBytes());
        } else {
            writeOut(ZipLong.getBytes(this.entry.entry.getCompressedSize()));
            writeOut(ZipLong.getBytes(this.entry.entry.getSize()));
        }
        if (hasZip64Extra(this.entry.entry)) {
            this.raf.seek(this.entry.localDataStart + 12 + 4 + getName(r0.entry).limit() + 4);
            writeOut(ZipEightByteInteger.getBytes(this.entry.entry.getSize()));
            writeOut(ZipEightByteInteger.getBytes(this.entry.entry.getCompressedSize()));
            if (!z) {
                this.raf.seek(this.entry.localDataStart - 10);
                writeOut(ZipShort.getBytes(10));
                this.entry.entry.removeExtraField(Zip64ExtendedInformationExtraField.HEADER_ID);
                this.entry.entry.setExtra();
                if (this.entry.causedUseOfZip64) {
                    this.hasUsedZip64 = false;
                }
            }
        }
        this.raf.seek(filePointer);
    }

    public void putNextEntry(ZipEntry zipEntry) throws IOException {
        if (!this.finished) {
            if (this.entry != null) {
                closeEntry();
            }
            CurrentEntry currentEntry = new CurrentEntry(zipEntry);
            this.entry = currentEntry;
            this.entries.add(currentEntry.entry);
            setDefaults(this.entry.entry);
            Zip64Mode effectiveZip64Mode = getEffectiveZip64Mode(this.entry.entry);
            validateSizeInformation(effectiveZip64Mode);
            if (shouldAddZip64Extra(this.entry.entry, effectiveZip64Mode)) {
                Zip64ExtendedInformationExtraField zip64Extra = getZip64Extra(this.entry.entry);
                ZipEightByteInteger zipEightByteInteger = ZipEightByteInteger.ZERO;
                if (this.entry.entry.getMethod() == 0 && this.entry.entry.getSize() != -1) {
                    zipEightByteInteger = new ZipEightByteInteger(this.entry.entry.getSize());
                }
                zip64Extra.setSize(zipEightByteInteger);
                zip64Extra.setCompressedSize(zipEightByteInteger);
                this.entry.entry.setExtra();
            }
            if (this.entry.entry.getMethod() == 8 && this.hasCompressionLevelChanged) {
                this.def.setLevel(this.level);
                this.hasCompressionLevelChanged = false;
            }
            writeLocalFileHeader(this.entry.entry);
            return;
        }
        throw new IOException("Stream has already been finished");
    }

    private boolean isZip64Required(ZipEntry zipEntry, Zip64Mode zip64Mode) {
        if (zip64Mode != Zip64Mode.Always && !isTooLageForZip32(zipEntry)) {
            return false;
        }
        return true;
    }

    private GeneralPurposeBit getGeneralPurposeBits(int i, boolean z) {
        boolean z2;
        GeneralPurposeBit generalPurposeBit = new GeneralPurposeBit();
        if (!this.useUTF8Flag && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        generalPurposeBit.useUTF8ForNames(z2);
        if (isDeflatedToOutputStream(i)) {
            generalPurposeBit.useDataDescriptor(true);
        }
        return generalPurposeBit;
    }

    private int versionNeededToExtract(int i, boolean z) {
        if (z) {
            return 45;
        }
        if (isDeflatedToOutputStream(i)) {
            return 20;
        }
        return 10;
    }

    private boolean shouldAddZip64Extra(ZipEntry zipEntry, Zip64Mode zip64Mode) {
        if (zip64Mode != Zip64Mode.Always && zipEntry.getSize() < 4294967295L && zipEntry.getCompressedSize() < 4294967295L) {
            if (zipEntry.getSize() == -1 && this.raf != null && zip64Mode != Zip64Mode.Never) {
                return true;
            }
            return false;
        }
        return true;
    }

    private void writeCounted(byte[] bArr, int i, int i2) throws IOException {
        writeOut(bArr, i, i2);
        this.written += i2;
    }

    public final void writeOut(byte[] bArr, int i, int i2) throws IOException {
        RandomAccessFile randomAccessFile = this.raf;
        if (randomAccessFile != null) {
            randomAccessFile.write(bArr, i, i2);
        } else {
            ((FilterOutputStream) this).out.write(bArr, i, i2);
        }
    }

    private void writeDeflated(byte[] bArr, int i, int i2) throws IOException {
        if (i2 > 0 && !this.def.finished()) {
            this.entry.bytesRead += i2;
            if (i2 <= 8192) {
                this.def.setInput(bArr, i, i2);
                deflateUntilInputIsNeeded();
                return;
            }
            int i3 = i2 / 8192;
            for (int i4 = 0; i4 < i3; i4++) {
                this.def.setInput(bArr, (i4 * 8192) + i, 8192);
                deflateUntilInputIsNeeded();
            }
            int i5 = i3 * 8192;
            if (i5 >= i2) {
                return;
            }
            this.def.setInput(bArr, i + i5, i2 - i5);
            deflateUntilInputIsNeeded();
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        CurrentEntry currentEntry = this.entry;
        if (currentEntry != null) {
            ZipUtil.checkRequestedFeatures(currentEntry.entry);
            CurrentEntry currentEntry2 = this.entry;
            currentEntry2.hasWritten = true;
            if (currentEntry2.entry.getMethod() == 8) {
                writeDeflated(bArr, i, i2);
            } else {
                writeCounted(bArr, i, i2);
            }
            this.crc.update(bArr, i, i2);
            return;
        }
        throw new IllegalStateException("No current entry");
    }

    private void addUnicodeExtraFields(ZipEntry zipEntry, boolean z, ByteBuffer byteBuffer) {
        UnicodeExtraFieldPolicy unicodeExtraFieldPolicy = this.createUnicodeExtraFields;
        UnicodeExtraFieldPolicy unicodeExtraFieldPolicy2 = UnicodeExtraFieldPolicy.ALWAYS;
        if (unicodeExtraFieldPolicy == unicodeExtraFieldPolicy2 || !z) {
            zipEntry.addExtraField(new UnicodePathExtraField(zipEntry.getName(), byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit() - byteBuffer.position()));
        }
        String comment = zipEntry.getComment();
        if (comment != null && !comment.isEmpty()) {
            if (this.createUnicodeExtraFields == unicodeExtraFieldPolicy2 || !this.zipEncoding.canEncode(comment)) {
                ByteBuffer byteBufferEncode = getEntryEncoding(zipEntry).encode(comment);
                zipEntry.addExtraField(new UnicodeCommentExtraField(comment, byteBufferEncode.array(), byteBufferEncode.arrayOffset(), byteBufferEncode.limit() - byteBufferEncode.position()));
            }
        }
    }

    private void handleZip64Extra(ZipEntry zipEntry, long j, boolean z) {
        if (z) {
            Zip64ExtendedInformationExtraField zip64Extra = getZip64Extra(zipEntry);
            if (zipEntry.getCompressedSize() < 4294967295L && zipEntry.getSize() < 4294967295L && this.zip64Mode != Zip64Mode.Always) {
                zip64Extra.setCompressedSize(null);
                zip64Extra.setSize(null);
            } else {
                zip64Extra.setCompressedSize(new ZipEightByteInteger(zipEntry.getCompressedSize()));
                zip64Extra.setSize(new ZipEightByteInteger(zipEntry.getSize()));
            }
            if (j >= 4294967295L || this.zip64Mode == Zip64Mode.Always) {
                zip64Extra.setRelativeHeaderOffset(new ZipEightByteInteger(j));
            }
            zipEntry.setExtra();
        }
    }

    private byte[] createLocalFileHeader(ZipEntry zipEntry, ByteBuffer byteBuffer, boolean z) {
        boolean z2;
        byte[] localFileDataExtra = zipEntry.getLocalFileDataExtra();
        int iLimit = byteBuffer.limit() - byteBuffer.position();
        int i = iLimit + 30;
        byte[] bArr = new byte[localFileDataExtra.length + i];
        System.arraycopy(LFH_SIG, 0, bArr, 0, 4);
        int method = zipEntry.getMethod();
        ZipShort.putShort(versionNeededToExtract(method, hasZip64Extra(zipEntry)), bArr, 4);
        if (!z && this.fallbackToUTF8) {
            z2 = true;
        } else {
            z2 = false;
        }
        getGeneralPurposeBits(method, z2).encode(bArr, 6);
        ZipShort.putShort(method, bArr, 8);
        ZipUtil.toDosTime(this.calendarInstance, zipEntry.getTime(), bArr, 10);
        if (method != 8 && this.raf == null) {
            ZipLong.putLong(zipEntry.getCrc(), bArr, 14);
        } else {
            System.arraycopy(LZERO, 0, bArr, 14, 4);
        }
        if (hasZip64Extra(this.entry.entry)) {
            ZipLong zipLong = ZipLong.ZIP64_MAGIC;
            zipLong.putLong(bArr, 18);
            zipLong.putLong(bArr, 22);
        } else if (method != 8 && this.raf == null) {
            ZipLong.putLong(zipEntry.getSize(), bArr, 18);
            ZipLong.putLong(zipEntry.getSize(), bArr, 22);
        } else {
            byte[] bArr2 = LZERO;
            System.arraycopy(bArr2, 0, bArr, 18, 4);
            System.arraycopy(bArr2, 0, bArr, 22, 4);
        }
        ZipShort.putShort(iLimit, bArr, 26);
        ZipShort.putShort(localFileDataExtra.length, bArr, 28);
        System.arraycopy(byteBuffer.array(), byteBuffer.arrayOffset(), bArr, 30, iLimit);
        System.arraycopy(localFileDataExtra, 0, bArr, i, localFileDataExtra.length);
        return bArr;
    }

    private boolean handleSizesAndCrc(long j, long j2, Zip64Mode zip64Mode) throws ZipException {
        if (this.entry.entry.getMethod() == 8) {
            CurrentEntry currentEntry = this.entry;
            currentEntry.entry.setSize(currentEntry.bytesRead);
            this.entry.entry.setCompressedSize(j);
            this.entry.entry.setCrc(j2);
            this.def.reset();
        } else if (this.raf == null) {
            if (this.entry.entry.getCrc() == j2) {
                if (this.entry.entry.getSize() != j) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bad size for entry ");
                    sb.append(this.entry.entry.getName());
                    sb.append(": ");
                    sb.append(this.entry.entry.getSize());
                    sb.append(" instead of ");
                    sb.append(j);
                    throw new ZipException(StringBuilderCache.release(sb));
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("bad CRC checksum for entry ");
                sb2.append(this.entry.entry.getName());
                sb2.append(": ");
                sb2.append(Long.toHexString(this.entry.entry.getCrc()));
                sb2.append(" instead of ");
                sb2.append(Long.toHexString(j2));
                throw new ZipException(StringBuilderCache.release(sb2));
            }
        } else {
            this.entry.entry.setSize(j);
            this.entry.entry.setCompressedSize(j);
            this.entry.entry.setCrc(j2);
        }
        return checkIfNeedsZip64(zip64Mode);
    }

    private byte[] createCentralFileHeader(ZipEntry zipEntry, ByteBuffer byteBuffer, long j, boolean z) {
        int i;
        boolean z2;
        byte[] centralDirectoryExtra = zipEntry.getCentralDirectoryExtra();
        String comment = zipEntry.getComment();
        if (comment == null) {
            comment = "";
        }
        ByteBuffer byteBufferEncode = getEntryEncoding(zipEntry).encode(comment);
        int iLimit = byteBuffer.limit() - byteBuffer.position();
        int iLimit2 = byteBufferEncode.limit() - byteBufferEncode.position();
        int i2 = iLimit + 46;
        byte[] bArr = new byte[centralDirectoryExtra.length + i2 + iLimit2];
        System.arraycopy(CFH_SIG, 0, bArr, 0, 4);
        int platform = zipEntry.getPlatform() << 8;
        if (!this.hasUsedZip64) {
            i = 20;
        } else {
            i = 45;
        }
        ZipShort.putShort(platform | i, bArr, 4);
        int method = zipEntry.getMethod();
        boolean zCanEncode = this.zipEncoding.canEncode(zipEntry.getName());
        ZipShort.putShort(versionNeededToExtract(method, z), bArr, 6);
        if (!zCanEncode && this.fallbackToUTF8) {
            z2 = true;
        } else {
            z2 = false;
        }
        getGeneralPurposeBits(method, z2).encode(bArr, 8);
        ZipShort.putShort(method, bArr, 10);
        ZipUtil.toDosTime(this.calendarInstance, zipEntry.getTime(), bArr, 12);
        ZipLong.putLong(zipEntry.getCrc(), bArr, 16);
        if (zipEntry.getCompressedSize() < 4294967295L && zipEntry.getSize() < 4294967295L && this.zip64Mode != Zip64Mode.Always) {
            ZipLong.putLong(zipEntry.getCompressedSize(), bArr, 20);
            ZipLong.putLong(zipEntry.getSize(), bArr, 24);
        } else {
            ZipLong zipLong = ZipLong.ZIP64_MAGIC;
            zipLong.putLong(bArr, 20);
            zipLong.putLong(bArr, 24);
        }
        ZipShort.putShort(iLimit, bArr, 28);
        ZipShort.putShort(centralDirectoryExtra.length, bArr, 30);
        ZipShort.putShort(iLimit2, bArr, 32);
        System.arraycopy(ZERO, 0, bArr, 34, 2);
        ZipShort.putShort(zipEntry.getInternalAttributes(), bArr, 36);
        ZipLong.putLong(zipEntry.getExternalAttributes(), bArr, 38);
        if (j < 4294967295L && this.zip64Mode != Zip64Mode.Always) {
            ZipLong.putLong(Math.min(j, 4294967295L), bArr, 42);
        } else {
            ZipLong.putLong(4294967295L, bArr, 42);
        }
        System.arraycopy(byteBuffer.array(), byteBuffer.arrayOffset(), bArr, 46, iLimit);
        System.arraycopy(centralDirectoryExtra, 0, bArr, i2, centralDirectoryExtra.length);
        System.arraycopy(byteBufferEncode.array(), byteBufferEncode.arrayOffset(), bArr, i2 + centralDirectoryExtra.length, iLimit2);
        return bArr;
    }
}
