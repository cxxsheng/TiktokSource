package com.ss.android.ugc.aweme.lego.condition;

import com.ss.android.ugc.aweme.lego.common.MainHandler;
import com.ss.android.ugc.aweme.lego.experiment.LegoAppBackgroundBufferTime;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.condition.SimpleCondition;

/* loaded from: classes21.dex */
public final class AppBackgroundCondition extends SimpleCondition {
    public static final AppBackgroundCondition INSTANCE = new AppBackgroundCondition();
    public static volatile boolean hasUpdated;
    public static volatile boolean start;
    public static volatile int targetState;

    public AppBackgroundCondition() {
        super(2, 0);
    }

    public final void start() {
        MainHandler.INSTANCE.post(new Runnable() { // from class: com.ss.android.ugc.aweme.lego.condition.AppBackgroundCondition.start.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AppBackgroundCondition.start = true;
                if (LegoAppBackgroundBufferTime.INSTANCE.getValue() > 0 && ProcessRuntime.INSTANCE.checkProcess(1) && !AppBackgroundCondition.hasUpdated) {
                    AppBackgroundCondition.targetState = 1;
                    AppBackgroundCondition.hasUpdated = true;
                }
                AppBackgroundCondition.INSTANCE.check();
            }
        });
    }

    public final void check() {
        if ((LegoAppBackgroundBufferTime.INSTANCE.getValue() <= 0 || start) && getState() != targetState) {
            update(targetState);
        }
    }

    public final void tryUpdate(int i) {
        targetState = i;
        if (i != 1) {
            check();
        } else {
            LegoAppBackgroundBufferTime legoAppBackgroundBufferTime = LegoAppBackgroundBufferTime.INSTANCE;
            if (legoAppBackgroundBufferTime.getValue() > 0) {
                MainHandler.INSTANCE.postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.lego.condition.AppBackgroundCondition.tryUpdate.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AppBackgroundCondition.INSTANCE.check();
                    }
                }, legoAppBackgroundBufferTime.getValue());
            } else {
                check();
            }
        }
        hasUpdated = true;
    }
}
