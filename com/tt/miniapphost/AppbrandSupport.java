package com.tt.miniapphost;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.helper.BdpClassLoadHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes4.dex */
public class AppbrandSupport {
    public static volatile AppbrandSupport instance;
    public volatile boolean isInit;

    public void setIsInit() {
        this.isInit = true;
    }

    public boolean isInit() {
        return this.isInit;
    }

    public static AppbrandSupport inst() {
        if (instance == null) {
            synchronized (AppbrandSupport.class) {
                if (instance == null) {
                    instance = new AppbrandSupport();
                }
            }
        }
        return instance;
    }

    public boolean openAppbrand(String str) {
        return openAppbrand(str, null);
    }

    public boolean openAppbrand(String str, Bundle bundle) {
        return reflectBdpOpen(str, bundle);
    }

    private boolean reflectBdpOpen(String str, Bundle bundle) {
        try {
            BdpStartUpParam bdpStartUpParam = new BdpStartUpParam();
            bdpStartUpParam.setExtras(bundle);
            Class<?> clsLoadClass = BdpClassLoadHelper.INSTANCE.loadClass("bdp_platform", "com.bytedance.bdp.bdpplatform.Bdp");
            final boolean[] zArr = {false};
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsLoadClass.getMethod("open", String.class, BdpStartUpParam.class, BdpAppStatusListener.class), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsLoadClass.getMethod("getInst", new Class[0]), null, new Object[0]), new Object[]{str, bdpStartUpParam, new AbsBdpAppStatusListener() { // from class: com.tt.miniapphost.AppbrandSupport.1
                @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                public void onLaunchFinish(int i, String str2, Bundle bundle2) {
                    if (i != 0) {
                        zArr[0] = true;
                    }
                }
            }});
            return !zArr[0];
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.app87", "ref1bdpop", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
