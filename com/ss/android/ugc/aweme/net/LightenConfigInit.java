package com.ss.android.ugc.aweme.net;

import X.C1892150zEI;
import X.InterfaceC1891670zDW;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class LightenConfigInit implements InterfaceC1891670zDW {
    public static String LIZJ = "";
    public static int LIZLLL = 1440;
    public static int LJ = 1440;
    public static String LJFF = "";
    public static int LJI = 4096;
    public static int LJII = 4096;
    public final Lazy LIZ;
    public final Lazy LIZIZ;

    public final Application LIZ() {
        return (Application) this.LIZ.getValue();
    }

    public LightenConfigInit() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.LIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS335S0000000_37.get$arr$(565));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS868S0100000_37(this, 352));
    }

    public static void LIZIZ(JSONObject jSONObject, boolean z) throws JSONException {
        C1892150zEI c1892150zEI;
        int iOptInt;
        if (!z && (40 == (iOptInt = jSONObject.optInt("err_code")) || 41 == iOptInt)) {
            return;
        }
        boolean z2 = true;
        try {
            c1892150zEI = (C1892150zEI) ABManager.getInstance().getValue(true, "image_crop_config_v3", 31744, C1892150zEI.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ne.LightenConfigInit", "reportImageMonitor", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            c1892150zEI = null;
        }
        if (c1892150zEI == null) {
            z2 = false;
        }
        try {
            jSONObject.put("url_convert", z2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.LightenConfigInit", "reportImageMonitor", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TerminalMonitor.monitorCommonLog("image_monitor_v2", jSONObject);
        FrescoTeaManager.LIZ(jSONObject);
    }
}
