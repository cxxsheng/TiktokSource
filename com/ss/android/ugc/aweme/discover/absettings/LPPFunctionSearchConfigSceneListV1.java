package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("lpp_function_search_config_scene_list_v1")
/* loaded from: classes.dex */
public final class LPPFunctionSearchConfigSceneListV1 {

    @Group(isDefault = true, value = "线上对照")
    public static final String[] LIZ = new String[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((LPPFunctionSearchConfigSceneListV1$value$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.discover.absettings.LPPFunctionSearchConfigSceneListV1$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            try {
                return (String[]) ABManager.getInstance().getValueSafely(true, "lpp_function_search_config_scene_list_v1", 31744, LPPFunctionSearchConfigSceneListV1.LIZ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.abs1.LPPFunctionSearchConfigSceneListV1$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                String[] strArr = LPPFunctionSearchConfigSceneListV1.LIZ;
                return LPPFunctionSearchConfigSceneListV1.LIZ;
            }
        }
    });
}
