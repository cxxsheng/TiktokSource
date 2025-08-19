package com.ss.android.ugc.aweme.shortvideo.experiment;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@SettingsKey("publish_caption_max_length")
/* loaded from: classes11.dex */
public final class ImagesCaptionMaxLength {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS316S0000000_18.get$arr$(429));

    @JvmStatic
    public static final int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
