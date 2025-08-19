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

@ABKey("ls_im_enable_lynx_prefetch")
/* loaded from: classes.dex */
public final class LsIMLynxPrefetchExperiment {
    public static final LsIMLynxPrefetchExperiment INSTANCE = new LsIMLynxPrefetchExperiment();

    @Group("开启Lynx资源主动拉取")
    public static final int LIZ = 1;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((LsIMLynxPrefetchExperiment$config$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.life_service.im.settings.LsIMLynxPrefetchExperiment$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Integer.valueOf(ABManager.getInstance().getIntValue(true, "ls_im_enable_lynx_prefetch", 31744, 0));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lif64.i.set1.LsIMLynxPrefetchExperiment$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                LsIMLynxPrefetchExperiment.INSTANCE.getClass();
                objCreateFailure = 0;
            }
            return (Integer) objCreateFailure;
        }
    });

    public final boolean enable() {
        if (((Number) LIZIZ.getValue()).intValue() == LIZ) {
            return true;
        }
        return false;
    }
}
