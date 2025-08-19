package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C01N2;
import X.C01N3;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_send_msg_state_up_optimize")
/* loaded from: classes.dex */
public final class ImAbReadSendStatusOptExperiment {

    @Group(isDefault = true, value = "线上对照")
    public static final C01N3 LIZ = new C01N3(true, 430, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{27, 30}));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ImAbReadSendStatusOptExperiment$config$2) new Function0<C01N3>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.ImAbReadSendStatusOptExperiment$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C01N3 invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C01N3 c01n3 = ImAbReadSendStatusOptExperiment.LIZ;
            C01N3 c01n32 = (C01N3) settingsManager.getValueSafely("im_send_msg_state_up_optimize", C01N3.class, c01n3);
            if (c01n32 == null) {
                C01N3 c01n33 = ImAbReadSendStatusOptExperiment.LIZ;
                return c01n3;
            }
            return c01n32;
        }
    });

    public static long LIZ(int i) {
        Object objCreateFailure;
        long jLIZ;
        Long l;
        Lazy lazy = ImSendStateConfigSetting.LIZIZ;
        if (((C01N2) lazy.getValue()).LIZIZ()) {
            try {
                String strValueOf = String.valueOf(i);
                Map<String, Long> mapLIZ = ((C01N2) lazy.getValue()).LIZ();
                if (mapLIZ != null && ((l = mapLIZ.get(strValueOf)) != null || (l = mapLIZ.get("all")) != null)) {
                    jLIZ = l.longValue();
                } else {
                    jLIZ = ((C01N3) LIZIZ.getValue()).LIZ();
                }
                objCreateFailure = Long.valueOf(jLIZ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ab.ima107", "goptanidel1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = Long.valueOf(((C01N3) LIZIZ.getValue()).LIZ());
            }
            return ((Number) objCreateFailure).longValue();
        }
        return ((C01N3) LIZIZ.getValue()).LIZ();
    }
}
