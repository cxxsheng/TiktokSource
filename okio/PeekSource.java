package okio;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PeekSource implements Source {
    public final Buffer buffer;
    public boolean closed;
    public int expectedPos;
    public Segment expectedSegment;
    public long pos;
    public final BufferedSource upstream;

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.closed = true;
    }

    @Override // okio.Source
    public Timeout timeout() {
        return this.upstream.timeout();
    }

    public PeekSource(BufferedSource upstream) {
        int i;
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        this.upstream = upstream;
        Buffer buffer = upstream.getBuffer();
        this.buffer = buffer;
        Segment segment = buffer.head;
        this.expectedSegment = segment;
        if (segment != null) {
            i = segment.pos;
        } else {
            i = -1;
        }
        this.expectedPos = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if (r1 == r0.pos) goto L12;
     */
    @Override // okio.Source
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long read(okio.Buffer r11, long r12) {
        /*
            r10 = this;
            java.lang.String r0 = "sink"
            r5 = r11
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r3 = 0
            int r2 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r2 < 0) goto L7b
            boolean r0 = r10.closed
            r0 = r0 ^ 1
            if (r0 == 0) goto L70
            okio.Segment r1 = r10.expectedSegment
            if (r1 == 0) goto L25
            okio.Buffer r0 = r10.buffer
            okio.Segment r0 = r0.head
            if (r1 != r0) goto L65
            int r1 = r10.expectedPos
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.pos
            if (r1 != r0) goto L65
        L25:
            if (r2 != 0) goto L28
            return r3
        L28:
            okio.BufferedSource r4 = r10.upstream
            long r2 = r10.pos
            r0 = 1
            long r2 = r2 + r0
            boolean r0 = r4.request(r2)
            if (r0 != 0) goto L38
            r0 = -1
            return r0
        L38:
            okio.Segment r0 = r10.expectedSegment
            if (r0 != 0) goto L4b
            okio.Buffer r0 = r10.buffer
            okio.Segment r0 = r0.head
            if (r0 == 0) goto L4b
            r10.expectedSegment = r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.pos
            r10.expectedPos = r0
        L4b:
            okio.Buffer r0 = r10.buffer
            long r2 = r0.size()
            long r0 = r10.pos
            long r2 = r2 - r0
            long r8 = java.lang.Math.min(r12, r2)
            okio.Buffer r4 = r10.buffer
            long r6 = r10.pos
            r4.copyTo(r5, r6, r8)
            long r0 = r10.pos
            long r0 = r0 + r8
            r10.pos = r0
            return r8
        L65:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Peek source is invalid because upstream source was used"
            r0.toString()
            r1.<init>(r0)
            throw r1
        L70:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "closed"
            r0.toString()
            r1.<init>(r0)
            throw r1
        L7b:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "byteCount < 0: "
            r1.append(r0)
            r1.append(r12)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.PeekSource.read(okio.Buffer, long):long");
    }
}
