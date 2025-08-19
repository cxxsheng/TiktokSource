package com.ss.android.ugc.aweme.ml.video.channel.experiment;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@SettingsKey("mv_channel_danmaku_threshold")
/* loaded from: classes28.dex */
public final class DanmakuShowThresholdSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(521));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
