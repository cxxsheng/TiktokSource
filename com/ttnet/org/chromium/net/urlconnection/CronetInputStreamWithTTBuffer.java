package com.ttnet.org.chromium.net.urlconnection;

import com.bytedance.memoryx.StringBuilderCache;
import com.ttnet.org.chromium.base.Logger;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes48.dex */
public class CronetInputStreamWithTTBuffer extends CronetInputStream {
    public boolean mReadDone;
    public TTBuffer mTTBuffer;

    private void ensureReadFromCronetDone() throws IOException {
        if (!this.mReadDone) {
            readAllBytesFromCronet();
        }
    }

    @Override // com.ttnet.org.chromium.net.urlconnection.CronetInputStream, java.io.InputStream
    public int available() throws IOException {
        ensureReadFromCronetDone();
        TTBuffer tTBuffer = this.mTTBuffer;
        int i = tTBuffer.size;
        if (i == 0) {
            if (this.mException == null) {
                return 0;
            }
            tTBuffer.releaseAllSegments();
            throw this.mException;
        }
        if (i <= 0) {
            return 0;
        }
        return i;
    }

    @Override // com.ttnet.org.chromium.net.urlconnection.CronetInputStream, java.io.InputStream
    public int read() throws IOException {
        ensureReadFromCronetDone();
        TTBuffer tTBuffer = this.mTTBuffer;
        if (tTBuffer.size > 0) {
            return tTBuffer.get() & 255;
        }
        return -1;
    }

    private void readAllBytesFromCronet() throws IOException {
        if (this.mReadDone) {
            return;
        }
        if (Logger.debug()) {
            Logger.d("TTBuffer", "calling ensureReadFromCronetDone");
        }
        this.mTTBuffer = new TTBuffer();
        while (true) {
            Segment writableSegment = this.mTTBuffer.getWritableSegment();
            ByteBuffer innerBuffer = writableSegment.getInnerBuffer();
            if (Logger.debug()) {
                Logger.d("TTBuffer", "getMoreData");
            }
            int iPosition = innerBuffer.position();
            this.mHttpURLConnection.getMoreData(innerBuffer);
            if (this.mException == null) {
                int iPosition2 = innerBuffer.position() - iPosition;
                if (iPosition2 == 0) {
                    if (iPosition == 0) {
                        if (Logger.debug()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("no new data, release empty segment ");
                            sb.append(this.mTTBuffer.size);
                            Logger.d("TTBuffer", StringBuilderCache.release(sb));
                        }
                        writableSegment.release();
                    } else {
                        if (Logger.debug()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("no new data, save this segment ");
                            sb2.append(this.mTTBuffer.size);
                            Logger.d("TTBuffer", StringBuilderCache.release(sb2));
                        }
                        writableSegment.completeRead();
                    }
                    this.mReadDone = true;
                    return;
                }
                TTBuffer tTBuffer = this.mTTBuffer;
                int i = tTBuffer.size + iPosition2;
                tTBuffer.size = i;
                if (i <= 5242880) {
                    if (writableSegment.isWritable()) {
                        if (Logger.debug()) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("new data, continue read with this segment ");
                            sb3.append(this.mTTBuffer.size);
                            sb3.append(" remaining: ");
                            sb3.append(innerBuffer.remaining());
                            Logger.d("TTBuffer", StringBuilderCache.release(sb3));
                        }
                    } else {
                        if (Logger.debug()) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("new data but full, will use new segment next ");
                            sb4.append(this.mTTBuffer.size);
                            Logger.d("TTBuffer", StringBuilderCache.release(sb4));
                        }
                        writableSegment.completeRead();
                    }
                } else {
                    tTBuffer.releaseAllSegments();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("Download too large ");
                    sb5.append(this.mTTBuffer.size);
                    sb5.append(" ");
                    sb5.append(5242880);
                    throw new IOException(StringBuilderCache.release(sb5));
                }
            } else {
                this.mTTBuffer.releaseAllSegments();
                throw this.mException;
            }
        }
    }

    public CronetInputStreamWithTTBuffer(CronetHttpURLConnection cronetHttpURLConnection) {
        super(cronetHttpURLConnection);
    }

    @Override // com.ttnet.org.chromium.net.urlconnection.CronetInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        ensureReadFromCronetDone();
        if (bArr.length == 0) {
            return 0;
        }
        TTBuffer tTBuffer = this.mTTBuffer;
        if (tTBuffer.size > 0) {
            return tTBuffer.readToByteArray(bArr, i, i2);
        }
        return -1;
    }
}
