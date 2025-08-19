package com.ss.android.ugc.aweme.ml.video.channel.card.playable.danmaku;

import X.InterfaceC831630Wd4;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayableCardDanmakuModuleKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(516));

    public static final String LIZIZ() {
        return (String) LIZ.getValue();
    }

    public static final InterfaceC831630Wd4 LIZ() {
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        return iDanmakuServiceLIZ.b0(LIZIZ());
    }
}
