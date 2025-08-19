package com.ss.android.ugc.aweme.familiar.portrait.config;

import X.C1D59;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@SettingsKey("familiar_tab_low_frequency_config")
/* loaded from: classes44.dex */
public final class FTLowFrequencyConfigSetting {

    @Group(isDefault = true, value = "默认")
    public static final C1D59 LIZ = new C1D59(0, 7);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS346S0000000_48.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
}
