package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("bluetooth_fix_hook")
/* loaded from: classes.dex */
public final class BluetoothFixHookAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((BluetoothFixHookAB$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.BluetoothFixHookAB$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = BluetoothFixHookAB.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("bluetooth_fix_hook", "com/ss/android/ugc/aweme/experiment/BluetoothFixHookAB", "default", false));
        }
    });
}
