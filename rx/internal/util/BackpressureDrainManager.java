package rx.internal.util;

import X.C1H89;
import X.InterfaceC2355971H4e;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes48.dex */
public final class BackpressureDrainManager extends AtomicLong implements InterfaceC2355971H4e {
    public static final long serialVersionUID = 2826241102729529449L;
    public final C1H89 actual;
    public boolean emitting;
    public Throwable exception;
    public volatile boolean terminated;

    public void terminate() {
        this.terminated = true;
    }

    public boolean isTerminated() {
        return this.terminated;
    }

    public void terminateAndDrain() {
        this.terminated = true;
        drain();
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x00a3, code lost:
    
        r13.emitting = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00a6, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x002f A[Catch: all -> 0x00ba, TryCatch #6 {all -> 0x00ba, blocks: (B:10:0x0012, B:17:0x0020, B:22:0x002f, B:46:0x007d, B:47:0x0080, B:50:0x0089, B:27:0x0041), top: B:99:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0089 A[Catch: all -> 0x00ba, LOOP:1: B:12:0x0015->B:50:0x0089, LOOP_END, TRY_LEAVE, TryCatch #6 {all -> 0x00ba, blocks: (B:10:0x0012, B:17:0x0020, B:22:0x002f, B:46:0x007d, B:47:0x0080, B:50:0x0089, B:27:0x0041), top: B:99:0x0012 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void drain() {
        /*
            Method dump skipped, instructions count: 199
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rx.internal.util.BackpressureDrainManager.drain():void");
    }

    public BackpressureDrainManager(C1H89 c1h89) {
        this.actual = c1h89;
    }

    public void terminate(Throwable th) {
        if (!this.terminated) {
            this.exception = th;
            this.terminated = true;
        }
    }

    public void terminateAndDrain(Throwable th) {
        if (!this.terminated) {
            this.exception = th;
            this.terminated = true;
            drain();
        }
    }

    @Override // X.InterfaceC2355971H4e
    public void request(long j) {
        boolean z;
        if (j == 0) {
            return;
        }
        while (true) {
            long j2 = get();
            boolean z2 = true;
            if (j2 == 0) {
                z = true;
            } else {
                z = false;
            }
            long j3 = Long.MAX_VALUE;
            if (j2 == Long.MAX_VALUE) {
                break;
            }
            if (j == Long.MAX_VALUE) {
                j3 = j;
            } else {
                if (j2 <= Long.MAX_VALUE - j) {
                    j3 = j2 + j;
                }
                z2 = z;
            }
            if (compareAndSet(j2, j3)) {
                z = z2;
                break;
            }
        }
        if (z) {
            drain();
        }
    }
}
