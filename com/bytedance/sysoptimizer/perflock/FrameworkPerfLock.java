package com.bytedance.sysoptimizer.perflock;

import android.content.Context;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.heytap.mcssdk.constant.MessageConstant;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes49.dex */
public class FrameworkPerfLock {
    public static final int[] sQualcommPerfLockParas = {1077936128, 1, 1086324736, 1, 1082146816, 4095, 1082147072, 4095, 1082147328, 4095, 1082130432, 4095, 1082130688, 4095, 1082130944, 4095, 1099005952, 255, 1098907648, 255, 1086455808, 20, 1086439424, 30};
    public static final int[] sQualcommPerfLockExtendGPU = {1077936128, 1, 1086324736, 1, 1082146816, 4095, 1082147072, 4095, 1082147328, 4095, 1082130432, 4095, 1082130688, 4095, 1082130944, 4095, 1099005952, 255, 1098907648, 255, 1086455808, 20, 1086439424, 30, 1124073472, 255, 1119944704, 1, 1128267776, 65535, 1115734016, 4095, 1115750400, 4095};
    public static final int[] sMTKPowerHalParas = {8388608, 4, 8388864, 4, 21037056, 1, 4194304, ViewCompat.MEASURED_SIZE_MASK, 4194560, ViewCompat.MEASURED_SIZE_MASK, 4194816, ViewCompat.MEASURED_SIZE_MASK};
    public static final int[] sMTKPowerHalExtendParas = {8388608, 4, 8388864, 4, 21037056, 1, 4194304, ViewCompat.MEASURED_SIZE_MASK, 4194560, ViewCompat.MEASURED_SIZE_MASK, 4194816, ViewCompat.MEASURED_SIZE_MASK, 12582912, ViewCompat.MEASURED_SIZE_MASK, 12599296, ViewCompat.MEASURED_SIZE_MASK};

    public static class HuaweiAwarePerfLock extends PerfLockImpl {
        public HuaweiAwarePerfLock() {
        }

        @Override // com.bytedance.sysoptimizer.perflock.FrameworkPerfLock.PerfLockImpl
        public boolean preparePerfParasImpl(Context context) {
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.rms.iaware.IAwareSdk");
            this.mPerfClazz = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName == null) {
                return false;
            }
            this.mPerfBoostMethod = DoubleReflectUtils.getMethodInner(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "asyncSendData", String.class, Integer.TYPE);
            return true;
        }

