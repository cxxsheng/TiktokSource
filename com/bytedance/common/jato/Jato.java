package com.bytedance.common.jato;

import X.C1ECV;
import android.app.Application;
import android.content.Context;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.sysoptimizer.perflock.PerfLockBooster;
import com.ss.android.ugc.aweme.lancet.pad.PadBoostSetting;
import java.util.concurrent.ExecutorService;

/* loaded from: classes49.dex */
public class Jato {
    public static void glPrioPromote(String str) {
    }

    public static void preloadBoostInfo() {
    }

    public static void preloadCpusetInfo() {
    }

    public static void tryCpuBoost(long j) {
        com_bytedance_common_jato_Jato_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_tryCpuBoost(j);
    }

    public static void tryGpuBoost(long j) {
        com_bytedance_common_jato_Jato_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_tryGpuBoost(j);
    }

    public static void bindBigCore() {
        JatoXL.bindBigCore();
    }

    public static void bindLittleCore() {
        JatoXL.bindLittleCore();
    }

    public static void disableClassVerify() {
        JatoXL.disableClassVerify();
    }

    public static void enableClassVerify() {
        JatoXL.enableClassVerify();
    }

    public static void keepBuffers() {
        JatoXL.keepBuffers();
    }

    public static void optTextureBufferQueue() {
        JatoXL.optTextureBufferQueue();
    }

    public static void releaseBoost() {
        JatoXL.releaseBoost();
    }

    public static void releaseBuffers() {
        JatoXL.releaseBuffers();
    }

    public static void resetCoreBind() {
        JatoXL.resetCoreBind();
    }

    public static void resetRenderThread() {
        JatoXL.resetRenderThread();
    }

    public static void shrinkWebviewNative() {
        JatoXL.shrinkWebviewNative();
    }

    public static void trimDexMap() {
        JatoXL.trimDexMap();
    }

    public static boolean isInited() {
        return JatoXL.isInited();
    }

    public static void shrinkVM() {
        JatoXL.shrinkVM();
    }

    public static void boostGLESInit(boolean z) {
        JatoXL.boostGLESInit(z);
    }

    public static void initBoostFramework(Context context) {
        JatoXL.initBoostFramework(context);
    }

    public static void initScheduler(int i) {
        JatoXL.initScheduler(i);
    }

    public static void requestBlockGc(long j) {
        JatoXL.requestBlockGc(j);
    }

    public static void setDisableGcBlocker(boolean z) {
        JatoXL.setDisableGcBlocker(z);
    }

    public static void startBlockGc(String str) {
        JatoXL.startBlockGc(str);
    }

    public static void stopBlockGc(String str) {
        JatoXL.stopBlockGc(str);
    }

    public static void bindBigCore(int i) {
        JatoXL.bindBigCore(i);
    }

    public static void bindLittleCore(int i) {
        JatoXL.bindLittleCore(i);
    }

    public static void resetCoreBind(int i) {
        JatoXL.resetCoreBind(i);
    }

    public static void com_bytedance_common_jato_Jato_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_tryGpuBoost(long j) {
        JatoXL.tryGpuBoost((long) (j * PadBoostSetting.INSTANCE.getConfig().getGpuFactor()));
    }

    public static void com_bytedance_common_jato_Jato_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_tryCpuBoost(long j) {
        C1ECV c1ecv;
        long cpuFactor = (long) (j * PadBoostSetting.INSTANCE.getConfig().getCpuFactor());
        if ((ABManager.getInstance().getIntValue(true, "douyin_refined_boost_ab", 31744, 0) & 256) != 0 && (c1ecv = (C1ECV) ABManager.getInstance().getValueSafely(true, "douyin_framework_perflock_control_ab", 31744, C1ECV.class, null)) != null && c1ecv.LIZ) {
            PerfLockBooster.boostByFrameworkPerfLock(null, c1ecv.LIZIZ, c1ecv.LIZJ, (int) cpuFactor);
        }
        JatoXL.tryCpuBoost(cpuFactor);
    }

    public static void boostRenderThread(Application application, int i) {
        JatoXL.boostRenderThread(application, i);
    }

    public static void shrinkVM(int i, int i2) {
        JatoXL.shrinkVM(i, i2);
    }

    public static synchronized void init(Context context, boolean z, JatoListener jatoListener, ExecutorService executorService) {
        init(context, z, jatoListener, executorService, null);
    }

    public static synchronized void init(Context context, boolean z, JatoListener jatoListener, ExecutorService executorService, HostInfoModel hostInfoModel) {
    }
}
