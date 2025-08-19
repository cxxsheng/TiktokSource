package com.ss.android.ugc.aweme.setting.ab;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("enable_disk_external_applog")
/* loaded from: classes.dex */
public final class DiskExternalAppLogSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DiskExternalAppLogSettings$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.setting.ab.DiskExternalAppLogSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = DiskExternalAppLogSettings.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("enable_disk_external_applog", "com/ss/android/ugc/aweme/setting/ab/DiskExternalAppLogSettings", "default", true));
        }
    });
}
