package com.bytedance.android.monitorV2.exception;

import X.C025N;
import com.bytedance.android.monitorV2.exception.HybridCrashHelper;
import com.bytedance.android.monitorV2.executor.HybridMonitorExecutor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS49S2000000_51;

/* loaded from: classes48.dex */
public final class HybridCrashHelper {
    public static volatile String LIZ = "";
    public static volatile String LIZIZ = "";

    static {
        try {
            Npth.addAttachUserData(new AttachUserData() { // from class: X.1GXS
                @Override // com.bytedance.crash.AttachUserData
                public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                    HashMap map = new HashMap();
                    Pattern pattern = C025N.LIZ;
                    map.put("last_bdhm_url", C025N.LIZ(HybridCrashHelper.LIZ));
                    map.put("last_bdhm_bid", HybridCrashHelper.LIZIZ);
                    return map;
                }
            }, CrashType.ALL);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.exc8.hyb28", "ausd", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZIZ(String str, String str2) {
        HybridMonitorExecutor.INSTANCE.post(new ALambdaS49S2000000_51(str, str2, 0));
    }

    public static void LIZ(String str, String str2) {
        if (str == null) {
            str = "";
        }
        LIZ = str;
        if (str2 == null) {
            str2 = "";
        }
        LIZIZ = str2;
        HashMap map = new HashMap();
        Pattern pattern = C025N.LIZ;
        map.put("last_bdhm_url", C025N.LIZ(LIZ));
        map.put("last_bdhm_bid", LIZIZ);
        Npth.addTags(map);
    }
}
