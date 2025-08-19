package com.bytedance.bdp.appbase.base.bdptask;

import X.C485720IuV;
import com.bytedance.bdp.appbase.base.bdptask.BdpPoolUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.LinkedTransferQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class BdpPoolUtils {
    public static final C485720IuV LIZ = new BdpTaskQueueProxy() { // from class: X.0IuV
        @Override // com.bytedance.bdp.appbase.base.bdptask.BdpPoolUtils.BdpTaskQueueProxy
        public final void onExecute(Runnable runnable) {
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.priority(BdpTask.Priority.LOW);
            builder.onIO();
            builder.nonCancel();
            builder.runnable(runnable);
            builder.start();
        }
    };

    /* loaded from: classes46.dex */
    public static class BdpTaskQueueProxy {
        public volatile boolean mIsRunning;
        public final LinkedTransferQueue<Runnable> mTaskQueue = new LinkedTransferQueue<>();

        public long getWaitingMs() {
            return 100L;
        }

        public void onExecute(Runnable runnable) {
            BdpPool.executeQuickly(runnable);
        }

        public void offerTask(Runnable runnable) {
            this.mTaskQueue.offer(runnable);
            if (this.mIsRunning) {
                return;
            }
            synchronized (this) {
                if (this.mIsRunning) {
                    return;
                }
                this.mIsRunning = true;
                onExecute(new Runnable() { // from class: X.1DkM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        while (true) {
                            try {
                                BdpPoolUtils.BdpTaskQueueProxy bdpTaskQueueProxy = this.a;
                                Runnable runnablePoll = bdpTaskQueueProxy.mTaskQueue.poll(bdpTaskQueueProxy.getWaitingMs(), TimeUnit.MILLISECONDS);
                                if (runnablePoll == null) {
                                    break;
                                } else {
                                    runnablePoll.run();
                                }
                            } catch (InterruptedException e) {
                                CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.bdp14.BdpPoolUtils$BdpTaskQueueProxy$1", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.bd.app.ba.bdp14.BdpPoolUtils$BdpTaskQueueProxy$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                this.a.mIsRunning = false;
                                throw th;
                            }
                        }
                        this.a.mIsRunning = false;
                    }
                });
            }
        }
    }

    public static void postEventTask(Runnable runnable) {
        LIZ.offerTask(runnable);
    }
}
