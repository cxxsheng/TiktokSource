package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("web_view_process_shunt")
/* loaded from: classes.dex */
public final class WebViewProcessOptShuntExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((WebViewProcessOptShuntExp$sVid$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.experiment.WebViewProcessOptShuntExp$sVid$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = WebViewProcessOptShuntExp.LIZ;
            return c385001UvLJ.LJFF("web_view_process_shunt", "com/ss/android/ugc/aweme/experiment/WebViewProcessOptShuntExp", "", "default");
        }
    });
}
