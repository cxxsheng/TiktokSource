package com.bytedance.forest.utils.io;

import X.AbstractC1530860ppZ;
import X.C1530670ppG;
import X.C1530780ppR;
import X.C1530850ppY;
import X.C1531070ppu;
import X.C1531090ppw;
import X.InterfaceC1531120ppz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.ForestBuffer;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.utils.MainThreadExecutor;
import com.bytedance.forest.utils.ThreadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS305S0300000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes26.dex */
public class ForestConcurrentBuffer extends AbstractC1530860ppZ {
    public volatile InputStream a;
    public volatile C1531070ppu b;
    public final AtomicInteger c;
    public final AtomicBoolean d;
    public volatile Throwable e;
    public final C1531090ppw f;
    public C1530850ppY g;

    @Override // X.AbstractC1530570pp6
    public final boolean supportReuse() {
        return true;
    }

    @Override // X.AbstractC1530570pp6
    public final C1530850ppY getContext$forest_release() {
        return this.g;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        close(false);
    }

    @Override // X.AbstractC1530570pp6
    public final boolean isCacheClear$forest_release() {
        AtomicBoolean atomicBoolean;
        C1531070ppu c1531070ppu = this.b;
        if (c1531070ppu != null && (atomicBoolean = c1531070ppu.b) != null && atomicBoolean.get()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1530570pp6
    public final boolean isCacheProvided$forest_release() {
        AtomicBoolean atomicBoolean;
        C1531070ppu c1531070ppu = this.b;
        if (c1531070ppu != null && (atomicBoolean = c1531070ppu.b) != null && !atomicBoolean.get()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1530570pp6
    public final boolean isCacheReady$forest_release() {
        AtomicBoolean atomicBoolean;
        C1531070ppu c1531070ppu;
        AtomicBoolean atomicBoolean2;
        C1531070ppu c1531070ppu2 = this.b;
        if (c1531070ppu2 != null && (atomicBoolean = c1531070ppu2.a) != null && atomicBoolean.get() && (c1531070ppu = this.b) != null && (atomicBoolean2 = c1531070ppu.b) != null && !atomicBoolean2.get()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1530570pp6
    public final int size() {
        int iLIZJ;
        C1531070ppu c1531070ppu = this.b;
        if (c1531070ppu != null) {
            iLIZJ = c1531070ppu.LIZJ();
        } else {
            iLIZJ = 0;
        }
        C1530670ppG c1530670ppG = this.g.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("readable size=");
        sb.append(iLIZJ);
        C1530670ppG.LIZ(c1530670ppG, 3, "Concurrent", StringBuilderCache.release(sb), false, null, null, 56);
        return iLIZJ;
    }

    public final void LIZIZ() {
        if (isCacheReady$forest_release()) {
            return;
        }
        C1531090ppw c1531090ppw = this.f;
        synchronized (c1531090ppw) {
            int i = c1531090ppw.LIZ + 1;
            c1531090ppw.LIZ = i;
            C1530670ppG c1530670ppG = c1531090ppw.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append("provideInputStream");
            sb.append(", increment reference to:");
            sb.append(i);
            sb.append(", stack=");
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
            sb.append(Arrays.toString(threadCurrentThread.getStackTrace()));
            C1530670ppG.LIZ(c1530670ppG, 3, "Concurrent", StringBuilderCache.release(sb), false, null, null, 56);
        }
    }

    @Override // X.AbstractC1530570pp6
    public final byte[] provideBytes() throws Throwable {
        if (isCacheReady$forest_release()) {
            C1531070ppu c1531070ppu = this.b;
            if (c1531070ppu == null) {
                Intrinsics.throwNpe();
            }
            return c1531070ppu.LIZIZ();
        }
        C1530670ppG.LIZ(this.g.LJI, 3, "Concurrent", "wait for meta fulfill finish by #provideBytes", false, null, null, 56);
        C1531070ppu c1531070ppu2 = this.b;
        if (c1531070ppu2 != null) {
            c1531070ppu2.c.await();
        }
        C1530670ppG.LIZ(this.g.LJI, 3, "Concurrent", "meta fulfill finished by #provideBytes", false, null, null, 56);
        Throwable th = this.e;
        if (th == null) {
            C1531070ppu c1531070ppu3 = this.b;
            if (c1531070ppu3 != null) {
                return c1531070ppu3.LIZIZ();
            }
            return null;
        }
        throw th;
    }

    public final String toString() {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ForestConcurrentBuffer@");
        sb.append(super.toString());
        sb.append("(inputStreamProvider=");
        sb.append(getBytesProvider());
        sb.append(", originInputStream=");
        sb.append(this.a);
        sb.append(", meta=");
        sb.append(this.b);
        sb.append(", inFulFilling=");
        sb.append(this.d.get());
        sb.append(", referenceCount=");
        C1531090ppw c1531090ppw = this.f;
        synchronized (c1531090ppw) {
            i = c1531090ppw.LIZ;
        }
        sb.append(i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ() {
        C1531070ppu c1531070ppu = this.b;
        if (c1531070ppu != null) {
            c1531070ppu.LIZ();
        }
        C1530670ppG c1530670ppG = this.g.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ForestConcurrentBuffer@");
        sb.append(super.toString());
        sb.append(" load finished");
        C1530670ppG.LIZ(c1530670ppG, 3, "Concurrent", StringBuilderCache.release(sb), false, null, null, 56);
        C1531090ppw c1531090ppw = this.f;
        synchronized (c1531090ppw) {
            C1530670ppG c1530670ppG2 = c1531090ppw.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('#');
            sb2.append("loadFinished");
            sb2.append(", force set reference to:(");
            sb2.append(c1531090ppw.LIZ);
            sb2.append(" -> 0), stack=");
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
            sb2.append(Arrays.toString(threadCurrentThread.getStackTrace()));
            C1530670ppG.LIZ(c1530670ppG2, 3, "Concurrent", StringBuilderCache.release(sb2), false, null, null, 56);
            c1531090ppw.LIZ = 0;
        }
        clear(true);
        onFulFilled();
    }

    @Override // X.AbstractC1530570pp6
    public final void setContext$forest_release(C1530850ppY c1530850ppY) {
        C1531070ppu c1531070ppu = this.b;
        if (c1531070ppu != null) {
            c1531070ppu.e = c1530850ppY.LJI;
        }
        this.f.LIZIZ = c1530850ppY.LJI;
        this.g = c1530850ppY;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void clear(boolean r9) {
        /*
            r8 = this;
            r5 = 0
            java.io.InputStream r0 = r8.a     // Catch: java.lang.Throwable -> L9
            if (r0 == 0) goto L18
            r0.close()     // Catch: java.lang.Throwable -> L9
            goto L18
        L9:
            r4 = move-exception
            java.lang.String r3 = "c.b.for2.ut.io.ForestConcurrentBuffer"
            java.lang.String r2 = "cle"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L39
            if (r9 != 0) goto L18
            throw r4     // Catch: java.lang.Throwable -> L39
        L18:
            r8.a = r5
            boolean r0 = r8.isCacheReady$forest_release()
            if (r0 != 0) goto L38
            X.0ppY r0 = r8.g
            X.0ppG r0 = r0.LJI
            r1 = 5
            java.lang.String r2 = "Concurrent"
            java.lang.String r3 = "clear meta cause not ready"
            r4 = 1
            r5 = 0
            r7 = 48
            r6 = r5
            X.C1530670ppG.LIZ(r0, r1, r2, r3, r4, r5, r6, r7)
            X.0ppu r0 = r8.b
            if (r0 == 0) goto L38
            r0.close()
        L38:
            return
        L39:
            r0 = move-exception
            r8.a = r5
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.forest.utils.io.ForestConcurrentBuffer.clear(boolean):void");
    }

    public final void close(boolean z) {
        int i;
        if (!isCacheReady$forest_release() && this.f.LIZ("close") <= 0) {
            C1531090ppw c1531090ppw = this.f;
            synchronized (c1531090ppw) {
                i = c1531090ppw.LIZ;
            }
            if (i < 0) {
                C1530670ppG c1530670ppG = this.g.LJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unexpected reference count:");
                sb.append(this.f.LIZIZ());
                C1530670ppG.LIZ(c1530670ppG, 5, "Concurrent", StringBuilderCache.release(sb), false, null, null, 56);
            }
            clear(z);
        }
    }

    @Override // X.AbstractC1530570pp6
    public InputStream provideInputStream(Response response) {
        Object objCreateFailure;
        LIZIZ();
        try {
            tryLoadToMemory$forest_release(response);
            objCreateFailure = new C1530780ppR(this, response);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.for2.ut.io.ForestConcurrentBuffer", "provideInputStream", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1530670ppG c1530670ppG = this.g.LJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("provideInputStream failed, cause by ");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            C1530670ppG.LIZ(c1530670ppG, 6, "Concurrent", StringBuilderCache.release(sb), true, thM1869exceptionOrNullimpl, null, 32);
            this.f.LIZ("provideInputStream");
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (InputStream) objCreateFailure;
    }

    @Override // X.AbstractC1530860ppZ
    public final boolean initCache$forest_release(Integer num) {
        Object objCreateFailure;
        Unit unit;
        int iCoerceAtLeast;
        if (isCacheProvided$forest_release()) {
            return true;
        }
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.for2.ut.io.ForestConcurrentBuffer", "initCache$forest_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!isCacheClear$forest_release()) {
            if (this.a == null) {
                InputStream inputStreamProvideInputStream = getBytesProvider().provideInputStream();
                if (inputStreamProvideInputStream != null) {
                    this.a = inputStreamProvideInputStream;
                    if (num != null) {
                        iCoerceAtLeast = num.intValue();
                    } else {
                        InputStream inputStream = this.a;
                        if (inputStream == null) {
                            Intrinsics.throwNpe();
                        }
                        iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(inputStream.available(), 4096);
                    }
                    this.b = new C1531070ppu(iCoerceAtLeast, this.g.LJI, this.c);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        C1531070ppu c1531070ppu = this.b;
                        if (c1531070ppu != null) {
                            c1531070ppu.close();
                        }
                        try {
                            InputStream inputStream2 = this.a;
                            if (inputStream2 != null) {
                                inputStream2.close();
                                unit = Unit.INSTANCE;
                            } else {
                                unit = null;
                            }
                            Result.m1866constructorimpl(unit);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.for2.ut.io.ForestConcurrentBuffer", "initCache$forest_release", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                        }
                        this.a = null;
                        C1530670ppG.LIZ(this.g.LJI, 6, ForestBuffer.TAG, "initCacheBuffer failed cause by " + thM1869exceptionOrNullimpl.getMessage(), true, thM1869exceptionOrNullimpl, null, 32);
                    }
                    return Result.m1873isSuccessimpl(objCreateFailure);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InputStream from ");
                sb.append(getBytesProvider());
                sb.append(" is NULL");
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("originInputStream except NULL but receive ");
            sb2.append(this.a);
            throw new IllegalStateException(StringBuilderCache.release(sb2));
        }
        throw new IllegalStateException("current buffer can use cause cleared");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14, types: [T, java.util.concurrent.CountDownLatch] */
    @Override // X.AbstractC1530570pp6
    public final void tryLoadToMemory$forest_release(Response response) throws InterruptedException, IOException {
        if (!this.d.compareAndSet(false, true)) {
            C1530670ppG.LIZ(this.g.LJI, 4, "Concurrent", "already have a loadToMemory task performed", false, null, null, 56);
            return;
        }
        if (!isCacheClear$forest_release() && !isCacheReady$forest_release()) {
            if (AbstractC1530860ppZ.initCache$forest_release$default(this, null, 1, null)) {
                InputStream inputStream = this.a;
                if (inputStream != null) {
                    C1530670ppG.LIZ(this.g.LJI, 4, "Concurrent", "start to perform loadToMemory task", false, null, null, 56);
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = null;
                    if (this.g.LIZIZ && !ThreadUtils.LIZ()) {
                        C1530670ppG.LIZ(this.g.LJI, 4, "Concurrent", "need firstReadLock", true, null, null, 48);
                        objectRef.element = new CountDownLatch(1);
                    }
                    MainThreadExecutor mainThreadExecutor = ThreadUtils.LIZ;
                    ThreadUtils.LIZIZ(new ALambdaS305S0300000_31(this, inputStream, objectRef, 6));
                    CountDownLatch countDownLatch = (CountDownLatch) objectRef.element;
                    if (countDownLatch != null) {
                        countDownLatch.await();
                        return;
                    }
                    return;
                }
                C1530670ppG c1530670ppG = this.g.LJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("response: ");
                sb.append(response.isSucceed());
                sb.append(", ");
                sb.append(response.LJIJI);
                sb.append(", ");
                sb.append(response.getFilePath());
                sb.append(", meta:");
                sb.append(this.b);
                C1530670ppG.LIZ(c1530670ppG, 6, ForestBuffer.TAG, StringBuilderCache.release(sb), true, new IOException("origin input stream is null"), null, 32);
                throw new IOException("origin input stream is null");
            }
            C1530670ppG.LIZ(this.g.LJI, 6, "Concurrent", "init cache buffer failed when load to memory", true, null, null, 48);
            throw new IOException("init cache buffer failed");
        }
        C1530670ppG c1530670ppG2 = this.g.LJI;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("no need to perform loadToMemory task, isCacheClear:");
        sb2.append(isCacheClear$forest_release());
        sb2.append(", isCacheReady:");
        sb2.append(isCacheReady$forest_release());
        C1530670ppG.LIZ(c1530670ppG2, 4, "Concurrent", StringBuilderCache.release(sb2), false, null, null, 56);
    }

    public ForestConcurrentBuffer(InterfaceC1531120ppz interfaceC1531120ppz, C1530850ppY c1530850ppY) {
        super(interfaceC1531120ppz);
        this.c = new AtomicInteger(0);
        this.d = new AtomicBoolean(false);
        this.f = new C1531090ppw(c1530850ppY.LJI);
        this.g = c1530850ppY;
    }

    @Override // X.AbstractC1530860ppZ
    public final int getBytesAtRange$forest_release(int i, byte[] bArr, int i2, int i3, Response response) {
        if (isCacheClear$forest_release()) {
            return -1;
        }
        tryLoadToMemory$forest_release(response);
        C1530670ppG c1530670ppG = this.g.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBytesAtRange, meta=");
        sb.append(this.b);
        C1530670ppG.LIZ(c1530670ppG, 3, "Concurrent", StringBuilderCache.release(sb), false, null, null, 56);
        C1531070ppu c1531070ppu = this.b;
        if (c1531070ppu != null) {
            return c1531070ppu.read(i, bArr, i2, i3);
        }
        return 0;
    }
}
