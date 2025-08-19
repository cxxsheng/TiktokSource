package com.ss.android.ugc.aweme.lego.experiment;

import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes.dex */
public final class LandingPageVidExpose$updateInGroupVid$runnable$1 implements Runnable {
    public static final LandingPageVidExpose$updateInGroupVid$runnable$1 INSTANCE = new LandingPageVidExpose$updateInGroupVid$runnable$1();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.lego.experiment.LandingPageVidExpose$updateInGroupVid$runnable$1.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LandingPagePreciseExposureExp.INSTANCE.value();
            }
        });
    }
}
