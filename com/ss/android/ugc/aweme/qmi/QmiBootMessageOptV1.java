package com.ss.android.ugc.aweme.qmi;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("qmi_message_boot_v1")
/* loaded from: classes.dex */
public final class QmiBootMessageOptV1 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((QmiBootMessageOptV1$flags$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.qmi.QmiBootMessageOptV1$flags$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = QmiBootMessageOptV1.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "qmi_message_boot_v1", "com/ss/android/ugc/aweme/qmi/QmiBootMessageOptV1", "default"));
        }
    });

    public static final int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
