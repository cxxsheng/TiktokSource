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
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("im_push_remove_preload")
/* loaded from: classes.dex */
public final class ImPushEnterRemovePreloadExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ImPushEnterRemovePreloadExp$IS_OPEN$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ab.ImPushEnterRemovePreloadExp$IS_OPEN$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = false;
            if (C709802j7.LIZIZ()) {
                try {
                    z = Keva.getRepo("ab_repo_cold_boot").getBoolean("im_push_remove_preload_cache_key", false);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ab.ImPushEnterRemovePreloadExp$IS_OPEN$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            return Boolean.valueOf(z);
        }
    });

    @JvmStatic
    public static final void LIZ() {
        JsonElement jsonElement;
        JsonObject jsonObjectLIZJ;
        JsonObject asJsonObject;
        if (C709802j7.LIZIZ()) {
            try {
                try {
                    jsonObjectLIZJ = C02EM.LJ.LIZJ();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ab.ImPushEnterRemovePreloadExp", "gpre10expva", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (jsonObjectLIZJ != null && (asJsonObject = jsonObjectLIZJ.getAsJsonObject("im_push_remove_preload")) != null) {
                    jsonElement = asJsonObject.get("val");
                } else {
                    jsonElement = null;
                }
                boolean z = false;
                if (jsonElement != null) {
                    if (jsonElement.getAsInt() == 1) {
                        z = true;
                    }
                } else if (ABManager.getInstance().getIntValue(true, "im_push_remove_preload", 31744, 0) == 1) {
                    z = true;
                }
                Keva.getRepo("ab_repo_cold_boot").storeBoolean("im_push_remove_preload_cache_key", z);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ab.ImPushEnterRemovePreloadExp", "u", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
