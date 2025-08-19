package com.bytedance.android.xr.common.notification;

import X.C1819860xLh;
import X.C1822560xQ3;
import android.os.Handler;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrMissCallSafeSetting;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;

/* loaded from: classes31.dex */
public final class XrNotificationRequestManager$showNotificationRunnable$1 implements Runnable {
    public static final XrNotificationRequestManager$showNotificationRunnable$1 a = new XrNotificationRequestManager$showNotificationRunnable$1();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showNotificationRunnable, isEmpty = ");
        XrNotificationRequestManager xrNotificationRequestManager = XrNotificationRequestManager.LIZ;
        xrNotificationRequestManager.getClass();
        CopyOnWriteArrayList<C1819860xLh> copyOnWriteArrayList = XrNotificationRequestManager.LIZIZ;
        sb.append(copyOnWriteArrayList.isEmpty());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrNotificationRequestManager", StringBuilderCache.release(sb), 1);
        if (!XrMissCallSafeSetting.LIZ()) {
            XrNotificationRequestManager.LJIIL.getAndDecrement();
        }
        if (copyOnWriteArrayList.isEmpty()) {
            QmiHandler.removeCallbacks2((Handler) XrNotificationRequestManager.LJFF.getValue(), XrNotificationRequestManager.LJI);
            if (XrMissCallSafeSetting.LIZ()) {
                XrNotificationRequestManager.LJIIL.getAndDecrement();
                return;
            }
            return;
        }
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrNotificationRequestManager", "checkSceneShouldBlock", 1);
        xrNotificationRequestManager.LIZ(AFLambdaS394S0000000_36.get$arr$(8));
    }
}
