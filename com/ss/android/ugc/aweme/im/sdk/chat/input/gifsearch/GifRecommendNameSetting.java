package com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch;

import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_search_giphy_setting_contain_smart_action_bar")
/* loaded from: classes31.dex */
public final class GifRecommendNameSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
