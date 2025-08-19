package com.ss.android.ugc.aweme.listen.v2.experiment;

import X.C1400390mR8;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@ABKey("listen_aweme_manual_audio_mode")
/* loaded from: classes24.dex */
public final class ManualRadioModeExperiment {

    @Group(isDefault = true, value = "默认")
    public static final C1400390mR8 LIZ = new C1400390mR8(false, false, 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(378));

    public static C1400390mR8 LIZ() {
        return (C1400390mR8) LIZIZ.getValue();
    }
}
