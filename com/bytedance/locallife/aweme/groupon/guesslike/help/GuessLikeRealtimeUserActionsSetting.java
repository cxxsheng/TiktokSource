package com.bytedance.locallife.aweme.groupon.guesslike.help;

import X.C608902Iy;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("guess_like_realtime_user_actions_setting")
/* loaded from: classes.dex */
public final class GuessLikeRealtimeUserActionsSetting {
    public static final GuessLikeRealtimeUserActionsSetting LIZ = new GuessLikeRealtimeUserActionsSetting();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((GuessLikeRealtimeUserActionsSetting$current$2) new Function0<C608902Iy>() { // from class: com.bytedance.locallife.aweme.groupon.guesslike.help.GuessLikeRealtimeUserActionsSetting$current$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C608902Iy invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            GuessLikeRealtimeUserActionsSetting guessLikeRealtimeUserActionsSetting = GuessLikeRealtimeUserActionsSetting.LIZ;
            return (C608902Iy) settingsManager.getValueSafely("guess_like_realtime_user_actions_setting", C608902Iy.class, null);
        }
    });
}
