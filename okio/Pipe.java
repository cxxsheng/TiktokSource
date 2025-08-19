package okio;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class Pipe {
    public final Buffer buffer = new Buffer();
    public boolean canceled;
    public final Condition condition;
    public Sink foldedSink;
    public final ReentrantLock lock;
    public final long maxBufferSize;
    public final Sink sink;
    public boolean sinkClosed;
    public final Source source;
    public boolean sourceClosed;

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "sink", imports = {}))
    /* renamed from: -deprecated_sink, reason: not valid java name */
    public final Sink m3626deprecated_sink() {
        return this.sink;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "source", imports = {}))
    /* renamed from: -deprecated_source, reason: not valid java name */
    public final Source m3627deprecated_source() {
        return this.source;
    }

    public final Buffer getBuffer$okio() {
        return this.buffer;
    }

    public final boolean getCanceled$okio() {
        return this.canceled;
    }

    public final Condition getCondition() {
        return this.condition;
    }

    public final Sink getFoldedSink$okio() {
        return this.foldedSink;
    }

    public final ReentrantLock getLock() {
        return this.lock;
    }

    public final long getMaxBufferSize$okio() {
        return this.maxBufferSize;
    }

    public final boolean getSinkClosed$okio() {
        return this.sinkClosed;
    }

    public final boolean getSourceClosed$okio() {
        return this.sourceClosed;
    }

    public final Sink sink() {
        return this.sink;
    }

    public final Source source() {
        return this.source;
    }

    public final void cancel() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.canceled = true;
            this.buffer.clear();
            this.condition.signalAll();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void setCanceled$okio(boolean z) {
        this.canceled = z;
    }

    public final void setFoldedSink$okio(Sink sink) {
        this.foldedSink = sink;
    }

    public final void setSinkClosed$okio(boolean z) {
        this.sinkClosed = z;
    }

    public final void setSourceClosed$okio(boolean z) {
        this.sourceClosed = z;
    }

    public Pipe(long j) {
        this.maxBufferSize = j;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        Intrinsics.checkNotNullExpressionValue(conditionNewCondition, "newCondition(...)");
        this.condition = conditionNewCondition;
        if (j >= 1) {
            this.sink = new Sink() { // from class: okio.Pipe.sink.1
                public final Timeout timeout = new Timeout();

                @Override // okio.Sink
                public Timeout timeout() {
                    return this.timeout;
                }

                @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                    ReentrantLock lock = Pipe.this.getLock();
                    Pipe pipe = Pipe.this;
                    lock.lock();
                    try {
                        if (pipe.getSinkClosed$okio()) {
                            return;
                        }
                        Sink foldedSink$okio = pipe.getFoldedSink$okio();
                        if (foldedSink$okio == null) {
                            if (pipe.getSourceClosed$okio() && pipe.getBuffer$okio().size() > 0) {
                                throw new IOException("source is closed");
                            }
                            pipe.setSinkClosed$okio(true);
                            pipe.getCondition().signalAll();
                            foldedSink$okio = null;
                        }
                        if (foldedSink$okio != null) {
                            Pipe pipe2 = Pipe.this;
                            Timeout timeout = foldedSink$okio.timeout();
                            Timeout timeout2 = pipe2.sink().timeout();
                            long jTimeoutNanos = timeout.timeoutNanos();
                            long jMinTimeout = Timeout.Companion.minTimeout(timeout2.timeoutNanos(), timeout.timeoutNanos());
                            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                            timeout.timeout(jMinTimeout, timeUnit);
                            if (timeout.hasDeadline()) {
                                long jDeadlineNanoTime = timeout.deadlineNanoTime();
                                if (timeout2.hasDeadline()) {
                                    timeout.deadlineNanoTime(Math.min(timeout.deadlineNanoTime(), timeout2.deadlineNanoTime()));
                                }
                                try {
                                    foldedSink$okio.close();
                                    timeout.timeout(jTimeoutNanos, timeUnit);
                                    if (timeout2.hasDeadline()) {
                                        timeout.deadlineNanoTime(jDeadlineNanoTime);
                                        return;
                                    }
                                    return;
                                } catch (Throwable th) {
                                    timeout.timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
                                    if (timeout2.hasDeadline()) {
                                        timeout.deadlineNanoTime(jDeadlineNanoTime);
                                    }
                                    throw th;
                                }
                            }
                            if (timeout2.hasDeadline()) {
                                timeout.deadlineNanoTime(timeout2.deadlineNanoTime());
                            }
                            try {
                                foldedSink$okio.close();
                                timeout.timeout(jTimeoutNanos, timeUnit);
                                if (timeout2.hasDeadline()) {
                                    timeout.clearDeadline();
                                }
                            } catch (Throwable th2) {
                                timeout.timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
                                if (timeout2.hasDeadline()) {
                                    timeout.clearDeadline();
                                }
                                throw th2;
                            }
                        }
                    } finally {
                        lock.unlock();
                    }
                }

                @Override // okio.Sink, java.io.Flushable
                public void flush() {
                    ReentrantLock lock = Pipe.this.getLock();
                    Pipe pipe = Pipe.this;
                    lock.lock();
                    try {
                        if (!pipe.getSinkClosed$okio()) {
                            if (!pipe.getCanceled$okio()) {
                                Sink foldedSink$okio = pipe.getFoldedSink$okio();
                                if (foldedSink$okio == null) {
                                    if (pipe.getSourceClosed$okio() && pipe.getBuffer$okio().size() > 0) {
                                        throw new IOException("source is closed");
                                    }
                                    foldedSink$okio = null;
                                }
                                if (foldedSink$okio != null) {
                                    Pipe pipe2 = Pipe.this;
                                    Timeout timeout = foldedSink$okio.timeout();
                                    Timeout timeout2 = pipe2.sink().timeout();
                                    long jTimeoutNanos = timeout.timeoutNanos();
                                    long jMinTimeout = Timeout.Companion.minTimeout(timeout2.timeoutNanos(), timeout.timeoutNanos());
                                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                                    timeout.timeout(jMinTimeout, timeUnit);
                                    if (timeout.hasDeadline()) {
                                        long jDeadlineNanoTime = timeout.deadlineNanoTime();
                                        if (timeout2.hasDeadline()) {
                                            timeout.deadlineNanoTime(Math.min(timeout.deadlineNanoTime(), timeout2.deadlineNanoTime()));
                                        }
                                        try {
                                            foldedSink$okio.flush();
                                            timeout.timeout(jTimeoutNanos, timeUnit);
                                            if (timeout2.hasDeadline()) {
                                                timeout.deadlineNanoTime(jDeadlineNanoTime);
                                                return;
                                            }
                                            return;
                                        } catch (Throwable th) {
                                            timeout.timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
                                            if (timeout2.hasDeadline()) {
                                                timeout.deadlineNanoTime(jDeadlineNanoTime);
                                            }
                                            throw th;
                                        }
                                    }
                                    if (timeout2.hasDeadline()) {
                                        timeout.deadlineNanoTime(timeout2.deadlineNanoTime());
                                    }
                                    try {
                                        foldedSink$okio.flush();
                                        timeout.timeout(jTimeoutNanos, timeUnit);
                                        if (timeout2.hasDeadline()) {
                                            timeout.clearDeadline();
                                            return;
                                        }
                                        return;
                                    } catch (Throwable th2) {
                                        timeout.timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
                                        if (timeout2.hasDeadline()) {
                                            timeout.clearDeadline();
                                        }
                                        throw th2;
                                    }
                                }
                                return;
                            }
                            throw new IOException("canceled");
                        }
                        "closed".toString();
                        throw new IllegalStateException("closed");
                    } finally {
                        lock.unlock();
                    }
                }

                /* JADX WARN: Code restructure failed: missing block: B:27:0x007e, code lost:
                
                    if (r7 == null) goto L75;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:28:0x0080, code lost:
                
                    r0 = r12.this$0;
                    r4 = r7.timeout();
                    r11 = r0.sink().timeout();
                    r2 = r4.timeoutNanos();
                    r0 = okio.Timeout.Companion.minTimeout(r11.timeoutNanos(), r4.timeoutNanos());
                    r10 = java.util.concurrent.TimeUnit.NANOSECONDS;
                    r4.timeout(r0, r10);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:29:0x00a9, code lost:
                
                    if (r4.hasDeadline() == false) goto L43;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:30:0x00ab, code lost:
                
                    r0 = r4.deadlineNanoTime();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:31:0x00b3, code lost:
                
                    if (r11.hasDeadline() == false) goto L61;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:32:0x00b5, code lost:
                
                    r4.deadlineNanoTime(java.lang.Math.min(r4.deadlineNanoTime(), r11.deadlineNanoTime()));
                 */
                /* JADX WARN: Code restructure failed: missing block: B:33:0x00c4, code lost:
                
                    r7.write(r13, r14);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:34:0x00c7, code lost:
                
                    r4.timeout(r2, r10);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:35:0x00ce, code lost:
                
                    if (r11.hasDeadline() == false) goto L76;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:36:0x00d0, code lost:
                
                    r4.deadlineNanoTime(r0);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:37:0x00d3, code lost:
                
                    return;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:38:0x00d4, code lost:
                
                    r6 = move-exception;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:39:0x00d5, code lost:
                
                    r4.timeout(r2, java.util.concurrent.TimeUnit.NANOSECONDS);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:40:0x00de, code lost:
                
                    if (r11.hasDeadline() != false) goto L41;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:41:0x00e0, code lost:
                
                    r4.deadlineNanoTime(r0);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:42:0x00e3, code lost:
                
                    throw r6;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:44:0x00e8, code lost:
                
                    if (r11.hasDeadline() == false) goto L63;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:45:0x00ea, code lost:
                
                    r4.deadlineNanoTime(r11.deadlineNanoTime());
                 */
                /* JADX WARN: Code restructure failed: missing block: B:46:0x00f1, code lost:
                
                    r7.write(r13, r14);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:47:0x00f5, code lost:
                
                    r1 = move-exception;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:48:0x00f6, code lost:
                
                    r4.timeout(r2, java.util.concurrent.TimeUnit.NANOSECONDS);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:49:0x00ff, code lost:
                
                    if (r11.hasDeadline() != false) goto L50;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:50:0x0101, code lost:
                
                    r4.clearDeadline();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:51:0x0104, code lost:
                
                    throw r1;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:52:0x0105, code lost:
                
                    r4.timeout(r2, r10);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:53:0x010c, code lost:
                
                    if (r11.hasDeadline() == false) goto L77;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:54:0x010e, code lost:
                
                    r4.clearDeadline();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:55:0x0111, code lost:
                
                    return;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:75:?, code lost:
                
                    return;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:76:?, code lost:
                
                    return;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:77:?, code lost:
                
                    return;
                 */
                @Override // okio.Sink
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void write(okio.Buffer r13, long r14) {
                    /*
                        Method dump skipped, instructions count: 290
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: okio.Pipe.AnonymousClass1.write(okio.Buffer, long):void");
                }
            };
            this.source = new Source() { // from class: okio.Pipe.source.1
                public final Timeout timeout = new Timeout();

                @Override // okio.Source
                public Timeout timeout() {
                    return this.timeout;
                }

                @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                    ReentrantLock lock = Pipe.this.getLock();
                    Pipe pipe = Pipe.this;
                    lock.lock();
                    try {
                        pipe.setSourceClosed$okio(true);
                        pipe.getCondition().signalAll();
                    } finally {
                        lock.unlock();
                    }
                }

                @Override // okio.Source
                public long read(Buffer sink, long j2) {
                    Intrinsics.checkNotNullParameter(sink, "sink");
                    ReentrantLock lock = Pipe.this.getLock();
                    Pipe pipe = Pipe.this;
                    lock.lock();
                    try {
                        if (!pipe.getSourceClosed$okio()) {
                            if (pipe.getCanceled$okio()) {
                                throw new IOException("canceled");
                            }
                            while (pipe.getBuffer$okio().size() == 0) {
                                if (!pipe.getSinkClosed$okio()) {
                                    this.timeout.awaitSignal(pipe.getCondition());
                                    if (pipe.getCanceled$okio()) {
                                        throw new IOException("canceled");
                                    }
                                } else {
                                    lock.unlock();
                                    return -1L;
                                }
                            }
                            long j3 = pipe.getBuffer$okio().read(sink, j2);
                            pipe.getCondition().signalAll();
                            return j3;
                        }
                        "closed".toString();
                        throw new IllegalStateException("closed");
                    } finally {
                        lock.unlock();
                    }
                }
            };
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("maxBufferSize < 1: ");
        sb.append(j);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public final void fold(Sink sink) {
        Buffer buffer;
        Intrinsics.checkNotNullParameter(sink, "sink");
        while (true) {
            this.lock.lock();
            try {
                boolean z = false;
                if (this.foldedSink == null) {
                    if (!this.canceled) {
                        boolean z2 = this.sinkClosed;
                        Buffer buffer2 = null;
                        if (this.buffer.exhausted()) {
                            this.sourceClosed = true;
                            this.foldedSink = sink;
                            z = true;
                            buffer = null;
                        } else {
                            buffer = new Buffer();
                            Buffer buffer3 = this.buffer;
                            buffer.write(buffer3, buffer3.size());
                            this.condition.signalAll();
                        }
                        if (z) {
                            if (z2) {
                                sink.close();
                                return;
                            }
                            return;
                        }
                        if (buffer != null) {
                            buffer2 = buffer;
                        } else {
                            try {
                                Intrinsics.throwUninitializedPropertyAccessException("sinkBuffer");
                            } catch (Throwable th) {
                                this.lock.lock();
                                try {
                                    this.sourceClosed = true;
                                    this.condition.signalAll();
                                    throw th;
                                } finally {
                                }
                            }
                        }
                        sink.write(buffer2, buffer.size());
                        sink.flush();
                    } else {
                        this.foldedSink = sink;
                        throw new IOException("canceled");
                    }
                } else {
                    "sink already folded".toString();
                    throw new IllegalStateException("sink already folded");
                }
            } finally {
            }
        }
    }

    private final void forward(Sink sink, Function1<? super Sink, Unit> function1) {
        Timeout timeout = sink.timeout();
        Timeout timeout2 = sink().timeout();
        long jTimeoutNanos = timeout.timeoutNanos();
        long jMinTimeout = Timeout.Companion.minTimeout(timeout2.timeoutNanos(), timeout.timeoutNanos());
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        timeout.timeout(jMinTimeout, timeUnit);
        if (timeout.hasDeadline()) {
            long jDeadlineNanoTime = timeout.deadlineNanoTime();
            if (timeout2.hasDeadline()) {
                timeout.deadlineNanoTime(Math.min(timeout.deadlineNanoTime(), timeout2.deadlineNanoTime()));
            }
            try {
                function1.invoke(sink);
                InlineMarker.finallyStart(1);
                timeout.timeout(jTimeoutNanos, timeUnit);
                if (timeout2.hasDeadline()) {
                    timeout.deadlineNanoTime(jDeadlineNanoTime);
                }
                InlineMarker.finallyEnd(1);
                return;
            } catch (Throwable th) {
                InlineMarker.finallyStart(1);
                timeout.timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
                if (timeout2.hasDeadline()) {
                    timeout.deadlineNanoTime(jDeadlineNanoTime);
                }
                InlineMarker.finallyEnd(1);
                throw th;
            }
        }
        if (timeout2.hasDeadline()) {
            timeout.deadlineNanoTime(timeout2.deadlineNanoTime());
        }
        try {
            function1.invoke(sink);
            InlineMarker.finallyStart(1);
            timeout.timeout(jTimeoutNanos, timeUnit);
            if (timeout2.hasDeadline()) {
                timeout.clearDeadline();
            }
            InlineMarker.finallyEnd(1);
        } catch (Throwable th2) {
            InlineMarker.finallyStart(1);
            timeout.timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
            if (timeout2.hasDeadline()) {
                timeout.clearDeadline();
            }
            InlineMarker.finallyEnd(1);
            throw th2;
        }
    }
}
