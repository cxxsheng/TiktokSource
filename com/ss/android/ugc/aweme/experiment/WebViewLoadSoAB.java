package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("tt_web_view_load_so_ab")
/* loaded from: classes.dex */
public final class WebViewLoadSoAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((WebViewLoadSoAB$sValue$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.WebViewLoadSoAB$sValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = WebViewLoadSoAB.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("tt_web_view_load_so_ab", "com/ss/android/ugc/aweme/experiment/WebViewLoadSoAB", "default", true));
        }
    });
}
