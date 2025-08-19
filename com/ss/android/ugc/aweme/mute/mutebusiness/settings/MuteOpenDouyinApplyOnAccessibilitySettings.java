package com.ss.android.ugc.aweme.mute.mutebusiness.settings;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@SettingsKey("mute_aweme_apply_on_accessibility")
/* loaded from: classes40.dex */
public final class MuteOpenDouyinApplyOnAccessibilitySettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(761));

    @JvmStatic
    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
