package com.ss.cast.discovery.ssdp;

import com.byted.cast.linkcommon.cybergarage.util.ThreadCore;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public class CastAdvertiser extends ThreadCore {
    public CallbackRunnable _d_p;
    public CastDevice device;

    public CastDevice getDevice() {
        return this.device;
    }

    @Override // com.byted.cast.linkcommon.cybergarage.util.ThreadCore, java.lang.Runnable
    public void run() throws InterruptedException {
        long leaseTime = this.device.getLeaseTime();
        while (isRunnable()) {
            try {
                Thread.sleep(1000 * leaseTime);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.cas.dis.ssdp.CastAdvertiser", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
            }
            this.device.announce();
        }
    }

    public CastAdvertiser(CastDevice castDevice) {
        this.device = castDevice;
    }
}
