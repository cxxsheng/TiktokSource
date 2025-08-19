package com.ss.android.ugc.awemepushapi.settings;

import X.C15L4;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

@ABKey("push_guide_media_guide_config")
/* loaded from: classes38.dex */
public final class PushMediaGuideExperiment {

    @Group(isDefault = true, value = "默认不启用")
    public static final C15L4 LIZ = new C15L4();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(340));

    public static final C15L4 LIZ() {
        return (C15L4) LIZIZ.getValue();
    }
}
