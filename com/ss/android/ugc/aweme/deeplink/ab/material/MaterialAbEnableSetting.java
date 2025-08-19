package com.ss.android.ugc.aweme.deeplink.ab.material;

import X.C385001Uv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("material_ab_ability_enable")
/* loaded from: classes.dex */
public final class MaterialAbEnableSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MaterialAbEnableSetting$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.deeplink.ab.material.MaterialAbEnableSetting$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = MaterialAbEnableSetting.LIZ;
                objCreateFailure = Boolean.valueOf(c385001UvLJ.LIZ("material_ab_ability_enable", "com/ss/android/ugc/aweme/deeplink/ab/material/MaterialAbEnableSetting", "default", true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.ab.mat.MaterialAbEnableSetting$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                Lazy lazy2 = MaterialAbEnableSetting.LIZ;
                objCreateFailure = Boolean.TRUE;
            }
            return (Boolean) objCreateFailure;
        }
    });
}
