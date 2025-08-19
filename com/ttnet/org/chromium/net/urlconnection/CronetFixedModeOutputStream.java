package com.ttnet.org.chromium.net.urlconnection;

import com.bytedance.memoryx.StringBuilderCache;
import com.ttnet.org.chromium.net.UploadDataProvider;
import com.ttnet.org.chromium.net.UploadDataSink;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.HttpRetryException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;

/* loaded from: classes49.dex */
public final class CronetFixedModeOutputStream extends CronetOutputStream {
    public static int sDefaultBufferLength = 16384;
    public final ByteBuffer mBuffer;
    public long mBytesWritten;
    public final CronetHttpURLConnection mConnection;
    public final long mContentLength;
    public boolean mIsRewinding;
    public final MessageLoop mMessageLoop;
    public boolean mSupportRewind;
    public final UploadDataProvider mUploadDataProvider = new UploadDataProviderImpl();

    @Override // com.ttnet.org.chromium.net.urlconnection.CronetOutputStream
    public void setConnected() {
    }

    @Override // com.ttnet.org.chromium.net.urlconnection.CronetOutputStream
    public UploadDataProvider getUploadDataProvider() {
        return this.mUploadDataProvider;
    }

    public class UploadDataProviderImpl extends UploadDataProvider {
        @Override // com.ttnet.org.chromium.net.UploadDataProvider
        public long getLength() {
            return CronetFixedModeOutputStream.this.mContentLength;
        }

        public UploadDataProviderImpl() {
        }

        @Override // com.ttnet.org.chromium.net.UploadDataProvider
        public void rewind(UploadDataSink uploadDataSink) {
            CronetFixedModeOutputStream cronetFixedModeOutputStream = CronetFixedModeOutputStream.this;
            if (cronetFixedModeOutputStream.mSupportRewind) {
                cronetFixedModeOutputStream.mIsRewinding = true;
                cronetFixedModeOutputStream.mBuffer.rewind();
                uploadDataSink.onRewindSucceeded();
                return;
            }
            uploadDataSink.onRewindError(new HttpRetryException("Cannot retry streamed Http body", -1));
        }

        @Override // com.ttnet.org.chromium.net.UploadDataProvider
        public void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) {
            if (byteBuffer.remaining() >= CronetFixedModeOutputStream.this.mBuffer.remaining()) {
                byteBuffer.put(CronetFixedModeOutputStream.this.mBuffer);
                CronetFixedModeOutputStream.this.mBuffer.clear();
                uploadDataSink.onReadSucceeded(false);
                CronetFixedModeOutputStream cronetFixedModeOutputStream = CronetFixedModeOutputStream.this;
                if (!cronetFixedModeOutputStream.mIsRewinding) {
                    cronetFixedModeOutputStream.mMessageLoop.quit();
                    return;
                }
                return;
            }
            int iLimit = CronetFixedModeOutputStream.this.mBuffer.limit();
            ByteBuffer byteBuffer2 = CronetFixedModeOutputStream.this.mBuffer;
            byteBuffer2.limit(byteBuffer2.position() + byteBuffer.remaining());
            byteBuffer.put(CronetFixedModeOutputStream.this.mBuffer);
            CronetFixedModeOutputStream.this.mBuffer.limit(iLimit);
            uploadDataSink.onReadSucceeded(false);
        }
    }

    private void ensureBufferHasRemaining() throws IOException {
        if (!this.mBuffer.hasRemaining()) {
            this.mSupportRewind = false;
            uploadBufferInternal();
        }
    }

    private void uploadIfComplete() throws IOException {
        if (this.mBytesWritten == this.mContentLength) {
            uploadBufferInternal();
        }
    }

    private void uploadBufferInternal() throws IOException {
        checkNotClosed();
        this.mBuffer.flip();
        executeMessageLoop(this.mConnection.getReadTimeout());
        checkNoException();
    }

    @Override // com.ttnet.org.chromium.net.urlconnection.CronetOutputStream
    public void checkReceivedEnoughContent() throws ProtocolException {
        if (this.mBytesWritten >= this.mContentLength) {
        } else {
            throw new ProtocolException("Content received is less than Content-Length.");
        }
    }

    public static void setDefaultBufferLengthForTesting(int i) {
        sDefaultBufferLength = i;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        checkNotClosed();
        checkNotExceedContentLength(1);
        ensureBufferHasRemaining();
        this.mBuffer.put((byte) i);
        this.mBytesWritten++;
        uploadIfComplete();
    }

    private void checkNotExceedContentLength(int i) throws ProtocolException {
        if (this.mBytesWritten + i <= this.mContentLength) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("expected ");
        sb.append(this.mContentLength - this.mBytesWritten);
        sb.append(" bytes but received ");
        sb.append(i);
        throw new ProtocolException(StringBuilderCache.release(sb));
    }

    private void executeMessageLoop(int i) throws InterruptedIOException {
        try {
            this.mMessageLoop.loop(i);
        } catch (SocketTimeoutException unused) {
            CronetHttpURLConnection cronetHttpURLConnection = this.mConnection;
            if (cronetHttpURLConnection != null) {
                cronetHttpURLConnection.onUploadTimeout();
                this.mMessageLoop.reset();
                this.mMessageLoop.loop(i / 2);
            }
        } catch (Exception e) {
            CronetHttpURLConnection cronetHttpURLConnection2 = this.mConnection;
            if (cronetHttpURLConnection2 != null) {
                cronetHttpURLConnection2.cancelWithException("Unexpected request usage, caught in CronetFixedModeOutputStream", e);
                this.mMessageLoop.reset();
                this.mMessageLoop.loop(i / 2);
            }
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        checkNotClosed();
        if (bArr.length - i >= i2 && i >= 0 && i2 >= 0) {
            checkNotExceedContentLength(i2);
            int i3 = i2;
            while (i3 > 0) {
                ensureBufferHasRemaining();
                int iMin = Math.min(i3, this.mBuffer.remaining());
                this.mBuffer.put(bArr, (i + i2) - i3, iMin);
                i3 -= iMin;
            }
            this.mBytesWritten += i2;
            uploadIfComplete();
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    public CronetFixedModeOutputStream(CronetHttpURLConnection cronetHttpURLConnection, long j, int i, MessageLoop messageLoop) {
        if (cronetHttpURLConnection != null) {
            if (j >= 0) {
                this.mContentLength = j;
                this.mBuffer = ByteBuffer.allocate((int) Math.min(j, Math.max(sDefaultBufferLength, i)));
                this.mConnection = cronetHttpURLConnection;
                this.mMessageLoop = messageLoop;
                this.mBytesWritten = 0L;
                this.mSupportRewind = true;
                this.mIsRewinding = false;
                return;
            }
            throw new IllegalArgumentException("Content length must be larger than 0 for non-chunked upload.");
        }
        throw null;
    }
}
