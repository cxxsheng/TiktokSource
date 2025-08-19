package com.ss.android.ugc.aweme.familiar.performance.exp;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("familiar_tab_first_frame_duration_opt")
/* loaded from: classes17.dex */
public final class FamiliarFirstFrameDurationOptExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(479));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
