package com.bytedance.android.shopping.mall.feed;

import X.C361460DzZ;
import X.C361470Dza;
import Y.ACallableS8S1100000_14;
import android.content.Context;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedConfig;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedOptService;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedService;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedStateListener;
import com.bytedance.android.shopping.mall.feed.opt.ECMallSaasPrefetchService;
import com.bytedance.android.shopping.verse.api.IVerseService;
import com.ss.android.ugc.MonsterSingleTon;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECMallFeedService implements IECMallFeedService {
    public static volatile ECMallFeedService LIZJ;
    public final ECMallFeedOptService LIZ = new ECMallFeedOptService();
    public final ECMallSaasPrefetchService LIZIZ = new ECMallSaasPrefetchService();

    public static ECMallFeedService LIZLLL() {
        if (LIZJ == null) {
            synchronized (ECMallFeedService.class) {
                if (LIZJ == null) {
                    LIZJ = new ECMallFeedService();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedService
    public final ECMallSaasPrefetchService LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedService
    public final IECMallFeedOptService optServiceForFirstScreen() {
        return this.LIZ;
    }

    public static IECMallFeedService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECMallFeedService.class, false);
        if (serviceFromMap != null) {
            return (IECMallFeedService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedService
    public final C361460DzZ LIZ(C361470Dza config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C361460DzZ c361460DzZ = new C361460DzZ(config.LIZIZ);
        c361460DzZ.LIZ(config);
        return c361460DzZ;
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedService
    public final void preload(Context context, String pageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Single.fromCallable(new ACallableS8S1100000_14(context, pageName, 0)).subscribeOn(Schedulers.io()).subscribe();
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedService
    public final IECMallFeedComponent createFeedComponent(Context context, ECMallFeedConfig config, IECMallFeedContainerAbility containerAbility, IECMallFeedStateListener iECMallFeedStateListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(containerAbility, "containerAbility");
        Lazy<IVerseService> lazy = ECMallFeedComponent.L0;
        return new ECMallFeedComponent(context, config, containerAbility, iECMallFeedStateListener);
    }
}
