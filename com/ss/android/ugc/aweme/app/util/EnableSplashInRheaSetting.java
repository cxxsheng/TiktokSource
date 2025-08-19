package com.ss.android.ugc.aweme.app.util;

import X.C385001Uv;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("enable_splash_in_rhea")
/* loaded from: classes.dex */
public final class EnableSplashInRheaSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((EnableSplashInRheaSetting$enabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.app.util.EnableSplashInRheaSetting$enabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = EnableSplashInRheaSetting.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("enable_splash_in_rhea", "com/ss/android/ugc/aweme/app/util/EnableSplashInRheaSetting", "ExpGroup1", false));
        }
    });
}
