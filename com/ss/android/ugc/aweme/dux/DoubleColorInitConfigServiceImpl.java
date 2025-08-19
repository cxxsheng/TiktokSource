package com.ss.android.ugc.aweme.dux;

import X.C1256170igW;
import com.bytedance.dux.drawable.api.IDoubleColorInitConfigService;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.homepage.experiment.DoubleColorBallAnimExpConfig;
import com.ss.android.ugc.aweme.homepage.experiment.DoubleColorBallAnimExperiment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class DoubleColorInitConfigServiceImpl implements IDoubleColorInitConfigService {
    public static volatile DoubleColorInitConfigServiceImpl LIZ;

    public static DoubleColorInitConfigServiceImpl LJII() {
        if (LIZ == null) {
            synchronized (DoubleColorInitConfigServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DoubleColorInitConfigServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.dux.drawable.api.IDoubleColorInitConfigService
    public final String LIZJ() {
        return "dux_new_double_color_ball_animation.json";
    }

    @Override // com.bytedance.dux.drawable.api.IDoubleColorInitConfigService
    public final boolean LIZIZ() {
        return C1256170igW.LIZ();
    }

    @Override // com.bytedance.dux.drawable.api.IDoubleColorInitConfigService
    public final long LIZLLL() {
        return ABManager.getInstance().getLongValue(true, "double_color_ball_invalidate_delay_time", 31744, 32L);
    }

    public static IDoubleColorInitConfigService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDoubleColorInitConfigService.class, false);
        if (serviceFromMap != null) {
            return (IDoubleColorInitConfigService) serviceFromMap;
        }
        return LJII();
    }

    @Override // com.bytedance.dux.drawable.api.IDoubleColorInitConfigService
    public final String[] LIZ() {
        if (LJFF()) {
            DoubleColorBallAnimExperiment.LIZ.getClass();
            return ((DoubleColorBallAnimExpConfig) DoubleColorBallAnimExperiment.LIZJ.getValue()).LIZIZ();
        }
        return null;
    }

    @Override // com.bytedance.dux.drawable.api.IDoubleColorInitConfigService
    public final Pair<Integer, Integer> LJ() {
        return TuplesKt.to(Integer.valueOf(R.color.__res_0x7f061241), Integer.valueOf(R.color.__res_0x7f061242));
    }

    @Override // com.bytedance.dux.drawable.api.IDoubleColorInitConfigService
    public final boolean LJFF() {
        DoubleColorBallAnimExperiment.LIZ.getClass();
        return Intrinsics.areEqual(((DoubleColorBallAnimExpConfig) DoubleColorBallAnimExperiment.LIZJ.getValue()).LIZ(), Boolean.TRUE);
    }
}
