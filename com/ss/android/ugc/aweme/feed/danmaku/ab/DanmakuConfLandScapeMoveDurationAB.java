package com.ss.android.ugc.aweme.feed.danmaku.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("danmaku_conf_landscape_move_duration")
/* loaded from: classes.dex */
public final class DanmakuConfLandScapeMoveDurationAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuConfLandScapeMoveDurationAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            return Long.valueOf(ABManager.getInstance().getLongValue(true, "danmaku_conf_landscape_move_duration", 31744, ImSdkSlowDbOpCostLimitSettings.DEFAULT));
        }
    });
}
