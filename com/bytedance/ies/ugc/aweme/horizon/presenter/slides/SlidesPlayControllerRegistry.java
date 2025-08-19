package com.bytedance.ies.ugc.aweme.horizon.presenter.slides;

import X.C1660490tCe;
import X.InterfaceC1660580tCn;
import com.bytedance.android.horizon.base.model.HorizonModel;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.presenter.playcontrol.IBizPlayControllerRegistry;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SlidesPlayControllerRegistry implements IBizPlayControllerRegistry {
    public static volatile SlidesPlayControllerRegistry LIZJ;
    public final int LIZIZ = 5;

    public static SlidesPlayControllerRegistry LIZJ() {
        if (LIZJ == null) {
            synchronized (SlidesPlayControllerRegistry.class) {
                if (LIZJ == null) {
                    LIZJ = new SlidesPlayControllerRegistry();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.IBizPlayControllerRegistry
    public final String getId() {
        return "SlidesPlayControllerRegistry";
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.IBizPlayControllerRegistry
    public final int getPriority() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.IBizPlayControllerRegistry
    public final InterfaceC1660580tCn LIZIZ(HorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new SlidesPlayController((CommonHorizonParams) params);
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.IBizPlayControllerRegistry
    public final boolean LIZ(HorizonParams params, HorizonModel horizonModel) {
        CommonHorizonModel commonHorizonModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme aweme = null;
        if ((horizonModel instanceof CommonHorizonModel) && (commonHorizonModel = (CommonHorizonModel) horizonModel) != null) {
            aweme = commonHorizonModel.getAweme();
        }
        return C1660490tCe.LJIIJJI(aweme);
    }
}
