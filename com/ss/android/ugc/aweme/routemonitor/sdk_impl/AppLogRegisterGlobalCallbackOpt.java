package com.ss.android.ugc.aweme.routemonitor.sdk_impl;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_register_global_callback_opt")
/* loaded from: classes.dex */
public final class AppLogRegisterGlobalCallbackOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AppLogRegisterGlobalCallbackOpt$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.routemonitor.sdk_impl.AppLogRegisterGlobalCallbackOpt$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = AppLogRegisterGlobalCallbackOpt.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("applog_register_global_callback_opt", "com/ss/android/ugc/aweme/routemonitor/sdk_impl/AppLogRegisterGlobalCallbackOpt", "ExpGroup1", false));
        }
    });
}
