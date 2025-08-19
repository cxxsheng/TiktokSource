package com.ss.android.ugc.aweme.ml.video.channel.experiment.jingxuan;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;

@ABKey("ml_video_app_log_force_flush_enable")
/* loaded from: classes49.dex */
public final class JingXuanAppLogForceFlushExp {

    @Group(isDefault = true, value = "不提频上报")
    public static final JingXuanAppLogForceFlushConfig LIZ = new JingXuanAppLogForceFlushConfig(false, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(374));
}
