package com.ss.android.ugc.aweme.main;

import X.C998903oe;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.awemepaas_adapt.douyin.DefaultMainFlavorService;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

/* loaded from: classes12.dex */
public final class MAGroupPreloadManager extends C998903oe<BaseComponentGroup<? extends ViewModel>> {
    public static final MAGroupPreloadManager LIZJ;

    /* JADX WARN: Type inference failed for: r0v53, types: [T, kotlin.Unit] */
    static {
        MAGroupPreloadManager mAGroupPreloadManager = new MAGroupPreloadManager();
        LIZJ = mAGroupPreloadManager;
        mAGroupPreloadManager.LIZJ();
        mAGroupPreloadManager.LIZ(AFLambdaS297S0000000_1.get$arr$(661));
        mAGroupPreloadManager.LIZ(AFLambdaS297S0000000_1.get$arr$(662));
        mAGroupPreloadManager.LIZ(AFLambdaS297S0000000_1.get$arr$(663));
        mAGroupPreloadManager.LIZ(AFLambdaS297S0000000_1.get$arr$(664));
        mAGroupPreloadManager.LIZ(AFLambdaS297S0000000_1.get$arr$(665));
        mAGroupPreloadManager.LIZ(AFLambdaS297S0000000_1.get$arr$(666));
        mAGroupPreloadManager.LIZ(AFLambdaS297S0000000_1.get$arr$(667));
        mAGroupPreloadManager.LIZ(AFLambdaS297S0000000_1.get$arr$(668));
        mAGroupPreloadManager.LIZ(AFLambdaS297S0000000_1.get$arr$(669));
        mAGroupPreloadManager.LIZ(AFLambdaS297S0000000_1.get$arr$(655));
        DefaultMainFlavorService.LJIILIIL().LJIIIIZZ();
        mAGroupPreloadManager.LIZ(AFLambdaS297S0000000_1.get$arr$(656));
        mAGroupPreloadManager.LIZ(AFLambdaS297S0000000_1.get$arr$(657));
        DefaultMainFlavorService.LJIILIIL().LJIIIZ();
        mAGroupPreloadManager.LIZ(AFLambdaS297S0000000_1.get$arr$(658));
        mAGroupPreloadManager.LIZ(AFLambdaS297S0000000_1.get$arr$(659));
        DefaultMainFlavorService.LJIILIIL().LJIIJ();
        mAGroupPreloadManager.LIZ(AFLambdaS323S0000000_25.get$arr$(355));
        DefaultMainFlavorService.LJIILIIL().LJIIL();
        mAGroupPreloadManager.LIZ(AFLambdaS297S0000000_1.get$arr$(660));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
