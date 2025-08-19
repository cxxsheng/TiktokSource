package com.bytedance.common.jato.boost.hardware;

import android.content.Context;
import android.os.Build;
import com.bytedance.common.jato.JatoListener;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes37.dex */
public class BoostFramework {
    public static BoostFramework sInstance;
    public ICpuBoost mBooster;
    public JatoListener mDebugListener;

    public static synchronized BoostFramework getInstance() {
        return sInstance;
    }

    public synchronized void release() {
        ICpuBoost iCpuBoost = this.mBooster;
        if (iCpuBoost != null) {
            iCpuBoost.release();
        }
    }

    private ICpuBoost createCpuBoost() {
        String str = Build.HARDWARE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cpuboost hardware: ");
        sb.append(str);
        debugLog(StringBuilderCache.release(sb));
        if (!str.startsWith("qcom") && !str.startsWith("msm") && !str.startsWith("qsc") && !str.startsWith("sdm")) {
            if (str.startsWith("mt")) {
                int i = Build.VERSION.SDK_INT;
                if (i <= 28) {
                    debugLog("cpuboost mtk boost");
                    return new MtkCpuBoost();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cpuboost unsupport for MTK Android9: ");
                sb2.append(str);
                sb2.append(i);
                debugLog(StringBuilderCache.release(sb2));
                return new VoidBoost();
            }
            if (!str.startsWith("kirin") && !str.startsWith("hi")) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("cpuboost not found boost for: ");
                sb3.append(str);
                debugLog(StringBuilderCache.release(sb3));
                return new VoidBoost();
            }
            debugLog("cpuboost hisilicon boost");
            return new HisiCpuBoost();
        }
        debugLog("cpuboost qcm boost");
        return new QcmCpuBoost();
    }

    public void debugLog(String str) {
        JatoListener jatoListener = this.mDebugListener;
        if (jatoListener != null) {
            jatoListener.onDebugInfo(str);
        }
    }

    public void errorLog(String str) {
        JatoListener jatoListener = this.mDebugListener;
        if (jatoListener != null) {
            jatoListener.onDebugInfo(str);
        }
    }

    public synchronized boolean tryCpuBoost(long j) {
        ICpuBoost iCpuBoost = this.mBooster;
        if (iCpuBoost != null) {
            return iCpuBoost.tryBoostCpu(j);
        }
        return false;
    }

    public synchronized boolean tryGpuBoost(long j) {
        ICpuBoost iCpuBoost = this.mBooster;
        if (iCpuBoost != null) {
            return iCpuBoost.tryBoostGpu(j);
        }
        return false;
    }

    public synchronized boolean tryStorageBoost(long j) {
        ICpuBoost iCpuBoost = this.mBooster;
        if (iCpuBoost != null) {
            return iCpuBoost.tryBoostStorage(j);
        }
        return false;
    }

    public BoostFramework(Context context, JatoListener jatoListener) {
        this.mDebugListener = jatoListener;
        ICpuBoost iCpuBoostCreateCpuBoost = createCpuBoost();
        this.mBooster = iCpuBoostCreateCpuBoost;
        iCpuBoostCreateCpuBoost.init(this, context);
    }

    public static synchronized BoostFramework getInstanceOrCreate(Context context, JatoListener jatoListener) {
        if (sInstance == null) {
            synchronized (BoostFramework.class) {
                sInstance = new BoostFramework(context, jatoListener);
            }
        }
        return sInstance;
    }
}
