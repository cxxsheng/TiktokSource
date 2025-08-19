package com.ss.android.ugc.aweme.settings;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("search_transition_animation_type_switch")
/* loaded from: classes20.dex */
public final class SearchTransitionAnimationTypeSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(998));

    @JvmStatic
    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
