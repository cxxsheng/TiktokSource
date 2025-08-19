package com.ss.android.ugc.aweme.im.security.detectors.skyeye;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("im_sky_eye_min_dialog_time_settings")
/* loaded from: classes33.dex */
public final class IMSkyEyeMinTimeForSequentialDialogShowSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS336S0000000_38.get$arr$(389));

    public static final long LIZ() {
        return ((Number) LIZ.getValue()).longValue();
    }
}
