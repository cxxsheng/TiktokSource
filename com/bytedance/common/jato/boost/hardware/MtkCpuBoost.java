package com.bytedance.common.jato.boost.hardware;

import O.O;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;

/* loaded from: classes37.dex */
public class MtkCpuBoost implements ICpuBoost {
    public Method disableMethod;
    public Method enableMethod;
    public BoostFramework mFramework;
    public Object perfObject;
    public Method registerMethod;
    public Method setConfigMethod;

    @Override // com.bytedance.common.jato.boost.hardware.ICpuBoost
    public boolean tryBoostStorage(long j) {
        return false;
    }

    @Override // com.bytedance.common.jato.boost.hardware.ICpuBoost
    public void release() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.disableMethod, this.perfObject, new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.boo3.har6.MtkCpuBoost", "rel", "java/lang/Throwable", ProfileManager.VERSION);
            this.mFramework.errorLog(O.C("cpuboost release fail", th.getMessage()));
        }
    }

    @Override // com.bytedance.common.jato.boost.hardware.ICpuBoost
    public boolean tryBoostGpu(long j) {
        return invokeBoost(j, 8);
    }

    @Override // com.bytedance.common.jato.boost.hardware.ICpuBoost
    public boolean tryBoostCpu(long j) {
        if (!invokeBoost(j, 23) && !invokeBoost(j, 4)) {
            return false;
        }
        return true;
    }

    private boolean invokeBoost(long j, int i) {
        boolean z = false;
        if (j <= 0) {
            return false;
        }
        try {
            int iIntValue = ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.registerMethod, this.perfObject, new Object[0])).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.setConfigMethod, this.perfObject, new Object[]{Integer.valueOf(iIntValue), Integer.valueOf(i), 1000, 0, 0, 0});
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.enableMethod, this.perfObject, new Object[]{Integer.valueOf(iIntValue)});
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "MtkCpuBoost_invokeBoost");
            transmitHandler.postDelayed(new Runnable() { // from class: com.bytedance.common.jato.boost.hardware.MtkCpuBoost.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        MtkCpuBoost mtkCpuBoost = MtkCpuBoost.this;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(mtkCpuBoost.disableMethod, mtkCpuBoost.perfObject, new Object[0]);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.com.jat5.boo3.har6.MtkCpuBoost$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        MtkCpuBoost.this.mFramework.errorLog(O.C("cpuboost boost fail:", th.getMessage()));
                    }
                }
            }, j);
            z = true;
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.boo3.har6.MtkCpuBoost", "invokeBoost", "java/lang/Throwable", ProfileManager.VERSION);
            BoostFramework boostFramework = this.mFramework;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cpuboost boost fail: ");
            sb.append(th.getMessage());
            boostFramework.errorLog(StringBuilderCache.release(sb));
            return z;
        }
    }

    @Override // com.bytedance.common.jato.boost.hardware.ICpuBoost
    public void init(BoostFramework boostFramework, Context context) {
        this.mFramework = boostFramework;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.mediatek.perfservice.PerfServiceWrapper");
            try {
                this.perfObject = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.jat5.boo3.har6.MtkCpuBoost", "in", "java/lang/Throwable", ProfileManager.VERSION);
                this.perfObject = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(Context.class).newInstance(context);
            }
            this.registerMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("userRegScn", new Class[0]);
            Class<?> cls = Integer.TYPE;
            this.setConfigMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("userRegScnConfig", cls, cls, cls, cls, cls, cls);
            this.enableMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("userEnable", cls);
            this.disableMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("userResetAll", new Class[0]);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.com.jat5.boo3.har6.MtkCpuBoost", "in", "java/lang/Throwable", ProfileManager.VERSION);
            BoostFramework boostFramework2 = this.mFramework;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cpuboost init fail: ");
            sb.append(th2.getMessage());
            boostFramework2.errorLog(StringBuilderCache.release(sb));
        }
    }
}
