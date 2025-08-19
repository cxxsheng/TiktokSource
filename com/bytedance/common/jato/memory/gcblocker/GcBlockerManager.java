package com.bytedance.common.jato.memory.gcblocker;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.jato.JatoXLConfig;
import com.bytedance.common.jato.util.DeviceInfoUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.lang.reflect.Method;

/* loaded from: classes21.dex */
public class GcBlockerManager {
    public static volatile AbsGcBlocker sGcBlocker;

    public static class VoidGcBlocker extends AbsGcBlocker {
        @Override // com.bytedance.common.jato.memory.gcblocker.AbsGcBlocker
        public void requestBlockGc(long j) {
        }

        @Override // com.bytedance.common.jato.memory.gcblocker.AbsGcBlocker
        public void setHeapLimit(boolean z, int i) {
        }

        @Override // com.bytedance.common.jato.memory.gcblocker.AbsGcBlocker
        public void setMaxGcBlockDuration(int i) {
        }

        @Override // com.bytedance.common.jato.memory.gcblocker.AbsGcBlocker
        public void startBlockGc(String str) {
        }

        @Override // com.bytedance.common.jato.memory.gcblocker.AbsGcBlocker
        public void stopBlockGc(String str) {
        }

        public VoidGcBlocker() {
        }
    }

    public static boolean isEnabled() {
        if (new File("/data/local/tmp/disable-gcblocker").exists() || DeviceInfoUtils.isEmulator() || DeviceInfoUtils.isEmulatorTrans2Arm() || JatoXL.getConfig() == null) {
            return false;
        }
        return true;
    }

    public static AbsGcBlocker getInstance() {
        if (sGcBlocker == null) {
            synchronized (GcBlockerManager.class) {
                if (sGcBlocker == null) {
                    if (!isEnabled() || !JatoNativeLoader.loadLibrary()) {
                        sGcBlocker = new VoidGcBlocker();
                    } else {
                        if (JatoXL.getConfig().isEnabledDalvikGcBlocker()) {
                            DeviceInfoUtils.isART();
                        }
                        if (JatoXL.getConfig().isEnabledArtGcBlocker() && Build.VERSION.SDK_INT >= 24) {
                            JatoXLConfig config = JatoXL.getConfig();
                            sGcBlocker = new GcBlocker(config.getMaxGcBlockTimeout(), config.isLargeHeapApp(), config.getGcHeapLimit(), config.getIsSupportApex());
                        } else {
                            sGcBlocker = new VoidGcBlocker();
                        }
                    }
                }
            }
        }
        return sGcBlocker;
    }

    public static boolean isYunOS() throws NoSuchMethodException, SecurityException {
        String str;
        String str2;
        try {
            Method method = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethod(FetchV3Method.METHOD_GET, String.class);
            str = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{"ro.yunos.version"});
            try {
                str2 = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{"java.vm.name"});
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.mem.gcblocker.GcBlockerManager", "isYunOS", "java/lang/Exception", ProfileManager.VERSION);
                if (str != null) {
                }
                return false;
            }
        } catch (Exception e2) {
            e = e2;
            str = null;
        }
        if (str2 == null || !str2.toLowerCase().contains("lemur")) {
            if (str != null || str.trim().length() <= 0) {
                return false;
            }
        }
        return true;
    }
}
