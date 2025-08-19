package com.ss.android.ugc.aweme.app.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("live_handle_url_plugin_opt")
/* loaded from: classes.dex */
public final class LiveHandleUrlPluginOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LiveHandleUrlPluginOpt$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.app.experiment.LiveHandleUrlPluginOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = LiveHandleUrlPluginOpt.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("live_handle_url_plugin_opt", "com/ss/android/ugc/aweme/app/experiment/LiveHandleUrlPluginOpt", "default", false));
        }
    });
    public static boolean LIZIZ;
}
