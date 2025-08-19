package com.ss.android.ugc.aweme.property;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("auto_test_image_effect_mock")
/* loaded from: classes.dex */
public final class AutoTestImageEffectMock {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AutoTestImageEffectMock$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.property.AutoTestImageEffectMock$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = AutoTestImageEffectMock.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("auto_test_image_effect_mock", "com/ss/android/ugc/aweme/property/AutoTestImageEffectMock", "ExpGroup2", false));
        }
    });

    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
