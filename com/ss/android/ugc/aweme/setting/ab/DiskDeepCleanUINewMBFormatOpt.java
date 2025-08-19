package com.ss.android.ugc.aweme.setting.ab;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("disk_deep_clean_ui_new_mb_format_opt")
/* loaded from: classes.dex */
public final class DiskDeepCleanUINewMBFormatOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DiskDeepCleanUINewMBFormatOpt$opt$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.setting.ab.DiskDeepCleanUINewMBFormatOpt$opt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = DiskDeepCleanUINewMBFormatOpt.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("disk_deep_clean_ui_new_mb_format_opt", "com/ss/android/ugc/aweme/setting/ab/DiskDeepCleanUINewMBFormatOpt", "default", true));
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
