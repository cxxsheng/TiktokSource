package com.ss.android.ugc.aweme.sticker.types.opacity;

import X.C0RUB;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@SettingsKey("tool_prop_external_g_opacity")
/* loaded from: classes9.dex */
public final class ExternalOpacityExperiment {

    @Group(isDefault = true, value = "default")
    public static final C0RUB LIZ = new C0RUB(false, -1.0f, -1.0f, -1.0f, -1.0f);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(737));

    public static C0RUB LIZ() {
        return (C0RUB) LIZIZ.getValue();
    }
}
