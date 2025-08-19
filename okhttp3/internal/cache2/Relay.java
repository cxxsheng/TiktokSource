package okhttp3.internal.cache2;

import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.ByteString;
import okio.Source;
import okio.Timeout;

/* loaded from: classes47.dex */
public final class Relay {
    public static final ByteString PREFIX_CLEAN = ByteString.encodeUtf8("OkHttp cache v1\n");
    public static final ByteString PREFIX_DIRTY = ByteString.encodeUtf8("OkHttp DIRTY :(\n");
    public final long bufferMaxSize;
    public boolean complete;
    public RandomAccessFile file;
    public final ByteString metadata;
    public int sourceCount;
    public Source upstream;
    public long upstreamPos;
    public Thread upstreamReader;
    public final Buffer upstreamBuffer = new Buffer();
    public final Buffer buffer = new Buffer();

    public class RelaySource implements Source {
        public FileOperator fileOperator;
        public long sourcePos;
        public final Timeout timeout = new Timeout();

        @Override // okio.Source
        public Timeout timeout() {
            return this.timeout;
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.fileOperator == null) {
                return;
            }
            RandomAccessFile randomAccessFile = null;
            this.fileOperator = null;
            synchronized (Relay.this) {
                Relay relay = Relay.this;
                int i = relay.sourceCount - 1;
                relay.sourceCount = i;
                if (i == 0) {
                    RandomAccessFile randomAccessFile2 = relay.file;
                    relay.file = null;
                    randomAccessFile = randomAccessFile2;
                }
            }
            if (randomAccessFile != null) {
                Util.closeQuietly(randomAccessFile);
            }
        }

        public RelaySource() {
            this.fileOperator = new FileOperator(Relay.this.file.getChannel());
        }

        @Override // okio.Source
        public long read(Buffer buffer, long j) throws IOException {
            long j2;
            char c;
            Relay relay;
            if (this.fileOperator != null) {
                synchronized (Relay.this) {
                    while (true) {
                        long j3 = this.sourcePos;
                        Relay relay2 = Relay.this;
                        j2 = relay2.upstreamPos;
                        if (j3 == j2) {
                            if (relay2.complete) {
                                return -1L;
                            }
                            if (relay2.upstreamReader != null) {
                                this.timeout.waitUntilNotified(relay2);
                            } else {
                                relay2.upstreamReader = ThreadMethodProxy.currentThread();
                                c = 1;
                                break;
                            }
                        } else {
                            long size = j2 - relay2.buffer.size();
                            long j4 = this.sourcePos;
                            if (j4 < size) {
                                c = 2;
                            } else {
                                long jMin = Math.min(j, j2 - j4);
                                Relay.this.buffer.copyTo(buffer, this.sourcePos - size, jMin);
                                this.sourcePos += jMin;
                                return jMin;
                            }
                        }
                    }
                    if (c == 2) {
                        long jMin2 = Math.min(j, j2 - this.sourcePos);
                        this.fileOperator.read(this.sourcePos + 32, buffer, jMin2);
                        this.sourcePos += jMin2;
                        return jMin2;
                    }
                    try {
                        Relay relay3 = Relay.this;
                        long j5 = relay3.upstream.read(relay3.upstreamBuffer, relay3.bufferMaxSize);
                        if (j5 == -1) {
                            Relay.this.commit(j2);
                            synchronized (Relay.this) {
                                Relay relay4 = Relay.this;
                                relay4.upstreamReader = null;
                                relay4.notifyAll();
                            }
                            return -1L;
                        }
                        long jMin3 = Math.min(j5, j);
                        Relay.this.upstreamBuffer.copyTo(buffer, 0L, jMin3);
                        this.sourcePos += jMin3;
                        this.fileOperator.write(j2 + 32, Relay.this.upstreamBuffer.clone(), j5);
                        synchronized (Relay.this) {
                            Relay relay5 = Relay.this;
                            relay5.buffer.write(relay5.upstreamBuffer, j5);
                            long size2 = Relay.this.buffer.size();
                            Relay relay6 = Relay.this;
                            if (size2 > relay6.bufferMaxSize) {
                                Buffer buffer2 = relay6.buffer;
                                buffer2.skip(buffer2.size() - Relay.this.bufferMaxSize);
                            }
                            relay = Relay.this;
                            relay.upstreamPos += j5;
                        }
                        synchronized (relay) {
                            Relay relay7 = Relay.this;
                            relay7.upstreamReader = null;
                            relay7.notifyAll();
                        }
                        return jMin3;
                    } catch (Throwable th) {
                        synchronized (Relay.this) {
                            Relay relay8 = Relay.this;
                            relay8.upstreamReader = null;
                            relay8.notifyAll();
                            throw th;
                        }
                    }
                }
            }
            throw new IllegalStateException("closed");
        }
    }

    public ByteString metadata() {
        return this.metadata;
    }

    public boolean isClosed() {
        if (this.file == null) {
            return true;
        }
        return false;
    }

    public Source newSource() {
        synchronized (this) {
            if (this.file == null) {
                return null;
            }
            this.sourceCount++;
            return new RelaySource();
        }
    }

    private void writeMetadata(long j) throws IOException {
        Buffer buffer = new Buffer();
        buffer.write(this.metadata);
        new FileOperator(this.file.getChannel()).write(32 + j, buffer, this.metadata.size());
    }

    public void commit(long j) throws IOException {
        writeMetadata(j);
        this.file.getChannel().force(false);
        writeHeader(PREFIX_CLEAN, j, this.metadata.size());
        this.file.getChannel().force(false);
        synchronized (this) {
            this.complete = true;
        }
        Util.closeQuietly(this.upstream);
        this.upstream = null;
    }

    public static Relay read(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        FileOperator fileOperator = new FileOperator(randomAccessFile.getChannel());
        Buffer buffer = new Buffer();
        fileOperator.read(0L, buffer, 32L);
        if (buffer.readByteString(r2.size()).equals(PREFIX_CLEAN)) {
            long j = buffer.readLong();
            long j2 = buffer.readLong();
            Buffer buffer2 = new Buffer();
            fileOperator.read(j + 32, buffer2, j2);
            return new Relay(randomAccessFile, null, j, buffer2.readByteString(), 0L);
        }
        throw new IOException("unreadable cache file");
    }

    private void writeHeader(ByteString byteString, long j, long j2) throws IOException {
        Buffer buffer = new Buffer();
        buffer.write(byteString);
        buffer.writeLong(j);
        buffer.writeLong(j2);
        if (buffer.size() == 32) {
            new FileOperator(this.file.getChannel()).write(0L, buffer, 32L);
            return;
        }
        throw new IllegalArgumentException();
    }

    public static Relay edit(File file, Source source, ByteString byteString, long j) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        Relay relay = new Relay(randomAccessFile, source, 0L, byteString, j);
        randomAccessFile.setLength(0L);
        relay.writeHeader(PREFIX_DIRTY, -1L, -1L);
        return relay;
    }

    public Relay(RandomAccessFile randomAccessFile, Source source, long j, ByteString byteString, long j2) {
        boolean z;
        this.file = randomAccessFile;
        this.upstream = source;
        if (source == null) {
            z = true;
        } else {
            z = false;
        }
        this.complete = z;
        this.upstreamPos = j;
        this.metadata = byteString;
        this.bufferMaxSize = j2;
    }
}
