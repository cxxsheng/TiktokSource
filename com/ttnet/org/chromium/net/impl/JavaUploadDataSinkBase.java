package com.ttnet.org.chromium.net.impl;

import com.bytedance.memoryx.StringBuilderCache;
import com.ttnet.org.chromium.net.UploadDataProvider;
import com.ttnet.org.chromium.net.UploadDataSink;
import com.ttnet.org.chromium.net.impl.JavaUrlRequestUtils;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes49.dex */
public abstract class JavaUploadDataSinkBase extends UploadDataSink {
    public ByteBuffer mBuffer;
    public final Executor mExecutor;
    public final AtomicInteger mSinkState = new AtomicInteger(3);
    public long mTotalBytes;
    public final UploadDataProvider mUploadProvider;
    public final Executor mUserUploadExecutor;
    public long mWrittenBytes;

    public abstract void finish();

    public abstract Runnable getErrorSettingRunnable(JavaUrlRequestUtils.CheckedRunnable checkedRunnable);

    public abstract Runnable getUploadErrorSettingRunnable(JavaUrlRequestUtils.CheckedRunnable checkedRunnable);

    public abstract void initializeRead();

    public abstract void initializeStart(long j);

    public abstract int processSuccessfulRead(ByteBuffer byteBuffer);

    public abstract void processUploadError(Throwable th);

