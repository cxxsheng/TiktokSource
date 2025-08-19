package com.ss.android.ugc.aweme.commerce.sdk.opt;

import X.C01ZB;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ECHybridSettingsFixLeakAB;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ECHybridSettingsOptAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class OptSetting {
    public static final OptSetting LIZ = new OptSetting();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((OptSetting$enableOpt$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.opt.OptSetting$enableOpt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z;
            if (((Number) ECHybridSettingsOptAB.LIZ.getValue()).intValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((OptSetting$enableFixUnregisteredConfigCenterLeak$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.opt.OptSetting$enableFixUnregisteredConfigCenterLeak$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (((Number) ECHybridSettingsFixLeakAB.LIZ.getValue()).intValue() <= 0 || C01ZB.LIZJ) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static boolean LIZIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }
}
