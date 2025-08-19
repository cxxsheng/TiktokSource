package com.ss.android.ugc.aweme.sticker.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.sticker.panel.StickerIconOptiConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@SettingsKey("tools_sticker_icon_opti_experiment")
/* loaded from: classes44.dex */
public final class StickerIconOptimizeConfig {

    @Group(isDefault = true, value = "default")
    public static final StickerIconOptiConfig LIZ = new StickerIconOptiConfig(false, false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(654));

    public static StickerIconOptiConfig LIZ() {
        return (StickerIconOptiConfig) LIZIZ.getValue();
    }
}
