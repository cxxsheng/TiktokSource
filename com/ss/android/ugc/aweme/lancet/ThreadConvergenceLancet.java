package com.ss.android.ugc.aweme.lancet;

import android.os.HandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.FakeHandlerThread;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class ThreadConvergenceLancet {
    public static HandlerThread getNewHandlerThread(String str) {
        if ("pool-monitor".equals(str)) {
            return new FakeHandlerThread(str);
        }
        return (HandlerThread) Origin.call();
    }
}
