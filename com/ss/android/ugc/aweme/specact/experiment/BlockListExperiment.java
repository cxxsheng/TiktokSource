package com.ss.android.ugc.aweme.specact.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("global_popup_video_block_list")
/* loaded from: classes21.dex */
public final class BlockListExperiment {
    public static final int[] LIZ = {BuildConfig.VERSION_CODE, 108, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO, 104, 112, 117, 4008, 115, 123, 126, 130, 140, 6000, 10777, 116, 145};

    @Group(isDefault = true, value = "线上对照")
    public static final int[] LIZIZ = new int[0];
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1385));
}
