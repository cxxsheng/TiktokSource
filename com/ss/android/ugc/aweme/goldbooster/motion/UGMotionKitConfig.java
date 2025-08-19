package com.ss.android.ugc.aweme.goldbooster.motion;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ug_motionkit_config")
/* loaded from: classes.dex */
public final class UGMotionKitConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((UGMotionKitConfig$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.goldbooster.motion.UGMotionKitConfig$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            try {
                ABManager aBManager = ABManager.getInstance();
                Lazy lazy = UGMotionKitConfig.LIZ;
                JsonObject jsonObject = (JsonObject) aBManager.getValueSafely(true, "ug_motionkit_config", 31744, JsonObject.class, null);
                if (jsonObject != null) {
                    return jsonObject.toString();
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.motion.UGMotionKitConfig$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }
    });
}
