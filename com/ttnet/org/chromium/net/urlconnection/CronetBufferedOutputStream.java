package com.ttnet.org.chromium.net.urlconnection;

import com.bytedance.memoryx.StringBuilderCache;
import com.ttnet.org.chromium.net.UploadDataProvider;
import com.ttnet.org.chromium.net.UploadDataSink;
import java.io.IOException;
import java.net.ProtocolException;
import java.nio.ByteBuffer;

/* loaded from: classes49.dex */
public final class CronetBufferedOutputStream extends CronetOutputStream {
    public ByteBuffer mBuffer;
    public boolean mConnected;
    public final CronetHttpURLConnection mConnection;
    public final int mInitialContentLength;
    public final UploadDataProvider mUploadDataProvider = new UploadDataProviderImpl();

    @Override // com.ttnet.org.chromium.net.urlconnection.CronetOutputStream
    public void checkReceivedEnoughContent() {
    }

    @Override // com.ttnet.org.chromium.net.urlconnection.CronetOutputStream
    public UploadDataProvider getUploadDataProvider() {
        return this.mUploadDataProvider;
    }

    public class UploadDataProviderImpl extends UploadDataProvider {
        @Override // com.ttnet.org.chromium.net.UploadDataProvider
        public long getLength() {
            int iPosition;
            CronetBufferedOutputStream cronetBufferedOutputStream = CronetBufferedOutputStream.this;
            int i = cronetBufferedOutputStream.mInitialContentLength;
            if (i == -1) {
                boolean z = cronetBufferedOutputStream.mConnected;
                ByteBuffer byteBuffer = cronetBufferedOutputStream.mBuffer;
                if (z) {
                    iPosition = byteBuffer.limit();
                } else {
                    iPosition = byteBuffer.position();
                }
                return iPosition;
            }
            return i;
        }

        public UploadDataProviderImpl() {
        }

        @Override // com.ttnet.org.chromium.net.UploadDataProvider
        public void rewind(UploadDataSink uploadDataSink) {
            CronetBufferedOutputStream.this.mBuffer.position(0);
            uploadDataSink.onRewindSucceeded();
        }

        @Override // com.ttnet.org.chromium.net.UploadDataProvider
        public void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (iRemaining < CronetBufferedOutputStream.this.mBuffer.remaining()) {
                byteBuffer.put(CronetBufferedOutputStream.this.mBuffer.array(), CronetBufferedOutputStream.this.mBuffer.position(), iRemaining);
                ByteBuffer byteBuffer2 = CronetBufferedOutputStream.this.mBuffer;
                byteBuffer2.position(byteBuffer2.position() + iRemaining);
            } else {
                byteBuffer.put(CronetBufferedOutputStream.this.mBuffer);
            }
            uploadDataSink.onReadSucceeded(false);
        }
    }

    @Override // com.ttnet.org.chromium.net.urlconnection.CronetOutputStream
    public void setConnected() throws ProtocolException {
        this.mConnected = true;
        if (this.mBuffer.position() >= this.mInitialContentLength) {
            this.mBuffer.flip();
            return;
        }
        throw new ProtocolException("Content received is less than Content-Length");
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        checkNotClosed();
        ensureCanWrite(1);
        this.mBuffer.put((byte) i);
    }

    public CronetBufferedOutputStream(CronetHttpURLConnection cronetHttpURLConnection) {
        if (cronetHttpURLConnection != null) {
            this.mConnection = cronetHttpURLConnection;
            this.mInitialContentLength = -1;
            this.mBuffer = ByteBuffer.allocate(16384);
            return;
        }
        throw null;
    }

    private void ensureCanWrite(int i) throws ProtocolException {
        if (this.mInitialContentLength != -1 && this.mBuffer.position() + i > this.mInitialContentLength) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exceeded content-length limit of ");
            sb.append(this.mInitialContentLength);
            sb.append(" bytes");
            throw new ProtocolException(StringBuilderCache.release(sb));
        }
        if (!this.mConnected) {
            if (this.mInitialContentLength != -1 || this.mBuffer.limit() - this.mBuffer.position() > i) {
                return;
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(Math.max(this.mBuffer.capacity() * 2, this.mBuffer.capacity() + i));
            this.mBuffer.flip();
            byteBufferAllocate.put(this.mBuffer);
            this.mBuffer = byteBufferAllocate;
            return;
        }
        throw new IllegalStateException("Use setFixedLengthStreamingMode() or setChunkedStreamingMode() for writing after connect");
    }

    public CronetBufferedOutputStream(CronetHttpURLConnection cronetHttpURLConnection, long j) {
        if (cronetHttpURLConnection != null) {
            if (j <= 2147483647L) {
                if (j >= 0) {
                    this.mConnection = cronetHttpURLConnection;
                    int i = (int) j;
                    this.mInitialContentLength = i;
                    this.mBuffer = ByteBuffer.allocate(i);
                    return;
                }
                throw new IllegalArgumentException("Content length < 0.");
            }
            throw new IllegalArgumentException("Use setFixedLengthStreamingMode() or setChunkedStreamingMode() for requests larger than 2GB.");
        }
        throw new NullPointerException("Argument connection cannot be null.");
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        checkNotClosed();
        ensureCanWrite(i2);
        this.mBuffer.put(bArr, i, i2);
    }
}
