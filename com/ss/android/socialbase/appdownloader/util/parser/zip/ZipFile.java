package com.ss.android.socialbase.appdownloader.util.parser.zip;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import java.util.zip.ZipException;

/* loaded from: classes49.dex */
public class ZipFile implements Closeable {
    public static final long CFH_SIG = ZipLong.getValue(ZipOutputStream.CFH_SIG);
    public final byte[] CFH_BUF;
    public final byte[] DWORD_BUF;
    public final Comparator<ZipEntry> OFFSET_COMPARATOR;
    public final byte[] SHORT_BUF;
    public final byte[] WORD_BUF;
    public final RandomAccessFile archive;
    public final String archiveName;
    public volatile boolean closed;
    public final String encoding;
    public final List<ZipEntry> entries;
    public final Map<String, LinkedList<ZipEntry>> nameMap;
    public final boolean useUnicodeExtraFields;
    public final ZipEncoding zipEncoding;

    public static class Entry extends ZipEntry {
        public final OffsetEntry offsetEntry;

        public OffsetEntry getOffsetEntry() {
            return this.offsetEntry;
        }

        @Override // com.ss.android.socialbase.appdownloader.util.parser.zip.ZipEntry, java.util.zip.ZipEntry
        public int hashCode() {
            return (super.hashCode() * 3) + ((int) (this.offsetEntry.headerOffset % 2147483647L));
        }

        public Entry(OffsetEntry offsetEntry) {
            this.offsetEntry = offsetEntry;
        }

