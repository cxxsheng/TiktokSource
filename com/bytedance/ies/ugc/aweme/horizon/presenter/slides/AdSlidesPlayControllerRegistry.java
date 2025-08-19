package com.bytedance.ies.ugc.aweme.horizon.presenter.slides;

import X.C218400m3;
import X.InterfaceC1660580tCn;
import com.bytedance.android.horizon.base.model.HorizonModel;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.presenter.playcontrol.IBizPlayControllerRegistry;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AdSlidesPlayControllerRegistry implements IBizPlayControllerRegistry {
    public static volatile AdSlidesPlayControllerRegistry LIZJ;
    public final int LIZIZ = 10;

    public static AdSlidesPlayControllerRegistry LIZJ() {
        if (LIZJ == null) {
            synchronized (AdSlidesPlayControllerRegistry.class) {
                if (LIZJ == null) {
                    LIZJ = new AdSlidesPlayControllerRegistry();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.IBizPlayControllerRegistry
    public final int getPriority() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.IBizPlayControllerRegistry
    public final String getId() {
        String name = AdSlidesPlayControllerRegistry.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "this::class.java.name");
        return name;
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.IBizPlayControllerRegistry
    public final InterfaceC1660580tCn LIZIZ(HorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        final CommonHorizonParams commonHorizonParams = (CommonHorizonParams) params;
        return new SlidesPlayController(commonHorizonParams) { // from class: X.0tFE
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(commonHorizonParams);
                Intrinsics.checkNotNullParameter(commonHorizonParams, "params");
            }

            @Override // com.bytedance.ies.ugc.aweme.horizon.presenter.slides.SlidesPlayController, com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController
            public final void LJIIJJI(String videoId) {
                Intrinsics.checkNotNullParameter(videoId, "videoId");
                super.LJIIJJI(videoId);
                LJIIJ(100.0f, SplashAdServices.getSplashAdService().LJIILJJIL(), 100.0f);
            }
        };
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.IBizPlayControllerRegistry
    public final boolean LIZ(HorizonParams params, HorizonModel horizonModel) {
        CommonHorizonModel commonHorizonModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme aweme = null;
        if ((horizonModel instanceof CommonHorizonModel) && (commonHorizonModel = (CommonHorizonModel) horizonModel) != null) {
            aweme = commonHorizonModel.getAweme();
        }
        if (CommonAdDataBaseUtils.LJL(aweme) && C218400m3.LIZ) {
            return true;
        }
        return false;
    }
}
