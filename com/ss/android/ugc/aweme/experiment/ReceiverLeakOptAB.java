package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("receiver_leak_opt_v2")
/* loaded from: classes.dex */
public final class ReceiverLeakOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ReceiverLeakOptAB$abEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.ReceiverLeakOptAB$abEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = ReceiverLeakOptAB.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("receiver_leak_opt_v2", "com/ss/android/ugc/aweme/experiment/ReceiverLeakOptAB", "ExpGroup2", false));
        }
    });
    public static boolean LIZIZ;

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZIZ && ((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
