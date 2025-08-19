package com.ss.android.ugc.aweme.video.simcommon;

import X.C01VX;
import X.C687002fR;
import com.GlobalProxyLancet;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes36.dex */
public class PlayerLogCallbackImpl implements PlayerLog.PlayerLogCallback {
    public AtomicInteger reportCount = new AtomicInteger(0);

    @Override // com.ss.android.ugc.aweme.player.sdk.PlayerLog.PlayerLogCallback
    public void onLog(String str, String str2) {
        if (C687002fR.LIZ()) {
            CrashlyticsWrapper.log(6, str, str2);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.PlayerLog.PlayerLogCallback
    public void ensureNotReachHere(Throwable th, String str) {
        String channel;
        if (this.reportCount.get() < PlayerSettingCenter.INSTANCE.getPLAYER_IMPL_PREPARE_CUSTOM_EXCEPTION_REPORT_LIMIT()) {
            EnsureManager.ensureNotReachHere(th, str);
            this.reportCount.incrementAndGet();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        if (C01VX.LIZ() != null && C01VX.LIZ().getConfig() != null && C01VX.LIZ().getConfig().getAppConfig() != null) {
            channel = C01VX.LIZ().getConfig().getAppConfig().getChannel();
        } else {
            channel = "";
        }
        if (!"local_test".equals(channel) && !"test".equals(channel)) {
        } else {
            throw new RuntimeException(th);
        }
    }
}
