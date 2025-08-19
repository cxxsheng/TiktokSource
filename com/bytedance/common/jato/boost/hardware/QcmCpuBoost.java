package com.bytedance.common.jato.boost.hardware;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.util.DoubleReflector;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.lang.reflect.Method;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes37.dex */
public class QcmCpuBoost implements ICpuBoost {
    public static Method sQcomBoostMethod;
    public static Object sQcomBoostObj;
    public static Method sQcomReleaseMethod;
    public int[] APP_BOOST_CMD = APP_LAUNCH_BOOST_2_CLUSTER_COMMON;
    public BoostFramework mFramwork;
    public Method[] methods;
    public static final int[] APP_LAUNCH_BOOST_3_CLUSTER = {1077936128, 1, 1086324736, 1, 1082130432, 4095, 1082130688, 4095, 1082130944, 4095, 1098907648, 255, 1119944704, 1, 1124073472, 255, 1128267776, 65535, 1115799552, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 1115734016, 1000};
    public static final int[] APP_LAUNCH_BOOST_2_CLUSTER = {1077936128, 1, 1086324736, 1, 1082130432, 4095, 1082130688, 4095, 1098907648, 255, 1119944704, 1, 1124073472, 255, 1128267776, 65535, 1115799552, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 1115734016, 1000};
    public static final int[] APP_LAUNCH_BOOST_2_CLUSTER_O = {1077936128, 1, 1086324736, 1, 1082130432, 4095, 1082130688, 4095, 1098907648, 255, 1119944704, 1, 1124073472, 255, 1128267776, 65535, 1115799552, 1, 1115734016, 1000};
    public static final int[] APP_LAUNCH_BOOST_2_CLUSTER_N = {1077936128, 1, 1086324736, 1, 1082130432, 4095, 1082130688, 4095, 1098907648, 255, 1119944704, 1};
    public static final int[] APP_LAUNCH_BOOST_2_CLUSTER_M = {1077936128, 1, 1086324736, 1, 1090519040, 4, 1090519296, 4, 1082130432, 4095, 1082130688, 4095, 1098907648, 255};
    public static final int[] APP_LAUNCH_BOOST_2_CLUSTER_COMMON = {1077936128, 1, 1086324736, 1, 1082130432, 4095, 1082130688, 4095, 1098907648, 255, 1119944704, 1};
    public static int[] QCOM_GPU_BOOST = {1115701248, 1, 1115734016, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL};
    public static int[] QCOM_DISABLE_LPM = {1077936128, 1};
    public static int[] QCOM_STORAGE_BOOST = {1119944704, 1};
    public static CopyOnWriteArrayList<Integer> sBoostHandles = new CopyOnWriteArrayList<>();

    public static int getQcomCluster() {
        File[] fileArrListFiles = new File("/sys/devices/system/cpu/cpufreq").listFiles();
        if (fileArrListFiles != null) {
            return fileArrListFiles.length;
        }
        return 1;
    }

    @Override // com.bytedance.common.jato.boost.hardware.ICpuBoost
    public void release() {
        if (sQcomReleaseMethod != null && sQcomBoostObj != null) {
            for (int i = 0; i < sBoostHandles.size(); i++) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sQcomReleaseMethod, sQcomBoostObj, new Object[]{sBoostHandles.get(i)});
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.com.jat5.boo3.har6.QcmCpuBoost", "rel", "java/lang/Throwable", ProfileManager.VERSION);
                    BoostFramework boostFramework = this.mFramwork;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cpuboost release fail");
                    sb.append(th.getMessage());
                    boostFramework.errorLog(StringBuilderCache.release(sb));
                    return;
                }
            }
            sBoostHandles.clear();
        }
    }

    @Override // com.bytedance.common.jato.boost.hardware.ICpuBoost
    public boolean tryBoostGpu(long j) {
        return invokeBoost(j, QCOM_GPU_BOOST);
    }

    @Override // com.bytedance.common.jato.boost.hardware.ICpuBoost
    public boolean tryBoostStorage(long j) {
        return invokeBoost(j, QCOM_STORAGE_BOOST);
    }

    @Override // com.bytedance.common.jato.boost.hardware.ICpuBoost
    public boolean tryBoostCpu(long j) {
        invokeBoost(j, QCOM_DISABLE_LPM);
        return invokeBoost(j, this.APP_BOOST_CMD);
    }

    private boolean invokeBoost(long j, int[] iArr) {
        int iIntValue;
        if (j <= 0) {
            return false;
        }
        try {
            if (sQcomBoostObj != null && sQcomBoostMethod != null && (iIntValue = ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sQcomBoostMethod, sQcomBoostObj, new Object[]{Integer.valueOf((int) j), iArr})).intValue()) != 0) {
                sBoostHandles.add(Integer.valueOf(iIntValue));
                return true;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.boo3.har6.QcmCpuBoost", "invokeBoost", "java/lang/Throwable", ProfileManager.VERSION);
            BoostFramework boostFramework = this.mFramwork;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cpuboost boost fail:");
            sb.append(th.getMessage());
            boostFramework.errorLog(StringBuilderCache.release(sb));
            return false;
        }
    }

    @Override // com.bytedance.common.jato.boost.hardware.ICpuBoost
    public void init(BoostFramework boostFramework, Context context) {
        this.mFramwork = boostFramework;
        try {
            Class<?> cls = DoubleReflector.getClass("android.util.BoostFramework");
            this.methods = cls.getDeclaredMethods();
            try {
                sQcomBoostObj = DoubleReflector.getConstructor(cls, Context.class).newInstance(context);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.jat5.boo3.har6.QcmCpuBoost", "in", "java/lang/Throwable", ProfileManager.VERSION);
                sQcomBoostObj = DoubleReflector.getConstructor(cls, new Class[0]).newInstance(new Object[0]);
            }
            Class cls2 = Integer.TYPE;
            sQcomBoostMethod = DoubleReflector.getMethod(cls, "perfLockAcquire", cls2, int[].class);
            sQcomReleaseMethod = DoubleReflector.getMethod(cls, "perfLockReleaseHandler", cls2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.com.jat5.boo3.har6.QcmCpuBoost", "in", "java/lang/Throwable", ProfileManager.VERSION);
            BoostFramework boostFramework2 = this.mFramwork;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cpuboost init fail: ");
            sb.append(th2.getMessage());
            boostFramework2.errorLog(StringBuilderCache.release(sb));
        }
        int qcomCluster = getQcomCluster();
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            if (qcomCluster == 3) {
                this.APP_BOOST_CMD = APP_LAUNCH_BOOST_3_CLUSTER;
                return;
            } else {
                this.APP_BOOST_CMD = APP_LAUNCH_BOOST_2_CLUSTER;
                return;
            }
        }
        if (i >= 26) {
            this.APP_BOOST_CMD = APP_LAUNCH_BOOST_2_CLUSTER_O;
        } else if (i >= 24) {
            this.APP_BOOST_CMD = APP_LAUNCH_BOOST_2_CLUSTER_N;
        } else {
            this.APP_BOOST_CMD = APP_LAUNCH_BOOST_2_CLUSTER_M;
        }
    }
}
