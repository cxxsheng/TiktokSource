package com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule;

import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LandscapeDanmakuModuleKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(653));

    public static final int LIZ(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            if (iDanmakuServiceLIZ.v0(landscapeFeedItem.getAweme())) {
                return 0;
            }
            return 8;
        }
        return 8;
    }
}
