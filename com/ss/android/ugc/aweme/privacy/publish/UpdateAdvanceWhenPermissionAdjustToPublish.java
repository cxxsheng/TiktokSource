package com.ss.android.ugc.aweme.privacy.publish;

import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@SettingsKey("update_advance_when_permission_adjust_to_publish")
/* loaded from: classes11.dex */
public final class UpdateAdvanceWhenPermissionAdjustToPublish {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS316S0000000_18.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
}
