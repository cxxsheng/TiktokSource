package com.bytedance.android.xr.common.notification;

import X.C1822560xQ3;
import android.os.Handler;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;

/* loaded from: classes31.dex */
public final class XrNotificationRequestManager$reShowNotificationRunnable$1 implements Runnable {
    public static final XrNotificationRequestManager$reShowNotificationRunnable$1 a = new XrNotificationRequestManager$reShowNotificationRunnable$1();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reShowNotificationRunnable, currentRequest = ");
        XrNotificationRequestManager xrNotificationRequestManager = XrNotificationRequestManager.LIZ;
        xrNotificationRequestManager.getClass();
        sb.append(XrNotificationRequestManager.LIZJ);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrNotificationRequestManager", StringBuilderCache.release(sb), 1);
        if (XrNotificationRequestManager.LIZJ == null) {
            QmiHandler.removeCallbacks2((Handler) XrNotificationRequestManager.LJFF.getValue(), XrNotificationRequestManager.LJI);
        } else {
            xrNotificationRequestManager.LIZ(AFLambdaS394S0000000_36.get$arr$(7));
        }
    }
}
