package com.ss.android.ugc.aweme.video.preload.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("ttvideoengine_module_config")
/* loaded from: classes.dex */
public final class TTVideoEngineModuleConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<String>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.TTVideoEngineModuleConfig$expValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            try {
                ABManager aBManager = ABManager.getInstance();
                Lazy lazy = TTVideoEngineModuleConfig.LIZ;
                JsonElement jsonElement = (JsonElement) aBManager.getValueSafely(true, "ttvideoengine_module_config", 31744, JsonElement.class, null);
                if (jsonElement != null) {
                    String string = jsonElement.toString();
                    if (string != null) {
                        return string;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.pre1.ex.TTVideoEngineModuleConfig$expValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return "";
        }
    });
}
