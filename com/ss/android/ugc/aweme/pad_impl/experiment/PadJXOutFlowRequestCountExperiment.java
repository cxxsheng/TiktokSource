package com.ss.android.ugc.aweme.pad_impl.experiment;

import X.C814970VrI;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("pad_jx_out_flow_request_count")
/* loaded from: classes42.dex */
public final class PadJXOutFlowRequestCountExperiment {

    @Group(isDefault = true, value = "线上对照")
    public static final C814970VrI LIZ = new C814970VrI(false, MapsKt__MapsKt.emptyMap(), false, 2, 7, 4, 3);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
}
