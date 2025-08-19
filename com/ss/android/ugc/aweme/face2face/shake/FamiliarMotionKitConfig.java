package com.ss.android.ugc.aweme.face2face.shake;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("familiar_motionkit_config_v4")
/* loaded from: classes.dex */
public final class FamiliarMotionKitConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FamiliarMotionKitConfig$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.face2face.shake.FamiliarMotionKitConfig$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            try {
                ABManager aBManager = ABManager.getInstance();
                Lazy lazy = FamiliarMotionKitConfig.LIZ;
                JsonObject jsonObject = (JsonObject) aBManager.getValueSafely(true, "familiar_motionkit_config_v4", 31744, JsonObject.class, null);
                if (jsonObject != null) {
                    return jsonObject.toString();
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fac1.sha16.FamiliarMotionKitConfig$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }
    });
}
