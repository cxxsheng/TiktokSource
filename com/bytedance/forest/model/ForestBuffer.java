package com.bytedance.forest.model;

import X.AbstractC1530860ppZ;
import X.C1530670ppG;
import X.C1530780ppR;
import X.C1530850ppY;
import X.C1531080ppv;
import X.C1531100ppx;
import X.InterfaceC1531110ppy;
import X.InterfaceC1531120ppz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.InternalReporter;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.pollyfill.ForestNetAPI;
import com.bytedance.forest.pollyfill.TTNetDepender;
import com.bytedance.forest.utils.ThreadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes26.dex */
public class ForestBuffer extends AbstractC1530860ppZ {
    public static final Companion Companion = new Companion();
    public static final String TAG = "ForestBuffer";
    public static final int UNDEFINED = -1;
    public C1530850ppY context;
    public int estimatedSize;
    public InterfaceC1531110ppy exceptionHandler;
    public final AtomicBoolean exceptionHandlerHandled;
    public volatile C1531100ppx meta;
    public InputStream originInputStream;
    public volatile int ptr;
    public final AtomicInteger referenceCount;
    public volatile Companion.State state;

    public static final class Companion {

        public enum State {
            Initial,
            Caching,
            Finished,
            Clear
        }
    }

    @Override // X.AbstractC1530570pp6
    public C1530850ppY getContext$forest_release() {
        return this.context;
    }

    public final InterfaceC1531110ppy getExceptionHandler$forest_release() {
        return this.exceptionHandler;
    }

    public final AtomicInteger getReferenceCount$forest_release() {
        return this.referenceCount;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        close(false);
    }

