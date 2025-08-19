package com.ss.android.downloadlib.utils;

import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.DownloadDispatcher;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.SoftReference;

/* loaded from: classes35.dex */
public class Chain<P, R> implements Runnable {
    public CallbackRunnable _d_p;
    public Chain<R, ?> mNext;
    public P mParam;
    public Chain<?, P> mPrev;
    public R mResult;
    public SoftReference<IRun<P, R>> mRunRef;
    public int threadType;

    public interface IRun<PARAM, RESULT> {
        /* renamed from: run */
        RESULT mo769run(PARAM param);
    }

    private R getResult() {
        return this.mResult;
    }

    public void start() {
        Chain<?, P> chain = this.mPrev;
        if (chain != null) {
            chain.start();
        } else {
            run();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        Chain<?, P> chain;
        if (this.threadType == 0 && !ToolUtils.isMainThread()) {
            DownloadDispatcher.getInstance().getMainHandler().post(this);
            return;
        }
        if (this.threadType == 1 && ToolUtils.isMainThread()) {
            DownloadComponentManager.getInstance().submitCPUTask(this);
            return;
        }
        if (this.threadType == 2 && ToolUtils.isMainThread()) {
            DownloadComponentManager.getInstance().submitIOTask(this);
            return;
        }
        if (this.mParam == null && (chain = this.mPrev) != null) {
            this.mParam = chain.getResult();
        }
        IRun<P, R> iRun = this.mRunRef.get();
        if (iRun == null) {
            return;
        }
        this.mResult = iRun.mo769run(this.mParam);
        Chain<R, ?> chain2 = this.mNext;
        if (chain2 != null) {
            chain2.run();
        }
    }

    public <NR> Chain<R, NR> nextOnCpu(IRun<R, NR> iRun) {
        return next(1, iRun);
    }

    public <NR> Chain<R, NR> nextOnIo(IRun<R, NR> iRun) {
        return next(2, iRun);
    }

    public <NR> Chain<R, NR> nextOnMain(IRun<R, NR> iRun) {
        return next(0, iRun);
    }

    public static <P, R> Chain<P, R> createOnCpu(IRun<P, R> iRun, P p) {
        return new Chain<>(1, iRun, p);
    }

    public static <P, R> Chain<P, R> createOnIo(IRun<P, R> iRun, P p) {
        return new Chain<>(2, iRun, p);
    }

    public static <P, R> Chain<P, R> createOnMain(IRun<P, R> iRun, P p) {
        return new Chain<>(0, iRun, p);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <NR> Chain<R, NR> next(int i, IRun<R, NR> iRun) {
        Chain chain = (Chain<R, ?>) new Chain(i, iRun, null);
        this.mNext = chain;
        chain.mPrev = this;
        return chain;
    }

    public static <P, R> Chain<P, R> create(int i, IRun<P, R> iRun, P p) {
        return new Chain<>(i, iRun, p);
    }

    public Chain(int i, IRun<P, R> iRun, P p) {
        this.threadType = i;
        this.mRunRef = new SoftReference<>(iRun);
        this.mParam = p;
    }
}
