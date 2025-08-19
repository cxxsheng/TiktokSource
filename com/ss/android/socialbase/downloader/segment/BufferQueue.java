package com.ss.android.socialbase.downloader.segment;

/* loaded from: classes35.dex */
public class BufferQueue implements IInput, IOutput, IBufferPool {
    public int bufferCount;
    public final int bufferSize;
    public volatile boolean closed;
    public final int maxBufferCount;
    public Buffer rHead;
    public Buffer rSafe;
    public Buffer rTail;
    public Buffer wHead;
    public Buffer wTail;
    public final Object wLock = new Object();
    public final Object rLock = new Object();

    public void close() {
        this.closed = true;
        synchronized (this.wLock) {
            this.wLock.notifyAll();
        }
        synchronized (this.rLock) {
            this.rLock.notifyAll();
        }
    }

    @Override // com.ss.android.socialbase.downloader.segment.IInput
    public Buffer read() {
        Buffer buffer;
        Buffer buffer2 = this.rSafe;
        if (buffer2 != null) {
            this.rSafe = buffer2.next;
            buffer2.next = null;
            return buffer2;
        }
        synchronized (this.rLock) {
            buffer = this.rHead;
            while (buffer == null) {
                if (!this.closed) {
                    this.rLock.wait();
                    buffer = this.rHead;
                } else {
                    throw new StreamClosedException("read");
                }
            }
            this.rSafe = buffer.next;
            this.rTail = null;
            this.rHead = null;
            buffer.next = null;
        }
        return buffer;
    }

    @Override // com.ss.android.socialbase.downloader.segment.IBufferPool
    public Buffer obtain() {
        synchronized (this.wLock) {
            if (!this.closed) {
                Buffer buffer = this.wHead;
                if (buffer == null) {
                    int i = this.bufferCount;
                    if (i < this.maxBufferCount) {
                        this.bufferCount = i + 1;
                        return new Buffer(this.bufferSize);
                    }
                    do {
                        this.wLock.wait();
                        if (!this.closed) {
                            buffer = this.wHead;
                        } else {
                            throw new StreamClosedException("obtain");
                        }
                    } while (buffer == null);
                }
                this.wHead = buffer.next;
                if (buffer == this.wTail) {
                    this.wTail = null;
                }
                buffer.next = null;
                return buffer;
            }
            throw new StreamClosedException("obtain");
        }
    }

    @Override // com.ss.android.socialbase.downloader.segment.IBufferPool
    public void recycle(Buffer buffer) {
        synchronized (this.wLock) {
            Buffer buffer2 = this.wTail;
            if (buffer2 == null) {
                this.wTail = buffer;
                this.wHead = buffer;
            } else {
                buffer2.next = buffer;
                this.wTail = buffer;
            }
            this.wLock.notify();
        }
    }

    @Override // com.ss.android.socialbase.downloader.segment.IOutput
    public void write(Buffer buffer) {
        synchronized (this.rLock) {
            Buffer buffer2 = this.rTail;
            if (buffer2 == null) {
                this.rTail = buffer;
                this.rHead = buffer;
                this.rLock.notify();
            } else {
                buffer2.next = buffer;
                this.rTail = buffer;
            }
        }
    }

    public BufferQueue(int i, int i2) {
        i = i < 64 ? 64 : i;
        i2 = i2 < 8192 ? 8192 : i2;
        this.maxBufferCount = i;
        this.bufferSize = i2;
    }
}
