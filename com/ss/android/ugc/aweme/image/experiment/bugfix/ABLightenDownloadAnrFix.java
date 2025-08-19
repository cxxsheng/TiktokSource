package com.ss.android.ugc.aweme.image.experiment.bugfix;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("lighten_download_anr_fix")
/* loaded from: classes.dex */
public final class ABLightenDownloadAnrFix {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ABLightenDownloadAnrFix$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.image.experiment.bugfix.ABLightenDownloadAnrFix$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = ABLightenDownloadAnrFix.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("lighten_download_anr_fix", "com/ss/android/ugc/aweme/image/experiment/bugfix/ABLightenDownloadAnrFix", "default", true));
        }
    });
}
