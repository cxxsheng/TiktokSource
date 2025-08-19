package com.bytedance.geckox.buffer.impl;

import X.C1560530qbQ;
import X.InterfaceC1560510qbO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;

/* loaded from: classes26.dex */
public final class MemoryBuffer implements InterfaceC1560510qbO {
    private final native long nCreate(String str, long j);

    private final native void nFlush(long j, String str, long j2);

    private final native void nRead(long j, long j2, byte[] bArr, int i, int i2);

    private final native void nRelease(long j, long j2);

    private final native void nWrite(long j, long j2, byte[] bArr, int i, int i2);

    @Override // X.InterfaceC1560510qbO
    public final File LIZJ() {
        return null;
    }

    @Override // X.InterfaceC1560510qbO
    public final void finish() {
    }

    @Override // X.InterfaceC1560510qbO
    public final long length() {
        return 0L;
    }

    @Override // X.InterfaceC1560510qbO
    public final void LIZIZ() {
        throw null;
    }

    @Override // X.InterfaceC1560510qbO
    public final long position() {
        throw null;
    }

    @Override // X.InterfaceC1560510qbO
    public final int read() {
        throw null;
    }

    @Override // X.InterfaceC1560510qbO
    public final void release() {
        throw null;
    }

    @Override // X.InterfaceC1560510qbO
    public final void LIZLLL() {
        release();
        throw null;
    }

    static {
        C1560530qbQ.LIZ.getClass();
        C1560530qbQ.LIZ("buffer");
    }

    public final void finalize() {
        try {
            throw null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gec5.buf.im.MemoryBuffer", "fin10", "java/lang/Exception", ProfileManager.VERSION);
            GeckoLogger.LJII("finalize:", e);
        }
    }

    @Override // X.InterfaceC1560510qbO
    public final void write(int i) {
        throw null;
    }

    @Override // X.InterfaceC1560510qbO
    public final void position(long j) {
        throw null;
    }

    @Override // X.InterfaceC1560510qbO
    public final synchronized long skip(long j) {
        throw null;
    }

    @Override // X.InterfaceC1560510qbO
    public final void write(byte[] bArr) {
        throw null;
    }

    @Override // X.InterfaceC1560510qbO
    public final int read(byte[] bArr) {
        throw null;
    }

    @Override // X.InterfaceC1560510qbO
    public final int LIZ(int i, int i2, byte[] bArr) {
        throw null;
    }

    @Override // X.InterfaceC1560510qbO
    public final int read(byte[] bArr, int i, int i2) {
        throw null;
    }
}
