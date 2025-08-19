package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("file_exist_method_opt_ab")
/* loaded from: classes.dex */
public final class FileExistMethodOptExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.FileExistMethodOptExperiment$isEnabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(Keva.getRepo("ab_repo_cold_boot").getBoolean("file_exist_method_opt_key", false));
        }
    });

    @JvmStatic
    public static final void LIZ(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        keva.storeBoolean("file_exist_method_opt_key", ABManager.getInstance().getBooleanValue(true, "file_exist_method_opt_ab", 31744, false));
    }
}
