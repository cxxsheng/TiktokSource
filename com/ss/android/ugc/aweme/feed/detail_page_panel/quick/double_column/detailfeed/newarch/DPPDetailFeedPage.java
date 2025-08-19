package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.newarch;

import X.C551160Lcl;
import com.ss.android.ugc.aweme.detail.ultra.DetailFeedScene;
import com.ss.android.ugc.aweme.detail.ultra.IDetailFeedFactory;
import com.ss.android.ugc.aweme.detail.ultra.config.NavigationParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;

/* loaded from: classes6.dex */
public final class DPPDetailFeedPage implements IDetailFeedFactory {
    public static volatile DPPDetailFeedPage LIZJ;
    public final DetailFeedScene LIZ = DetailFeedScene.RECOMMEND_PAGE;
    public final Function2<C551160Lcl, NavigationParams, Unit> LIZIZ = AFLambdaS426S0000000_13.get$arr$(20);

    public static DPPDetailFeedPage LIZ() {
        if (LIZJ == null) {
            synchronized (DPPDetailFeedPage.class) {
                if (LIZJ == null) {
                    LIZJ = new DPPDetailFeedPage();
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
