package com.ss.android.ugc.aweme.feed.experiment;

import X.C404950FnW;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("ui_sample_report_ad_config")
/* loaded from: classes40.dex */
public final class FpsMonitorManagerConfigExp {

    @Group(isDefault = true, value = "线上默认开启")
    public static final C404950FnW LIZ = new C404950FnW(true, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
}
