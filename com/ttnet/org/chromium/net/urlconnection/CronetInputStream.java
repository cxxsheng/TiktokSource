package com.ttnet.org.chromium.net.urlconnection;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes48.dex */
public class CronetInputStream extends InputStream {
    public ByteBuffer mBuffer;
    public IOException mException;
    public final CronetHttpURLConnection mHttpURLConnection;
    public boolean mResponseDataCompleted;

    private boolean hasUnreadData() {
        ByteBuffer byteBuffer = this.mBuffer;
        if (byteBuffer != null && byteBuffer.hasRemaining()) {
            return true;
        }
        return false;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        CronetHttpURLConnection cronetHttpURLConnection = this.mHttpURLConnection;
        if (cronetHttpURLConnection != null) {
            cronetHttpURLConnection.disconnect();
        }
        super.close();
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        if (this.mResponseDataCompleted) {
            IOException iOException = this.mException;
            if (iOException == null) {
                return 0;
            }
            throw iOException;
        }
        if (!hasUnreadData()) {
            return 0;
        }
        return this.mBuffer.remaining();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        getMoreDataIfNeeded();
        if (hasUnreadData()) {
            return this.mBuffer.get() & 255;
        }
        return -1;
    }

    private void getMoreDataIfNeeded() throws IOException {
        int inputStreamBufferSize;
        if (this.mResponseDataCompleted) {
            IOException iOException = this.mException;
            if (iOException == null) {
                return;
            } else {
                throw iOException;
            }
        }
        if (!hasUnreadData()) {
            if (this.mBuffer == null) {
                if (this.mHttpURLConnection.getInputStreamBufferSize() >= 8192) {
                    inputStreamBufferSize = this.mHttpURLConnection.getInputStreamBufferSize();
                } else {
                    inputStreamBufferSize = 32768;
                }
                this.mBuffer = ByteBuffer.allocateDirect(inputStreamBufferSize);
            }
            this.mBuffer.clear();
            this.mHttpURLConnection.getMoreData(this.mBuffer);
            IOException iOException2 = this.mException;
            if (iOException2 == null) {
                ByteBuffer byteBuffer = this.mBuffer;
                if (byteBuffer != null) {
                    byteBuffer.flip();
                    return;
                }
                return;
            }
            throw iOException2;
        }
    }

    public CronetInputStream(CronetHttpURLConnection cronetHttpURLConnection) {
        this.mHttpURLConnection = cronetHttpURLConnection;
    }

    public void setResponseDataCompleted(IOException iOException) {
        this.mException = iOException;
        this.mResponseDataCompleted = true;
        this.mBuffer = null;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i >= 0 && i2 >= 0 && i + i2 <= bArr.length) {
            if (i2 == 0) {
                return 0;
            }
            getMoreDataIfNeeded();
            if (hasUnreadData()) {
                int iMin = Math.min(this.mBuffer.limit() - this.mBuffer.position(), i2);
                this.mBuffer.get(bArr, i, iMin);
                return iMin;
            }
            return -1;
        }
        throw new IndexOutOfBoundsException();
    }
}
