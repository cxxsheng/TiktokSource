package okio.internal;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.io.EOFException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.ByteString;
import okio.C243816SegmentedByteString;
import okio.Options;
import okio.Segment;
import okio.SegmentPool;
import okio.SegmentedByteString;
import okio.Sink;
import okio.Source;
import okio._JvmPlatformKt;

/* renamed from: okio.internal.-Buffer, reason: invalid class name */
/* loaded from: classes47.dex */
public final class Buffer {
    public static final byte[] HEX_DIGIT_BYTES = _JvmPlatformKt.asUtf8ToByteArray("0123456789abcdef");

    public static /* synthetic */ void getHEX_DIGIT_BYTES$annotations() {
    }

    public static final byte[] getHEX_DIGIT_BYTES() {
        return HEX_DIGIT_BYTES;
    }

    public static final void commonClear(okio.Buffer buffer) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        buffer.skip(buffer.size());
    }

    public static final byte[] commonReadByteArray(okio.Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        return buffer.readByteArray(buffer.size());
    }

    public static final ByteString commonReadByteString(okio.Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        return buffer.readByteString(buffer.size());
    }

    public static final void commonClose(Buffer.UnsafeCursor unsafeCursor) {
        Intrinsics.checkNotNullParameter(unsafeCursor, "<this>");
        if (unsafeCursor.buffer != null) {
            unsafeCursor.buffer = null;
            unsafeCursor.setSegment$okio(null);
            unsafeCursor.offset = -1L;
            unsafeCursor.data = null;
            unsafeCursor.start = -1;
            unsafeCursor.end = -1;
            return;
        }
        "not attached to a buffer".toString();
        throw new IllegalStateException("not attached to a buffer");
    }

    public static final long commonCompleteSegmentByteCount(okio.Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        long size = buffer.size();
        if (size == 0) {
            return 0L;
        }
        Segment segment = buffer.head;
        Intrinsics.checkNotNull(segment);
        Segment segment2 = segment.prev;
        Intrinsics.checkNotNull(segment2);
        if (segment2.limit < 8192 && segment2.owner) {
            return size - (r1 - segment2.pos);
        }
        return size;
    }

    public static final int commonHashCode(okio.Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Segment segment = buffer.head;
        if (segment == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = segment.limit;
            for (int i3 = segment.pos; i3 < i2; i3++) {
                i = (i * 31) + segment.data[i3];
            }
            segment = segment.next;
            Intrinsics.checkNotNull(segment);
        } while (segment != buffer.head);
        return i;
    }

    public static final int commonNext(Buffer.UnsafeCursor unsafeCursor) {
        long j;
        Intrinsics.checkNotNullParameter(unsafeCursor, "<this>");
        long j2 = unsafeCursor.offset;
        okio.Buffer buffer = unsafeCursor.buffer;
        Intrinsics.checkNotNull(buffer);
        if (j2 != buffer.size()) {
            long j3 = unsafeCursor.offset;
            if (j3 == -1) {
                j = 0;
            } else {
                j = j3 + (unsafeCursor.end - unsafeCursor.start);
            }
            return unsafeCursor.seek(j);
        }
        "no more bytes".toString();
        throw new IllegalStateException("no more bytes");
    }

    public static final byte commonReadByte(okio.Buffer buffer) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (buffer.size() != 0) {
            Segment segment = buffer.head;
            Intrinsics.checkNotNull(segment);
            int i = segment.pos;
            int i2 = segment.limit;
            int i3 = i + 1;
            byte b = segment.data[i];
            buffer.setSize$okio(buffer.size() - 1);
            if (i3 == i2) {
                buffer.head = segment.pop();
                SegmentPool.recycle(segment);
                return b;
            }
            segment.pos = i3;
            return b;
        }
        throw new EOFException();
    }

    public static final String commonReadUtf8Line(okio.Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        long jIndexOf = buffer.indexOf((byte) 10);
        if (jIndexOf != -1) {
            return readUtf8Line(buffer, jIndexOf);
        }
        if (buffer.size() != 0) {
            return buffer.readUtf8(buffer.size());
        }
        return null;
    }

    public static final ByteString commonSnapshot(okio.Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (buffer.size() <= 2147483647L) {
            return buffer.snapshot((int) buffer.size());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("size > Int.MAX_VALUE: ");
        sb.append(buffer.size());
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public static final okio.Buffer commonCopy(okio.Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        okio.Buffer buffer2 = new okio.Buffer();
        if (buffer.size() == 0) {
            return buffer2;
        }
        Segment segment = buffer.head;
        Intrinsics.checkNotNull(segment);
        Segment segmentSharedCopy = segment.sharedCopy();
        buffer2.head = segmentSharedCopy;
        segmentSharedCopy.prev = segmentSharedCopy;
        segmentSharedCopy.next = segmentSharedCopy;
        for (Segment segment2 = segment.next; segment2 != segment; segment2 = segment2.next) {
            Segment segment3 = segmentSharedCopy.prev;
            Intrinsics.checkNotNull(segment3);
            Intrinsics.checkNotNull(segment2);
            segment3.push(segment2.sharedCopy());
        }
        buffer2.setSize$okio(buffer.size());
        return buffer2;
    }

    public static final short commonReadShort(okio.Buffer buffer) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (buffer.size() >= 2) {
            Segment segment = buffer.head;
            Intrinsics.checkNotNull(segment);
            int i = segment.pos;
            int i2 = segment.limit;
            if (i2 - i < 2) {
                return (short) ((buffer.readByte() & 255) | ((buffer.readByte() & 255) << 8));
            }
            byte[] bArr = segment.data;
            int i3 = i + 1;
            int i4 = (bArr[i] & 255) << 8;
            int i5 = i3 + 1;
            int i6 = i4 | (bArr[i3] & 255);
            buffer.setSize$okio(buffer.size() - 2);
            if (i5 == i2) {
                buffer.head = segment.pop();
                SegmentPool.recycle(segment);
            } else {
                segment.pos = i5;
            }
            return (short) i6;
        }
        throw new EOFException();
    }

    public static final long commonReadDecimalLong(okio.Buffer buffer) throws EOFException {
        int i;
        String str;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (buffer.size() != 0) {
            int i2 = 0;
            boolean z = false;
            long j = 0;
            long j2 = -7;
            boolean z2 = false;
            do {
                Segment segment = buffer.head;
                Intrinsics.checkNotNull(segment);
                byte[] bArr = segment.data;
                int i3 = segment.pos;
                int i4 = segment.limit;
                while (i3 < i4) {
                    byte b = bArr[i3];
                    if (b >= 48) {
                        if (b <= 57) {
                            int i5 = 48 - b;
                            if (j < -922337203685477580L || (j == -922337203685477580L && i5 < j2)) {
                                okio.Buffer buffer2 = new okio.Buffer();
                                buffer2.writeDecimalLong(j);
                                buffer2.writeByte((int) b);
                                if (!z) {
                                    buffer2.readByte();
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Number too large: ");
                                sb.append(buffer2.readUtf8());
                                throw new NumberFormatException(StringBuilderCache.release(sb));
                            }
                            j = (j * 10) + i5;
                            i3++;
                            i2++;
                        } else {
                            z2 = true;
                            break;
                        }
                    } else if (b == 45 && i2 == 0) {
                        j2--;
                        z = true;
                        i3++;
                        i2++;
                    } else {
                        z2 = true;
                        break;
                    }
                }
                if (i3 == i4) {
                    buffer.head = segment.pop();
                    SegmentPool.recycle(segment);
                } else {
                    segment.pos = i3;
                }
                if (z2) {
                    break;
                }
            } while (buffer.head != null);
            buffer.setSize$okio(buffer.size() - i2);
            if (z) {
                i = 2;
            } else {
                i = 1;
            }
            if (i2 < i) {
                if (buffer.size() != 0) {
                    if (z) {
                        str = "Expected a digit";
                    } else {
                        str = "Expected a digit or '-'";
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append(" but was 0x");
                    sb2.append(SegmentedByteString.toHexString(buffer.getByte(0L)));
                    throw new NumberFormatException(StringBuilderCache.release(sb2));
                }
                throw new EOFException();
            }
            if (!z) {
                return -j;
            }
            return j;
        }
        throw new EOFException();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0068 A[EDGE_INSN: B:44:0x0068->B:33:0x0068 BREAK  A[LOOP:0: B:5:0x0013->B:46:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long commonReadHexadecimalUnsignedLong(okio.Buffer r15) throws java.io.EOFException {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            long r1 = r15.size()
            r13 = 0
            int r0 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r0 == 0) goto Lb4
            r7 = 0
            r12 = 0
            r4 = 0
        L13:
            okio.Segment r8 = r15.head
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            byte[] r9 = r8.data
            int r3 = r8.pos
            int r2 = r8.limit
        L1e:
            if (r3 >= r2) goto L57
            r6 = r9[r3]
            r0 = 48
            if (r6 < r0) goto L54
            r0 = 57
            if (r6 > r0) goto L3c
            int r1 = r6 + (-48)
        L2c:
            r10 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r10 = r10 & r4
            int r0 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r0 != 0) goto L75
            r0 = 4
            long r4 = r4 << r0
            long r0 = (long) r1
            long r4 = r4 | r0
            int r3 = r3 + 1
            int r7 = r7 + 1
            goto L1e
        L3c:
            r0 = 97
            if (r6 < r0) goto L49
            r0 = 102(0x66, float:1.43E-43)
            if (r6 > r0) goto L54
            int r0 = r6 + (-97)
        L46:
            int r1 = r0 + 10
            goto L2c
        L49:
            r0 = 65
            if (r6 < r0) goto L54
            r0 = 70
            if (r6 > r0) goto L54
            int r0 = r6 + (-65)
            goto L46
        L54:
            if (r7 == 0) goto L9a
            r12 = 1
        L57:
            if (r3 != r2) goto L72
            okio.Segment r0 = r8.pop()
            r15.head = r0
            okio.SegmentPool.recycle(r8)
        L62:
            if (r12 != 0) goto L68
            okio.Segment r0 = r15.head
            if (r0 != 0) goto L13
        L68:
            long r2 = r15.size()
            long r0 = (long) r7
            long r2 = r2 - r0
            r15.setSize$okio(r2)
            return r4
        L72:
            r8.pos = r3
            goto L62
        L75:
            okio.Buffer r3 = new okio.Buffer
            r3.<init>()
            r3.writeHexadecimalUnsignedLong(r4)
            r3.writeByte(r6)
            java.lang.NumberFormatException r2 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Number too large: "
            r1.append(r0)
            java.lang.String r0 = r3.readUtf8()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        L9a:
            java.lang.NumberFormatException r2 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.append(r0)
            java.lang.String r0 = okio.SegmentedByteString.toHexString(r6)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        Lb4:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.Buffer.commonReadHexadecimalUnsignedLong(okio.Buffer):long");
    }

    public static final int commonReadInt(okio.Buffer buffer) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (buffer.size() >= 4) {
            Segment segment = buffer.head;
            Intrinsics.checkNotNull(segment);
            int i = segment.pos;
            int i2 = segment.limit;
            if (i2 - i < 4) {
                return (buffer.readByte() & 255) | ((buffer.readByte() & 255) << 24) | ((buffer.readByte() & 255) << 16) | ((buffer.readByte() & 255) << 8);
            }
            byte[] bArr = segment.data;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
            int i6 = i4 + 1;
            int i7 = i5 | ((bArr[i4] & 255) << 8);
            int i8 = i6 + 1;
            int i9 = i7 | (bArr[i6] & 255);
            buffer.setSize$okio(buffer.size() - 4);
            if (i8 == i2) {
                buffer.head = segment.pop();
                SegmentPool.recycle(segment);
                return i9;
            }
            segment.pos = i8;
            return i9;
        }
        throw new EOFException();
    }

    public static final long commonReadLong(okio.Buffer buffer) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (buffer.size() >= 8) {
            Segment segment = buffer.head;
            Intrinsics.checkNotNull(segment);
            int i = segment.pos;
            int i2 = segment.limit;
            if (i2 - i < 8) {
                return ((buffer.readInt() & 4294967295L) << 32) | (4294967295L & buffer.readInt());
            }
            byte[] bArr = segment.data;
            long j = ((bArr[i] & 255) << 56) | ((bArr[r1] & 255) << 48) | ((bArr[r9] & 255) << 40) | ((bArr[r5] & 255) << 32);
            long j2 = j | ((bArr[r4] & 255) << 24) | ((bArr[r5] & 255) << 16) | ((bArr[r9] & 255) << 8);
            int i3 = i + 1 + 1 + 1 + 1 + 1 + 1 + 1 + 1;
            long j3 = j2 | (bArr[r1] & 255);
            buffer.setSize$okio(buffer.size() - 8);
            if (i3 == i2) {
                buffer.head = segment.pop();
                SegmentPool.recycle(segment);
                return j3;
            }
            segment.pos = i3;
            return j3;
        }
        throw new EOFException();
    }

    public static final int commonReadUtf8CodePoint(okio.Buffer buffer) throws EOFException {
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (buffer.size() != 0) {
            byte b = buffer.getByte(0L);
            if ((b & 128) == 0) {
                i = b & Byte.MAX_VALUE;
                i3 = 0;
                i2 = 1;
            } else if ((b & 224) == 192) {
                i = b & 31;
                i2 = 2;
                i3 = 128;
            } else if ((b & 240) == 224) {
                i = b & 15;
                i2 = 3;
                i3 = 2048;
            } else if ((b & 248) == 240) {
                i = b & 7;
                i2 = 4;
                i3 = LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
            } else {
                buffer.skip(1L);
                return 65533;
            }
            long j = i2;
            if (buffer.size() >= j) {
                for (int i4 = 1; i4 < i2; i4++) {
                    long j2 = i4;
                    byte b2 = buffer.getByte(j2);
                    if ((b2 & 192) == 128) {
                        i = (i << 6) | (b2 & 63);
                    } else {
                        buffer.skip(j2);
                        return 65533;
                    }
                }
                buffer.skip(j);
                if (i > 1114111 || ((55296 <= i && i < 57344) || i < i3)) {
                    return 65533;
                }
                return i;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("size < ");
            sb.append(i2);
            sb.append(": ");
            sb.append(buffer.size());
            sb.append(" (to read code point prefixed 0x");
            sb.append(SegmentedByteString.toHexString(b));
            sb.append(')');
            throw new EOFException(StringBuilderCache.release(sb));
        }
        throw new EOFException();
    }

    public static final okio.Buffer commonWrite(okio.Buffer buffer, byte[] source) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        buffer.write(source, 0, source.length);
        return buffer;
    }

    public static final int commonRead(okio.Buffer buffer, byte[] sink) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        return buffer.read(sink, 0, sink.length);
    }

    public static final long commonReadAll(okio.Buffer buffer, Sink sink) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        long size = buffer.size();
        if (size > 0) {
            sink.write(buffer, size);
        }
        return size;
    }

    public static final void commonReadFully(okio.Buffer buffer, byte[] sink) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        int i = 0;
        while (i < sink.length) {
            int i2 = buffer.read(sink, i, sink.length - i);
            if (i2 != -1) {
                i += i2;
            } else {
                throw new EOFException();
            }
        }
    }

    public static final long commonWriteAll(okio.Buffer buffer, Source source) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        long j = 0;
        while (true) {
            long j2 = source.read(buffer, 8192L);
            if (j2 != -1) {
                j += j2;
            } else {
                return j;
            }
        }
    }

    public static final okio.Buffer commonWriteByte(okio.Buffer buffer, int i) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i2 = segmentWritableSegment$okio.limit;
        segmentWritableSegment$okio.limit = i2 + 1;
        bArr[i2] = (byte) i;
        buffer.setSize$okio(buffer.size() + 1);
        return buffer;
    }

    public static final Buffer.UnsafeCursor commonReadAndWriteUnsafe(okio.Buffer buffer, Buffer.UnsafeCursor unsafeCursor) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        Buffer.UnsafeCursor unsafeCursorResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(unsafeCursor);
        if (unsafeCursorResolveDefaultParameter.buffer == null) {
            unsafeCursorResolveDefaultParameter.buffer = buffer;
            unsafeCursorResolveDefaultParameter.readWrite = true;
            return unsafeCursorResolveDefaultParameter;
        }
        "already attached to a buffer".toString();
        throw new IllegalStateException("already attached to a buffer");
    }

    public static final byte[] commonReadByteArray(okio.Buffer buffer, long j) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (j >= 0 && j <= 2147483647L) {
            if (buffer.size() >= j) {
                byte[] bArr = new byte[(int) j];
                buffer.readFully(bArr);
                return bArr;
            }
            throw new EOFException();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("byteCount: ");
        sb.append(j);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public static final Buffer.UnsafeCursor commonReadUnsafe(okio.Buffer buffer, Buffer.UnsafeCursor unsafeCursor) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        Buffer.UnsafeCursor unsafeCursorResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(unsafeCursor);
        if (unsafeCursorResolveDefaultParameter.buffer == null) {
            unsafeCursorResolveDefaultParameter.buffer = buffer;
            unsafeCursorResolveDefaultParameter.readWrite = false;
            return unsafeCursorResolveDefaultParameter;
        }
        "already attached to a buffer".toString();
        throw new IllegalStateException("already attached to a buffer");
    }

    public static final int commonSelect(okio.Buffer buffer, Options options) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(options, "options");
        int iSelectPrefix$default = selectPrefix$default(buffer, options, false, 2, null);
        if (iSelectPrefix$default == -1) {
            return -1;
        }
        buffer.skip(options.getByteStrings$okio()[iSelectPrefix$default].size());
        return iSelectPrefix$default;
    }

    public static final void commonSkip(okio.Buffer buffer, long j) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        while (j > 0) {
            Segment segment = buffer.head;
            if (segment != null) {
                int iMin = (int) Math.min(j, segment.limit - segment.pos);
                long j2 = iMin;
                buffer.setSize$okio(buffer.size() - j2);
                j -= j2;
                int i = segment.pos + iMin;
                segment.pos = i;
                if (i == segment.limit) {
                    buffer.head = segment.pop();
                    SegmentPool.recycle(segment);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    public static final Segment commonWritableSegment(okio.Buffer buffer, int i) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (i >= 1 && i <= 8192) {
            Segment segment = buffer.head;
            if (segment == null) {
                Segment segmentTake = SegmentPool.take();
                buffer.head = segmentTake;
                segmentTake.prev = segmentTake;
                segmentTake.next = segmentTake;
                return segmentTake;
            }
            Intrinsics.checkNotNull(segment);
            Segment segment2 = segment.prev;
            Intrinsics.checkNotNull(segment2);
            if (segment2.limit + i > 8192 || !segment2.owner) {
                Segment segmentTake2 = SegmentPool.take();
                segment2.push(segmentTake2);
                return segmentTake2;
            }
            return segment2;
        }
        "unexpected capacity".toString();
        throw new IllegalArgumentException("unexpected capacity");
    }

    public static final okio.Buffer commonWriteInt(okio.Buffer buffer, int i) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(4);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i2 = segmentWritableSegment$okio.limit;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        segmentWritableSegment$okio.limit = i5 + 1;
        buffer.setSize$okio(buffer.size() + 4);
        return buffer;
    }

    public static final okio.Buffer commonWriteShort(okio.Buffer buffer, int i) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(2);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i2 = segmentWritableSegment$okio.limit;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        segmentWritableSegment$okio.limit = i3 + 1;
        buffer.setSize$okio(buffer.size() + 2);
        return buffer;
    }

    public static final String readUtf8Line(okio.Buffer buffer, long j) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (j > 0) {
            long j2 = j - 1;
            if (buffer.getByte(j2) == 13) {
                String utf8 = buffer.readUtf8(j2);
                buffer.skip(2L);
                return utf8;
            }
        }
        String utf82 = buffer.readUtf8(j);
        buffer.skip(1L);
        return utf82;
    }

    public static final long commonExpandBuffer(Buffer.UnsafeCursor unsafeCursor, int i) {
        Intrinsics.checkNotNullParameter(unsafeCursor, "<this>");
        if (i > 0) {
            if (i <= 8192) {
                okio.Buffer buffer = unsafeCursor.buffer;
                if (buffer != null) {
                    if (unsafeCursor.readWrite) {
                        long size = buffer.size();
                        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i);
                        int i2 = 8192 - segmentWritableSegment$okio.limit;
                        segmentWritableSegment$okio.limit = 8192;
                        long j = i2;
                        buffer.setSize$okio(size + j);
                        unsafeCursor.setSegment$okio(segmentWritableSegment$okio);
                        unsafeCursor.offset = size;
                        unsafeCursor.data = segmentWritableSegment$okio.data;
                        unsafeCursor.start = 8192 - i2;
                        unsafeCursor.end = 8192;
                        return j;
                    }
                    "expandBuffer() only permitted for read/write buffers".toString();
                    throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
                }
                "not attached to a buffer".toString();
                throw new IllegalStateException("not attached to a buffer");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("minByteCount > Segment.SIZE: ");
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("minByteCount <= 0: ");
        sb2.append(i);
        String strRelease2 = StringBuilderCache.release(sb2);
        strRelease2.toString();
        throw new IllegalArgumentException(strRelease2);
    }

    public static final byte commonGet(okio.Buffer buffer, long j) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        SegmentedByteString.checkOffsetAndCount(buffer.size(), j, 1L);
        Segment segment = buffer.head;
        if (segment != null) {
            if (buffer.size() - j < j) {
                long size = buffer.size();
                while (size > j) {
                    segment = segment.prev;
                    Intrinsics.checkNotNull(segment);
                    size -= segment.limit - segment.pos;
                }
                Intrinsics.checkNotNull(segment);
                return segment.data[(int) ((segment.pos + j) - size)];
            }
            long j2 = 0;
            while (true) {
                long j3 = (segment.limit - segment.pos) + j2;
                if (j3 <= j) {
                    segment = segment.next;
                    Intrinsics.checkNotNull(segment);
                    j2 = j3;
                } else {
                    Intrinsics.checkNotNull(segment);
                    return segment.data[(int) ((segment.pos + j) - j2)];
                }
            }
        } else {
            Intrinsics.checkNotNull(null);
            throw null;
        }
    }

    public static final ByteString commonReadByteString(okio.Buffer buffer, long j) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (j >= 0 && j <= 2147483647L) {
            if (buffer.size() >= j) {
                if (j >= 4096) {
                    ByteString byteStringSnapshot = buffer.snapshot((int) j);
                    buffer.skip(j);
                    return byteStringSnapshot;
                }
                return new ByteString(buffer.readByteArray(j));
            }
            throw new EOFException();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("byteCount: ");
        sb.append(j);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public static final String commonReadUtf8(okio.Buffer buffer, long j) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (j >= 0 && j <= 2147483647L) {
            if (buffer.size() >= j) {
                if (j == 0) {
                    return "";
                }
                Segment segment = buffer.head;
                Intrinsics.checkNotNull(segment);
                int i = segment.pos;
                if (i + j > segment.limit) {
                    return _Utf8Kt.commonToUtf8String$default(buffer.readByteArray(j), 0, 0, 3, null);
                }
                int i2 = (int) j;
                String strCommonToUtf8String = _Utf8Kt.commonToUtf8String(segment.data, i, i + i2);
                segment.pos += i2;
                buffer.setSize$okio(buffer.size() - j);
                if (segment.pos == segment.limit) {
                    buffer.head = segment.pop();
                    SegmentPool.recycle(segment);
                }
                return strCommonToUtf8String;
            }
            throw new EOFException();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("byteCount: ");
        sb.append(j);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public static final ByteString commonSnapshot(okio.Buffer buffer, int i) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (i == 0) {
            return ByteString.EMPTY;
        }
        SegmentedByteString.checkOffsetAndCount(buffer.size(), 0L, i);
        Segment segment = buffer.head;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            Intrinsics.checkNotNull(segment);
            int i5 = segment.limit;
            int i6 = segment.pos;
            if (i5 != i6) {
                i3 += i5 - i6;
                i4++;
                segment = segment.next;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        Segment segment2 = buffer.head;
        int i7 = 0;
        while (i2 < i) {
            Intrinsics.checkNotNull(segment2);
            bArr[i7] = segment2.data;
            i2 += segment2.limit - segment2.pos;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = segment2.pos;
            segment2.shared = true;
            i7++;
            segment2 = segment2.next;
        }
        return new C243816SegmentedByteString(bArr, iArr);
    }

    public static final okio.Buffer commonWriteLong(okio.Buffer buffer, long j) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(8);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i = segmentWritableSegment$okio.limit;
        int i2 = i + 1;
        bArr[i] = (byte) ((j >>> 56) & 255);
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((j >>> 48) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((j >>> 40) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((j >>> 32) & 255);
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((j >>> 24) & 255);
        int i7 = i6 + 1;
        bArr[i6] = (byte) ((j >>> 16) & 255);
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((j >>> 8) & 255);
        bArr[i8] = (byte) (j & 255);
        segmentWritableSegment$okio.limit = i8 + 1;
        buffer.setSize$okio(buffer.size() + 8);
        return buffer;
    }

    public static final boolean commonEquals(okio.Buffer buffer, Object obj) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (buffer == obj) {
            return true;
        }
        if (!(obj instanceof okio.Buffer)) {
            return false;
        }
        okio.Buffer buffer2 = (okio.Buffer) obj;
        if (buffer.size() != buffer2.size()) {
            return false;
        }
        if (buffer.size() == 0) {
            return true;
        }
        Segment segment = buffer.head;
        Intrinsics.checkNotNull(segment);
        Segment segment2 = buffer2.head;
        Intrinsics.checkNotNull(segment2);
        int i = segment.pos;
        int i2 = segment2.pos;
        long j = 0;
        while (j < buffer.size()) {
            long jMin = Math.min(segment.limit - i, segment2.limit - i2);
            long j2 = 0;
            while (j2 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (segment.data[i] != segment2.data[i2]) {
                    return false;
                }
                j2++;
                i = i3;
                i2 = i4;
            }
            if (i == segment.limit) {
                segment = segment.next;
                Intrinsics.checkNotNull(segment);
                i = segment.pos;
            }
            if (i2 == segment2.limit) {
                segment2 = segment2.next;
                Intrinsics.checkNotNull(segment2);
                i2 = segment2.pos;
            }
            j += jMin;
        }
        return true;
    }

    public static final String commonReadUtf8LineStrict(okio.Buffer buffer, long j) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (j >= 0) {
            long j2 = Long.MAX_VALUE;
            if (j != Long.MAX_VALUE) {
                j2 = j + 1;
            }
            long jIndexOf = buffer.indexOf((byte) 10, 0L, j2);
            if (jIndexOf != -1) {
                return readUtf8Line(buffer, jIndexOf);
            }
            if (j2 < buffer.size() && buffer.getByte(j2 - 1) == 13 && buffer.getByte(j2) == 10) {
                return readUtf8Line(buffer, j2);
            }
            okio.Buffer buffer2 = new okio.Buffer();
            buffer.copyTo(buffer2, 0L, Math.min(32, buffer.size()));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("\\n not found: limit=");
            sb.append(Math.min(buffer.size(), j));
            sb.append(" content=");
            sb.append(buffer2.readByteString().hex());
            sb.append((char) 8230);
            throw new EOFException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("limit < 0: ");
        sb2.append(j);
        String strRelease = StringBuilderCache.release(sb2);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public static final long commonResizeBuffer(Buffer.UnsafeCursor unsafeCursor, long j) {
        Intrinsics.checkNotNullParameter(unsafeCursor, "<this>");
        okio.Buffer buffer = unsafeCursor.buffer;
        if (buffer != null) {
            if (unsafeCursor.readWrite) {
                long size = buffer.size();
                int i = 1;
                if (j <= size) {
                    if (j >= 0) {
                        long j2 = size - j;
                        while (true) {
                            if (j2 <= 0) {
                                break;
                            }
                            Segment segment = buffer.head;
                            Intrinsics.checkNotNull(segment);
                            Segment segment2 = segment.prev;
                            Intrinsics.checkNotNull(segment2);
                            int i2 = segment2.limit;
                            long j3 = i2 - segment2.pos;
                            if (j3 <= j2) {
                                buffer.head = segment2.pop();
                                SegmentPool.recycle(segment2);
                                j2 -= j3;
                            } else {
                                segment2.limit = i2 - ((int) j2);
                                break;
                            }
                        }
                        unsafeCursor.setSegment$okio(null);
                        unsafeCursor.offset = j;
                        unsafeCursor.data = null;
                        unsafeCursor.start = -1;
                        unsafeCursor.end = -1;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("newSize < 0: ");
                        sb.append(j);
                        String strRelease = StringBuilderCache.release(sb);
                        strRelease.toString();
                        throw new IllegalArgumentException(strRelease);
                    }
                } else {
                    long j4 = j - size;
                    boolean z = true;
                    while (j4 > 0) {
                        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i);
                        int iMin = (int) Math.min(j4, 8192 - segmentWritableSegment$okio.limit);
                        segmentWritableSegment$okio.limit += iMin;
                        j4 -= iMin;
                        if (z) {
                            unsafeCursor.setSegment$okio(segmentWritableSegment$okio);
                            unsafeCursor.offset = size;
                            unsafeCursor.data = segmentWritableSegment$okio.data;
                            int i3 = segmentWritableSegment$okio.limit;
                            unsafeCursor.start = i3 - iMin;
                            unsafeCursor.end = i3;
                            z = false;
                        }
                        i = 1;
                    }
                }
                buffer.setSize$okio(j);
                return size;
            }
            "resizeBuffer() only permitted for read/write buffers".toString();
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
        }
        "not attached to a buffer".toString();
        throw new IllegalStateException("not attached to a buffer");
    }

    public static final int commonSeek(Buffer.UnsafeCursor unsafeCursor, long j) {
        Segment segment$okio;
        Intrinsics.checkNotNullParameter(unsafeCursor, "<this>");
        okio.Buffer buffer = unsafeCursor.buffer;
        if (buffer != null) {
            if (j >= -1 && j <= buffer.size()) {
                if (j != -1 && j != buffer.size()) {
                    long size = buffer.size();
                    Segment segment$okio2 = buffer.head;
                    long j2 = 0;
                    if (unsafeCursor.getSegment$okio() != null) {
                        long j3 = unsafeCursor.offset;
                        int i = unsafeCursor.start;
                        Intrinsics.checkNotNull(unsafeCursor.getSegment$okio());
                        long j4 = j3 - (i - r2.pos);
                        if (j4 > j) {
                            segment$okio = segment$okio2;
                            segment$okio2 = unsafeCursor.getSegment$okio();
                            size = j4;
                        } else {
                            segment$okio = unsafeCursor.getSegment$okio();
                            j2 = j4;
                        }
                    } else {
                        segment$okio = segment$okio2;
                    }
                    if (size - j > j - j2) {
                        while (true) {
                            Intrinsics.checkNotNull(segment$okio);
                            int i2 = segment$okio.limit;
                            int i3 = segment$okio.pos;
                            if (j < (i2 - i3) + j2) {
                                break;
                            }
                            j2 += i2 - i3;
                            segment$okio = segment$okio.next;
                        }
                    } else {
                        while (size > j) {
                            Intrinsics.checkNotNull(segment$okio2);
                            segment$okio2 = segment$okio2.prev;
                            Intrinsics.checkNotNull(segment$okio2);
                            size -= segment$okio2.limit - segment$okio2.pos;
                        }
                        j2 = size;
                        segment$okio = segment$okio2;
                    }
                    if (unsafeCursor.readWrite) {
                        Intrinsics.checkNotNull(segment$okio);
                        if (segment$okio.shared) {
                            Segment segmentUnsharedCopy = segment$okio.unsharedCopy();
                            if (buffer.head == segment$okio) {
                                buffer.head = segmentUnsharedCopy;
                            }
                            segment$okio.push(segmentUnsharedCopy);
                            segment$okio = segmentUnsharedCopy;
                            Segment segment = segment$okio.prev;
                            Intrinsics.checkNotNull(segment);
                            segment.pop();
                        }
                    }
                    unsafeCursor.setSegment$okio(segment$okio);
                    unsafeCursor.offset = j;
                    Intrinsics.checkNotNull(segment$okio);
                    unsafeCursor.data = segment$okio.data;
                    int i4 = segment$okio.pos + ((int) (j - j2));
                    unsafeCursor.start = i4;
                    int i5 = segment$okio.limit;
                    unsafeCursor.end = i5;
                    return i5 - i4;
                }
                unsafeCursor.setSegment$okio(null);
                unsafeCursor.offset = j;
                unsafeCursor.data = null;
                unsafeCursor.start = -1;
                unsafeCursor.end = -1;
                return -1;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("offset=");
            sb.append(j);
            sb.append(" > size=");
            sb.append(buffer.size());
            throw new ArrayIndexOutOfBoundsException(StringBuilderCache.release(sb));
        }
        "not attached to a buffer".toString();
        throw new IllegalStateException("not attached to a buffer");
    }

    public static final okio.Buffer commonWriteHexadecimalUnsignedLong(okio.Buffer buffer, long j) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (j == 0) {
            buffer.writeByte(48);
            return buffer;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i2 = segmentWritableSegment$okio.limit;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = getHEX_DIGIT_BYTES()[(int) (15 & j)];
            j >>>= 4;
        }
        segmentWritableSegment$okio.limit += i;
        buffer.setSize$okio(buffer.size() + i);
        return buffer;
    }

    public static final okio.Buffer commonWriteUtf8CodePoint(okio.Buffer buffer, int i) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (i < 128) {
            buffer.writeByte(i);
            return buffer;
        }
        if (i < 2048) {
            Segment segmentWritableSegment$okio = buffer.writableSegment$okio(2);
            byte[] bArr = segmentWritableSegment$okio.data;
            int i2 = segmentWritableSegment$okio.limit;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            segmentWritableSegment$okio.limit = i2 + 2;
            buffer.setSize$okio(buffer.size() + 2);
            return buffer;
        }
        if (55296 <= i) {
            if (i < 57344) {
                buffer.writeByte(63);
                return buffer;
            }
            if (i >= 65536) {
                if (i <= 1114111) {
                    Segment segmentWritableSegment$okio2 = buffer.writableSegment$okio(4);
                    byte[] bArr2 = segmentWritableSegment$okio2.data;
                    int i3 = segmentWritableSegment$okio2.limit;
                    bArr2[i3] = (byte) ((i >> 18) | ReportExperiment.MASK_REPORT);
                    bArr2[i3 + 1] = (byte) (((i >> 12) & 63) | 128);
                    bArr2[i3 + 2] = (byte) (((i >> 6) & 63) | 128);
                    bArr2[i3 + 3] = (byte) ((i & 63) | 128);
                    segmentWritableSegment$okio2.limit = i3 + 4;
                    buffer.setSize$okio(buffer.size() + 4);
                    return buffer;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unexpected code point: 0x");
                sb.append(SegmentedByteString.toHexString(i));
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        Segment segmentWritableSegment$okio3 = buffer.writableSegment$okio(3);
        byte[] bArr3 = segmentWritableSegment$okio3.data;
        int i4 = segmentWritableSegment$okio3.limit;
        bArr3[i4] = (byte) ((i >> 12) | 224);
        bArr3[i4 + 1] = (byte) (((i >> 6) & 63) | 128);
        bArr3[i4 + 2] = (byte) ((i & 63) | 128);
        segmentWritableSegment$okio3.limit = i4 + 3;
        buffer.setSize$okio(buffer.size() + 3);
        return buffer;
    }

    public static final okio.Buffer commonWriteDecimalLong(okio.Buffer buffer, long j) {
        boolean z;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (j == 0) {
            buffer.writeByte(48);
            return buffer;
        }
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                buffer.writeUtf8("-9223372036854775808");
                return buffer;
            }
            z = true;
        } else {
            z = false;
        }
        if (j < 100000000) {
            if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                if (j < 100) {
                    if (j >= 10) {
                        i = 2;
                    }
                } else if (j < 1000) {
                    i = 3;
                } else {
                    i = 4;
                }
            } else if (j < 1000000) {
                if (j < 100000) {
                    i = 5;
                } else {
                    i = 6;
                }
            } else if (j < 10000000) {
                i = 7;
            } else {
                i = 8;
            }
        } else if (j < 1000000000000L) {
            if (j < 10000000000L) {
                if (j < 1000000000) {
                    i = 9;
                } else {
                    i = 10;
                }
            } else if (j < 100000000000L) {
                i = 11;
            } else {
                i = 12;
            }
        } else if (j < 1000000000000000L) {
            if (j < 10000000000000L) {
                i = 13;
            } else if (j < 100000000000000L) {
                i = 14;
            } else {
                i = 15;
            }
        } else if (j < 100000000000000000L) {
            if (j < 10000000000000000L) {
                i = 16;
            } else {
                i = 17;
            }
        } else if (j < 1000000000000000000L) {
            i = 18;
        } else {
            i = 19;
        }
        if (z) {
            i++;
        }
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i2 = segmentWritableSegment$okio.limit + i;
        while (j != 0) {
            long j2 = 10;
            i2--;
            bArr[i2] = getHEX_DIGIT_BYTES()[(int) (j % j2)];
            j /= j2;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        segmentWritableSegment$okio.limit += i;
        buffer.setSize$okio(buffer.size() + i);
        return buffer;
    }

    public static final void commonReadFully(okio.Buffer buffer, okio.Buffer sink, long j) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (buffer.size() >= j) {
            sink.write(buffer, j);
        } else {
            sink.write(buffer, buffer.size());
            throw new EOFException();
        }
    }

    public static final okio.Buffer commonWrite(okio.Buffer buffer, Source source, long j) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        while (j > 0) {
            long j2 = source.read(buffer, j);
            if (j2 != -1) {
                j -= j2;
            } else {
                throw new EOFException();
            }
        }
        return buffer;
    }

    public static final <T> T seek(okio.Buffer buffer, long j, Function2<? super Segment, ? super Long, ? extends T> lambda) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(lambda, "lambda");
        Segment segment = buffer.head;
        if (segment == null) {
            return lambda.invoke(null, -1L);
        }
        if (buffer.size() - j < j) {
            long size = buffer.size();
            while (size > j) {
                segment = segment.prev;
                Intrinsics.checkNotNull(segment);
                size -= segment.limit - segment.pos;
            }
            return lambda.invoke(segment, Long.valueOf(size));
        }
        long j2 = 0;
        while (true) {
            long j3 = (segment.limit - segment.pos) + j2;
            if (j3 <= j) {
                segment = segment.next;
                Intrinsics.checkNotNull(segment);
                j2 = j3;
            } else {
                return lambda.invoke(segment, Long.valueOf(j2));
            }
        }
    }

    public static final long commonRead(okio.Buffer buffer, okio.Buffer sink, long j) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j >= 0) {
            if (buffer.size() == 0) {
                return -1L;
            }
            if (j > buffer.size()) {
                j = buffer.size();
            }
            sink.write(buffer, j);
            return j;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("byteCount < 0: ");
        sb.append(j);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public static final void commonWrite(okio.Buffer buffer, okio.Buffer source, long j) {
        int i;
        long j2 = j;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        if (source != buffer) {
            SegmentedByteString.checkOffsetAndCount(source.size(), 0L, j2);
            while (j2 > 0) {
                Segment segment = source.head;
                Intrinsics.checkNotNull(segment);
                int i2 = segment.limit;
                Intrinsics.checkNotNull(source.head);
                if (j2 < i2 - r0.pos) {
                    Segment segment2 = buffer.head;
                    if (segment2 != null) {
                        Intrinsics.checkNotNull(segment2);
                        Segment segment3 = segment2.prev;
                        if (segment3 != null && segment3.owner) {
                            long j3 = segment3.limit + j2;
                            if (segment3.shared) {
                                i = 0;
                            } else {
                                i = segment3.pos;
                            }
                            if (j3 - i <= 8192) {
                                Segment segment4 = source.head;
                                Intrinsics.checkNotNull(segment4);
                                segment4.writeTo(segment3, (int) j2);
                                source.setSize$okio(source.size() - j2);
                                buffer.setSize$okio(buffer.size() + j2);
                                return;
                            }
                        }
                    }
                    Segment segment5 = source.head;
                    Intrinsics.checkNotNull(segment5);
                    source.head = segment5.split((int) j2);
                }
                Segment segment6 = source.head;
                Intrinsics.checkNotNull(segment6);
                long j4 = segment6.limit - segment6.pos;
                source.head = segment6.pop();
                Segment segment7 = buffer.head;
                if (segment7 == null) {
                    buffer.head = segment6;
                    segment6.prev = segment6;
                    segment6.next = segment6;
                } else {
                    Intrinsics.checkNotNull(segment7);
                    Segment segment8 = segment7.prev;
                    Intrinsics.checkNotNull(segment8);
                    segment8.push(segment6);
                    segment6.compact();
                }
                source.setSize$okio(source.size() - j4);
                buffer.setSize$okio(buffer.size() + j4);
                j2 -= j4;
            }
            return;
        }
        "source == this".toString();
        throw new IllegalArgumentException("source == this");
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x008e, code lost:
    
        if (r16 == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0090, code lost:
    
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0091, code lost:
    
        return r12;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005c A[PHI: r0 r1 r2 r3
      0x005c: PHI (r0v8 okio.Segment) = (r0v7 okio.Segment), (r0v10 okio.Segment) binds: [B:20:0x0044, B:22:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x005c: PHI (r1v5 int) = (r1v4 int), (r1v7 int) binds: [B:20:0x0044, B:22:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x005c: PHI (r2v5 byte[]) = (r2v4 byte[]), (r2v7 byte[]) binds: [B:20:0x0044, B:22:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x005c: PHI (r3v7 int) = (r3v6 int), (r3v9 int) binds: [B:20:0x0044, B:22:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int selectPrefix(okio.Buffer r14, okio.Options r15, boolean r16) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "options"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            okio.Segment r8 = r14.head
            r14 = -2
            r7 = -1
            if (r8 != 0) goto L14
            if (r16 != 0) goto L13
            r14 = -1
        L13:
            return r14
        L14:
            byte[] r2 = r8.data
            int r4 = r8.pos
            int r1 = r8.limit
            int[] r13 = r15.getTrie$okio()
            r0 = r8
            r12 = -1
            r5 = 0
        L21:
            int r3 = r5 + 1
            r9 = r13[r5]
            int r10 = r3 + 1
            r3 = r13[r3]
            if (r3 == r7) goto L2c
            r12 = r3
        L2c:
            if (r0 == 0) goto L8e
            r11 = 0
            if (r9 >= 0) goto L63
            int r3 = -r9
            int r9 = r10 + r3
        L34:
            int r3 = r4 + 1
            r4 = r2[r4]
            r6 = r4 & 255(0xff, float:3.57E-43)
            int r5 = r10 + 1
            r4 = r13[r10]
            if (r6 == r4) goto L41
            return r12
        L41:
            if (r5 != r9) goto L61
            r4 = 1
        L44:
            if (r3 != r1) goto L5c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            okio.Segment r0 = r0.next
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r3 = r0.pos
            byte[] r2 = r0.data
            int r1 = r0.limit
            if (r0 != r8) goto L5c
            if (r4 == 0) goto L8e
            r0 = r11
        L59:
            r4 = r13[r5]
            goto L85
        L5c:
            if (r4 != 0) goto L59
            r4 = r3
            r10 = r5
            goto L34
        L61:
            r4 = 0
            goto L44
        L63:
            int r3 = r4 + 1
            r4 = r2[r4]
            r6 = r4 & 255(0xff, float:3.57E-43)
            int r5 = r10 + r9
        L6b:
            if (r10 != r5) goto L6e
            return r12
        L6e:
            r4 = r13[r10]
            if (r6 != r4) goto L88
            int r10 = r10 + r9
            r4 = r13[r10]
            if (r3 != r1) goto L85
            okio.Segment r0 = r0.next
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r3 = r0.pos
            byte[] r2 = r0.data
            int r1 = r0.limit
            if (r0 != r8) goto L85
            r0 = r11
        L85:
            if (r4 < 0) goto L8b
            return r4
        L88:
            int r10 = r10 + 1
            goto L6b
        L8b:
            int r5 = -r4
            r4 = r3
            goto L21
        L8e:
            if (r16 == 0) goto L91
            return r14
        L91:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.Buffer.selectPrefix(okio.Buffer, okio.Options, boolean):int");
    }

    public static final long commonIndexOf(okio.Buffer buffer, ByteString bytes, long j) {
        long j2 = j;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (bytes.size() > 0) {
            long j3 = 0;
            if (j2 >= 0) {
                Segment segment = buffer.head;
                if (segment == null) {
                    return -1L;
                }
                if (buffer.size() - j2 < j2) {
                    long size = buffer.size();
                    while (size > j2) {
                        segment = segment.prev;
                        Intrinsics.checkNotNull(segment);
                        size -= segment.limit - segment.pos;
                    }
                    byte[] bArrInternalArray$okio = bytes.internalArray$okio();
                    byte b = bArrInternalArray$okio[0];
                    int size2 = bytes.size();
                    long size3 = (buffer.size() - size2) + 1;
                    while (size < size3) {
                        byte[] bArr = segment.data;
                        int iMin = (int) Math.min(segment.limit, (segment.pos + size3) - size);
                        for (int i = (int) ((segment.pos + j2) - size); i < iMin; i++) {
                            if (bArr[i] == b && rangeEquals(segment, i + 1, bArrInternalArray$okio, 1, size2)) {
                                return (i - segment.pos) + size;
                            }
                        }
                        size += segment.limit - segment.pos;
                        segment = segment.next;
                        Intrinsics.checkNotNull(segment);
                        j2 = size;
                    }
                    return -1L;
                }
                while (true) {
                    long j4 = (segment.limit - segment.pos) + j3;
                    if (j4 > j2) {
                        break;
                    }
                    segment = segment.next;
                    Intrinsics.checkNotNull(segment);
                    j3 = j4;
                }
                byte[] bArrInternalArray$okio2 = bytes.internalArray$okio();
                byte b2 = bArrInternalArray$okio2[0];
                int size4 = bytes.size();
                long size5 = (buffer.size() - size4) + 1;
                while (j3 < size5) {
                    byte[] bArr2 = segment.data;
                    int iMin2 = (int) Math.min(segment.limit, (segment.pos + size5) - j3);
                    for (int i2 = (int) ((segment.pos + j2) - j3); i2 < iMin2; i2++) {
                        if (bArr2[i2] == b2 && rangeEquals(segment, i2 + 1, bArrInternalArray$okio2, 1, size4)) {
                            return (i2 - segment.pos) + j3;
                        }
                    }
                    j3 += segment.limit - segment.pos;
                    segment = segment.next;
                    Intrinsics.checkNotNull(segment);
                    j2 = j3;
                }
                return -1L;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fromIndex < 0: ");
            sb.append(j2);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        "bytes is empty".toString();
        throw new IllegalArgumentException("bytes is empty");
    }

    public static final long commonIndexOfElement(okio.Buffer buffer, ByteString targetBytes, long j) {
        int i;
        int i2;
        long j2 = j;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        long size = 0;
        if (j2 >= 0) {
            Segment segment = buffer.head;
            if (segment == null) {
                return -1L;
            }
            if (buffer.size() - j2 < j2) {
                size = buffer.size();
                while (size > j2) {
                    segment = segment.prev;
                    Intrinsics.checkNotNull(segment);
                    size -= segment.limit - segment.pos;
                }
                if (targetBytes.size() == 2) {
                    byte b = targetBytes.getByte(0);
                    byte b2 = targetBytes.getByte(1);
                    while (size < buffer.size()) {
                        byte[] bArr = segment.data;
                        i = (int) ((segment.pos + j2) - size);
                        int i3 = segment.limit;
                        while (i < i3) {
                            byte b3 = bArr[i];
                            if (b3 != b && b3 != b2) {
                                i++;
                            } else {
                                i2 = segment.pos;
                            }
                        }
                        size += segment.limit - segment.pos;
                        segment = segment.next;
                        Intrinsics.checkNotNull(segment);
                        j2 = size;
                    }
                } else {
                    byte[] bArrInternalArray$okio = targetBytes.internalArray$okio();
                    while (size < buffer.size()) {
                        byte[] bArr2 = segment.data;
                        i = (int) ((segment.pos + j2) - size);
                        int i4 = segment.limit;
                        while (i < i4) {
                            byte b4 = bArr2[i];
                            for (byte b5 : bArrInternalArray$okio) {
                                if (b4 == b5) {
                                    i2 = segment.pos;
                                }
                            }
                            i++;
                        }
                        size += segment.limit - segment.pos;
                        segment = segment.next;
                        Intrinsics.checkNotNull(segment);
                        j2 = size;
                    }
                }
                return -1L;
            }
            while (true) {
                long j3 = (segment.limit - segment.pos) + size;
                if (j3 > j2) {
                    break;
                }
                segment = segment.next;
                Intrinsics.checkNotNull(segment);
                size = j3;
            }
            if (targetBytes.size() == 2) {
                byte b6 = targetBytes.getByte(0);
                byte b7 = targetBytes.getByte(1);
                while (size < buffer.size()) {
                    byte[] bArr3 = segment.data;
                    i = (int) ((segment.pos + j2) - size);
                    int i5 = segment.limit;
                    while (i < i5) {
                        byte b8 = bArr3[i];
                        if (b8 != b6 && b8 != b7) {
                            i++;
                        } else {
                            i2 = segment.pos;
                        }
                    }
                    size += segment.limit - segment.pos;
                    segment = segment.next;
                    Intrinsics.checkNotNull(segment);
                    j2 = size;
                }
            } else {
                byte[] bArrInternalArray$okio2 = targetBytes.internalArray$okio();
                while (size < buffer.size()) {
                    byte[] bArr4 = segment.data;
                    i = (int) ((segment.pos + j2) - size);
                    int i6 = segment.limit;
                    while (i < i6) {
                        byte b9 = bArr4[i];
                        for (byte b10 : bArrInternalArray$okio2) {
                            if (b9 == b10) {
                                i2 = segment.pos;
                            }
                        }
                        i++;
                    }
                    size += segment.limit - segment.pos;
                    segment = segment.next;
                    Intrinsics.checkNotNull(segment);
                    j2 = size;
                }
            }
            return -1L;
            return (i - i2) + size;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fromIndex < 0: ");
        sb.append(j2);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public static final okio.Buffer commonWrite(okio.Buffer buffer, ByteString byteString, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.write$okio(buffer, i, i2);
        return buffer;
    }

    public static final okio.Buffer commonCopyTo(okio.Buffer buffer, okio.Buffer out, long j, long j2) {
        long j3 = j2;
        long j4 = j;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        SegmentedByteString.checkOffsetAndCount(buffer.size(), j4, j3);
        if (j3 == 0) {
            return buffer;
        }
        out.setSize$okio(out.size() + j3);
        Segment segment = buffer.head;
        while (true) {
            Intrinsics.checkNotNull(segment);
            int i = segment.limit;
            int i2 = segment.pos;
            if (j4 < i - i2) {
                break;
            }
            j4 -= i - i2;
            segment = segment.next;
        }
        while (j3 > 0) {
            Intrinsics.checkNotNull(segment);
            Segment segmentSharedCopy = segment.sharedCopy();
            int i3 = segmentSharedCopy.pos + ((int) j4);
            segmentSharedCopy.pos = i3;
            segmentSharedCopy.limit = Math.min(i3 + ((int) j3), segmentSharedCopy.limit);
            Segment segment2 = out.head;
            if (segment2 == null) {
                segmentSharedCopy.prev = segmentSharedCopy;
                segmentSharedCopy.next = segmentSharedCopy;
                out.head = segmentSharedCopy;
            } else {
                Intrinsics.checkNotNull(segment2);
                Segment segment3 = segment2.prev;
                Intrinsics.checkNotNull(segment3);
                segment3.push(segmentSharedCopy);
            }
            j3 -= segmentSharedCopy.limit - segmentSharedCopy.pos;
            segment = segment.next;
            j4 = 0;
        }
        return buffer;
    }

    public static final int commonRead(okio.Buffer buffer, byte[] sink, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        SegmentedByteString.checkOffsetAndCount(sink.length, i, i2);
        Segment segment = buffer.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(i2, segment.limit - segment.pos);
        byte[] bArr = segment.data;
        int i3 = segment.pos;
        ArraysKt.copyInto(bArr, sink, i, i3, i3 + iMin);
        segment.pos += iMin;
        buffer.setSize$okio(buffer.size() - iMin);
        if (segment.pos == segment.limit) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return iMin;
    }

    public static final okio.Buffer commonWrite(okio.Buffer buffer, byte[] source, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        long j = i2;
        SegmentedByteString.checkOffsetAndCount(source.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
            int iMin = Math.min(i3 - i, 8192 - segmentWritableSegment$okio.limit);
            int i4 = i + iMin;
            ArraysKt.copyInto(source, segmentWritableSegment$okio.data, segmentWritableSegment$okio.limit, i, i4);
            segmentWritableSegment$okio.limit += iMin;
            i = i4;
        }
        buffer.setSize$okio(buffer.size() + j);
        return buffer;
    }

    public static final long commonIndexOf(okio.Buffer buffer, byte b, long j, long j2) {
        Segment segment;
        int i;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        long size = 0;
        if (0 <= j && j <= j2) {
            if (j2 > buffer.size()) {
                j2 = buffer.size();
            }
            if (j == j2 || (segment = buffer.head) == null) {
                return -1L;
            }
            if (buffer.size() - j < j) {
                size = buffer.size();
                while (size > j) {
                    segment = segment.prev;
                    Intrinsics.checkNotNull(segment);
                    size -= segment.limit - segment.pos;
                }
                while (size < j2) {
                    byte[] bArr = segment.data;
                    int iMin = (int) Math.min(segment.limit, (segment.pos + j2) - size);
                    i = (int) ((segment.pos + j) - size);
                    while (i < iMin) {
                        if (bArr[i] != b) {
                            i++;
                        }
                    }
                    size += segment.limit - segment.pos;
                    segment = segment.next;
                    Intrinsics.checkNotNull(segment);
                    j = size;
                }
                return -1L;
            }
            while (true) {
                long j3 = (segment.limit - segment.pos) + size;
                if (j3 > j) {
                    break;
                }
                segment = segment.next;
                Intrinsics.checkNotNull(segment);
                size = j3;
            }
            while (size < j2) {
                byte[] bArr2 = segment.data;
                int iMin2 = (int) Math.min(segment.limit, (segment.pos + j2) - size);
                i = (int) ((segment.pos + j) - size);
                while (i < iMin2) {
                    if (bArr2[i] != b) {
                        i++;
                    }
                }
                size += segment.limit - segment.pos;
                segment = segment.next;
                Intrinsics.checkNotNull(segment);
                j = size;
            }
            return -1L;
            return (i - segment.pos) + size;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("size=");
        sb.append(buffer.size());
        sb.append(" fromIndex=");
        sb.append(j);
        sb.append(" toIndex=");
        sb.append(j2);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public static final okio.Buffer commonWriteUtf8(okio.Buffer buffer, String string, int i, int i2) {
        char cCharAt;
        char cCharAt2;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        if (i >= 0) {
            if (i2 >= i) {
                if (i2 > string.length()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("endIndex > string.length: ");
                    sb.append(i2);
                    sb.append(" > ");
                    sb.append(string.length());
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalArgumentException(strRelease);
                }
                while (i < i2) {
                    char cCharAt3 = string.charAt(i);
                    if (cCharAt3 < 128) {
                        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
                        byte[] bArr = segmentWritableSegment$okio.data;
                        int i3 = segmentWritableSegment$okio.limit - i;
                        int iMin = Math.min(i2, 8192 - i3);
                        int i4 = i + 1;
                        bArr[i + i3] = (byte) cCharAt3;
                        while (true) {
                            i = i4;
                            if (i4 >= iMin || (cCharAt = string.charAt(i4)) >= 128) {
                                break;
                            }
                            i4++;
                            bArr[i + i3] = (byte) cCharAt;
                        }
                        int i5 = segmentWritableSegment$okio.limit;
                        int i6 = (i3 + i4) - i5;
                        segmentWritableSegment$okio.limit = i5 + i6;
                        buffer.setSize$okio(buffer.size() + i6);
                    } else {
                        if (cCharAt3 < 2048) {
                            Segment segmentWritableSegment$okio2 = buffer.writableSegment$okio(2);
                            byte[] bArr2 = segmentWritableSegment$okio2.data;
                            int i7 = segmentWritableSegment$okio2.limit;
                            bArr2[i7] = (byte) ((cCharAt3 >> 6) | 192);
                            bArr2[i7 + 1] = (byte) ((cCharAt3 & '?') | 128);
                            segmentWritableSegment$okio2.limit = i7 + 2;
                            buffer.setSize$okio(buffer.size() + 2);
                        } else if (cCharAt3 >= 55296 && cCharAt3 <= 57343) {
                            int i8 = i + 1;
                            if (i8 < i2) {
                                cCharAt2 = string.charAt(i8);
                            } else {
                                cCharAt2 = 0;
                            }
                            if (cCharAt3 <= 56319 && 56320 <= cCharAt2 && cCharAt2 < 57344) {
                                int i9 = (((cCharAt3 & 1023) << 10) | (cCharAt2 & 1023)) + LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
                                Segment segmentWritableSegment$okio3 = buffer.writableSegment$okio(4);
                                byte[] bArr3 = segmentWritableSegment$okio3.data;
                                int i10 = segmentWritableSegment$okio3.limit;
                                bArr3[i10] = (byte) ((i9 >> 18) | ReportExperiment.MASK_REPORT);
                                bArr3[i10 + 1] = (byte) (((i9 >> 12) & 63) | 128);
                                bArr3[i10 + 2] = (byte) (((i9 >> 6) & 63) | 128);
                                bArr3[i10 + 3] = (byte) ((i9 & 63) | 128);
                                segmentWritableSegment$okio3.limit = i10 + 4;
                                buffer.setSize$okio(buffer.size() + 4);
                                i += 2;
                            } else {
                                buffer.writeByte(63);
                                i = i8;
                            }
                        } else {
                            Segment segmentWritableSegment$okio4 = buffer.writableSegment$okio(3);
                            byte[] bArr4 = segmentWritableSegment$okio4.data;
                            int i11 = segmentWritableSegment$okio4.limit;
                            bArr4[i11] = (byte) ((cCharAt3 >> '\f') | 224);
                            bArr4[i11 + 1] = (byte) ((63 & (cCharAt3 >> 6)) | 128);
                            bArr4[i11 + 2] = (byte) ((cCharAt3 & '?') | 128);
                            segmentWritableSegment$okio4.limit = i11 + 3;
                            buffer.setSize$okio(buffer.size() + 3);
                        }
                        i++;
                    }
                }
                return buffer;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("endIndex < beginIndex: ");
            sb2.append(i2);
            sb2.append(" < ");
            sb2.append(i);
            String strRelease2 = StringBuilderCache.release(sb2);
            strRelease2.toString();
            throw new IllegalArgumentException(strRelease2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("beginIndex < 0: ");
        sb3.append(i);
        String strRelease3 = StringBuilderCache.release(sb3);
        strRelease3.toString();
        throw new IllegalArgumentException(strRelease3);
    }

    public static /* synthetic */ int selectPrefix$default(okio.Buffer buffer, Options options, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return selectPrefix(buffer, options, z);
    }

    public static final boolean commonRangeEquals(okio.Buffer buffer, long j, ByteString bytes, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (j < 0 || i < 0 || i2 < 0 || buffer.size() - j < i2 || bytes.size() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (buffer.getByte(i3 + j) != bytes.getByte(i + i3)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean rangeEquals(Segment segment, int i, byte[] bytes, int i2, int i3) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        int i4 = segment.limit;
        byte[] bArr = segment.data;
        while (i2 < i3) {
            if (i == i4) {
                segment = segment.next;
                Intrinsics.checkNotNull(segment);
                bArr = segment.data;
                i = segment.pos;
                i4 = segment.limit;
            }
            if (bArr[i] != bytes[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public static /* synthetic */ okio.Buffer commonWrite$default(okio.Buffer buffer, ByteString byteString, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = byteString.size();
        }
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.write$okio(buffer, i, i2);
        return buffer;
    }
}