        @Override // com.ss.android.socialbase.appdownloader.util.parser.zip.ZipEntry
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            OffsetEntry offsetEntry = this.offsetEntry;
            long j = offsetEntry.headerOffset;
            OffsetEntry offsetEntry2 = ((Entry) obj).offsetEntry;
            if (j != offsetEntry2.headerOffset || offsetEntry.dataOffset != offsetEntry2.dataOffset) {
                return false;
            }
            return true;
        }
    }

    public String getEncoding() {
        return this.encoding;
    }

    public String getName() {
        return this.archiveName;
    }

    public Enumeration<ZipEntry> getEntries() {
        return Collections.enumeration(this.entries);
    }

    public static final class OffsetEntry {
        public long dataOffset;
        public long headerOffset;

        public OffsetEntry() {
            this.headerOffset = -1L;
            this.dataOffset = -1L;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.closed = true;
        this.archive.close();
    }

    private void positionAtCentralDirectory32() throws IOException {
        skipBytes(16);
        this.archive.readFully(this.WORD_BUF);
        this.archive.seek(ZipLong.getValue(this.WORD_BUF));
    }

    private void positionAtEndOfCentralDirectoryRecord() throws ZipException {
        if (tryToLocateSignature(22L, 65557L, ZipOutputStream.EOCD_SIG)) {
        } else {
            throw new ZipException("archive is not a ZIP archive");
        }
    }

    private boolean startsWithLocalFileHeader() throws IOException {
        this.archive.seek(0L);
        this.archive.readFully(this.WORD_BUF);
        return Arrays.equals(this.WORD_BUF, ZipOutputStream.LFH_SIG);
    }

    public Enumeration<ZipEntry> getEntriesInPhysicalOrder() {
        Object[] array = this.entries.toArray(new ZipEntry[0]);
        Arrays.sort(array, this.OFFSET_COMPARATOR);
        return Collections.enumeration(Arrays.asList(array));
    }

    public class BoundedInputStream extends InputStream {
        public boolean addDummyByte;
        public long loc;
        public long remaining;

        public void addDummy() {
            this.addDummyByte = true;
        }

        @Override // java.io.InputStream
        public int read() {
            int i;
            long j = this.remaining;
            this.remaining = j - 1;
            if (j <= 0) {
                if (this.addDummyByte) {
                    this.addDummyByte = false;
                    return 0;
                }
                return -1;
            }
            synchronized (ZipFile.this.archive) {
                RandomAccessFile randomAccessFile = ZipFile.this.archive;
                long j2 = this.loc;
                this.loc = 1 + j2;
                randomAccessFile.seek(j2);
                i = ZipFile.this.archive.read();
            }
            return i;
        }

        public BoundedInputStream(long j, long j2) {
            this.remaining = j2;
            this.loc = j;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            int i3;
            long j = this.remaining;
            if (j <= 0) {
                if (this.addDummyByte) {
                    this.addDummyByte = false;
                    bArr[i] = 0;
                    return 1;
                }
                return -1;
            }
            if (i2 <= 0) {
                return 0;
            }
            if (i2 > j) {
                i2 = (int) j;
            }
            synchronized (ZipFile.this.archive) {
                ZipFile.this.archive.seek(this.loc);
                i3 = ZipFile.this.archive.read(bArr, i, i2);
            }
            if (i3 > 0) {
                long j2 = i3;
                this.loc += j2;
                this.remaining -= j2;
            }
            return i3;
        }
    }

    private void positionAtCentralDirectory() throws IOException {
        positionAtEndOfCentralDirectoryRecord();
        if (this.archive.getFilePointer() > 20) {
            RandomAccessFile randomAccessFile = this.archive;
            randomAccessFile.seek(randomAccessFile.getFilePointer() - 20);
            this.archive.readFully(this.WORD_BUF);
            if (!Arrays.equals(ZipOutputStream.ZIP64_EOCD_LOC_SIG, this.WORD_BUF)) {
                if (1 != 0) {
                    skipBytes(16);
                }
            } else {
                positionAtCentralDirectory64();
                return;
            }
        }
        positionAtCentralDirectory32();
    }

    public void finalize() throws Throwable {
        try {
            if (!this.closed) {
                System.err.printf("Cleaning up unclosed %s for archive %s%n", getClass().getSimpleName(), this.archiveName);
                close();
            }
        } finally {
            super.finalize();
        }
    }

    private Map<ZipEntry, NameAndComment> populateFromCentralDirectory() throws IOException {
        HashMap map = new HashMap();
        positionAtCentralDirectory();
        this.archive.readFully(this.WORD_BUF);
        long value = ZipLong.getValue(this.WORD_BUF);
        if (value != CFH_SIG && startsWithLocalFileHeader()) {
            throw new IOException("central directory is empty, can't expand corrupt archive.");
        }
        while (value == CFH_SIG) {
            readCentralDirectoryEntry(map);
            this.archive.readFully(this.WORD_BUF);
            value = ZipLong.getValue(this.WORD_BUF);
        }
        return map;
    }

    private void positionAtCentralDirectory64() throws IOException {
        skipBytes(4);
        this.archive.readFully(this.DWORD_BUF);
        this.archive.seek(ZipEightByteInteger.getLongValue(this.DWORD_BUF));
        this.archive.readFully(this.WORD_BUF);
        if (Arrays.equals(this.WORD_BUF, ZipOutputStream.ZIP64_EOCD_SIG)) {
            skipBytes(44);
            this.archive.readFully(this.DWORD_BUF);
            this.archive.seek(ZipEightByteInteger.getLongValue(this.DWORD_BUF));
            return;
        }
        throw new ZipException("archive's ZIP64 end of central directory locator is corrupt.");
    }

    public boolean canReadEntryData(ZipEntry zipEntry) {
        return ZipUtil.canHandleEntryData(zipEntry);
    }

    public ZipFile(File file) {
        this(file, (String) null);
    }

    public Iterable<ZipEntry> getEntries(String str) {
        LinkedList<ZipEntry> linkedList = this.nameMap.get(str);
        if (linkedList == null) {
            return Collections.emptyList();
        }
        return linkedList;
    }

    public ZipFile(String str) {
        this(new File(str), (String) null);
    }

    public static void closeQuietly(ZipFile zipFile) {
        if (zipFile != null) {
            try {
                zipFile.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.par.z.zip2", "cloqui1", "java/io/IOException", ProfileManager.VERSION);
            }
        }
    }

    private void skipBytes(int i) throws IOException {
        int i2 = 0;
        while (i2 < i) {
            int iSkipBytes = this.archive.skipBytes(i - i2);
            if (iSkipBytes > 0) {
                i2 += iSkipBytes;
            } else {
                throw new EOFException();
            }
        }
    }

    public ZipEntry getEntry(String str) {
        LinkedList<ZipEntry> linkedList = this.nameMap.get(str);
        if (linkedList != null) {
            return linkedList.getFirst();
        }
        return null;
    }

    public Iterable<ZipEntry> getEntriesInPhysicalOrder(String str) {
        Object[] array = new ZipEntry[0];
        if (this.nameMap.containsKey(str)) {
            array = this.nameMap.get(str).toArray(array);
            Arrays.sort(array, this.OFFSET_COMPARATOR);
        }
        return Arrays.asList(array);
    }

    public InputStream getInputStream(ZipEntry zipEntry) throws ZipException {
        if (!(zipEntry instanceof Entry)) {
            return null;
        }
        OffsetEntry offsetEntry = ((Entry) zipEntry).getOffsetEntry();
        ZipUtil.checkRequestedFeatures(zipEntry);
        BoundedInputStream boundedInputStream = new BoundedInputStream(offsetEntry.dataOffset, zipEntry.getCompressedSize());
        int method = zipEntry.getMethod();
        if (method != 0) {
            if (method == 8) {
                boundedInputStream.addDummy();
                final Inflater inflater = new Inflater(true);
                return new InflaterInputStream(boundedInputStream, inflater) { // from class: com.ss.android.socialbase.appdownloader.util.parser.zip.ZipFile.1
                    @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                    public void close() throws IOException {
                        super.close();
                        inflater.end();
                    }
                };
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Found unsupported compression method ");
            sb.append(zipEntry.getMethod());
            throw new ZipException(StringBuilderCache.release(sb));
        }
        return boundedInputStream;
    }

    private void resolveLocalFileHeaderData(Map<ZipEntry, NameAndComment> map) throws IOException {
        Iterator<ZipEntry> it = this.entries.iterator();
        while (it.hasNext()) {
            Entry entry = (Entry) it.next();
            OffsetEntry offsetEntry = entry.getOffsetEntry();
            long j = offsetEntry.headerOffset + 26;
            this.archive.seek(j);
            this.archive.readFully(this.SHORT_BUF);
            int value = ZipShort.getValue(this.SHORT_BUF);
            this.archive.readFully(this.SHORT_BUF);
            int value2 = ZipShort.getValue(this.SHORT_BUF);
            int i = value;
            while (i > 0) {
                int iSkipBytes = this.archive.skipBytes(i);
                if (iSkipBytes > 0) {
                    i -= iSkipBytes;
                } else {
                    throw new IOException("failed to skip file name in local file header");
                }
            }
            long j2 = value2;
            if (this.archive.length() - this.archive.getFilePointer() >= j2) {
                byte[] bArr = new byte[value2];
                this.archive.readFully(bArr);
                try {
                    entry.setExtra(bArr);
                    offsetEntry.dataOffset = j + 2 + 2 + value + j2;
                    if (map.containsKey(entry)) {
                        NameAndComment nameAndComment = map.get(entry);
                        ZipUtil.setNameAndCommentFromExtraFields(entry, nameAndComment.name, nameAndComment.comment);
                    }
                    String name = entry.getName();
                    LinkedList<ZipEntry> linkedList = this.nameMap.get(name);
                    if (linkedList == null) {
                        linkedList = new LinkedList<>();
                        this.nameMap.put(name, linkedList);
                    }
                    linkedList.addLast(entry);
                } catch (RuntimeException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.par.z.zip2", "resolveLocalFileHeaderData", "java/lang/RuntimeException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Invalid extra data in entry ");
                    sb.append(entry.getName());
                    ZipException zipException = new ZipException(StringBuilderCache.release(sb));
                    zipException.initCause(e);
                    throw zipException;
                }
            } else {
                throw new EOFException();
            }
        }
    }

    private void readCentralDirectoryEntry(Map<ZipEntry, NameAndComment> map) throws IOException {
        ZipEncoding zipEncoding;
        this.archive.readFully(this.CFH_BUF);
        OffsetEntry offsetEntry = new OffsetEntry();
        Entry entry = new Entry(offsetEntry);
        entry.setPlatform((ZipShort.getValue(this.CFH_BUF, 0) >> 8) & 15);
        GeneralPurposeBit generalPurposeBit = GeneralPurposeBit.parse(this.CFH_BUF, 4);
        boolean zUsesUTF8ForNames = generalPurposeBit.usesUTF8ForNames();
        if (zUsesUTF8ForNames) {
            zipEncoding = ZipEncodingHelper.UTF8_ZIP_ENCODING;
        } else {
            zipEncoding = this.zipEncoding;
        }
        entry.setGeneralPurposeBit(generalPurposeBit);
        entry.setMethod(ZipShort.getValue(this.CFH_BUF, 6));
        entry.setTime(ZipUtil.dosToJavaTime(ZipLong.getValue(this.CFH_BUF, 8)));
        entry.setCrc(ZipLong.getValue(this.CFH_BUF, 12));
        entry.setCompressedSize(ZipLong.getValue(this.CFH_BUF, 16));
        entry.setSize(ZipLong.getValue(this.CFH_BUF, 20));
        int value = ZipShort.getValue(this.CFH_BUF, 24);
        int value2 = ZipShort.getValue(this.CFH_BUF, 26);
        int value3 = ZipShort.getValue(this.CFH_BUF, 28);
        int value4 = ZipShort.getValue(this.CFH_BUF, 30);
        entry.setInternalAttributes(ZipShort.getValue(this.CFH_BUF, 32));
        entry.setExternalAttributes(ZipLong.getValue(this.CFH_BUF, 34));
        if (this.archive.length() - this.archive.getFilePointer() >= value) {
            byte[] bArr = new byte[value];
            this.archive.readFully(bArr);
            entry.setName(zipEncoding.decode(bArr), bArr);
            offsetEntry.headerOffset = ZipLong.getValue(this.CFH_BUF, 38);
            this.entries.add(entry);
            if (this.archive.length() - this.archive.getFilePointer() >= value2) {
                byte[] bArr2 = new byte[value2];
                this.archive.readFully(bArr2);
                entry.setCentralDirectoryExtra(bArr2);
                setSizesAndOffsetFromZip64Extra(entry, offsetEntry, value4);
                if (this.archive.length() - this.archive.getFilePointer() >= value3) {
                    byte[] bArr3 = new byte[value3];
                    this.archive.readFully(bArr3);
                    entry.setComment(zipEncoding.decode(bArr3));
                    if (!zUsesUTF8ForNames && this.useUnicodeExtraFields) {
                        map.put(entry, new NameAndComment(bArr, bArr3));
                        return;
                    }
                    return;
                }
                throw new EOFException();
            }
            throw new EOFException();
        }
        throw new EOFException();
    }

    public static final class NameAndComment {
        public final byte[] comment;
        public final byte[] name;

        public NameAndComment(byte[] bArr, byte[] bArr2) {
            this.name = bArr;
            this.comment = bArr2;
        }
    }

    public ZipFile(File file, String str) {
        this(file, str, true);
    }

    public ZipFile(String str, String str2) {
        this(new File(str), str2, true);
    }

    public ZipFile(File file, String str, boolean z) throws IOException {
        this.entries = new LinkedList();
        this.nameMap = new HashMap(509);
        this.DWORD_BUF = new byte[8];
        this.WORD_BUF = new byte[4];
        this.CFH_BUF = new byte[42];
        this.SHORT_BUF = new byte[2];
        this.OFFSET_COMPARATOR = new Comparator<ZipEntry>() { // from class: com.ss.android.socialbase.appdownloader.util.parser.zip.ZipFile.2
            @Override // java.util.Comparator
            public int compare(ZipEntry zipEntry, ZipEntry zipEntry2) {
                Entry entry;
                if (zipEntry == zipEntry2) {
                    return 0;
                }
                Entry entry2 = null;
                if (zipEntry instanceof Entry) {
                    entry = (Entry) zipEntry;
                } else {
                    entry = null;
                }
                if (zipEntry2 instanceof Entry) {
                    entry2 = (Entry) zipEntry2;
                }
                if (entry == null) {
                    return 1;
                }
                if (entry2 == null) {
                    return -1;
                }
                long j = entry.getOffsetEntry().headerOffset - entry2.getOffsetEntry().headerOffset;
                if (j == 0) {
                    return 0;
                }
                if (j < 0) {
                    return -1;
                }
                return 1;
            }
        };
        this.archiveName = file.getAbsolutePath();
        this.encoding = str;
        this.zipEncoding = ZipEncodingHelper.getZipEncoding(str);
        this.useUnicodeExtraFields = z;
        this.archive = new RandomAccessFile(file, "r");
        try {
            resolveLocalFileHeaderData(populateFromCentralDirectory());
            this.closed = false;
        } catch (Throwable th) {
            this.closed = true;
            try {
                this.archive.close();
                throw th;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.par.z.zip2", "<i", "java/io/IOException", ProfileManager.VERSION);
                throw th;
            }
        }
    }

    private void setSizesAndOffsetFromZip64Extra(ZipEntry zipEntry, OffsetEntry offsetEntry, int i) throws ZipException {
        boolean z;
        boolean z2;
        boolean z3;
        Zip64ExtendedInformationExtraField zip64ExtendedInformationExtraField = (Zip64ExtendedInformationExtraField) zipEntry.getExtraField(Zip64ExtendedInformationExtraField.HEADER_ID);
        if (zip64ExtendedInformationExtraField != null) {
            boolean z4 = true;
            if (zipEntry.getSize() == 4294967295L) {
                z = true;
            } else {
                z = false;
            }
            if (zipEntry.getCompressedSize() == 4294967295L) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (offsetEntry.headerOffset == 4294967295L) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i != 65535) {
                z4 = false;
            }
            zip64ExtendedInformationExtraField.reparseCentralDirectoryData(z, z2, z3, z4);
            if (z) {
                zipEntry.setSize(zip64ExtendedInformationExtraField.getSize().getLongValue());
                if (!z2) {
                    if (z) {
                        zip64ExtendedInformationExtraField.setCompressedSize(new ZipEightByteInteger(zipEntry.getCompressedSize()));
                    }
                } else {
                    zipEntry.setCompressedSize(zip64ExtendedInformationExtraField.getCompressedSize().getLongValue());
                }
            } else if (z2) {
                zip64ExtendedInformationExtraField.setSize(new ZipEightByteInteger(zipEntry.getSize()));
                zipEntry.setCompressedSize(zip64ExtendedInformationExtraField.getCompressedSize().getLongValue());
            }
            if (z3) {
                offsetEntry.headerOffset = zip64ExtendedInformationExtraField.getRelativeHeaderOffset().getLongValue();
            }
        }
    }

    private boolean tryToLocateSignature(long j, long j2, byte[] bArr) throws IOException {
        long length = this.archive.length() - j;
        long jMax = Math.max(0L, this.archive.length() - j2);
        if (length < 0) {
            return false;
        }
        while (length >= jMax) {
            this.archive.seek(length);
            int i = this.archive.read();
            if (i == -1) {
                return false;
            }
            if (i == bArr[0] && this.archive.read() == bArr[1] && this.archive.read() == bArr[2] && this.archive.read() == bArr[3]) {
                this.archive.seek(length);
                return true;
            }
            length--;
        }
        return false;
    }
}