    public void startRead() {
        this.mExecutor.execute(getErrorSettingRunnable(new JavaUrlRequestUtils.CheckedRunnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUploadDataSinkBase.3
            @Override // com.ttnet.org.chromium.net.impl.JavaUrlRequestUtils.CheckedRunnable
            public void run() {
                JavaUploadDataSinkBase.this.initializeRead();
                JavaUploadDataSinkBase.this.mSinkState.set(0);
                JavaUploadDataSinkBase.this.executeOnUploadExecutor(new JavaUrlRequestUtils.CheckedRunnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUploadDataSinkBase.3.1
                    @Override // com.ttnet.org.chromium.net.impl.JavaUrlRequestUtils.CheckedRunnable
                    public void run() {
                        JavaUploadDataSinkBase javaUploadDataSinkBase = JavaUploadDataSinkBase.this;
                        javaUploadDataSinkBase.mUploadProvider.read(javaUploadDataSinkBase, javaUploadDataSinkBase.mBuffer);
                    }
                });
            }
        }));
    }

    @Override // com.ttnet.org.chromium.net.UploadDataSink
    public void onRewindSucceeded() {
        if (this.mSinkState.compareAndSet(1, 2)) {
            startRead();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRewindSucceeded() called when not awaiting a rewind; in state: ");
        sb.append(this.mSinkState.get());
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    @Override // com.ttnet.org.chromium.net.UploadDataSink
    public void onReadError(Exception exc) {
        processUploadError(exc);
    }

    @Override // com.ttnet.org.chromium.net.UploadDataSink
    public void onRewindError(Exception exc) {
        processUploadError(exc);
    }

    public void executeOnUploadExecutor(JavaUrlRequestUtils.CheckedRunnable checkedRunnable) {
        try {
            this.mUserUploadExecutor.execute(getUploadErrorSettingRunnable(checkedRunnable));
        } catch (RejectedExecutionException e) {
            processUploadError(e);
        }
    }

    public void start(final boolean z) {
        executeOnUploadExecutor(new JavaUrlRequestUtils.CheckedRunnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUploadDataSinkBase.4
            @Override // com.ttnet.org.chromium.net.impl.JavaUrlRequestUtils.CheckedRunnable
            public void run() {
                JavaUploadDataSinkBase javaUploadDataSinkBase = JavaUploadDataSinkBase.this;
                javaUploadDataSinkBase.mTotalBytes = javaUploadDataSinkBase.mUploadProvider.getLength();
                JavaUploadDataSinkBase javaUploadDataSinkBase2 = JavaUploadDataSinkBase.this;
                long j = javaUploadDataSinkBase2.mTotalBytes;
                if (j == 0) {
                    javaUploadDataSinkBase2.finish();
                    return;
                }
                if (j > 0 && j < 8192) {
                    javaUploadDataSinkBase2.mBuffer = ByteBuffer.allocateDirect(((int) j) + 1);
                } else {
                    javaUploadDataSinkBase2.mBuffer = ByteBuffer.allocateDirect(8192);
                }
                JavaUploadDataSinkBase javaUploadDataSinkBase3 = JavaUploadDataSinkBase.this;
                javaUploadDataSinkBase3.initializeStart(javaUploadDataSinkBase3.mTotalBytes);
                if (z) {
                    JavaUploadDataSinkBase.this.startRead();
                    return;
                }
                JavaUploadDataSinkBase.this.mSinkState.set(1);
                JavaUploadDataSinkBase javaUploadDataSinkBase4 = JavaUploadDataSinkBase.this;
                javaUploadDataSinkBase4.mUploadProvider.rewind(javaUploadDataSinkBase4);
            }
        });
    }

    @Override // com.ttnet.org.chromium.net.UploadDataSink
    public void onReadSucceeded(final boolean z) {
        if (this.mSinkState.compareAndSet(0, 2)) {
            this.mExecutor.execute(getErrorSettingRunnable(new JavaUrlRequestUtils.CheckedRunnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUploadDataSinkBase.2
                @Override // com.ttnet.org.chromium.net.impl.JavaUrlRequestUtils.CheckedRunnable
                public void run() {
                    JavaUploadDataSinkBase.this.mBuffer.flip();
                    JavaUploadDataSinkBase javaUploadDataSinkBase = JavaUploadDataSinkBase.this;
                    long j = javaUploadDataSinkBase.mTotalBytes;
                    if (j != -1 && j - javaUploadDataSinkBase.mWrittenBytes < javaUploadDataSinkBase.mBuffer.remaining()) {
                        JavaUploadDataSinkBase.this.processUploadError(new IllegalArgumentException(String.format(Locale.getDefault(), "Read upload data length %d exceeds expected length %d", Long.valueOf(JavaUploadDataSinkBase.this.mWrittenBytes + r0.mBuffer.remaining()), Long.valueOf(JavaUploadDataSinkBase.this.mTotalBytes))));
                        return;
                    }
                    JavaUploadDataSinkBase.access$214(JavaUploadDataSinkBase.this, r2.processSuccessfulRead(r2.mBuffer));
                    JavaUploadDataSinkBase javaUploadDataSinkBase2 = JavaUploadDataSinkBase.this;
                    long j2 = javaUploadDataSinkBase2.mWrittenBytes;
                    long j3 = javaUploadDataSinkBase2.mTotalBytes;
                    if (j2 < j3 || (j3 == -1 && !z)) {
                        javaUploadDataSinkBase2.mBuffer.clear();
                        JavaUploadDataSinkBase.this.mSinkState.set(0);
                        JavaUploadDataSinkBase.this.executeOnUploadExecutor(new JavaUrlRequestUtils.CheckedRunnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUploadDataSinkBase.2.1
                            @Override // com.ttnet.org.chromium.net.impl.JavaUrlRequestUtils.CheckedRunnable
                            public void run() {
                                JavaUploadDataSinkBase javaUploadDataSinkBase3 = JavaUploadDataSinkBase.this;
                                javaUploadDataSinkBase3.mUploadProvider.read(javaUploadDataSinkBase3, javaUploadDataSinkBase3.mBuffer);
                            }
                        });
                    } else if (j3 == -1) {
                        javaUploadDataSinkBase2.finish();
                    } else if (j3 == j2) {
                        javaUploadDataSinkBase2.finish();
                    } else {
                        javaUploadDataSinkBase2.processUploadError(new IllegalArgumentException(String.format(Locale.getDefault(), "Read upload data length %d exceeds expected length %d", Long.valueOf(JavaUploadDataSinkBase.this.mWrittenBytes), Long.valueOf(JavaUploadDataSinkBase.this.mTotalBytes))));
                    }
                }
            }));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReadSucceeded() called when not awaiting a read result; in state: ");
        sb.append(this.mSinkState.get());
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public static /* synthetic */ long access$214(JavaUploadDataSinkBase javaUploadDataSinkBase, long j) {
        long j2 = javaUploadDataSinkBase.mWrittenBytes + j;
        javaUploadDataSinkBase.mWrittenBytes = j2;
        return j2;
    }

    public JavaUploadDataSinkBase(final Executor executor, Executor executor2, UploadDataProvider uploadDataProvider) {
        this.mUserUploadExecutor = new Executor() { // from class: com.ttnet.org.chromium.net.impl.JavaUploadDataSinkBase.1
            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                try {
                    executor.execute(runnable);
                } catch (RejectedExecutionException e) {
                    JavaUploadDataSinkBase.this.processUploadError(e);
                }
            }
        };
        this.mExecutor = executor2;
        this.mUploadProvider = uploadDataProvider;
    }
}
