package com.lynx.canvas.rtc;

import X.AbstractC1765730vwO;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.Krypton;
import com.lynx.canvas.KryptonLLog;
import com.ss.bytertc.engine.RTCEngine;

/* loaded from: classes30.dex */
public class KryptonDefaultRTCModule extends AbstractC1765730vwO {
    public static volatile KryptonDefaultRTCModule sInstance;
    public boolean mLoadSuccess;

    public static KryptonDefaultRTCModule inst() {
        if (sInstance == null) {
            synchronized (KryptonDefaultRTCModule.class) {
                if (sInstance == null) {
                    sInstance = new KryptonDefaultRTCModule();
                }
            }
        }
        return sInstance;
    }

    @Override // X.AbstractC1765730vwO
    public boolean load(String str) {
        if (this.mLoadSuccess) {
            KryptonLLog.i("KryptonRTC", "RTC module has already been loaded");
            return true;
        }
        try {
            String sDKVersion = RTCEngine.getSDKVersion();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get RTC engine version: ");
            sb.append(sDKVersion);
            KryptonLLog.i("KryptonRTC", StringBuilderCache.release(sb));
            try {
                Krypton.inst().loadLibrary("kryptonrtc", true);
                this.mLoadSuccess = true;
                KryptonLLog.i("KryptonRTC", "load RTC from plugin success");
                return true;
            } catch (Throwable unused) {
                KryptonLLog.w("KryptonRTC", "Load RTC module failed. You can try to call load() after related plugin being loaded.");
                return false;
            }
        } catch (Throwable th) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("load RTC engine failed: ");
            sb2.append(th.getMessage());
            KryptonLLog.w("KryptonRTC", StringBuilderCache.release(sb2));
            return false;
        }
    }
}
