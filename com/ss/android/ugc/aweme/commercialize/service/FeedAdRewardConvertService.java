package com.ss.android.ugc.aweme.commercialize.service;

import X.C1569150qpK;
import X.C21615119bm;
import X.InterfaceC1564960qiZ;
import android.content.Context;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdLynxCardManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class FeedAdRewardConvertService implements IFeedAdRewardConvertService {
    public static volatile FeedAdRewardConvertService LIZ;

    public static FeedAdRewardConvertService LIZIZ() {
        if (LIZ == null) {
            synchronized (FeedAdRewardConvertService.class) {
                if (LIZ == null) {
                    LIZ = new FeedAdRewardConvertService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedAdRewardConvertService
    public final void LIZ(C1569150qpK logModel, Aweme aweme, Context context, C21615119bm adViewController, InterfaceC1564960qiZ adOpenCallBack) {
        Intrinsics.checkNotNullParameter(logModel, "logModel");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adViewController, "adViewController");
        Intrinsics.checkNotNullParameter(adOpenCallBack, "adOpenCallBack");
        AdLynxCardManager.LIZ.LJIIJ(logModel, aweme, context, null, adViewController, adOpenCallBack);
    }
}
