package com.ttnet.org.chromium.net.urlconnection;

import com.ttnet.org.chromium.net.UploadDataProvider;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes49.dex */
public abstract class CronetOutputStream extends OutputStream {
    public boolean mClosed;
    public IOException mException;
    public boolean mRequestCompleted;

    public abstract void checkReceivedEnoughContent();

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.mClosed = true;
    }

    public abstract UploadDataProvider getUploadDataProvider();

    public abstract void setConnected();

    public void checkNoException() throws IOException {
        IOException iOException = this.mException;
        if (iOException == null) {
        } else {
            throw iOException;
        }
    }

    public void checkNotClosed() throws IOException {
        if (!this.mRequestCompleted) {
            if (!this.mClosed) {
            } else {
                throw new IOException("Stream has been closed.");
            }
        } else {
            checkNoException();
            throw new IOException("Writing after request completed.");
        }
    }

    public void setRequestCompleted(IOException iOException) {
        this.mException = iOException;
        this.mRequestCompleted = true;
    }
}
