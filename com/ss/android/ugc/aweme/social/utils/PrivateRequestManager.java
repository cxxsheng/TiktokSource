package com.ss.android.ugc.aweme.social.utils;

import X.C0GB7;
import X.C415210G9s;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class PrivateRequestManager {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static final TransmitHandler LIZJ;
    public static final C0GB7 LIZLLL;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PrivateRequestManager_<clinit>_handler");
        LIZJ = transmitHandler;
        LIZLLL = new C0GB7();
    }

    public static void LIZ(int i, boolean z) {
        if (LIZIZ) {
            return;
        }
        LIZIZ = true;
        C415210G9s c415210G9s = new C415210G9s("private_aweme_count_record");
        Map<String, Object> map = c415210G9s.LIZJ;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("real_private_aweme_count", i);
            jSONObject.put("own_forward_private", z);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.ut.pri38", "recpriawcou", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "recordPrivateAwemeCount");
            PandaLog.LIZJ("PrivateRequestManager", "profile_remind_close report error", th);
        }
        map.put("private_aweme_count_record", jSONObject);
        PandaNetworkKt.LIZ(c415210G9s, PandaNetApi.RecordEnterProfile, AFLambdaS362S0000000_9.get$arr$(399));
    }
}
