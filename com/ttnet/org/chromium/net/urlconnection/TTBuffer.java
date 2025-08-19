package com.ttnet.org.chromium.net.urlconnection;

import com.bytedance.memoryx.StringBuilderCache;
import com.ttnet.org.chromium.base.Logger;
import java.io.EOFException;

/* loaded from: classes48.dex */
public final class TTBuffer {
    public Segment head;
    public int size;

    public byte get() {
        if (this.size <= 0) {
            return (byte) 0;
        }
        byte[] bArr = new byte[1];
        read(bArr, 0, 1);
        return bArr[0];
    }

    public void releaseAllSegments() {
        while (true) {
            Segment segment = this.head;
            if (segment != null) {
                this.head = segment.release();
            } else {
                return;
            }
        }
    }

    public Segment getWritableSegment() {
        Segment segment = this.head;
        if (segment == null) {
            Segment segmentTake = SegmentPool.take();
            this.head = segmentTake;
            segmentTake.prev = segmentTake;
            segmentTake.next = segmentTake;
            return segmentTake;
        }
        Segment segment2 = segment.prev;
        if (!segment2.isWritable()) {
            segment2.push(SegmentPool.take());
        }
        return this.head.prev;
    }

    public static void checkOffsetAndCount(long j, long j2, long j3) {
        if ((j2 | j3) >= 0 && j2 <= j && j - j2 >= j3) {
        } else {
            throw new ArrayIndexOutOfBoundsException(String.format("size=%s offset=%s byteCount=%s", Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3)));
        }
    }

    private int read(byte[] bArr, int i, int i2) {
        checkOffsetAndCount(bArr.length, i, i2);
        Segment segment = this.head;
        if (segment == null) {
            return -1;
        }
        int innerBufferTo = segment.getInnerBufferTo(bArr, i, i2);
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("head curReadLength is ");
            sb.append(innerBufferTo);
            Logger.d("TTBuffer", StringBuilderCache.release(sb));
        }
        this.size -= innerBufferTo;
        if (!segment.getInnerBuffer().hasRemaining()) {
            this.head = segment.release();
        }
        return innerBufferTo;
    }

    public int readToByteArray(byte[] bArr, int i, int i2) throws EOFException {
        checkOffsetAndCount(bArr.length, i, i2);
        int iMin = Math.min(this.size, i2);
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start get buffer, size is ");
            sb.append(this.size);
            sb.append(" byteCount is ");
            sb.append(i2);
            Logger.d("TTBuffer", StringBuilderCache.release(sb));
        }
        int i3 = i;
        while (iMin > 0) {
            int i4 = read(bArr, i3, iMin);
            if (i4 != -1) {
                i3 += i4;
                iMin -= i4;
                if (Logger.debug()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("get segment buffer, n is ");
                    sb2.append(i4);
                    sb2.append(" offset is ");
                    sb2.append(i3);
                    sb2.append(" bytesRead is ");
                    sb2.append(iMin);
                    Logger.d("TTBuffer", StringBuilderCache.release(sb2));
                }
            } else {
                throw new EOFException();
            }
        }
        return i3 - i;
    }
}
