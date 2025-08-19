package com.ss.android.ugc.aweme.qmi;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("qmi_vsync_hook_opt_v2")
/* loaded from: classes.dex */
public final class QmiVsyncHookV2 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((QmiVsyncHookV2$flags$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.qmi.QmiVsyncHookV2$flags$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = QmiVsyncHookV2.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(2, "qmi_vsync_hook_opt_v2", "com/ss/android/ugc/aweme/qmi/QmiVsyncHookV2", "default"));
        }
    });
}