    @Override // X.AbstractC1530570pp6
    public boolean isCacheClear$forest_release() {
        if (this.state == Companion.State.Clear) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1530570pp6
    public int size() {
        if (!isCacheProvided$forest_release()) {
            return 0;
        }
        return RangesKt___RangesKt.coerceAtLeast(this.estimatedSize, 0);
    }

    private final void finish() {
        C1531080ppv c1531080ppv;
        this.estimatedSize = this.ptr;
        C1531100ppx c1531100ppx = this.meta;
        if (c1531100ppx != null && (c1531080ppv = c1531100ppx.LIZIZ) != null) {
            c1531080ppv.LIZ();
        }
        this.state = Companion.State.Finished;
        onFulFilled();
    }

    @Override // X.AbstractC1530570pp6
    public boolean isCacheProvided$forest_release() {
        if ((this.state == Companion.State.Caching || this.state == Companion.State.Finished) && this.meta != null) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1530570pp6
    public boolean isCacheReady$forest_release() {
        C1531100ppx c1531100ppx;
        if (this.state == Companion.State.Finished && (c1531100ppx = this.meta) != null && c1531100ppx.LIZIZ != null) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1530570pp6
    public byte[] provideBytes() {
        C1531100ppx c1531100ppx;
        C1531080ppv c1531080ppv;
        byte[] bArrLIZIZ;
        if (!isCacheReady$forest_release() || (c1531100ppx = this.meta) == null || (c1531080ppv = c1531100ppx.LIZIZ) == null || (bArrLIZIZ = c1531080ppv.LIZIZ()) == null || bArrLIZIZ.length != this.ptr) {
            return null;
        }
        return bArrLIZIZ;
    }

    @Override // X.AbstractC1530570pp6
    public boolean supportReuse() {
        if (!isCacheProvided$forest_release() && !getBytesProvider().LIZ()) {
            return false;
        }
        return true;
    }

    private final boolean countDown() {
        int iDecrementAndGet = this.referenceCount.decrementAndGet();
        if (iDecrementAndGet < 0) {
            C1530670ppG c1530670ppG = getContext$forest_release().LJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unexpected close count, count: ");
            sb.append(iDecrementAndGet);
            sb.append(" less than 0");
            C1530670ppG.LIZ(c1530670ppG, 6, TAG, StringBuilderCache.release(sb), true, null, null, 48);
            return false;
        }
        if (iDecrementAndGet != 0) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append("(inputStreamProvider=");
        sb.append(getBytesProvider());
        sb.append(", originInputStream=");
        sb.append(this.originInputStream);
        sb.append(", meta=");
        sb.append(this.meta);
        sb.append(", ptr=");
        sb.append(this.ptr);
        sb.append(", exceptionHandler=");
        sb.append(this.exceptionHandler);
        sb.append(", estimatedSize=");
        sb.append(this.estimatedSize);
        sb.append(", referenceCount=");
        sb.append(this.referenceCount);
        sb.append(", state=");
        sb.append(this.state);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setExceptionHandler$forest_release(InterfaceC1531110ppy interfaceC1531110ppy) {
        this.exceptionHandler = interfaceC1531110ppy;
    }

    @Override // X.AbstractC1530570pp6
    public void setContext$forest_release(C1530850ppY c1530850ppY) {
        C1531100ppx c1531100ppx = this.meta;
        if (c1531100ppx != null) {
            C1531080ppv c1531080ppv = c1531100ppx.LIZIZ;
            if (c1531080ppv != null) {
                c1531080ppv.a = c1530850ppY;
            }
            c1531100ppx.LIZ = c1530850ppY;
        }
        this.context = c1530850ppY;
    }

    @Override // X.AbstractC1530570pp6
    public InputStream provideInputStream(Response response) {
        C1531100ppx c1531100ppx;
        C1531080ppv c1531080ppv;
        byte[] bArrLIZIZ;
        if (isCacheReady$forest_release() && (c1531100ppx = this.meta) != null && (c1531080ppv = c1531100ppx.LIZIZ) != null && (bArrLIZIZ = c1531080ppv.LIZIZ()) != null) {
            return new ByteArrayInputStream(bArrLIZIZ);
        }
        if (isCacheProvided$forest_release()) {
            this.referenceCount.incrementAndGet();
            return new C1530780ppR(this, response);
        }
        return getBytesProvider().provideInputStream();
    }

    private final void clear(boolean z) {
        Unit unit;
        if (isCacheReady$forest_release()) {
            C1530670ppG.LIZ(getContext$forest_release().LJI, 6, TAG, "clear after forest buffer finished", true, null, null, 48);
        }
        this.estimatedSize = -1;
        this.state = Companion.State.Clear;
        C1531100ppx c1531100ppx = this.meta;
        if (c1531100ppx != null) {
            c1531100ppx.LIZIZ = null;
        }
        if (z) {
            try {
                InputStream inputStream = this.originInputStream;
                if (inputStream != null) {
                    inputStream.close();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.for2.mo.ForestBuffer", "cle", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            this.originInputStream = null;
        }
    }

    private final void close(boolean z) {
        if (isCacheClear$forest_release()) {
            C1530670ppG.LIZ(getContext$forest_release().LJI, 6, TAG, "forest buffer is closed in Clear state", false, null, null, 56);
            countDown();
            return;
        }
        if (!isCacheProvided$forest_release()) {
            C1530670ppG.LIZ(getContext$forest_release().LJI, 6, TAG, "forest buffer is closed in unfinished state", true, null, null, 48);
        }
        if (z) {
            this.referenceCount.set(0);
            doClose(false);
        } else {
            if (!countDown()) {
                return;
            }
            doClose(true);
        }
    }

    private final void doClose(boolean z) {
        try {
            InputStream inputStream = this.originInputStream;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.for2.mo.ForestBuffer", "doClose", "java/lang/Throwable", ProfileManager.VERSION);
                C1530670ppG.LIZ(getContext$forest_release().LJI, 6, TAG, "close origin input stream failed", true, th, null, 32);
                if (!z) {
                    if (isCacheReady$forest_release()) {
                    }
                } else {
                    throw th;
                }
            } finally {
                if (!isCacheReady$forest_release()) {
                    clear(false);
                }
            }
        }
    }

    @Override // X.AbstractC1530860ppZ
    public synchronized boolean initCache$forest_release(Integer num) {
        Object objCreateFailure;
        Unit unit;
        InputStream inputStreamProvideInputStream;
        int iCoerceAtLeast;
        if (isCacheProvided$forest_release()) {
            return true;
        }
        if (this.originInputStream == null && this.state == Companion.State.Initial && this.ptr == 0) {
            try {
                inputStreamProvideInputStream = getBytesProvider().provideInputStream();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.for2.mo.ForestBuffer", "initCache$forest_release", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (inputStreamProvideInputStream == null) {
                return false;
            }
            this.originInputStream = inputStreamProvideInputStream;
            if (num == null) {
                iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(inputStreamProvideInputStream.available(), 4096);
            } else {
                iCoerceAtLeast = num.intValue();
            }
            this.meta = new C1531100ppx(iCoerceAtLeast, getContext$forest_release());
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                this.state = Companion.State.Caching;
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1531100ppx c1531100ppx = this.meta;
                if (c1531100ppx != null) {
                    c1531100ppx.LIZIZ = null;
                }
                this.state = Companion.State.Clear;
                try {
                    InputStream inputStream = this.originInputStream;
                    if (inputStream != null) {
                        inputStream.close();
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.for2.mo.ForestBuffer", "initCache$forest_release", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
                this.originInputStream = null;
                C1530670ppG.LIZ(getContext$forest_release().LJI, 6, TAG, "initCache failed", true, thM1869exceptionOrNullimpl, null, 32);
            }
            return Result.m1873isSuccessimpl(objCreateFailure);
        }
        getContext$forest_release().LJI.LIZIZ(6, TAG, true, null, "", new ALambdaS862S0100000_31(this, 108));
        return false;
    }

    public final synchronized boolean replaceOriginInputStream$forest_release(InputStream inputStream) {
        byte[] bArr;
        int i;
        boolean z = false;
        if (!isCacheClear$forest_release()) {
            return false;
        }
        try {
            bArr = new byte[this.ptr];
            this.originInputStream = inputStream;
            this.state = Companion.State.Caching;
            i = 0;
            do {
                int i2 = inputStream.read(bArr, i, this.ptr - i);
                if (i2 == -1) {
                    break;
                }
                i += i2;
            } while (i < this.ptr);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.for2.mo.ForestBuffer", "replaceOriginInputStream$forest_release", "java/lang/Throwable", ProfileManager.VERSION);
            C1530670ppG.LIZ(getContext$forest_release().LJI, 6, TAG, "error happens when replaceOriginInputStream", true, th, null, 32);
            clear(true);
        }
        if (i >= this.ptr) {
            C1531100ppx c1531100ppx = this.meta;
            if (c1531100ppx != null) {
                int i3 = this.ptr;
                if (c1531100ppx.LIZIZ == null) {
                    c1531100ppx.LIZIZ = new C1531080ppv(c1531100ppx.LIZJ, c1531100ppx.LIZ);
                }
                C1531080ppv c1531080ppv = c1531100ppx.LIZIZ;
                if (c1531080ppv == null) {
                    Intrinsics.throwNpe();
                }
                c1531080ppv.LIZLLL(0, 0, i3, bArr);
                C1530670ppG.LIZ(getContext$forest_release().LJI, 4, TAG, "replace original input stream successfully", false, null, null, 56);
                z = true;
                return z;
            }
            throw new IOException("meta is null");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("except read ");
        sb.append(this.ptr);
        sb.append(", but receive ");
        sb.append(i);
        throw new IOException(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1530570pp6
    public void tryLoadToMemory$forest_release(Response response) {
        C1531080ppv c1531080ppv;
        if (!isCacheClear$forest_release() && !isCacheReady$forest_release()) {
            synchronized (this) {
                if (!isCacheClear$forest_release() && !isCacheReady$forest_release()) {
                    Throwable th = null;
                    if (AbstractC1530860ppZ.initCache$forest_release$default(this, null, 1, null)) {
                        InputStream inputStream = this.originInputStream;
                        if (inputStream != null) {
                            C1531100ppx c1531100ppx = this.meta;
                            if (c1531100ppx != null && (c1531080ppv = c1531100ppx.LIZIZ) != null) {
                                try {
                                    try {
                                        byte[] bArr = new byte[8192];
                                        for (int i = inputStream.read(bArr); i >= 0; i = inputStream.read(bArr)) {
                                            c1531080ppv.LIZLLL(this.ptr, 0, i, bArr);
                                            this.ptr += i;
                                        }
                                        finish();
                                        close(true);
                                        CloseableKt.closeFinally(inputStream, null);
                                        return;
                                    } catch (Throwable th2) {
                                        try {
                                            CatcherTrace.reportThrowable(th2, "c.b.for2.mo.ForestBuffer", "tryLoadToMemory$forest_release", "java/lang/Throwable", ProfileManager.VERSION);
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                        try {
                                            throw th2;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            th = th2;
                                            CloseableKt.closeFinally(inputStream, th);
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th5) {
                                    CatcherTrace.reportThrowable(th5, "c.b.for2.mo.ForestBuffer", "tryLoadToMemory$forest_release", "java/lang/Throwable", ProfileManager.VERSION);
                                    getContext$forest_release().LJI.LIZIZ(6, TAG, true, th5, "", new ALambdaS556S0200000_31(this, response, 10));
                                    clear(true);
                                    if (this.exceptionHandler.LIZ(response)) {
                                        tryLoadToMemory$forest_release(response);
                                        return;
                                    } else {
                                        getContext$forest_release().LIZ.getClass();
                                        InternalReporter.LIZIZ(response, th5);
                                        throw th5;
                                    }
                                }
                            }
                            throw new IOException("meta is null");
                        }
                        C1530670ppG c1530670ppG = getContext$forest_release().LJI;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("response: ");
                        sb.append(response.isSucceed());
                        sb.append(", ");
                        sb.append(response.LJIJI);
                        sb.append(", ");
                        sb.append(response.getFilePath());
                        sb.append(", buffer: ");
                        sb.append(this.state);
                        sb.append(", ");
                        sb.append(this.ptr);
                        C1530670ppG.LIZ(c1530670ppG, 6, TAG, StringBuilderCache.release(sb), true, new IOException("origin input stream is null"), null, 32);
                        throw new IOException("origin input stream is null");
                    }
                    C1530670ppG.LIZ(getContext$forest_release().LJI, 6, TAG, "init cache buffer failed when load to memory", true, null, null, 48);
                    throw new IOException("init cache buffer failed");
                }
            }
        }
    }

    public ForestBuffer(InterfaceC1531120ppz interfaceC1531120ppz, C1530850ppY c1530850ppY) {
        super(interfaceC1531120ppz);
        this.context = c1530850ppY;
        this.exceptionHandlerHandled = new AtomicBoolean(false);
        this.exceptionHandler = new InterfaceC1531110ppy() { // from class: X.0ppg
            @Override // X.InterfaceC1531110ppy
            public final boolean LIZ(Response response) {
                ForestNetAPI.HttpResponse httpResponseLIZIZ;
                InputStream inputStreamLIZ;
                if (!this.LIZ.exceptionHandlerHandled.compareAndSet(false, true)) {
                    return false;
                }
                Request request = response.LJIILLIIL;
                if (this.LIZ.getReferenceCount$forest_release().get() <= 1 && response.getFrom() == ResourceFrom.CDN && !ThreadUtils.LIZ() && (request.getNetDepender$forest_release() instanceof TTNetDepender)) {
                    synchronized (this.LIZ) {
                        if (!this.LIZ.isCacheClear$forest_release()) {
                            return true;
                        }
                        TTNetDepender.Companion companion = TTNetDepender.LJ;
                        String url = request.getUrl();
                        C1530850ppY context$forest_release = this.LIZ.getContext$forest_release();
                        companion.getClass();
                        AbstractC1531060ppt abstractC1531060pptLIZ = TTNetDepender.Companion.LIZ(url, request, context$forest_release);
                        if (abstractC1531060pptLIZ != null && (httpResponseLIZIZ = TTNetDepender.Companion.LIZIZ(response, abstractC1531060pptLIZ, this.LIZ.getContext$forest_release())) != null && (inputStreamLIZ = httpResponseLIZIZ.LIZ()) != null) {
                            if (this.LIZ.replaceOriginInputStream$forest_release(inputStreamLIZ)) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            }
        };
        this.estimatedSize = -1;
        this.referenceCount = new AtomicInteger(0);
        this.state = Companion.State.Initial;
    }

    @Override // X.AbstractC1530860ppZ
    public int getBytesAtRange$forest_release(int i, byte[] bArr, int i2, int i3, Response response) throws IOException {
        Integer numValueOf;
        if (isCacheClear$forest_release()) {
            synchronized (this) {
                if (isCacheClear$forest_release()) {
                    if (i == this.ptr) {
                        InputStream inputStream = this.originInputStream;
                        if (inputStream != null && (numValueOf = Integer.valueOf(inputStream.read(bArr, i2, i3))) != null) {
                            if (numValueOf.intValue() != -1) {
                                this.ptr += numValueOf.intValue();
                            }
                            return numValueOf.intValue();
                        }
                        throw new IOException("origin input stream and meta is null");
                    }
                    throw new IOException("origin input stream and meta is null");
                }
            }
        }
        if (isCacheReady$forest_release() && this.estimatedSize <= i) {
            return -1;
        }
        Pair<Integer, Integer> pairTryLoadFromOriginInputStream = tryLoadFromOriginInputStream(i, bArr, i2, i3, response);
        if (isCacheReady$forest_release() && this.estimatedSize <= i) {
            return -1;
        }
        if (pairTryLoadFromOriginInputStream.getFirst().intValue() == i) {
            return pairTryLoadFromOriginInputStream.getSecond().intValue();
        }
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i3, pairTryLoadFromOriginInputStream.getFirst().intValue() - i);
        if (iCoerceAtMost >= 0) {
            C1531100ppx c1531100ppx = this.meta;
            if (c1531100ppx != null) {
                C1531080ppv c1531080ppv = c1531100ppx.LIZIZ;
                if (c1531080ppv != null) {
                    System.arraycopy(c1531080ppv.LIZIZ(), i, bArr, i2, iCoerceAtMost);
                }
                return iCoerceAtMost + pairTryLoadFromOriginInputStream.getSecond().intValue();
            }
            throw new IOException("meta is null");
        }
        C1530670ppG.LIZ(getContext$forest_release().LJI, 6, TAG, "rest size is less than 0", true, null, null, 48);
        throw new IOException("rest size is less than 0");
    }

    private final Pair<Integer, Integer> tryLoadFromOriginInputStream(int i, byte[] bArr, int i2, int i3, Response response) {
        int i4;
        C1531100ppx c1531100ppx;
        if (!isCacheReady$forest_release() && (i4 = i + i3) > this.ptr) {
            synchronized (this) {
                if (!isCacheReady$forest_release() && i4 > this.ptr) {
                    InputStream inputStream = this.originInputStream;
                    if (inputStream != null) {
                        if (this.ptr >= i) {
                            int i5 = this.ptr - i;
                            int i6 = i2 + i5;
                            try {
                                int i7 = inputStream.read(bArr, i6, i3 - i5);
                                if (i7 == -1) {
                                    finish();
                                    return new Pair<>(Integer.valueOf(this.ptr), 0);
                                }
                                try {
                                    c1531100ppx = this.meta;
                                } catch (OutOfMemoryError e) {
                                    CatcherTrace.reportThrowable(e, "c.b.for2.mo.ForestBuffer", "tryLoadFromOriginInputStream", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                                    C1530670ppG.LIZ(getContext$forest_release().LJI, 6, TAG, "add bytes failed", true, e, null, 32);
                                    clear(false);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.for2.mo.ForestBuffer", "tryLoadFromOriginInputStream", "java/lang/Throwable", ProfileManager.VERSION);
                                    C1530670ppG.LIZ(getContext$forest_release().LJI, 6, TAG, "add bytes failed", true, th, null, 32);
                                    clear(true);
                                    throw th;
                                }
                                if (c1531100ppx != null) {
                                    int i8 = this.ptr;
                                    if (c1531100ppx.LIZIZ == null) {
                                        c1531100ppx.LIZIZ = new C1531080ppv(c1531100ppx.LIZJ, c1531100ppx.LIZ);
                                    }
                                    C1531080ppv c1531080ppv = c1531100ppx.LIZIZ;
                                    if (c1531080ppv == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    c1531080ppv.LIZLLL(i8, i6, i7, bArr);
                                    this.estimatedSize = RangesKt___RangesKt.coerceAtLeast(this.estimatedSize, this.ptr + i7);
                                    this.ptr += i7;
                                    return new Pair<>(Integer.valueOf(this.ptr - i7), Integer.valueOf(i7));
                                }
                                throw new IOException("meta is null");
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.for2.mo.ForestBuffer", "tryLoadFromOriginInputStream", "java/lang/Throwable", ProfileManager.VERSION);
                                clear(true);
                                this.exceptionHandler.LIZ(response);
                                throw th2;
                            }
                        }
                        C1530670ppG.LIZ(getContext$forest_release().LJI, 6, TAG, "read index is larger than ptr", true, null, null, 48);
                        throw new IOException("read index is larger than ptr");
                    }
                    throw new IOException("origin input stream is null");
                }
                return new Pair<>(Integer.valueOf(this.ptr), 0);
            }
        }
        return new Pair<>(Integer.valueOf(this.ptr), 0);
    }
}
