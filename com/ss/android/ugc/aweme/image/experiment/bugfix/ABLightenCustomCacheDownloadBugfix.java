package com.ss.android.ugc.aweme.image.experiment.bugfix;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("lighten_custom_cache_download_bugfix")
/* loaded from: classes.dex */
public final class ABLightenCustomCacheDownloadBugfix {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ABLightenCustomCacheDownloadBugfix$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.image.experiment.bugfix.ABLightenCustomCacheDownloadBugfix$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = ABLightenCustomCacheDownloadBugfix.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "lighten_custom_cache_download_bugfix", "com/ss/android/ugc/aweme/image/experiment/bugfix/ABLightenCustomCacheDownloadBugfix", "default"));
        }
    });
}
