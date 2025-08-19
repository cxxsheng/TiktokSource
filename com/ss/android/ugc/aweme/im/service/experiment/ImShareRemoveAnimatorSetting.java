package com.ss.android.ugc.aweme.im.service.experiment;

import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@SettingsKey("im_share_remove_animator_setting")
/* loaded from: classes18.dex */
public final class ImShareRemoveAnimatorSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));

    @JvmStatic
    public static final boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
