package com.ss.android.ugc.aweme.requestcombine.partner;

import X.C1291480jbT;
import X.C894903Uy;
import X.InterfaceC1115790f26;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.ss.android.agilelogger.ALog;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CampaignSyncTimeHandler implements InterfaceC1115790f26 {
    public static final CampaignSyncTimeHandler LIZ = new CampaignSyncTimeHandler();
    public static boolean LIZIZ;

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1115790f26
    public final void LIZJ(C1291480jbT<?> response, NetworkChain chain) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (LIZIZ) {
            return;
        }
        try {
            String strLIZJ = response.LIZLLL.LIZJ("Date");
            if (strLIZJ != null) {
                ALog.i("CampaignSyncTimeHandler", "time string ".concat(strLIZJ));
                Date date = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss ZZ", Locale.ENGLISH).parse(strLIZJ);
                ALog.i("CampaignSyncTimeHandler", "result  " + date + (char) 65292 + date.getTime());
                long time = date.getTime();
                TimeManager.inst().getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("host_time = ");
                sb.append(time);
                LuckyDogLogger.i("TimeManager", StringBuilderCache.release(sb));
                TimeManager.LJII = time - SystemClock.elapsedRealtime();
                LIZIZ = true;
                return;
            }
            ALog.i("CampaignSyncTimeHandler", "time string is null");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.req3.par7.cam62", "hres1", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("CampaignSyncTimeHandler", "error:" + th.getMessage());
        }
    }
}
