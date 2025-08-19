package com.bytedance.geckox.buffer.stream;

import X.C1559740qa9;
import X.C21445518pW;
import X.InterfaceC1560510qbO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.utils.GeckoExecutors;
import com.bytedance.iesgurd.meta.PrepareMeta;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.OutputStream;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes26.dex */
public final class BufferOutputStream extends OutputStream {
    public long currentSize;
    public C21445518pW httpRequestInfo;
    public long lastCallbackTime;
    public InterfaceC1560510qbO mBuffer;
    public PrepareMeta meta;
    public long totalSize;
    public C1559740qa9 updateParams;

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        flush();
    }

    public final C21445518pW getHttpRequestInfo() {
        return this.httpRequestInfo;
    }

    public final long position() {
        return this.mBuffer.position();
    }

    public final void setHttpRequestInfo(C21445518pW c21445518pW) {
        this.httpRequestInfo = c21445518pW;
    }

    public final void position(long j) {
        this.mBuffer.position(j);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.mBuffer.write(bArr);
        onProgress(bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        this.mBuffer.write(i);
        onProgress(4);
    }

    private final void onProgress(int i) {
        this.currentSize += i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastCallbackTime < 100 && this.currentSize < this.totalSize) {
            return;
        }
        this.lastCallbackTime = jCurrentTimeMillis;
        final C1559740qa9 c1559740qa9 = this.updateParams;
        final UpdatePackage pack = this.meta.getPack();
        final long j = this.totalSize;
        final long j2 = this.currentSize;
        if (c1559740qa9.LJIIL == null && c1559740qa9.LIZJ == null) {
            return;
        }
        GeckoExecutors.LIZ().execute(new Runnable() { // from class: X.0qWb
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                Function1<C347501Gk, Unit> function1 = c1559740qa9.LJIIL;
                if (function1 != 0) {
                    function1.invoke(new Object(pack.getAccessKey(), pack.getChannel(), j, j2) { // from class: X.01Gk
                        public final String LIZ;
                        public final String LIZIZ;
                        public final long LIZJ;
                        public final long LIZLLL;

                        public final Object[] LIZ() {
                            return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
                        }

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (obj instanceof C347501Gk) {
                                return CheckNpe.checkEqual(((C347501Gk) obj).LIZ(), LIZ());
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return Objects.hash(LIZ());
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("IESGurdUpdateProgressInfo:%s,%s,%s,%s", LIZ());
                        }

                        {
                            this.LIZ = str;
                            this.LIZIZ = str;
                            this.LIZJ = j;
                            this.LIZLLL = j;
                        }
                    });
                }
                GeckoUpdateListener geckoUpdateListener = c1559740qa9.LIZJ;
                if (geckoUpdateListener != null) {
                    try {
                        geckoUpdateListener.onDownloadProgress(pack, j, j2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.gec5.GeckoUpdateParams$onUpdateProgress$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onDownloadProgress exception: ");
                        sb.append(th.getMessage());
                        GeckoLogger.LJFF(StringBuilderCache.release(sb));
                    }
                }
            }
        });
    }

    public final void write(long j, int i) {
        synchronized (this) {
            this.mBuffer.position(j);
            this.mBuffer.write(i);
            onProgress(4);
        }
    }

    public final void write(long j, byte[] bArr) {
        synchronized (this) {
            this.mBuffer.position(j);
            this.mBuffer.write(bArr);
            onProgress(bArr.length);
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        this.mBuffer.LIZ(i, i2, bArr);
        onProgress(i2);
    }

    public BufferOutputStream(InterfaceC1560510qbO interfaceC1560510qbO, C1559740qa9 c1559740qa9, PrepareMeta prepareMeta, long j) {
        this.mBuffer = interfaceC1560510qbO;
        this.updateParams = c1559740qa9;
        this.meta = prepareMeta;
        this.totalSize = j;
    }

    public final void write(long j, byte[] bArr, int i, int i2) {
        synchronized (this) {
            this.mBuffer.position(j);
            this.mBuffer.LIZ(i, i2, bArr);
            onProgress(i2);
        }
    }
}
