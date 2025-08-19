package com.ss.android.ugc.aweme.detail.ultra.general;

import X.C551160Lcl;
import com.ss.android.ugc.aweme.detail.ultra.DetailFeedScene;
import com.ss.android.ugc.aweme.detail.ultra.IDetailFeedFactory;
import com.ss.android.ugc.aweme.detail.ultra.config.NavigationParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;

/* loaded from: classes6.dex */
public final class UltraGeneralDetailFeed implements IDetailFeedFactory {
    public static volatile UltraGeneralDetailFeed LIZJ;
    public final DetailFeedScene LIZ = DetailFeedScene.GENERAL;
    public final Function2<C551160Lcl, NavigationParams, Unit> LIZIZ = AFLambdaS426S0000000_13.get$arr$(15);

    public static UltraGeneralDetailFeed LIZ() {
        if (LIZJ == null) {
            synchronized (UltraGeneralDetailFeed.class) {
                if (LIZJ == null) {
                    LIZJ = new UltraGeneralDetailFeed();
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
