package com.ss.android.ugc.aweme.ab;

import X.C02EM;
import X.C709802j7;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("im_sdk_msg_model_wait_for_time_out")
/* loaded from: classes.dex */
public final class IMMessageModelTimeOut {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMMessageModelTimeOut$TIME_OUT_VALUE$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.ab.IMMessageModelTimeOut$TIME_OUT_VALUE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            boolean zLIZIZ = C709802j7.LIZIZ();
            long j = PageSessionHandleDelay.DEFAULT;
            if (zLIZIZ) {
                try {
                    j = Keva.getRepo("ab_repo_cold_boot").getLong("im_sdk_msg_model_wait_for_time_out_cache_key", PageSessionHandleDelay.DEFAULT);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ab.IMMessageModelTimeOut$TIME_OUT_VALUE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            return Long.valueOf(j);
        }
    });

    public static long LIZ() {
        JsonObject asJsonObject;
        try {
            JsonObject jsonObjectLIZJ = C02EM.LJ.LIZJ();
            if (jsonObjectLIZJ != null && (asJsonObject = jsonObjectLIZJ.getAsJsonObject("im_sdk_msg_model_wait_for_time_out")) != null) {
                JsonElement jsonElement = asJsonObject.get("val");
                if (jsonElement != null) {
                    return jsonElement.getAsLong();
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ab.IMMessageModelTimeOut", "gpre10expva", "java/lang/Exception", ProfileManager.VERSION);
        }
        return ABManager.getInstance().getLongValue(true, "im_sdk_msg_model_wait_for_time_out", 31744, PageSessionHandleDelay.DEFAULT);
    }

    @JvmStatic
    public static final void LIZIZ() {
        if (C709802j7.LIZIZ()) {
            try {
                Keva.getRepo("ab_repo_cold_boot").storeLong("im_sdk_msg_model_wait_for_time_out_cache_key", LIZ());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ab.IMMessageModelTimeOut", "u", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
