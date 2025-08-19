package com.ss.android.ugc.aweme.net.partner;

import X.C1288920jXL;
import X.C1291480jbT;
import X.C894903Uy;
import X.InterfaceC1115790f26;
import X.InterfaceC1291470jbS;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CampaignHandler implements InterfaceC1291470jbS, InterfaceC1115790f26 {
    public static final CampaignHandler LIZ = new CampaignHandler();

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        chain.LIZIZ(this, Long.valueOf(SystemClock.elapsedRealtime()));
        C1288920jXL c1288920jXL = request.LIZJ;
        TimeManager timeManager = TimeManager.INSTANCE;
        timeManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        c1288920jXL.LIZ("activity_now_client", String.valueOf(timeManager.getCurrentTime()));
    }

    @Override // X.InterfaceC1115790f26
    public final void LIZJ(C1291480jbT<?> response, NetworkChain chain) {
        Long l;
        long j;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(chain, "chain");
        try {
            String strLIZJ = response.LIZLLL.LIZJ("activity_now");
            if (strLIZJ == null) {
                return;
            }
            Object objLIZ = chain.LIZ(this);
            if ((objLIZ instanceof Long) && (l = (Long) objLIZ) != null) {
                long jLongValue = l.longValue();
                if (!TextUtils.isEmpty(strLIZJ)) {
                    try {
                        j = Long.parseLong(strLIZJ);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.par7.cam15", "palon", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } else {
                    j = -1;
                }
                TimeManager.INSTANCE.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                TimeManager.LIZIZ(j, jLongValue);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ne.par7.cam15", "hres1", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
