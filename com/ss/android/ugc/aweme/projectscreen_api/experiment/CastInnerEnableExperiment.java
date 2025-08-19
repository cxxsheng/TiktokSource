package com.ss.android.ugc.aweme.projectscreen_api.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import org.json.JSONObject;

@ABKey("cast_enter_inner")
/* loaded from: classes28.dex */
public final class CastInnerEnableExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(777));

    public static boolean LIZ() {
        boolean zOptBoolean = false;
        try {
            zOptBoolean = new JSONObject((String) LIZ.getValue()).optBoolean("enable", false);
            return zOptBoolean;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.ex.CastInnerEnableExperiment", "enableCastInner", "java/lang/Throwable", ProfileManager.VERSION);
            return zOptBoolean;
        }
    }
}
