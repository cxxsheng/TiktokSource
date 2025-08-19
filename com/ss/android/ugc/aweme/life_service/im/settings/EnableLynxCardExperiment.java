package com.ss.android.ugc.aweme.life_service.im.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("enable_lynx_card")
/* loaded from: classes.dex */
public final class EnableLynxCardExperiment {
    public static final EnableLynxCardExperiment INSTANCE = new EnableLynxCardExperiment();

    @Group("开启Lynx卡片逻辑")
    public static final int LIZ = 1;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((EnableLynxCardExperiment$configCache$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.life_service.im.settings.EnableLynxCardExperiment$configCache$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_lynx_card", 31744, 0));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lif64.i.set1.EnableLynxCardExperiment$configCache$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                EnableLynxCardExperiment.INSTANCE.getClass();
                objCreateFailure = 0;
            }
            return (Integer) objCreateFailure;
        }
    });

    public final boolean enable() {
        if (getConfigCache() == LIZ) {
            return true;
        }
        return false;
    }

    public final int getConfigCache() {
        return ((Number) LIZIZ.getValue()).intValue();
    }
}
