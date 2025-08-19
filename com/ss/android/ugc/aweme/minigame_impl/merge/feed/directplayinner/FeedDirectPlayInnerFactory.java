package com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplayinner;

import X.C551160Lcl;
import com.ss.android.ugc.aweme.detail.ultra.DetailFeedScene;
import com.ss.android.ugc.aweme.detail.ultra.IDetailFeedFactory;
import com.ss.android.ugc.aweme.detail.ultra.config.NavigationParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;

/* loaded from: classes6.dex */
public final class FeedDirectPlayInnerFactory implements IDetailFeedFactory {
    public static volatile FeedDirectPlayInnerFactory LIZJ;
    public final DetailFeedScene LIZ = DetailFeedScene.MINIGAME_FEED_GAME;
    public final Function2<C551160Lcl, NavigationParams, Unit> LIZIZ = AFLambdaS426S0000000_13.get$arr$(45);

    public static FeedDirectPlayInnerFactory LIZ() {
        if (LIZJ == null) {
            synchronized (FeedDirectPlayInnerFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new FeedDirectPlayInnerFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.detail.ultra.IDetailFeedFactory
    public final Function2<C551160Lcl, NavigationParams, Unit> LJIILLIIL() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.detail.ultra.IDetailFeedFactory
    public final DetailFeedScene getScene() {
        return this.LIZ;
    }
}
