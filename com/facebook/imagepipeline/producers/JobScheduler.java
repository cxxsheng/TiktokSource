package com.facebook.imagepipeline.producers;

import X.AbstractC1887260z6P;
import X.AbstractC1887410z6e;
import X.AbstractC1887700z77;
import X.C1887930z7U;
import X.C1887960z7X;
import X.InterfaceC1887920z7T;
import X.RunnableC1887940z7V;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.image.EncodedImage;
import com.ss.android.ugc.aweme.lancet.FrescoThreadLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes32.dex */
public final class JobScheduler {
    public final Executor LIZ;
    public final InterfaceC1887920z7T LIZIZ;
    public final RunnableC1887940z7V LIZJ;
    public final int LIZLLL;
    public EncodedImage LJ;
    public int LJFF;
    public JobState LJI;
    public long LJII;
    public long LJIIIIZZ;
    public final Runnable mDoJobRunnable;

    public enum JobState {
        IDLE,
        QUEUED,
        RUNNING,
        RUNNING_AND_PENDING
    }

    public void submitJob() {
        com_facebook_imagepipeline_producers_JobScheduler_com_ss_android_ugc_aweme_lancet_FrescoThreadLancet_submitJob(this);
    }

    public void com_facebook_imagepipeline_producers_JobScheduler__submitJob$___twin___() {
        this.LIZ.execute(this.mDoJobRunnable);
    }

    public synchronized long getQueuedTime() {
        return this.LJIIIIZZ - this.LJII;
    }

    public void clearJob() {
        EncodedImage encodedImage;
        synchronized (this) {
            encodedImage = this.LJ;
            this.LJ = null;
            this.LJFF = 0;
        }
        EncodedImage.closeSafely(encodedImage);
    }

    public final void LIZIZ() {
        long jMax;
        boolean z;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            if (this.LJI == JobState.RUNNING_AND_PENDING) {
                jMax = Math.max(this.LJIIIIZZ + this.LIZLLL, jUptimeMillis);
                this.LJII = jUptimeMillis;
                this.LJI = JobState.QUEUED;
                z = true;
            } else {
                this.LJI = JobState.IDLE;
                jMax = 0;
                z = false;
            }
        }
        if (z) {
            LIZ(jMax - jUptimeMillis);
        }
    }

    public void doJob() {
        EncodedImage encodedImage;
        int i;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            encodedImage = this.LJ;
            i = this.LJFF;
            this.LJ = null;
            this.LJFF = 0;
            this.LJI = JobState.RUNNING;
            this.LJIIIIZZ = jUptimeMillis;
        }
        try {
            if (LIZJ(encodedImage, i)) {
                this.LIZIZ.run(encodedImage, i);
            }
        } finally {
            EncodedImage.closeSafely(encodedImage);
            LIZIZ();
        }
    }

    public boolean scheduleJob() {
        long jMax;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            boolean z = false;
            if (!LIZJ(this.LJ, this.LJFF)) {
                return false;
            }
            int i = C1887930z7U.LIZ[this.LJI.ordinal()];
            if (i != 1) {
                if (i == 3) {
                    this.LJI = JobState.RUNNING_AND_PENDING;
                }
                jMax = 0;
            } else {
                jMax = Math.max(this.LJIIIIZZ + this.LIZLLL, jUptimeMillis);
                this.LJII = jUptimeMillis;
                this.LJI = JobState.QUEUED;
                z = true;
            }
            if (z) {
                LIZ(jMax - jUptimeMillis);
            }
            return true;
        }
    }

    public static void com_facebook_imagepipeline_producers_JobScheduler_com_ss_android_ugc_aweme_lancet_FrescoThreadLancet_submitJob(JobScheduler jobScheduler) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            jobScheduler.com_facebook_imagepipeline_producers_JobScheduler__submitJob$___twin___();
        } else if (!FrescoThreadLancet.sIsOptDecodeThread.booleanValue()) {
            jobScheduler.com_facebook_imagepipeline_producers_JobScheduler__submitJob$___twin___();
        } else {
            jobScheduler.mDoJobRunnable.run();
        }
    }

    public final void LIZ(long j) {
        if (j > 0) {
            if (C1887960z7X.LIZ == null) {
                C1887960z7X.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor();
            }
            C1887960z7X.LIZ.schedule(this.LIZJ, j, TimeUnit.MILLISECONDS);
            return;
        }
        this.LIZJ.run();
    }

    public static boolean LIZJ(EncodedImage encodedImage, int i) {
        if (!AbstractC1887410z6e.isLast(i) && !AbstractC1887410z6e.statusHasFlag(i, 4) && !EncodedImage.isValid(encodedImage)) {
            return false;
        }
        return true;
    }

    public boolean updateJob(EncodedImage encodedImage, int i) {
        EncodedImage encodedImage2;
        if (!LIZJ(encodedImage, i)) {
            return false;
        }
        synchronized (this) {
            encodedImage2 = this.LJ;
            this.LJ = EncodedImage.cloneOrNull(encodedImage);
            this.LJFF = i;
        }
        EncodedImage.closeSafely(encodedImage2);
        return true;
    }

    public JobScheduler(Executor executor, InterfaceC1887920z7T interfaceC1887920z7T, int i) {
        this.LIZ = executor;
        this.LIZIZ = interfaceC1887920z7T;
        this.LIZLLL = i;
        if (interfaceC1887920z7T instanceof AbstractC1887700z77) {
            final int intPriorityValue = Priority.getIntPriorityValue(((AbstractC1887700z77) interfaceC1887920z7T).getPriority());
            this.mDoJobRunnable = new AbstractC1887260z6P(intPriorityValue) { // from class: X.0z72
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    this.b.doJob();
                }
            };
        } else {
            this.mDoJobRunnable = new Runnable() { // from class: X.0z7W
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    this.a.doJob();
                }
            };
        }
        this.LIZJ = new RunnableC1887940z7V(this);
        this.LJ = null;
        this.LJFF = 0;
        this.LJI = JobState.IDLE;
        this.LJII = 0L;
        this.LJIIIIZZ = 0L;
    }
}
