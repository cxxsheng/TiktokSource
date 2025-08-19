package okio;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class InputStreamSource implements Source {
    public final InputStream input;
    public final Timeout timeout;

    @Override // okio.Source
    public Timeout timeout() {
        return this.timeout;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.input.close();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("source(");
        sb.append(this.input);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public InputStreamSource(InputStream input, Timeout timeout) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.input = input;
        this.timeout = timeout;
    }

    @Override // okio.Source
    public long read(Buffer sink, long j) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j == 0) {
            return 0L;
        }
        if (j >= 0) {
            try {
                this.timeout.throwIfReached();
                Segment segmentWritableSegment$okio = sink.writableSegment$okio(1);
                int i = this.input.read(segmentWritableSegment$okio.data, segmentWritableSegment$okio.limit, (int) Math.min(j, 8192 - segmentWritableSegment$okio.limit));
                if (i == -1) {
                    if (segmentWritableSegment$okio.pos == segmentWritableSegment$okio.limit) {
                        sink.head = segmentWritableSegment$okio.pop();
                        SegmentPool.recycle(segmentWritableSegment$okio);
                        return -1L;
                    }
                    return -1L;
                }
                segmentWritableSegment$okio.limit += i;
                long j2 = i;
                sink.setSize$okio(sink.size() + j2);
                return j2;
            } catch (AssertionError e) {
                if (Okio.isAndroidGetsocknameError(e)) {
                    throw new IOException(e);
                }
                throw e;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("byteCount < 0: ");
        sb.append(j);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }
}
