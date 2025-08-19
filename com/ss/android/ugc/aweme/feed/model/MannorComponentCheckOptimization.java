package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("mannor_component_check_optimization")
/* loaded from: classes.dex */
public final class MannorComponentCheckOptimization {

    @Group(isDefault = true)
    public static final boolean DEFAULT = true;
    public static final MannorComponentCheckOptimization INSTANCE = new MannorComponentCheckOptimization();
    public static final Lazy isEnabled$delegate = LazyKt__LazyJVMKt.lazy((MannorComponentCheckOptimization$isEnabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.model.MannorComponentCheckOptimization$isEnabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("mannor_component_check_optimization", true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.MannorComponentCheckOptimization$isEnabled$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = Boolean.TRUE;
            }
            return (Boolean) objCreateFailure;
        }
    });

    public static boolean LIZ() {
        return ((Boolean) isEnabled$delegate.getValue()).booleanValue();
    }
}
