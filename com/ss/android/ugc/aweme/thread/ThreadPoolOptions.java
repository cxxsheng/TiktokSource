package com.ss.android.ugc.aweme.thread;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes48.dex */
public class ThreadPoolOptions {
    public final ThreadPoolType LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final BlockingQueue<Runnable> LIZLLL;
    public final RejectedExecutionHandler LJ;
    public final long LJFF;
    public final ThreadFactory LJI;
    public final int LJII;

    public static final class Builder {
        public final ThreadPoolType LIZ;
        public String LIZIZ;
        public ThreadFactory LJI;
        public int LIZJ = 1;
        public BlockingQueue<Runnable> LIZLLL = new LinkedBlockingQueue();
        public RejectedExecutionHandler LJ = new ThreadPoolExecutor.AbortPolicy();
        public long LJFF = -1;
        public int LJII = 0;

        public ThreadPoolOptions build() {
            return new ThreadPoolOptions(this);
        }

        public Builder nThread(int i) {
            this.LIZJ = i;
            return this;
        }

        public Builder(ThreadPoolType threadPoolType) {
            this.LIZ = threadPoolType;
        }
    }

    public static Builder newBuilder(ThreadPoolType threadPoolType) {
        return new Builder(threadPoolType);
    }

    public ThreadPoolOptions(Builder builder) {
        this.LIZ = builder.LIZ;
        this.LIZIZ = builder.LIZIZ;
        this.LIZJ = builder.LIZJ;
        this.LIZLLL = builder.LIZLLL;
        this.LJ = builder.LJ;
        this.LJFF = builder.LJFF;
        this.LJI = builder.LJI;
        this.LJII = builder.LJII;
    }
}
