package com.bytedance.platform.ka;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.ka.KASoLoader;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public class KAImpl implements IKeepAlive, IKAServiceDepend {
    public final StrategyConfig LIZ;
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public final AtomicBoolean LIZJ = new AtomicBoolean(false);

    private native long[] getRuntimeAddr();

    @Override // com.bytedance.platform.ka.IKeepAlive
    public final boolean isRunning() {
        return this.LIZIZ.get();
    }

    @Override // com.bytedance.platform.ka.IKeepAlive, com.bytedance.platform.ka.IKAServiceDepend
    public final boolean isEnabled() {
        return new File(this.LIZ.getEnableFile()).exists();
    }

    public final long[] LIZ() {
        try {
            boolean zLoadLibrary = ((KASoLoader.SoLoader) this.LIZ.get("so_loader")).loadLibrary(this.LIZ.getApplication(), "push_ka");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadPushKa result is ");
            sb.append(zLoadLibrary);
            UnDeadLog.d("KAImpl", StringBuilderCache.release(sb));
            long[] runtimeAddr = getRuntimeAddr();
            if (runtimeAddr != null) {
                return runtimeAddr;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pla.ka.KAImpl", "getRuntimeAddress", "java/lang/Throwable", ProfileManager.VERSION);
            UnDeadLog.e("KAImpl", "error when getRuntimeAddress ", th);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return new long[]{0, 0};
    }

    @Override // com.bytedance.platform.ka.IKeepAlive
    public final boolean start() {
        boolean z;
        boolean z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on KAImpl start,mStarted:");
        sb.append(this.LIZJ);
        UnDeadLog.d("KAImpl", StringBuilderCache.release(sb));
        if (!this.LIZJ.compareAndSet(false, true)) {
            return false;
        }
        boolean zIsEnabled = isEnabled();
        if (Build.VERSION.SDK_INT >= 26) {
            z = true;
        } else {
            z = false;
        }
        List list = (List) this.LIZ.get("watching_process");
        if (!this.LIZ.isMainProcess() && !list.contains(this.LIZ.getProcName())) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (zIsEnabled && z && z2) {
            try {
                IKAInternalApi iKAInternalApi = (IKAInternalApi) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.platform.ka.ServiceImpl").getConstructor(StrategyConfig.class, IKAServiceDepend.class, long[].class).newInstance(this.LIZ, this, LIZ());
                if (!this.LIZIZ.compareAndSet(false, true)) {
                    return true;
                }
                UnDeadLog.i("KAImpl", "instr run");
                return iKAInternalApi.start();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pla.ka.KAImpl", "st", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return false;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" on KAImpl start failed because enabled is ");
        sb2.append(zIsEnabled);
        sb2.append(" isFeatureSupport is ");
        sb2.append(z);
        sb2.append(" inTargetProcess is ");
        sb2.append(z2);
        UnDeadLog.d("KAImpl", StringBuilderCache.release(sb2));
        return false;
    }

    @Override // com.bytedance.platform.ka.IKAServiceDepend
    public final Object getConfig(String str) {
        return this.LIZ.get(str);
    }

    public KAImpl(StrategyConfig strategyConfig) {
        this.LIZ = strategyConfig;
    }

    @Override // com.bytedance.platform.ka.IKeepAlive
    public final boolean setEnabled(boolean z) {
        if (z) {
            return FileUtils.createNewFile(this.LIZ.getEnableFile());
        }
        return FileUtils.removeFile(this.LIZ.getEnableFile());
    }
}
