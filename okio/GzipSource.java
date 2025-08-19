package okio;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class GzipSource implements Source {
    public final CRC32 crc;
    public final Inflater inflater;
    public final InflaterSource inflaterSource;
    public byte section;
    public final RealBufferedSource source;

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.inflaterSource.close();
    }

    @Override // okio.Source
    public Timeout timeout() {
        return this.source.timeout();
    }

    private final void consumeTrailer() throws IOException {
        checkEqual("CRC", this.source.readIntLe(), (int) this.crc.getValue());
        checkEqual("ISIZE", this.source.readIntLe(), (int) this.inflater.getBytesWritten());
    }

    private final void consumeHeader() throws IOException {
        boolean z;
        boolean z2;
        this.source.require(10L);
        byte b = this.source.bufferField.getByte(3L);
        if (((b >> 1) & 1) == 1) {
            z = true;
            updateCrc(this.source.bufferField, 0L, 10L);
        } else {
            z = false;
        }
        checkEqual("ID1ID2", 8075, this.source.readShort());
        this.source.skip(8L);
        if (((b >> 2) & 1) == 1) {
            this.source.require(2L);
            if (z) {
                updateCrc(this.source.bufferField, 0L, 2L);
            }
            long shortLe = this.source.bufferField.readShortLe() & 65535;
            this.source.require(shortLe);
            if (z) {
                updateCrc(this.source.bufferField, 0L, shortLe);
            }
            this.source.skip(shortLe);
        }
        if (((b >> 3) & 1) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            long jIndexOf = this.source.indexOf((byte) 0);
            if (jIndexOf != -1) {
                if (z) {
                    updateCrc(this.source.bufferField, 0L, jIndexOf + 1);
                }
                this.source.skip(jIndexOf + 1);
            } else {
                throw new EOFException();
            }
        }
        if (((b >> 4) & 1) == 1) {
            long jIndexOf2 = this.source.indexOf((byte) 0);
            if (jIndexOf2 != -1) {
                if (z) {
                    updateCrc(this.source.bufferField, 0L, jIndexOf2 + 1);
                }
                this.source.skip(jIndexOf2 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (z) {
            checkEqual("FHCRC", this.source.readShortLe(), (short) this.crc.getValue());
            this.crc.reset();
        }
    }

    public GzipSource(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        RealBufferedSource realBufferedSource = new RealBufferedSource(source);
        this.source = realBufferedSource;
        Inflater inflater = new Inflater(true);
        this.inflater = inflater;
        this.inflaterSource = new InflaterSource((BufferedSource) realBufferedSource, inflater);
        this.crc = new CRC32();
    }

    @Override // okio.Source
    public long read(Buffer sink, long j) throws DataFormatException, IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j >= 0) {
            if (j == 0) {
                return 0L;
            }
            if (this.section == 0) {
                consumeHeader();
                this.section = (byte) 1;
            }
            if (this.section == 1) {
                long size = sink.size();
                long j2 = this.inflaterSource.read(sink, j);
                if (j2 != -1) {
                    updateCrc(sink, size, j2);
                    return j2;
                }
                this.section = (byte) 2;
            }
            if (this.section == 2) {
                consumeTrailer();
                this.section = (byte) 3;
                if (!this.source.exhausted()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1L;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("byteCount < 0: ");
        sb.append(j);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    private final void checkEqual(String str, int i, int i2) throws IOException {
        if (i2 == i) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(": actual 0x");
        sb.append(StringsKt__StringsKt.padStart(SegmentedByteString.toHexString(i2), 8, '0'));
        sb.append(" != expected 0x");
        sb.append(StringsKt__StringsKt.padStart(SegmentedByteString.toHexString(i), 8, '0'));
        throw new IOException(StringBuilderCache.release(sb));
    }

    private final void updateCrc(Buffer buffer, long j, long j2) {
        Segment segment = buffer.head;
        Intrinsics.checkNotNull(segment);
        while (true) {
            int i = segment.limit;
            int i2 = segment.pos;
            if (j < i - i2) {
                break;
            }
            j -= i - i2;
            segment = segment.next;
            Intrinsics.checkNotNull(segment);
        }
        while (j2 > 0) {
            int iMin = (int) Math.min(segment.limit - r4, j2);
            this.crc.update(segment.data, (int) (segment.pos + j), iMin);
            j2 -= iMin;
            segment = segment.next;
            Intrinsics.checkNotNull(segment);
            j = 0;
        }
    }
}
