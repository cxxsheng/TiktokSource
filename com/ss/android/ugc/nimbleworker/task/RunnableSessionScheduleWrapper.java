package com.ss.android.ugc.nimbleworker.task;

import com.ss.android.ugc.aweme.lego.experiment.RunnableSessionExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.NimbleWorker;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategy;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategyHelper;
import java.util.concurrent.Executor;

/* loaded from: classes21.dex */
public class RunnableSessionScheduleWrapper extends RunnableSessionThreadWrapper {
    public CallbackRunnable _d_p;
    public final int wrapperType;

    @Override // com.ss.android.ugc.nimbleworker.task.RunnableSessionThreadWrapper, java.lang.Runnable
    public void run() {
        if (this.wrapperType == 0) {
            String str = this.key;
            if (str != null && NimbleWorker.shouldIntercept(str)) {
                if (!NimbleWorker.execute(this.key, this, getSessionLevel(), getSessionStrategy(), null)) {
                    doWork();
                    return;
                }
                return;
            } else if (RunnableSessionExperiment.INSTANCE.getEnableTaskSchedule()) {
                long sessionStrategy = getSessionStrategy();
                if (sessionStrategy >= 0) {
                    long sessionLevel = getSessionLevel();
                    SessionStrategy sessionStrategy2 = SessionStrategyHelper.get(sessionStrategy);
                    if (sessionStrategy2 != null && sessionStrategy2.enable(sessionLevel)) {
                        if (!NimbleWorker.execute(this, sessionLevel, sessionStrategy, (Executor) null)) {
                            doWork();
                            return;
                        }
                        return;
                    }
                }
            }
        }
        doWork();
    }

    public RunnableSessionScheduleWrapper(String str, Runnable runnable, long j, long j2, long j3, long j4, int i) {
        super(str, runnable, j, j2, j3, j4);
        this.wrapperType = i;
    }
}
