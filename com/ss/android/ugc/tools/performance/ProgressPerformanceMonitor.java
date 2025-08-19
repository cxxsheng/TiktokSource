package com.ss.android.ugc.tools.performance;

import X.AbstractC761690TnY;
import X.C0T5U;
import X.C711460Roj;
import X.C751160TRv;
import X.C761700TnZ;
import com.bytedance.wave.kit.PerformanceMonitor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ProgressPerformanceMonitor {
    public final String LIZ;
    public final String LIZIZ;
    public final ExecutorService LIZJ;
    public final ExecutorService LIZLLL;
    public final ConcurrentHashMap<AbstractC761690TnY, C711460Roj> LJ;
    public final List<C0T5U> LJFF;
    public final Lazy LJI;
    public final CompositeDisposable LJII;
    public final ReentrantLock LJIIIIZZ;

    public ProgressPerformanceMonitor() {
        this("default", "default");
    }

    public final PerformanceMonitor LIZ() {
        return (PerformanceMonitor) this.LJI.getValue();
    }

    public final void LIZIZ(C751160TRv commonParams) {
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        this.LJIIIIZZ.lock();
        ((ArrayList) this.LJFF).clear();
        ((ArrayList) this.LJFF).add(new C761700TnZ(commonParams));
        this.LJIIIIZZ.unlock();
    }

    public ProgressPerformanceMonitor(String netName, String netCode) {
        Intrinsics.checkNotNullParameter(netName, "netName");
        Intrinsics.checkNotNullParameter(netCode, "netCode");
        this.LIZ = netName;
        this.LIZIZ = netCode;
        this.LIZJ = ThreadPoolHelper.getSerialExecutor();
        this.LIZLLL = ThreadPoolHelper.getBackgroundExecutor();
        this.LJ = new ConcurrentHashMap<>();
        this.LJFF = new ArrayList();
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1297));
        this.LJII = new CompositeDisposable();
        this.LJIIIIZZ = new ReentrantLock();
    }
}
