package com.ss.android.ugc.aweme.deeplink.ab.material;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("material_ab_idl_timeout_data")
/* loaded from: classes.dex */
public final class MaterialAbTimeoutSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MaterialAbTimeoutSetting$count$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.deeplink.ab.material.MaterialAbTimeoutSetting$count$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Integer.valueOf(SettingsManager.getInstance().getIntValue("material_ab_idl_timeout_data", 2));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.ab.mat.MaterialAbTimeoutSetting$count$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                Lazy lazy = MaterialAbTimeoutSetting.LIZ;
                objCreateFailure = 2;
            }
            return (Integer) objCreateFailure;
        }
    });
}
