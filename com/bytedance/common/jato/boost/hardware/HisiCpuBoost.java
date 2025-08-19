package com.bytedance.common.jato.boost.hardware;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.util.DoubleReflector;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.heytap.mcssdk.constant.MessageConstant;
import java.lang.reflect.Method;

/* loaded from: classes37.dex */
public class HisiCpuBoost implements ICpuBoost {
    public BoostFramework mFramework;
    public Class perfClass;
    public Method perfEventMethod;
    public Object perfObject;

    @Override // com.bytedance.common.jato.boost.hardware.ICpuBoost
    public void release() {
    }

    @Override // com.bytedance.common.jato.boost.hardware.ICpuBoost
    public boolean tryBoostGpu(long j) {
        return false;
    }

    @Override // com.bytedance.common.jato.boost.hardware.ICpuBoost
    public boolean tryBoostStorage(long j) {
        return false;
    }

    @Override // com.bytedance.common.jato.boost.hardware.ICpuBoost
    public boolean tryBoostCpu(long j) {
        boolean z;
        boolean z2;
        if (j <= 0) {
            return false;
        }
        try {
            int i = Build.VERSION.SDK_INT;
            if (i == 29) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.perfEventMethod, this.perfObject, new Object[]{Integer.valueOf((int) j)});
                return true;
            }
            if (i != 28) {
                if (i == 27) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z3 = false | z;
                if (i == 26) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!(z3 | z2)) {
                    return true;
                }
            }
            ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.perfEventMethod, this.perfObject, new Object[]{Integer.valueOf(MessageConstant.MessageType.MESSAGE_P2P), "canBoost=true|screenOn=1", new int[0]})).intValue();
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.boo3.har6.HisiCpuBoost", "tryBoostCpu", "java/lang/Throwable", ProfileManager.VERSION);
            BoostFramework boostFramework = this.mFramework;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cpuboost boost fail:");
            sb.append(th);
            boostFramework.errorLog(StringBuilderCache.release(sb));
            return false;
        }
    }

    @Override // com.bytedance.common.jato.boost.hardware.ICpuBoost
    public void init(BoostFramework boostFramework, Context context) {
        boolean z;
        boolean z2;
        this.mFramework = boostFramework;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i == 29) {
                Class<?> cls = DoubleReflector.getClass("android.scrollerboostmanager.ScrollerBoostManager");
                this.perfObject = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(DoubleReflector.getMethod(cls, "getInstance", null), cls, null);
                this.perfEventMethod = DoubleReflector.getMethod(cls, "listFling", Integer.TYPE);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getDeclaredMethod("init", null), this.perfObject, null);
                return;
            }
            if (i != 28) {
                if (i == 27) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z3 = false | z;
                if (i == 26) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!(z2 | z3)) {
                    return;
                }
            }
            Class<?> cls2 = DoubleReflector.getClass("android.iawareperf.UniPerf");
            this.perfClass = cls2;
            this.perfEventMethod = DoubleReflector.getMethod(cls2, "uniPerfEvent", Integer.TYPE, String.class, int[].class);
            this.perfObject = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(DoubleReflector.getMethod(this.perfClass, "getInstance", new Class[0]), null, new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.boo3.har6.HisiCpuBoost", "in", "java/lang/Throwable", ProfileManager.VERSION);
            BoostFramework boostFramework2 = this.mFramework;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cpuboost init fail:");
            sb.append(th);
            boostFramework2.errorLog(StringBuilderCache.release(sb));
        }
    }
}