        @Override // com.bytedance.sysoptimizer.perflock.FrameworkPerfLock.PerfLockImpl
        public boolean invokePerfBoostImpl(int[] iArr, int i) {
            int i2;
            if (iArr != null && iArr.length > 0) {
                i2 = iArr[0];
            } else {
                i2 = MessageConstant.MessageType.MESSAGE_P2P;
            }
            Method method = this.mPerfBoostMethod;
            if (method == null) {
                return false;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{"UniperfClient", Integer.valueOf(i2)});
            return true;
        }
    }

    public static class HuaweiUniperfPerfLock extends PerfLockImpl {
        public HuaweiUniperfPerfLock() {
        }

        @Override // com.bytedance.sysoptimizer.perflock.FrameworkPerfLock.PerfLockImpl
        public boolean preparePerfParasImpl(Context context) {
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.iawareperf.UniPerf");
            this.mPerfClazz = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
            Method methodInner = DoubleReflectUtils.getMethodInner(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "getInstance", new Class[0]);
            if (methodInner != null) {
                this.mPerfClazzObj = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodInner, null, new Object[0]);
            }
            if (this.mPerfClazzObj == null) {
                return false;
            }
            this.mPerfBoostMethod = DoubleReflectUtils.getMethodInner(this.mPerfClazz, "uniPerfEvent", Integer.TYPE, String.class, int[].class);
            return true;
        }

        @Override // com.bytedance.sysoptimizer.perflock.FrameworkPerfLock.PerfLockImpl
        public boolean invokePerfBoostImpl(int[] iArr, int i) {
            int i2;
            if (iArr != null && iArr.length > 0) {
                i2 = iArr[0];
            } else {
                i2 = MessageConstant.MessageType.MESSAGE_P2P;
            }
            Method method = this.mPerfBoostMethod;
            if (method == null) {
                return false;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.mPerfClazzObj, new Object[]{Integer.valueOf(i2), "", new int[]{i}});
            return true;
        }
    }

    public static class MTCommonPerfLock extends PerfLockImpl {
        public MTCommonPerfLock() {
        }

        @Override // com.bytedance.sysoptimizer.perflock.FrameworkPerfLock.PerfLockImpl
        public boolean preparePerfParasImpl(Context context) {
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(ClassLoader.getSystemClassLoader(), "com.mediatek.boostframework.Performance");
            this.mPerfClazz = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass;
            this.mPerfClazzObj = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass.newInstance();
            this.mPerfBoostMethod = DoubleReflectUtils.getMethodInner(this.mPerfClazz, "perfLockAcquire", Integer.TYPE, int[].class);
            return true;
        }

        @Override // com.bytedance.sysoptimizer.perflock.FrameworkPerfLock.PerfLockImpl
        public boolean invokePerfBoostImpl(int[] iArr, int i) {
            if (iArr == null) {
                iArr = new int[]{8388608, 4, 8388864, 4, 4194304, ViewCompat.MEASURED_SIZE_MASK, 4194560, ViewCompat.MEASURED_SIZE_MASK};
            }
            Method method = this.mPerfBoostMethod;
            if (method == null) {
                return false;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.mPerfClazzObj, new Object[]{Integer.valueOf(i), iArr});
            return true;
        }
    }

    public static class MTPowerHALPerfLock extends PerfLockImpl {
        public MTPowerHALPerfLock() {
        }

        @Override // com.bytedance.sysoptimizer.perflock.FrameworkPerfLock.PerfLockImpl
        public boolean preparePerfParasImpl(Context context) {
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(ClassLoader.getSystemClassLoader(), "com.mediatek.powerhalmgr.PowerHalMgrImpl");
            this.mPerfClazz = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass;
            this.mPerfClazzObj = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass.newInstance();
            Class<?> cls = this.mPerfClazz;
            Class cls2 = Integer.TYPE;
            this.mPerfBoostMethod = DoubleReflectUtils.getMethodInner(cls, "perfLockAcquire", cls2, cls2, int[].class);
            return true;
        }

        @Override // com.bytedance.sysoptimizer.perflock.FrameworkPerfLock.PerfLockImpl
        public boolean invokePerfBoostImpl(int[] iArr, int i) {
            if ((this.mExtendBoostEnableLevel & 1) != 0) {
                if (iArr == null) {
                    iArr = FrameworkPerfLock.sMTKPowerHalExtendParas;
                }
            } else if (iArr == null) {
                iArr = FrameworkPerfLock.sMTKPowerHalParas;
            }
            Method method = this.mPerfBoostMethod;
            if (method == null) {
                return false;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.mPerfClazzObj, new Object[]{0, Integer.valueOf(i), iArr});
            return true;
        }
    }

    public static class OppoPerfLock extends PerfLockImpl {
        public OppoPerfLock() {
        }

        @Override // com.bytedance.sysoptimizer.perflock.FrameworkPerfLock.PerfLockImpl
        public boolean preparePerfParasImpl(Context context) {
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(ClassLoader.getSystemClassLoader(), "android.os.PerformanceManager");
            this.mPerfClazz = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass;
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass == null) {
                return false;
            }
            this.mPerfBoostMethod = DoubleReflectUtils.getMethodInner(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass, "enableMultiThreadOptimize", new Class[0]);
            return true;
        }

        @Override // com.bytedance.sysoptimizer.perflock.FrameworkPerfLock.PerfLockImpl
        public boolean invokePerfBoostImpl(int[] iArr, int i) {
            Method method = this.mPerfBoostMethod;
            if (method == null) {
                return false;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[0]);
            return true;
        }
    }

    public static class VivoPerfLock extends PerfLockImpl {
        public VivoPerfLock() {
        }

        @Override // com.bytedance.sysoptimizer.perflock.FrameworkPerfLock.PerfLockImpl
        public boolean preparePerfParasImpl(Context context) {
            ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(systemClassLoader, "vivo.app.VivoFrameworkFactory");
            this.mPerfClazz = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(systemClassLoader, "vivo.app.vperf.AbsVivoPerfManager");
            Method methodInner = DoubleReflectUtils.getMethodInner(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass, "getFrameworkFactoryImpl", new Class[0]);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
            if (methodInner != null) {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodInner, null, new Object[0]);
            }
            Method methodInner2 = DoubleReflectUtils.getMethodInner(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass, "getVivoPerfManager", Context.class);
            if (methodInner2 != null && objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                this.mPerfClazzObj = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodInner2, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[]{context});
            }
            Class<?> cls = this.mPerfClazz;
            if (cls == null || this.mPerfClazzObj == null) {
                return false;
            }
            this.mPerfBoostMethod = DoubleReflectUtils.getMethodInner(cls, "perfLockAcquire", Integer.TYPE, int[].class);
            return true;
        }

        @Override // com.bytedance.sysoptimizer.perflock.FrameworkPerfLock.PerfLockImpl
        public boolean invokePerfBoostImpl(int[] iArr, int i) {
            Method method = this.mPerfBoostMethod;
            if (method == null) {
                return false;
            }
            if ((this.mExtendBoostEnableLevel & 1) != 0) {
                if (iArr == null) {
                    iArr = FrameworkPerfLock.sQualcommPerfLockExtendGPU;
                }
            } else if (iArr == null) {
                iArr = FrameworkPerfLock.sQualcommPerfLockParas;
            }
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.mPerfClazzObj, new Object[]{Integer.valueOf(i), iArr});
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke == null || ((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).intValue() <= 0) {
                return false;
            }
            return true;
        }
    }

    public static class QualCommPerfLock extends PerfLockImpl {
        public AtomicBoolean mHasFixed;
        public Class<?> mQPerformanceClazz;
        public Field mRestrictUnTrustedAppAccessField;

        public QualCommPerfLock() {
            this.mHasFixed = new AtomicBoolean(false);
        }

        private void fixQualcommUnTrustedAppAccessIssue() {
            if (PerfLockBooster.sFixQualUnTrustedAppAccessIssue && this.mHasFixed.compareAndSet(false, true)) {
                try {
                    Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(ClassLoader.getSystemClassLoader(), "com.qualcomm.qti.Performance");
                    this.mQPerformanceClazz = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass;
                    Field fieldInner = DoubleReflectUtils.getFieldInner(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass, "RestrictUnTrustedAppAccess");
                    this.mRestrictUnTrustedAppAccessField = fieldInner;
                    if (fieldInner != null) {
                        fieldInner.setBoolean(null, false);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sys2.perflock.FrameworkPerfLock$QualCommPerfLock", "fixQualcommUnTrustedAppAccessIssue", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }

        @Override // com.bytedance.sysoptimizer.perflock.FrameworkPerfLock.PerfLockImpl
        public boolean preparePerfParasImpl(Context context) {
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.util.BoostFramework");
            this.mPerfClazz = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
            try {
                this.mPerfClazzObj = DoubleReflectUtils.getConstructor(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, Context.class).newInstance(context);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sys2.perflock.FrameworkPerfLock$QualCommPerfLock", "preparePerfParasImpl", "java/lang/Throwable", ProfileManager.VERSION);
                this.mPerfClazzObj = DoubleReflectUtils.getConstructor(this.mPerfClazz, new Class[0]).newInstance(new Object[0]);
            }
            this.mPerfBoostMethod = DoubleReflectUtils.getMethodInner(this.mPerfClazz, "perfLockAcquire", Integer.TYPE, int[].class);
            return true;
        }

        @Override // com.bytedance.sysoptimizer.perflock.FrameworkPerfLock.PerfLockImpl
        public boolean invokePerfBoostImpl(int[] iArr, int i) {
            fixQualcommUnTrustedAppAccessIssue();
            Method method = this.mPerfBoostMethod;
            if (method == null) {
                return false;
            }
            if ((this.mExtendBoostEnableLevel & 1) != 0) {
                if (iArr == null) {
                    iArr = FrameworkPerfLock.sQualcommPerfLockExtendGPU;
                }
            } else if (iArr == null) {
                iArr = FrameworkPerfLock.sQualcommPerfLockParas;
            }
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.mPerfClazzObj, new Object[]{Integer.valueOf(i), iArr});
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke == null || ((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).intValue() <= 0) {
                return false;
            }
            return true;
        }
    }

    public static class QualcommOriginPerfLock extends PerfLockImpl {
        public AtomicBoolean mHasFixed;
        public Field mRestrictUnTrustedAppAccessField;

        public QualcommOriginPerfLock() {
            this.mHasFixed = new AtomicBoolean(false);
        }

        private void fixQualcommUnTrustedAppAccessIssue() {
            if (PerfLockBooster.sFixQualUnTrustedAppAccessIssue && this.mHasFixed.compareAndSet(false, true)) {
                try {
                    Field fieldInner = DoubleReflectUtils.getFieldInner(this.mPerfClazz, "RestrictUnTrustedAppAccess");
                    this.mRestrictUnTrustedAppAccessField = fieldInner;
                    if (fieldInner != null) {
                        fieldInner.setBoolean(null, false);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sys2.perflock.FrameworkPerfLock$QualcommOriginPerfLock", "fixQualcommUnTrustedAppAccessIssue", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }

        @Override // com.bytedance.sysoptimizer.perflock.FrameworkPerfLock.PerfLockImpl
        public boolean preparePerfParasImpl(Context context) {
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(ClassLoader.getSystemClassLoader(), "com.qualcomm.qti.Performance");
            this.mPerfClazz = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass;
            this.mPerfClazzObj = DoubleReflectUtils.getConstructor(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass, Context.class).newInstance(context);
            this.mPerfBoostMethod = DoubleReflectUtils.getMethodInner(this.mPerfClazz, "perfLockAcquire", Integer.TYPE, int[].class);
            return true;
        }

        @Override // com.bytedance.sysoptimizer.perflock.FrameworkPerfLock.PerfLockImpl
        public boolean invokePerfBoostImpl(int[] iArr, int i) {
            fixQualcommUnTrustedAppAccessIssue();
            Method method = this.mPerfBoostMethod;
            if (method == null) {
                return false;
            }
            if (iArr == null) {
                iArr = FrameworkPerfLock.sQualcommPerfLockParas;
            }
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.mPerfClazzObj, new Object[]{Integer.valueOf(i), iArr});
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke == null || ((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).intValue() <= 0) {
                return false;
            }
            return true;
        }
    }

    public static abstract class PerfLockImpl {
        public int mExtendBoostEnableLevel;
        public Method mPerfBoostMethod;
        public Class<?> mPerfClazz;
        public Object mPerfClazzObj;

        public boolean invokePerfBoostImpl(int[] iArr, int i) {
            return false;
        }

        public boolean preparePerfParasImpl(Context context) {
            return false;
        }

        public final void setExtendBoostEnable(int i) {
            this.mExtendBoostEnableLevel = i;
        }

        public final boolean preparePerfParas(Context context) {
            try {
                return preparePerfParasImpl(context);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.perflock.FrameworkPerfLock$PerfLockImpl", "preparePerfParas", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }

        public final boolean invokePerfBoost(int[] iArr, int i) {
            try {
                return invokePerfBoostImpl(iArr, i);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.perflock.FrameworkPerfLock$PerfLockImpl", "invokePerfBoost", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
    }

    public static PerfLockImpl getPerfLockImplByType(int i) {
        switch (i) {
            case 1:
                return new QualCommPerfLock();
            case 2:
                return new QualcommOriginPerfLock();
            case 3:
                return new MTCommonPerfLock();
            case 4:
                return new HuaweiAwarePerfLock();
            case 5:
                return new HuaweiUniperfPerfLock();
            case 6:
                return new OppoPerfLock();
            case 7:
                return new VivoPerfLock();
            case 8:
                return new MTPowerHALPerfLock();
            default:
                return null;
        }
    }
}
