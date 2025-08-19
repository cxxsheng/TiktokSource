package com.ss.android.ugc.aweme.ad.download.settings;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("download_log_enable")
/* loaded from: classes.dex */
public final class DownloadLogExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DownloadLogExp$enableLog$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ad.download.settings.DownloadLogExp$enableLog$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = DownloadLogExp.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("download_log_enable", "com/ss/android/ugc/aweme/ad/download/settings/DownloadLogExp", "default", false));
        }
    });
}
