package com.ss.android.ugc.aweme.lancet.ipc;

import android.content.Context;
import android.graphics.Rect;
import com.ss.android.ugc.aweme.ipc.IPCOpt;
import com.ss.android.ugc.aweme.ipc.IPCOptDevAB;
import com.ss.android.ugc.aweme.ipc.WindowChangeMonitor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class IpcLancet {
    public static Rect displayFrameRect;

    public static boolean isAccessibilityEnabled(Context context) {
        if (IPCOptDevAB.INSTANCE.checkAccessibility() && !IPCOpt.isAccessibilityEnabled(context)) {
            return false;
        }
        return ((Boolean) Origin.call()).booleanValue();
    }

    public void getWindowVisibleDisplayFrame(Rect rect) {
        Rect rect2;
        if (WindowChangeMonitor.cacheAvailable() && (rect2 = displayFrameRect) != null && !rect2.isEmpty()) {
            rect.set(displayFrameRect);
        } else {
            Origin.callVoid();
            displayFrameRect = rect;
        }
    }

    public void scanFinish(Context context) {
        long jNanoTime = System.nanoTime();
        if (IPCOptDevAB.INSTANCE.wifiScanAsync()) {
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.lancet.ipc.IpcLancet.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    Origin.callVoid();
                }
            });
        } else {
            Origin.callVoid();
        }
        IPCOpt.debugLog("scanFinish ", Long.valueOf(jNanoTime));
    }
}
