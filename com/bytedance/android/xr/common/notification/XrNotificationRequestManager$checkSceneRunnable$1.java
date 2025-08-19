package com.bytedance.android.xr.common.notification;

import X.C1819860xLh;
import X.C1822560xQ3;
import X.C1822620xQ9;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrMissCallSafeSetting;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;

/* loaded from: classes31.dex */
public final class XrNotificationRequestManager$checkSceneRunnable$1 implements Runnable {
    public static final XrNotificationRequestManager$checkSceneRunnable$1 a = new XrNotificationRequestManager$checkSceneRunnable$1();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkSceneRunnable, isEmpty = ");
        XrNotificationRequestManager xrNotificationRequestManager = XrNotificationRequestManager.LIZ;
        xrNotificationRequestManager.getClass();
        CopyOnWriteArrayList<C1819860xLh> copyOnWriteArrayList = XrNotificationRequestManager.LIZIZ;
        sb.append(copyOnWriteArrayList.isEmpty());
        sb.append(", ");
        sb.append(xrNotificationRequestManager.LIZIZ());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrNotificationRequestManager", StringBuilderCache.release(sb), 1);
        if (copyOnWriteArrayList.isEmpty()) {
            if (XrMissCallSafeSetting.LIZ()) {
                C1822620xQ9.LJFF(500L, AFLambdaS334S0000000_36.get$arr$(104));
                return;
            }
            return;
        }
        xrNotificationRequestManager.LIZ(AFLambdaS394S0000000_36.get$arr$(6));
    }
}
