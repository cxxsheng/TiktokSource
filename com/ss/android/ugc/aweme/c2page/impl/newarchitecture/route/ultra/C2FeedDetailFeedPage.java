package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.ultra;

import X.C551160Lcl;
import com.ss.android.ugc.aweme.detail.ultra.DetailFeedScene;
import com.ss.android.ugc.aweme.detail.ultra.IDetailFeedFactory;
import com.ss.android.ugc.aweme.detail.ultra.config.NavigationParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;

/* loaded from: classes6.dex */
public final class C2FeedDetailFeedPage implements IDetailFeedFactory {
    public static volatile C2FeedDetailFeedPage LIZJ;
    public final DetailFeedScene LIZ = DetailFeedScene.HOMEPAGE_SQUARE;
    public final Function2<C551160Lcl, NavigationParams, Unit> LIZIZ = AFLambdaS426S0000000_13.get$arr$(10);

    public static C2FeedDetailFeedPage LIZ() {
        if (LIZJ == null) {
            synchronized (C2FeedDetailFeedPage.class) {
                if (LIZJ == null) {
                    LIZJ = new C2FeedDetailFeedPage();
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
