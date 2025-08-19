package com.bytedance.android.shopping.api.mall.feed;

import X.C361460DzZ;
import X.C361470Dza;
import android.content.Context;
import com.bytedance.android.shopping.mall.feed.opt.ECMallSaasPrefetchService;

/* loaded from: classes53.dex */
public interface IECMallFeedService {
    C361460DzZ LIZ(C361470Dza c361470Dza);

    ECMallSaasPrefetchService LIZIZ();

    IECMallFeedComponent createFeedComponent(Context context, ECMallFeedConfig eCMallFeedConfig, IECMallFeedContainerAbility iECMallFeedContainerAbility, IECMallFeedStateListener iECMallFeedStateListener);

    IECMallFeedOptService optServiceForFirstScreen();

    void preload(Context context, String str);
}
