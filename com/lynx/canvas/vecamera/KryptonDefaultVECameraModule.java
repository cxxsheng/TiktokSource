package com.lynx.canvas.vecamera;

import X.AbstractC1765740vwP;
import com.lynx.canvas.Krypton;
import com.lynx.canvas.KryptonLLog;

/* loaded from: classes30.dex */
public class KryptonDefaultVECameraModule extends AbstractC1765740vwP {
    public static volatile KryptonDefaultVECameraModule sInstance;
    public boolean mLoadSuccess;

    public static KryptonDefaultVECameraModule inst() {
        if (sInstance == null) {
            synchronized (KryptonDefaultVECameraModule.class) {
                if (sInstance == null) {
                    sInstance = new KryptonDefaultVECameraModule();
                }
            }
        }
        return sInstance;
    }

    @Override // X.AbstractC1765740vwP
    public boolean load(String str) {
        if (this.mLoadSuccess) {
            KryptonLLog.i("KryptonDefaultVECameraModule", "VECamera module has already been loaded");
            return true;
        }
        try {
            Krypton.inst().loadLibrary("kryptonvecamera", true);
            this.mLoadSuccess = true;
            KryptonLLog.i("KryptonDefaultVECameraModule", "load VECamera from plugin success");
            return true;
        } catch (Throwable unused) {
            KryptonLLog.w("KryptonDefaultVECameraModule", "Load VECamera module failed. You can try to call load() after related plugin being loaded.");
            return false;
        }
    }
}
