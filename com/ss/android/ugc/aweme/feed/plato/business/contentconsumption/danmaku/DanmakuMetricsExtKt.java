package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.danmaku;

import X.InterfaceC831630Wd4;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.metrics.CommonMetricsEvent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class DanmakuMetricsExtKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(324));

    public static final void LIZ(Aweme aweme, CommonMetricsEvent commonMetricsEvent, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(commonMetricsEvent, "<this>");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        if (iDanmakuServiceLIZ.v0(aweme)) {
            IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
            InterfaceC831630Wd4 interfaceC831630Wd4B0 = iDanmakuServiceLIZ2.b0((String) LIZ.getValue());
            if (interfaceC831630Wd4B0 != null && interfaceC831630Wd4B0.LJFF(aweme.getAid())) {
                str2 = "on";
            } else {
                str2 = "off";
            }
            commonMetricsEvent.LIZLLL("danmaku_switch_status", str2);
        }
    }
}
